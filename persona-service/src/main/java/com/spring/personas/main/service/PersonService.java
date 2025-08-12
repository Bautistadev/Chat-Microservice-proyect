package com.spring.personas.main.service;

import com.spring.personas.main.DTO.PersonDTO;
import com.spring.personas.main.DTO.PersonRequestDTO;
import com.spring.personas.main.repository.PersonRepository;
import com.spring.personas.main.service.contract.PersonServiceContract;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PersonService implements PersonServiceContract {

    private PersonRepository personRepository;

    @Override
    public void save(PersonRequestDTO personRequestDTO) {

    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public void update(PersonDTO personDTO) {

    }

    @Override
    public List<PersonDTO> findAll() {
        return List.of();
    }

    @Override
    public PersonDTO findById(Long id) {
        return null;
    }

    @Override
    public PersonDTO findByDni(String dni) {
        return null;
    }
}
