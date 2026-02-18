import React, { useState } from 'react';
import './styles/App.css';
import Header from './components/dashboard/Header';
import ProfileForm from './components/forms/ProfileForm';
import AvailabilityForm from './components/forms/AvailabilityForm';
import MatchesList from './components/dashboard/MatchesList';
import ErrorMessage from './components/common/ErrorMessage';
import SuccessMessage from './components/common/SuccessMessage';
import Button from './components/common/Button';
import { studentAPI, availabilityAPI, matchingAPI } from './services/api';
import { useStudent } from './hooks/useStudent';

function App() {
  const { student, updateStudent, setLoading } = useStudent();
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [matches, setMatches] = useState([]);
  const [isLoadingMatches, setIsLoadingMatches] = useState(false);

  const handleProfileSubmit = async (formData) => {
    try {
      setLoading(true);
      const response = await studentAPI.createStudent(formData);
      updateStudent(response.data);
      setSuccess('Profile created successfully!');
      setTimeout(() => setSuccess(''), 3000);
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to create profile');
    } finally {
      setLoading(false);
    }
  };

  const handleAvailabilitySubmit = async (formData) => {
    if (!student?.id) {
      setError('Please create your profile first');
      return;
    }

    try {
      setLoading(true);
      await availabilityAPI.createAvailability(student.id, formData);
      setSuccess('Availability slot added successfully!');
      setTimeout(() => setSuccess(''), 3000);
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to add availability');
    } finally {
      setLoading(false);
    }
  };

  const handleFindMatches = async () => {
    if (!student?.id) {
      setError('Please create your profile first');
      return;
    }

    try {
      setIsLoadingMatches(true);
      const response = await matchingAPI.findMatches(student.id);
      setMatches(response.data);
      if (response.data.length === 0) {
        setSuccess('No matches found. Continue adding more availability!');
      }
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to find matches');
    } finally {
      setIsLoadingMatches(false);
    }
  };

  const handleReset = () => {
    updateStudent(null);
    setMatches([]);
    setError('');
    setSuccess('');
  };

  return (
    <div className="app-container">
      <Header student={student} onLogout={handleReset} />

      <div className="main-content">
        {error && <ErrorMessage message={error} onDismiss={() => setError('')} />}
        {success && <SuccessMessage message={success} onDismiss={() => setSuccess('')} />}

        {!student ? (
          <ProfileForm onSubmit={handleProfileSubmit} />
        ) : (
          <>
            <section className="section">
              <h2 className="section-title">Set Your Study Availability</h2>
              <AvailabilityForm onSubmit={handleAvailabilitySubmit} studentId={student.id} />
            </section>

            <section className="section" style={{ textAlign: 'center' }}>
              <Button
                variant="primary"
                size="large"
                onClick={handleFindMatches}
                disabled={isLoadingMatches}
                className="btn-block"
              >
                {isLoadingMatches ? 'Finding Matches...' : 'Find Study Group Matches'}
              </Button>
            </section>

            <MatchesList matches={matches} isLoading={isLoadingMatches} />
          </>
        )}
      </div>
    </div>
  );
}

export default App;
