import React, { useState, useEffect } from 'react';
import Button from '../common/Button';
import Card from '../common/Card';
import '../../styles/Form.css';

const ProfileForm = ({ onSubmit, initialData = null, isLoading = false }) => {
  const [formData, setFormData] = useState({
    firstName: '',
    lastName: '',
    email: '',
    major: '',
    phoneNumber: '',
  });

  const [errors, setErrors] = useState({});

  useEffect(() => {
    if (initialData) {
      setFormData(initialData);
    }
  }, [initialData]);

  const validateForm = () => {
    const newErrors = {};
    if (!formData.firstName.trim()) newErrors.firstName = 'First name is required';
    if (!formData.lastName.trim()) newErrors.lastName = 'Last name is required';
    if (!formData.email.trim()) newErrors.email = 'Email is required';
    if (!formData.email.includes('@')) newErrors.email = 'Email must be valid';
    if (!formData.major.trim()) newErrors.major = 'Major is required';
    
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));
    // Clear error for this field
    if (errors[name]) {
      setErrors((prev) => ({
        ...prev,
        [name]: '',
      }));
    }
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    if (validateForm()) {
      onSubmit(formData);
    }
  };

  return (
    <Card title="Student Profile" subtitle="Enter your information">
      <form onSubmit={handleSubmit}>
        <div className="form-group required">
          <label htmlFor="firstName">First Name</label>
          <input
            id="firstName"
            name="firstName"
            type="text"
            value={formData.firstName}
            onChange={handleChange}
            placeholder="John"
          />
          {errors.firstName && <span style={{ color: '#ef4444', fontSize: '0.875rem' }}>{errors.firstName}</span>}
        </div>

        <div className="form-group required">
          <label htmlFor="lastName">Last Name</label>
          <input
            id="lastName"
            name="lastName"
            type="text"
            value={formData.lastName}
            onChange={handleChange}
            placeholder="Doe"
          />
          {errors.lastName && <span style={{ color: '#ef4444', fontSize: '0.875rem' }}>{errors.lastName}</span>}
        </div>

        <div className="form-group required">
          <label htmlFor="email">Email</label>
          <input
            id="email"
            name="email"
            type="email"
            value={formData.email}
            onChange={handleChange}
            placeholder="john.doe@university.edu"
          />
          {errors.email && <span style={{ color: '#ef4444', fontSize: '0.875rem' }}>{errors.email}</span>}
        </div>

        <div className="form-group required">
          <label htmlFor="major">Major</label>
          <input
            id="major"
            name="major"
            type="text"
            value={formData.major}
            onChange={handleChange}
            placeholder="Computer Science"
          />
          {errors.major && <span style={{ color: '#ef4444', fontSize: '0.875rem' }}>{errors.major}</span>}
        </div>

        <div className="form-group">
          <label htmlFor="phoneNumber">Phone Number</label>
          <input
            id="phoneNumber"
            name="phoneNumber"
            type="tel"
            value={formData.phoneNumber}
            onChange={handleChange}
            placeholder="+1-555-0100"
          />
        </div>

        <Button
          type="submit"
          variant="primary"
          disabled={isLoading}
          className="btn-block"
        >
          {isLoading ? 'Saving...' : 'Save Profile'}
        </Button>
      </form>
    </Card>
  );
};

export default ProfileForm;
