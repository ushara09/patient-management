// src/hooks/usePatients.js

import { useState, useEffect, useCallback } from 'react';
import { patientApi } from '../api/patientApi';
import toast from 'react-hot-toast';

export const usePatients = () => {
  const [patients, setPatients] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [selectedPatient, setSelectedPatient] = useState(null);
  const [isFormOpen, setIsFormOpen] = useState(false);
  const [isConfirmOpen, setIsConfirmOpen] = useState(false);
  const [patientToDelete, setPatientToDelete] = useState(null);

  const fetchPatients = useCallback(async () => {
    setLoading(true);
    try {
      const response = await patientApi.getAll();
      setPatients(response.data);
      setError(null);
    } catch (err) {
      setError('Failed to load patients');
      toast.error('Failed to load patients');
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    fetchPatients();
  }, [fetchPatients]);

  const createPatient = async (data) => {
    try {
      await patientApi.create(data);
      toast.success('Patient created successfully');
      setIsFormOpen(false);
      fetchPatients();
    } catch (err) {
      const message = err.response?.data?.message || 'Failed to create patient';
      toast.error(message);
      throw err;
    }
  };

  const updatePatient = async (id, data) => {
    try {
      await patientApi.update(id, data);
      toast.success('Patient updated successfully');
      setIsFormOpen(false);
      setSelectedPatient(null);
      fetchPatients();
    } catch (err) {
      const message = err.response?.data?.message || 'Failed to update patient';
      toast.error(message);
      throw err;
    }
  };

  const deletePatient = async () => {
    try {
      await patientApi.delete(patientToDelete.id);
      toast.success('Patient deleted successfully');
      setIsConfirmOpen(false);
      setPatientToDelete(null);
      fetchPatients();
    } catch (err) {
      toast.error('Failed to delete patient');
    }
  };

  const openCreateForm = () => {
    setSelectedPatient(null);
    setIsFormOpen(true);
  };

  const openEditForm = (patient) => {
    setSelectedPatient(patient);
    setIsFormOpen(true);
  };

  const openDeleteConfirm = (patient) => {
    setPatientToDelete(patient);
    setIsConfirmOpen(true);
  };

  const closeForm = () => {
    setIsFormOpen(false);
    setSelectedPatient(null);
  };

  const closeConfirm = () => {
    setIsConfirmOpen(false);
    setPatientToDelete(null);
  };

  return {
    patients,
    loading,
    error,
    selectedPatient,
    isFormOpen,
    isConfirmOpen,
    patientToDelete,
    createPatient,
    updatePatient,
    deletePatient,
    openCreateForm,
    openEditForm,
    openDeleteConfirm,
    closeForm,
    closeConfirm,
  };
};