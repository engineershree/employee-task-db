import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { authAPI } from '../services/api';
import styled, { keyframes } from 'styled-components';

// Animations
const fadeIn = keyframes`
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
`;

const slideIn = keyframes`
  from {
    opacity: 0;
    transform: translateX(-20px);
  }
  to {
    opacity: 1;
    transform: translateX(0);
  }
`;

// Styled Components
const DashboardContainer = styled.div`
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
  font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
`;

const Header = styled.header`
  background: white;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  padding: 16px 24px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  position: sticky;
  top: 0;
  z-index: 100;
  
  @media (max-width: 768px) {
    padding: 12px 16px;
    flex-wrap: wrap;
  }
`;

const Logo = styled.div`
  display: flex;
  align-items: center;
  font-size: 24px;
  font-weight: 800;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  
  .logo-icon {
    width: 40px;
    height: 40px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border-radius: 10px;
    display: flex;
    align-items: center;
    justify-content: center;
    margin-right: 12px;
    box-shadow: 0 4px 15px rgba(102, 126, 234, 0.3);
  }
  
  @media (max-width: 768px) {
    font-size: 20px;
    
    .logo-icon {
      width: 32px;
      height: 32px;
      margin-right: 8px;
    }
  }
`;

const UserProfile = styled.div`
  display: flex;
  align-items: center;
  gap: 16px;
  
  @media (max-width: 768px) {
    gap: 12px;
  }
`;

const UserInfo = styled.div`
  text-align: right;
  
  .user-name {
    font-weight: 600;
    color: #2d3748;
    font-size: 14px;
  }
  
  .user-role {
    color: #718096;
    font-size: 12px;
  }
  
  @media (max-width: 768px) {
    .user-name {
      font-size: 13px;
    }
    
    .user-role {
      font-size: 11px;
    }
  }
`;

const Avatar = styled.div`
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-weight: 600;
  font-size: 16px;
  cursor: pointer;
  transition: transform 0.3s ease;
  
  &:hover {
    transform: scale(1.05);
  }
  
  @media (max-width: 768px) {
    width: 36px;
    height: 36px;
    font-size: 14px;
  }
`;

const MainContent = styled.main`
  padding: 32px;
  max-width: 1400px;
  margin: 0 auto;
  
  @media (max-width: 1024px) {
    padding: 24px;
  }
  
  @media (max-width: 768px) {
    padding: 16px;
  }
`;

const WelcomeSection = styled.div`
  margin-bottom: 32px;
  animation: ${fadeIn} 0.8s ease-out;
  
  h1 {
    font-size: 32px;
    font-weight: 700;
    color: #2d3748;
    margin-bottom: 8px;
  }
  
  p {
    font-size: 16px;
    color: #718096;
    margin: 0;
  }
  
  @media (max-width: 768px) {
    h1 {
      font-size: 24px;
    }
    
    p {
      font-size: 14px;
    }
  }
`;

const StatsGrid = styled.div`
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 24px;
  margin-bottom: 32px;
  
  @media (max-width: 768px) {
    grid-template-columns: 1fr;
    gap: 16px;
  }
`;

const StatCard = styled.div`
  background: white;
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
  animation: ${slideIn} 0.8s ease-out;
  animation-delay: ${props => props.delay || '0s'};
  
  &:hover {
    transform: translateY(-4px);
    box-shadow: 0 8px 25px rgba(0, 0, 0, 0.12);
  }
  
  .stat-icon {
    width: 48px;
    height: 48px;
    border-radius: 12px;
    display: flex;
    align-items: center;
    justify-content: center;
    margin-bottom: 16px;
    font-size: 20px;
  }
  
  .stat-value {
    font-size: 32px;
    font-weight: 700;
    color: #2d3748;
    margin-bottom: 4px;
  }
  
  .stat-label {
    font-size: 14px;
    color: #718096;
    margin: 0;
  }
  
  @media (max-width: 768px) {
    padding: 20px;
    
    .stat-icon {
      width: 40px;
      height: 40px;
      font-size: 18px;
      margin-bottom: 12px;
    }
    
    .stat-value {
      font-size: 28px;
    }
    
    .stat-label {
      font-size: 13px;
    }
  }
`;

const ActionButtons = styled.div`
  display: flex;
  gap: 16px;
  margin-bottom: 32px;
  flex-wrap: wrap;
  
  @media (max-width: 768px) {
    flex-direction: column;
    gap: 12px;
  }
`;

const ActionButton = styled.button`
  padding: 12px 24px;
  border: none;
  border-radius: 12px;
  font-weight: 600;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  gap: 8px;
  
  ${props => {
    if (props.variant === 'primary') {
      return `
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
        box-shadow: 0 4px 15px rgba(102, 126, 234, 0.3);
        
        &:hover {
          transform: translateY(-2px);
          box-shadow: 0 6px 20px rgba(102, 126, 234, 0.4);
        }
      `;
    }
    
    return `
      background: white;
      color: #4a5568;
      border: 2px solid #e2e8f0;
      
      &:hover {
        border-color: #cbd5e0;
        box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
      }
    `;
  }}
  
  @media (max-width: 768px) {
    padding: 16px;
    font-size: 16px;
    justify-content: center;
  }
`;

const RecentActivity = styled.div`
  background: white;
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
  animation: ${fadeIn} 1s ease-out;
  
  h2 {
    font-size: 20px;
    font-weight: 600;
    color: #2d3748;
    margin-bottom: 16px;
  }
  
  @media (max-width: 768px) {
    padding: 20px;
    
    h2 {
      font-size: 18px;
    }
  }
`;

const ActivityList = styled.div`
  display: flex;
  flex-direction: column;
  gap: 12px;
`;

const ActivityItem = styled.div`
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px;
  border-radius: 8px;
  background: #f7fafc;
  transition: background 0.3s ease;
  
  &:hover {
    background: #edf2f7;
  }
  
  .activity-icon {
    width: 32px;
    height: 32px;
    border-radius: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 14px;
  }
  
  .activity-content {
    flex: 1;
    
    .activity-title {
      font-weight: 500;
      color: #2d3748;
      font-size: 14px;
      margin-bottom: 2px;
    }
    
    .activity-time {
      color: #718096;
      font-size: 12px;
    }
  }
  
  @media (max-width: 768px) {
    padding: 10px;
    
    .activity-icon {
      width: 28px;
      height: 28px;
      font-size: 12px;
    }
    
    .activity-content {
      .activity-title {
        font-size: 13px;
      }
      
      .activity-time {
        font-size: 11px;
      }
    }
  }
`;

function AdminDashboard() {
  const [user, setUser] = useState(null);
  const [stats, setStats] = useState({
    totalEmployees: 0,
    totalTasks: 0,
    completedTasks: 0,
    pendingTasks: 0,
  });
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    const userData = JSON.parse(localStorage.getItem('user'));
    if (userData) {
      setUser(userData);
      
      // Check if user is admin
      if (userData.role !== 'ADMIN') {
        navigate('/dashboard');
        return;
      }
    } else {
      navigate('/login');
      return;
    }

    // Fetch dashboard stats
    fetchDashboardStats();
  }, [navigate]);

  const fetchDashboardStats = async () => {
    try {
      const response = await authAPI.getDashboardStats();
      setStats(response.data);
    } catch (error) {
      console.error('Error fetching dashboard stats:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = () => {
    localStorage.removeItem('jwtToken');
    localStorage.removeItem('user');
    navigate('/login');
  };

  const getInitials = (name) => {
    return name ? name.split(' ').map(n => n[0]).join('').toUpperCase() : 'A';
  };

  if (loading) {
    return (
      <DashboardContainer>
        <div style={{ display: 'flex', justifyContent: 'center', alignItems: 'center', height: '100vh' }}>
          <div className="spinner" />
        </div>
      </DashboardContainer>
    );
  }

  return (
    <DashboardContainer>
      <Header>
        <Logo>
          <div className="logo-icon">
            <svg width="24" height="24" viewBox="0 0 24 24" fill="white">
              <path d="M9 2a1 1 0 000 2h2a1 1 0 100-2H9z"/>
              <path fillRule="evenodd" d="M4 5a2 2 0 012-2 1 1 0 000 2H6a2 2 0 100 4h2a2 2 0 100 4h2a1 1 0 100 2 2 2 0 01-2 2H4a2 2 0 01-2-2V7a2 2 0 012-2z" clipRule="evenodd"/>
            </svg>
          </div>
          TaskFlow Admin
        </Logo>
        
        <UserProfile>
          <UserInfo>
            <div className="user-name">{user?.name}</div>
            <div className="user-role">Administrator</div>
          </UserInfo>
          <Avatar onClick={handleLogout}>
            {getInitials(user?.name)}
          </Avatar>
        </UserProfile>
      </Header>

      <MainContent>
        <WelcomeSection>
          <h1>Welcome back, {user?.name}! 👋</h1>
          <p>Here's what's happening with your team today.</p>
        </WelcomeSection>

        <StatsGrid>
          <StatCard delay="0s">
            <div className="stat-icon" style={{ background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)', color: 'white' }}>
              👥
            </div>
            <div className="stat-value">{stats.totalEmployees}</div>
            <p className="stat-label">Total Employees</p>
          </StatCard>

          <StatCard delay="0.1s">
            <div className="stat-icon" style={{ background: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)', color: 'white' }}>
              📋
            </div>
            <div className="stat-value">{stats.totalTasks}</div>
            <p className="stat-label">Total Tasks</p>
          </StatCard>

          <StatCard delay="0.2s">
            <div className="stat-icon" style={{ background: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)', color: 'white' }}>
              ✅
            </div>
            <div className="stat-value">{stats.completedTasks}</div>
            <p className="stat-label">Completed Tasks</p>
          </StatCard>

          <StatCard delay="0.3s">
            <div className="stat-icon" style={{ background: 'linear-gradient(135deg, #fa709a 0%, #fee140 100%)', color: 'white' }}>
              ⏳
            </div>
            <div className="stat-value">{stats.pendingTasks}</div>
            <p className="stat-label">Pending Tasks</p>
          </StatCard>
        </StatsGrid>

        <ActionButtons>
          <ActionButton variant="primary">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <path d="M12 5v14M5 12h14"/>
            </svg>
            Create Task
          </ActionButton>
          <ActionButton>
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/>
              <circle cx="9" cy="7" r="4"/>
              <path d="M23 21v-2a4 4 0 0 0-3-3.87"/>
              <path d="M16 3.13a4 4 0 0 1 0 7.75"/>
            </svg>
            Manage Employees
          </ActionButton>
          <ActionButton>
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <path d="M9 11H3m6 0v6m0-6l-6 6m15-3h6m-6 0v6m0-6l6 6"/>
            </svg>
            View Reports
          </ActionButton>
        </ActionButtons>

        <RecentActivity>
          <h2>Recent Activity</h2>
          <ActivityList>
            <ActivityItem>
              <div className="activity-icon" style={{ background: '#e6fffa', color: '#38b2ac' }}>
                📝
              </div>
              <div className="activity-content">
                <div className="activity-title">New task assigned to John Doe</div>
                <div className="activity-time">2 hours ago</div>
              </div>
            </ActivityItem>
            <ActivityItem>
              <div className="activity-icon" style={{ background: '#f0fff4', color: '#48bb78' }}>
                ✅
              </div>
              <div className="activity-content">
                <div className="activity-title">Task completed by Jane Smith</div>
                <div className="activity-time">4 hours ago</div>
              </div>
            </ActivityItem>
            <ActivityItem>
              <div className="activity-icon" style={{ background: '#fef5e7', color: '#ed8936' }}>
                👤
              </div>
              <div className="activity-content">
                <div className="activity-title">New employee joined the team</div>
                <div className="activity-time">6 hours ago</div>
              </div>
            </ActivityItem>
          </ActivityList>
        </RecentActivity>
      </MainContent>
    </DashboardContainer>
  );
}

export default AdminDashboard;
