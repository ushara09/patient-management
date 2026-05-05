package com.patient.patient_management.service;

import com.patient.patient_management.dto.PatientRequestDto;
import com.patient.patient_management.dto.PatientResponseDto;
import com.patient.patient_management.entity.Address;
import com.patient.patient_management.entity.Patient;
import com.patient.patient_management.exception.DuplicateResourceException;
import com.patient.patient_management.exception.ResourceNotFoundException;
import com.patient.patient_management.mapper.PatientMapper;
import com.patient.patient_management.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PatientServiceImplTest {

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private PatientMapper patientMapper;

    @InjectMocks
    private PatientServiceImpl patientService;

    private Patient patient;
    private PatientRequestDto requestDto;
    private PatientResponseDto responseDto;

    @BeforeEach
    void setUp() {
        Address address = new Address("123 Main St", "Los Angeles", "CA", "90001");

        patient = Patient.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .address(address)
                .phoneNumber("1234567890")
                .email("john.doe@example.com")
                .build();

        requestDto = PatientRequestDto.builder()
                .firstName("John")
                .lastName("Doe")
                .street("123 Main St")
                .city("Los Angeles")
                .state("CA")
                .zipCode("90001")
                .phoneNumber("1234567890")
                .email("john.doe@example.com")
                .build();

        responseDto = PatientResponseDto.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .street("123 Main St")
                .city("Los Angeles")
                .state("CA")
                .zipCode("90001")
                .phoneNumber("1234567890")
                .email("john.doe@example.com")
                .build();
    }

    // --- CREATE ---

    @Test
    void shouldCreatePatientSuccessfully() {
        when(patientRepository.existsByEmail(requestDto.getEmail())).thenReturn(false);
        when(patientMapper.toEntity(requestDto)).thenReturn(patient);
        when(patientRepository.save(patient)).thenReturn(patient);
        when(patientMapper.toResponseDto(patient)).thenReturn(responseDto);

        PatientResponseDto result = patientService.createPatient(requestDto);

        assertThat(result).isNotNull();
        assertThat(result.getEmail()).isEqualTo("john.doe@example.com");
        verify(patientRepository, times(1)).save(patient);
    }

    @Test
    void shouldThrowDuplicateExceptionWhenEmailAlreadyExists() {
        when(patientRepository.existsByEmail(requestDto.getEmail())).thenReturn(true);

        assertThatThrownBy(() -> patientService.createPatient(requestDto))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("john.doe@example.com");

        verify(patientRepository, never()).save(any());
    }

    // --- GET BY ID ---

    @Test
    void shouldReturnPatientWhenIdExists() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(patientMapper.toResponseDto(patient)).thenReturn(responseDto);

        PatientResponseDto result = patientService.getPatientById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    void shouldThrowNotFoundExceptionWhenIdDoesNotExist() {
        when(patientRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> patientService.getPatientById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }

    // --- GET ALL ---

    @Test
    void shouldReturnAllPatients() {
        when(patientRepository.findAll()).thenReturn(List.of(patient));
        when(patientMapper.toResponseDto(patient)).thenReturn(responseDto);

        List<PatientResponseDto> result = patientService.getAllPatients();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getFirstName()).isEqualTo("John");
    }

    @Test
    void shouldReturnEmptyListWhenNoPatientsExist() {
        when(patientRepository.findAll()).thenReturn(List.of());

        List<PatientResponseDto> result = patientService.getAllPatients();

        assertThat(result).isEmpty();
    }

    // --- UPDATE ---

    @Test
    void shouldUpdatePatientSuccessfully() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(patientRepository.existsByEmailAndIdNot(requestDto.getEmail(), 1L)).thenReturn(false);
        when(patientRepository.save(patient)).thenReturn(patient);
        when(patientMapper.toResponseDto(patient)).thenReturn(responseDto);

        PatientResponseDto result = patientService.updatePatient(1L, requestDto);

        assertThat(result).isNotNull();
        verify(patientRepository, times(1)).save(patient);
    }

    @Test
    void shouldThrowNotFoundWhenUpdatingNonExistentPatient() {
        when(patientRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> patientService.updatePatient(999L, requestDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }

    @Test
    void shouldThrowDuplicateExceptionWhenUpdatingWithExistingEmail() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(patientRepository.existsByEmailAndIdNot(requestDto.getEmail(), 1L)).thenReturn(true);

        assertThatThrownBy(() -> patientService.updatePatient(1L, requestDto))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("john.doe@example.com");
    }

    // --- DELETE ---

    @Test
    void shouldDeletePatientSuccessfully() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));

        patientService.deletePatient(1L);

        verify(patientRepository, times(1)).delete(patient);
    }

    @Test
    void shouldThrowNotFoundWhenDeletingNonExistentPatient() {
        when(patientRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> patientService.deletePatient(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");

        verify(patientRepository, never()).delete(any());
    }

}