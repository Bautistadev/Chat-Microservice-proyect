package com.spring.personas.main.mapper;

import com.spring.personas.main.DTO.PersonDTO;
import com.spring.personas.main.DTO.PersonRequestDTO;
import com.spring.personas.main.mapper.contract.PersonMapperInterface;
import com.spring.personas.main.model.City;
import com.spring.personas.main.model.Country;
import com.spring.personas.main.model.Person;
import com.spring.personas.main.model.Province;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper implements PersonMapperInterface {

    @Override
    public Person toEntity(PersonRequestDTO requestDTO) {
        Country country = Country.builder()
                .name(requestDTO.getCountry())
                .build();
        Province province = Province.builder()
                .name(requestDTO.getName())
                .country(country)
                .build();
        City city = City.builder()
                .name(requestDTO.getName())
                .province(province)
                .postalCode(requestDTO.getPostalCode())
                .build();
        return Person.builder()
                .name(requestDTO.getName())
                .address(requestDTO.getAddress())
                .email(requestDTO.getEmail())
                .birthdate(requestDTO.getBirthdate())
                .dniNumber(requestDTO.getDniNumber())
                .dniType(requestDTO.getDniNumber())
                .lastname(requestDTO.getLastname())
                .phone(requestDTO.getPhone())
                .gender(requestDTO.getGender())
                .city(city)
                .build();
    }

    @Override
    public Person toEntity(PersonDTO personDTO) {
        Country country = Country.builder()
                .name(personDTO.getCountry())
                .build();
        Province province = Province.builder()
                .name(personDTO.getName())
                .country(country)
                .build();
        City city = City.builder()
                .name(personDTO.getName())
                .province(province)
                .postalCode(personDTO.getPostalCode())
                .build();
        return Person.builder()
                .id(personDTO.getId())
                .name(personDTO.getName())
                .address(personDTO.getAddress())
                .email(personDTO.getEmail())
                .birthdate(personDTO.getBirthdate())
                .dniNumber(personDTO.getDniNumber())
                .dniType(personDTO.getDniNumber())
                .lastname(personDTO.getLastname())
                .phone(personDTO.getPhone())
                .gender(personDTO.getGender())
                .city(city)
                .build();
    }

    @Override
    public PersonDTO toDTO(Person person) {
        return PersonDTO.builder()
                .name(person.getName())
                .dniType(person.getDniType())
                .dniNumber(person.getDniNumber())
                .email(person.getEmail())
                .gender(person.getGender())
                .phone(person.getPhone())
                .birthdate(person.getBirthdate())
                .address(person.getAddress())
                .country(person.getCity().getProvince().getCountry().getName())
                .province(person.getCity().getProvince().getName())
                .city(person.getCity().getName())
                .build();
    }
}
