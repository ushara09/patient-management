// src/components/PatientForm.jsx

import { useEffect } from 'react';
import { useForm } from 'react-hook-form';

const PatientForm = ({ patient, onSubmit, onClose }) => {
  const {
    register,
    handleSubmit,
    reset,
    formState: { errors, isSubmitting },
  } = useForm();

  useEffect(() => {
    if (patient) {
      reset(patient);
    } else {
      reset({});
    }
  }, [patient, reset]);

  const onFormSubmit = async (data) => {
    try {
      await onSubmit(data);
    } catch {
      // error already handled in hook via toast
    }
  };

  return (
    <div className="modal-overlay">
      <div className="modal">
        <div className="modal-header">
          <h2>{patient ? 'Edit Patient' : 'Add New Patient'}</h2>
          <button className="close-btn" onClick={onClose}>✕</button>
        </div>

        <form onSubmit={handleSubmit(onFormSubmit)} className="patient-form">
          <div className="form-row">
            <div className="form-group">
              <label>First Name</label>
              <input
                {...register('firstName', { required: 'First name is required' })}
                placeholder="First Name"
              />
              {errors.firstName && <span className="error">{errors.firstName.message}</span>}
            </div>

            <div className="form-group">
              <label>Last Name</label>
              <input
                {...register('lastName', { required: 'Last name is required' })}
                placeholder="Last Name"
              />
              {errors.lastName && <span className="error">{errors.lastName.message}</span>}
            </div>
          </div>

          <div className="form-group">
            <label>Street Address</label>
            <input
              {...register('street', { required: 'Street is required' })}
              placeholder="Street Address"
            />
            {errors.street && <span className="error">{errors.street.message}</span>}
          </div>

          <div className="form-row">
            <div className="form-group">
              <label>City</label>
              <input
                {...register('city', { required: 'City is required' })}
                placeholder="City"
              />
              {errors.city && <span className="error">{errors.city.message}</span>}
            </div>

            <div className="form-group">
              <label>State</label>
              <input
                {...register('state', {
                  required: 'State is required',
                  minLength: { value: 2, message: 'Use 2-letter state code' },
                  maxLength: { value: 2, message: 'Use 2-letter state code' },
                })}
                placeholder="CA"
                maxLength={2}
              />
              {errors.state && <span className="error">{errors.state.message}</span>}
            </div>

            <div className="form-group">
              <label>Zip Code</label>
              <input
                {...register('zipCode', {
                  required: 'Zip code is required',
                  pattern: { value: /^\d{5}(-\d{4})?$/, message: 'Invalid zip code' },
                })}
                placeholder="90001"
              />
              {errors.zipCode && <span className="error">{errors.zipCode.message}</span>}
            </div>
          </div>

          <div className="form-row">
            <div className="form-group">
              <label>Phone Number</label>
              <input
                {...register('phoneNumber', {
                  required: 'Phone number is required',
                  pattern: { value: /^\+?[0-9]{10,15}$/, message: 'Invalid phone number' },
                })}
                placeholder="1234567890"
              />
              {errors.phoneNumber && <span className="error">{errors.phoneNumber.message}</span>}
            </div>

            <div className="form-group">
              <label>Email</label>
              <input
                {...register('email', {
                  required: 'Email is required',
                  pattern: { value: /^[^\s@]+@[^\s@]+\.[^\s@]+$/, message: 'Invalid email' },
                })}
                placeholder="john@example.com"
                type="email"
              />
              {errors.email && <span className="error">{errors.email.message}</span>}
            </div>
          </div>

          <div className="form-actions">
            <button type="button" className="btn-secondary" onClick={onClose}>
              Cancel
            </button>
            <button type="submit" className="btn-primary" disabled={isSubmitting}>
              {isSubmitting ? 'Saving...' : patient ? 'Update Patient' : 'Create Patient'}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default PatientForm;