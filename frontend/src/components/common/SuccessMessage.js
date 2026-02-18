import React from 'react';

const SuccessMessage = ({ message, onDismiss }) => {
  if (!message) return null;

  return (
    <div className="success">
      <p>{message}</p>
      {onDismiss && (
        <button
          onClick={onDismiss}
          style={{
            background: 'none',
            border: 'none',
            color: '#15803d',
            cursor: 'pointer',
            fontSize: '1rem',
            fontWeight: 'bold',
            marginLeft: '1rem',
          }}
        >
          ✕
        </button>
      )}
    </div>
  );
};

export default SuccessMessage;
