// src/components/ConfirmDialog.jsx

const ConfirmDialog = ({ patient, onConfirm, onCancel }) => {
  if (!patient) return null;

  return (
    <div className="modal-overlay">
      <div className="modal confirm-modal">
        <h2>Delete Patient</h2>
        <p>
          Are you sure you want to delete{' '}
          <strong>{patient.firstName} {patient.lastName}</strong>?
          This action cannot be undone.
        </p>
        <div className="form-actions">
          <button className="btn-secondary" onClick={onCancel}>
            Cancel
          </button>
          <button className="btn-danger" onClick={onConfirm}>
            Delete
          </button>
        </div>
      </div>
    </div>
  );
};

export default ConfirmDialog;