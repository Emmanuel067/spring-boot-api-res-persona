package com.persona.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;



@CrossOrigin(origins = "http://localhost:4200", maxAge = 3600)
@RestController
@RequestMapping({"personas"})
public class PersonaController {

	
	@Autowired
	private IPersonaService service;

  
	
	@GetMapping("listar")
	public List<Persona> listAllPersonas(){
		List<Persona> personas = (List<Persona>) service.listPersonas();
		return personas;
	}
	

	
	//ENTO POINT GET Y LE PASAMOS ID PARA EL CONSULTA POR ID
	@GetMapping("/{id}")
	public ResponseEntity<Persona> getPersonaById(@PathVariable int id){
		Optional<Persona> persona = service.getPersonaById(id);
		if(persona.isPresent()) {
			return ResponseEntity.ok(persona.get());
		}else {
			return ResponseEntity.notFound().build();
		}
		
	}
	// reques body recuera los datos json que se mandan 
	@PostMapping
	public ResponseEntity<Persona> agregarPersona(@RequestBody Persona persona){
		persona = service.savePersona(persona);
		return new ResponseEntity<>(persona,HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Persona> modificarPersona(
			@RequestBody Persona persona, @PathVariable int id){
		persona.setId(id);
		persona = service.savePersona(persona);
		return new ResponseEntity<>(persona,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable int id){
		Optional<Persona> persona = service.getPersonaById(id);
		if(persona.isPresent()) {
			service.deletePersona(id);
			return ResponseEntity.ok().build();
		}
		return ResponseEntity.notFound().build();
	}
}
