import React, { useState } from 'react';
import Button from '../common/Button';
import Card from '../common/Card';
import '../../styles/Form.css';

const AvailabilityForm = ({ onSubmit, studentId, isLoading = false }) => {
  const [formData, setFormData] = useState({
    dayOfWeek: 'MONDAY',
    timeSlot: 9,
    isAvailable: true,
  });

  const days = ['MONDAY', 'TUESDAY', 'WEDNESDAY', 'THURSDAY', 'FRIDAY', 'SATURDAY', 'SUNDAY'];
  const hours = Array.from({ length: 24 }, (_, i) => i);

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: type === 'checkbox' ? checked : value,
    }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    onSubmit(formData);
  };

  return (
    <Card title="Set Your Availability" subtitle="Mark your available study times">
      <form onSubmit={handleSubmit}>
        <div className="form-group required">
          <label htmlFor="dayOfWeek">Day of Week</label>
          <select
            id="dayOfWeek"
            name="dayOfWeek"
            value={formData.dayOfWeek}
            onChange={handleChange}
          >
            {days.map((day) => (
              <option key={day} value={day}>
                {day}
              </option>
            ))}
          </select>
        </div>

        <div className="form-group required">
          <label htmlFor="timeSlot">Time (Hour)</label>
          <select
            id="timeSlot"
            name="timeSlot"
            value={formData.timeSlot}
            onChange={handleChange}
          >
            {hours.map((hour) => (
              <option key={hour} value={hour}>
                {`${hour.toString().padStart(2, '0')}:00`}
              </option>
            ))}
          </select>
        </div>

        <div className="form-group">
          <label>
            <input
              type="checkbox"
              name="isAvailable"
              checked={formData.isAvailable}
              onChange={handleChange}
              style={{ marginRight: '0.5rem' }}
            />
            I am available at this time
          </label>
        </div>

        <Button
          type="submit"
          variant="primary"
          disabled={isLoading}
          className="btn-block"
        >
          {isLoading ? 'Adding...' : 'Add Time Slot'}
        </Button>
      </form>
    </Card>
  );
};

export default AvailabilityForm;
