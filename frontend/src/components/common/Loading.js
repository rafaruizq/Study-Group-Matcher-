import React from 'react';

const Loading = ({ message = 'Loading...' }) => {
  return (
    <div className="loading">
      <div>
        <p>{message}</p>
      </div>
    </div>
  );
};

export default Loading;
