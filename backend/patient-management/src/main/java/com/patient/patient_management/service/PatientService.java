package com.patient.patient_management.service;

import com.patient.patient_management.dto.PatientRequestDto;
import com.patient.patient_management.dto.PatientResponseDto;

import java.util.List;

public interface PatientService {
    PatientResponseDto createPatient(PatientRequestDto requestDto);

    PatientResponseDto getPatientById(Long id);

    List<PatientResponseDto> getAllPatients();

    PatientResponseDto updatePatient(Long id, PatientRequestDto requestDto);

    void deletePatient(Long id);
}
