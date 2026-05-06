package com.patient.patient_management.service;

import com.patient.patient_management.dto.PatientRequestDto;
import com.patient.patient_management.dto.PatientResponseDto;
import com.patient.patient_management.entity.Patient;
import com.patient.patient_management.exception.DuplicateResourceException;
import com.patient.patient_management.exception.ResourceNotFoundException;
import com.patient.patient_management.mapper.PatientMapper;
import com.patient.patient_management.repository.PatientRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService{

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    @Transactional
    public PatientResponseDto createPatient(PatientRequestDto requestDto) {
        log.info("Attempting to create patient with email: {}", requestDto.getEmail());
        if (patientRepository.existsByEmail(requestDto.getEmail())) {
            throw new DuplicateResourceException(
                    "A patient with email " + requestDto.getEmail() + " already exists"
            );
        }

        Patient patient = patientMapper.toEntity(requestDto);
        Patient savedPatient = patientRepository.save(patient);
        log.info("Patient created successfully with id: {}", savedPatient.getId());
        return patientMapper.toResponseDto(savedPatient);
    }

    @Override
    @Transactional(readOnly = true)
    public PatientResponseDto getPatientById(Long id) {
        log.info("Fetching patient with id: {}", id);
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with id: " + id
                ));
        log.info("Successfully fetched patient with id: {}", id);
        return patientMapper.toResponseDto(patient);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientResponseDto> getAllPatients() {
        log.info("Fetching all patients");
        List<PatientResponseDto> patients = patientRepository.findAll()
                .stream()
                .map(patientMapper::toResponseDto)
                .collect(Collectors.toList());
        log.info("Successfully fetched {} patients", patients.size());
        return patients;
    }

    @Override
    @Transactional
    public PatientResponseDto updatePatient(Long id, PatientRequestDto requestDto) {
        log.info("Attempting to update patient with id: {}", id);
        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with id: " + id
                ));

        if (patientRepository.existsByEmailAndIdNot(requestDto.getEmail(), id)) {
            throw new DuplicateResourceException(
                    "A patient with email " + requestDto.getEmail() + " already exists"
            );
        }

        existingPatient.setFirstName(requestDto.getFirstName());
        existingPatient.setLastName(requestDto.getLastName());
        existingPatient.setPhoneNumber(requestDto.getPhoneNumber());
        existingPatient.setEmail(requestDto.getEmail());
        existingPatient.getAddress().setStreet(requestDto.getStreet());
        existingPatient.getAddress().setCity(requestDto.getCity());
        existingPatient.getAddress().setState(requestDto.getState());
        existingPatient.getAddress().setZipCode(requestDto.getZipCode());

        Patient updatedPatient = patientRepository.save(existingPatient);
        log.info("Patient updated successfully with id: {}", updatedPatient.getId());
        return patientMapper.toResponseDto(updatedPatient);
    }

    @Override
    @Transactional
    public void deletePatient(Long id) {
        log.info("Attempting to delete patient with id: {}", id);
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with id: " + id
                ));
        patientRepository.delete(patient);
        log.info("Patient deleted successfully with id: {}", id);
    }

}
