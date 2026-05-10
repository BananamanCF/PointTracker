import React, { useEffect, useState } from 'react';

function App() {
  const [score, setScore] = useState(null);
  const [error, setError] = useState('');
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');

  const authHeader = 'Basic ' + btoa(`${username}:${password}`);

  async function loadScore() {
    try {
      const response = await fetch('http://localhost:8080/api/score');

      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      const data = await response.json();
      setScore(data);
    } catch (err) {
      console.error('loadScore failed:', err);
      setError(err.message);
    }
  }

  async function incrementCorbin() {
    try {
      const response = await fetch('http://localhost:8080/api/score/corbin/increment', {
        method: 'POST',
        headers: {
          Authorization: authHeader,
        },
      });

      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      const data = await response.json();
      setScore(data);
    } catch (err) {
      console.error('incrementCorbin failed:', err);
      setError('Bad login or request failed');
    }
  }

  async function decrementCorbin() {
    try {
      const response = await fetch('http://localhost:8080/api/score/corbin/decrement', {
        method: 'POST',
        headers: {
          Authorization: authHeader,
        },
      });

      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      const data = await response.json();
      setScore(data);
    } catch (err) {
      console.error('decrementCorbin failed:', err);
      setError('Bad login or request failed');
    }
  }

  async function incrementWeiyiyi() {
    try {
      const response = await fetch('http://localhost:8080/api/score/weiyiyi/increment', {
        method: 'POST',
        headers: {
          Authorization: authHeader,
        },
      });

      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      const data = await response.json();
      setScore(data);
    } catch (err) {
      console.error('incrementWeiyiyi failed:', err);
      setError('Bad login or request failed');
    }
  }

  async function decrementWeiyiyi() {
    try {
      const response = await fetch('http://localhost:8080/api/score/weiyiyi/decrement', {
        method: 'POST',
        headers: {
          Authorization: authHeader,
        },
      });

      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      const data = await response.json();
      setScore(data);
    } catch (err) {
      console.error('decrementWeiyiyi failed:', err);
      setError('Bad login or request failed');
    }
  }

  useEffect(() => {
    loadScore();
  }, []);

  if (!score) {
    return <div>Loading...</div>;
  }

  return (
    <div>
      <h1>Point Tracker</h1>

      <div>
        <input
          type="text"
          placeholder="username"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
        />
        <input
          type="password"
          placeholder="password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />
      </div>

      {error && <div style={{ color: 'red' }}>{error}</div>}

      <div>
        <h2>Bananaman: {score.corbin}</h2>
        <button onClick={incrementCorbin}>+1</button>
        <button onClick={decrementCorbin}>-1</button>
      </div>

      <div>
        <h2>Moodylion: {score.weiyiyi}</h2>
        <button onClick={incrementWeiyiyi}>+1</button>
        <button onClick={decrementWeiyiyi}>-1</button>
      </div>
    </div>
  );
}

export default App;