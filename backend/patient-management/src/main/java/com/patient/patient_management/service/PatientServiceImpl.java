package com.patient.patient_management.service;

import com.patient.patient_management.dto.PatientRequestDto;
import com.patient.patient_management.dto.PatientResponseDto;
import com.patient.patient_management.entity.Patient;
import com.patient.patient_management.exception.DuplicateResourceException;
import com.patient.patient_management.exception.ResourceNotFoundException;
import com.patient.patient_management.mapper.PatientMapper;
import com.patient.patient_management.repository.PatientRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService{

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    @Transactional
    public PatientResponseDto createPatient(PatientRequestDto requestDto) {
        if (patientRepository.existsByEmail(requestDto.getEmail())) {
            throw new DuplicateResourceException(
                    "A patient with email " + requestDto.getEmail() + " already exists"
            );
        }

        Patient patient = patientMapper.toEntity(requestDto);
        Patient savedPatient = patientRepository.save(patient);
        return patientMapper.toResponseDto(savedPatient);
    }

    @Override
    @Transactional(readOnly = true)
    public PatientResponseDto getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with id: " + id
                ));
        return patientMapper.toResponseDto(patient);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientResponseDto> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(patientMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PatientResponseDto updatePatient(Long id, PatientRequestDto requestDto) {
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
        return patientMapper.toResponseDto(updatedPatient);
    }

    @Override
    @Transactional
    public void deletePatient(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with id: " + id
                ));
        patientRepository.delete(patient);
    }

}
