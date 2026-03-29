import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import AdminDashboard from '../pages/AdminDashboard';
import EmployeeDashboard from '../pages/EmployeeDashboard';

function RoleBasedDashboard() {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    // Get user data from localStorage
    const userData = JSON.parse(localStorage.getItem('user'));
    
    // Use setTimeout to avoid synchronous setState in effect
    setTimeout(() => {
      if (userData) {
        setUser(userData);
      } else {
        navigate('/login');
      }
      setLoading(false);
    }, 0);
  }, [navigate]);

  if (loading) {
    return (
      <div style={{ 
        display: 'flex', 
        justifyContent: 'center', 
        alignItems: 'center', 
        height: '100vh',
        background: 'linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%)',
        fontFamily: 'Inter, sans-serif'
      }}>
        <div className="spinner" />
      </div>
    );
  }

  // Route based on user role
  if (user?.role === 'ADMIN') {
    return <AdminDashboard />;
  } else if (user?.role === 'EMPLOYEE') {
    return <EmployeeDashboard />;
  } else {
    // Invalid role, redirect to login
    navigate('/login');
    return null;
  }
}

export default RoleBasedDashboard;
