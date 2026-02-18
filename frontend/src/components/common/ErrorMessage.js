import React from 'react';

const ErrorMessage = ({ message, onDismiss }) => {
  if (!message) return null;

  return (
    <div className="error">
      <p>{message}</p>
      {onDismiss && (
        <button
          onClick={onDismiss}
          style={{
            background: 'none',
            border: 'none',
            color: '#991b1b',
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

export default ErrorMessage;
