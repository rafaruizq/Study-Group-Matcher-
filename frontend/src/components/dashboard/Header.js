import React from 'react';
import Button from '../common/Button';

const Header = ({ student, onLogout }) => {
  if (!student) {
    return (
      <div className="header">
        <h1>Student Group Matcher</h1>
        <p>Find your perfect study group partners</p>
      </div>
    );
  }

  return (
    <div className="header">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-start' }}>
        <div>
          <h1>Welcome, {student.firstName}!</h1>
          <p>Find your perfect study group partners</p>
        </div>
        <Button variant="secondary" size="small" onClick={onLogout}>
          Reset Profile
        </Button>
      </div>
    </div>
  );
};

export default Header;
