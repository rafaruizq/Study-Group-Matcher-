import React, { createContext, useState, useCallback } from 'react';

export const StudentContext = createContext();

export const StudentProvider = ({ children }) => {
  const [student, setStudent] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const updateStudent = useCallback((studentData) => {
    setStudent(studentData);
    setError(null);
  }, []);

  const clearError = useCallback(() => {
    setError(null);
  }, []);

  const setErrorMessage = useCallback((message) => {
    setError(message);
  }, []);

  const value = {
    student,
    loading,
    error,
    updateStudent,
    setLoading,
    clearError,
    setErrorMessage,
  };

  return (
    <StudentContext.Provider value={value}>
      {children}
    </StudentContext.Provider>
  );
};
