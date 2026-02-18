import React from 'react';
import Card from '../common/Card';
import Loading from '../common/Loading';
import '../../styles/Card.css';

const MatchesList = ({ matches, isLoading, onViewProfile }) => {
  if (isLoading) {
    return <Loading message="Finding matches..." />;
  }

  if (!matches || matches.length === 0) {
    return (
      <Card title="Your Matches" subtitle="Study group suggestions">
        <div className="empty-state">
          <p>No matches found yet. Complete your profile and availability to find study partners!</p>
        </div>
      </Card>
    );
  }

  return (
    <Card title="Your Matches" subtitle={`Found ${matches.length} potential study partner(s)`}>
      <div className="cards-grid">
        {matches.map((match) => (
          <Card key={match.matchedStudentId} className="match-card">
            <div>
              <h4 style={{ margin: '0 0 0.5rem', color: '#1a1a1a' }}>
                {match.firstName} {match.lastName}
              </h4>
              <p style={{ margin: '0.25rem 0', fontSize: '0.875rem', color: '#6b7280' }}>
                <strong>Major:</strong> {match.major}
              </p>
              <p style={{ margin: '0.25rem 0', fontSize: '0.875rem', color: '#6b7280' }}>
                <strong>Email:</strong> {match.email}
              </p>
              {match.phoneNumber && (
                <p style={{ margin: '0.25rem 0', fontSize: '0.875rem', color: '#6b7280' }}>
                  <strong>Phone:</strong> {match.phoneNumber}
                </p>
              )}
              <div style={{ margin: '1rem 0 0' }}>
                <span className="card-badge success">
                  {match.commonCourses} Shared Course{match.commonCourses !== 1 ? 's' : ''}
                </span>
                <span className="card-badge info">
                  {match.overlapHours} Hours Available
                </span>
              </div>
            </div>
          </Card>
        ))}
      </div>
    </Card>
  );
};

export default MatchesList;
