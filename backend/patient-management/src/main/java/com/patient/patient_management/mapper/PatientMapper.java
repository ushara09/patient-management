package com.patient.patient_management.mapper;

import com.patient.patient_management.dto.PatientRequestDto;
import com.patient.patient_management.dto.PatientResponseDto;
import com.patient.patient_management.entity.Address;
import com.patient.patient_management.entity.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {

    public Patient toEntity(PatientRequestDto dto) {
        Address address = new Address(
                dto.getStreet(),
                dto.getCity(),
                dto.getState(),
                dto.getZipCode()
        );
        return Patient.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .address(address)
                .phoneNumber(dto.getPhoneNumber())
                .email(dto.getEmail())
                .build();
    }

    public PatientResponseDto toResponseDto(Patient patient) {
        return PatientResponseDto.builder()
                .id(patient.getId())
                .firstName(patient.getFirstName())
                .lastName(patient.getLastName())
                .street(patient.getAddress().getStreet())
                .city(patient.getAddress().getCity())
                .state(patient.getAddress().getState())
                .zipCode(patient.getAddress().getZipCode())
                .phoneNumber(patient.getPhoneNumber())
                .email(patient.getEmail())
                .createdAt(patient.getCreatedAt())
                .updatedAt(patient.getUpdatedAt())
                .build();
    }
}
