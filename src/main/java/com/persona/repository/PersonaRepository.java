package com.persona.repository;


import org.springframework.data.repository.CrudRepository;


import com.persona.modelo.Persona;

/**
 * Integer objeto java QUE COMBIERTE LOS DATOS BYTES. = URI
 * 
 */

public interface PersonaRepository extends CrudRepository<Persona, Integer> {
}
