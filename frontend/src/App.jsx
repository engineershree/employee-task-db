import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import PremiumLogin from './pages/PremiumLogin';
import PremiumRegister from './pages/PremiumRegister';
import RoleBasedDashboard from './components/RoleBasedDashboard';
import './App.css';

function App() {
  return (
    <Router>
      <div className="App">
        <Routes>
          <Route path="/login" element={<PremiumLogin />} />
          <Route path="/register" element={<PremiumRegister />} />
          <Route path="/dashboard" element={<RoleBasedDashboard />} />
          <Route path="/dashboard/admin" element={<RoleBasedDashboard />} />
          <Route path="/dashboard/employee" element={<RoleBasedDashboard />} />
          <Route path="/" element={<Navigate to="/login" replace />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
