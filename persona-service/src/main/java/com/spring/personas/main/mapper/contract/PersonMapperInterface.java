package com.spring.personas.main.mapper.contract;

import com.spring.personas.main.DTO.PersonDTO;
import com.spring.personas.main.DTO.PersonRequestDTO;
import com.spring.personas.main.model.Person;

import javax.swing.text.html.parser.Entity;

public interface PersonMapperInterface {

    public Person toEntity(PersonRequestDTO requestDTO);
    public Person toEntity(PersonDTO personDTO);
    public PersonDTO toDTO(Person person);
}
