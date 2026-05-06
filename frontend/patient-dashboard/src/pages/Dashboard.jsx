// src/pages/Dashboard.jsx

import { Toaster } from 'react-hot-toast';
import { usePatients } from '../hooks/usePatients';
import PatientTable from '../components/PatientTable';
import PatientForm from '../components/PatientForm';
import ConfirmDialog from '../components/ConfirmDialog';

const Dashboard = () => {
  const {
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
  } = usePatients();

  const handleSubmit = (data) => {
    if (selectedPatient) {
      return updatePatient(selectedPatient.id, data);
    }
    return createPatient(data);
  };

  return (
    <div className="dashboard">
      <Toaster position="top-right" />

      <div className="dashboard-header">
        <div>
          <h1>Patient Dashboard</h1>
          <p>Manage your patient records</p>
        </div>
        <button className="btn-primary" onClick={openCreateForm}>
          + Add Patient
        </button>
      </div>

      {loading && <div className="loading">Loading patients...</div>}
      {error && <div className="error-banner">{error}</div>}

      {!loading && (
        <PatientTable
          patients={patients}
          onEdit={openEditForm}
          onDelete={openDeleteConfirm}
        />
      )}

      {isFormOpen && (
        <PatientForm
          patient={selectedPatient}
          onSubmit={handleSubmit}
          onClose={closeForm}
        />
      )}

      {isConfirmOpen && (
        <ConfirmDialog
          patient={patientToDelete}
          onConfirm={deletePatient}
          onCancel={closeConfirm}
        />
      )}
    </div>
  );
};

export default Dashboard;