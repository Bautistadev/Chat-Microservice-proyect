package com.spring.personas.main.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonDTO {
    private Long id;
    private String name;
    private String lastname;
    private String dniType;
    private String dniNumber;
    private LocalDate birthdate;
    private String gender;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String postalCode;
    private String province;
    private String country;
}
