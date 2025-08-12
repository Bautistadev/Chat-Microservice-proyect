package com.spring.personas.main.service.contract;

import com.spring.personas.main.DTO.PersonDTO;
import com.spring.personas.main.DTO.PersonRequestDTO;

import java.util.List;

public interface PersonServiceContract {

    public void save(PersonRequestDTO personRequestDTO);
    public void delete(Long id);
    public void update(PersonDTO personDTO);
    public List<PersonDTO> findAll();
    public PersonDTO findById(Long id);
    public PersonDTO findByDni(String dni);
}
