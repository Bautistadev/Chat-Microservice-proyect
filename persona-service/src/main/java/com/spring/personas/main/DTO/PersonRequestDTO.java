package com.spring.personas.main.DTO;

import com.spring.personas.main.model.City;
import com.spring.personas.main.model.Province;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
public class PersonRequestDTO {
    @NotBlank
    private String name;
    @NotBlank
    private String lastname;
    @NotBlank
    private String dniType;
    @NotBlank
    private String dniNumber;
    @NotBlank
    private LocalDate birthdate;
    @NotBlank
    private String gender;
    @NotBlank
    private String email;
    @NotBlank
    private String phone;
    @NotBlank
    private String address;
    @NotBlank
    private String city;
    @NotBlank
    private String postalCode;
    @NotBlank
    private String province;
    @NotBlank
    private String country;
}
