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
  max-width: 1200px;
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

const TaskSection = styled.div`
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 24px;
  margin-bottom: 32px;
  
  @media (max-width: 768px) {
    grid-template-columns: 1fr;
    gap: 16px;
  }
`;

const TaskCard = styled.div`
  background: white;
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
  animation: ${fadeIn} 1s ease-out;
  
  h2 {
    font-size: 18px;
    font-weight: 600;
    color: #2d3748;
    margin-bottom: 16px;
    display: flex;
    align-items: center;
    gap: 8px;
  }
  
  @media (max-width: 768px) {
    padding: 20px;
    
    h2 {
      font-size: 16px;
    }
  }
`;

const TaskList = styled.div`
  display: flex;
  flex-direction: column;
  gap: 12px;
`;

const TaskItem = styled.div`
  padding: 16px;
  border-radius: 12px;
  background: #f7fafc;
  border-left: 4px solid ${props => props.priority === 'high' ? '#f56565' : props.priority === 'medium' ? '#ed8936' : '#48bb78'};
  transition: all 0.3s ease;
  cursor: pointer;
  
  &:hover {
    background: #edf2f7;
    transform: translateX(4px);
  }
  
  .task-title {
    font-weight: 500;
    color: #2d3748;
    font-size: 14px;
    margin-bottom: 8px;
  }
  
  .task-meta {
    display: flex;
    justify-content: space-between;
    align-items: center;
    
    .task-date {
      color: #718096;
      font-size: 12px;
    }
    
    .task-priority {
      padding: 4px 8px;
      border-radius: 6px;
      font-size: 11px;
      font-weight: 600;
      text-transform: uppercase;
    }
  }
  
  @media (max-width: 768px) {
    padding: 12px;
    
    .task-title {
      font-size: 13px;
    }
    
    .task-meta {
      flex-direction: column;
      align-items: flex-start;
      gap: 4px;
    }
  }
`;

const QuickActions = styled.div`
  background: white;
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
  animation: ${fadeIn} 1.2s ease-out;
  
  h2 {
    font-size: 18px;
    font-weight: 600;
    color: #2d3748;
    margin-bottom: 16px;
  }
  
  @media (max-width: 768px) {
    padding: 20px;
    
    h2 {
      font-size: 16px;
    }
  }
`;

const ActionButtons = styled.div`
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 12px;
  
  @media (max-width: 768px) {
    grid-template-columns: 1fr;
  }
`;

const ActionButton = styled.button`
  padding: 12px 16px;
  border: none;
  border-radius: 12px;
  font-weight: 600;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  gap: 8px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  box-shadow: 0 4px 15px rgba(102, 126, 234, 0.3);
  
  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 6px 20px rgba(102, 126, 234, 0.4);
  }
  
  @media (max-width: 768px) {
    padding: 16px;
    font-size: 16px;
    justify-content: center;
  }
`;

function EmployeeDashboard() {
  const [user, setUser] = useState(null);
  const [stats, setStats] = useState({
    totalTasks: 0,
    completedTasks: 0,
    pendingTasks: 0,
    inProgressTasks: 0,
  });
  const [tasks, setTasks] = useState({
    pending: [],
    inProgress: [],
    completed: [],
  });
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    const userData = JSON.parse(localStorage.getItem('user'));
    if (userData) {
      setUser(userData);
      
      // Check if user is employee
      if (userData.role !== 'EMPLOYEE') {
        navigate('/dashboard/admin');
        return;
      }
    } else {
      navigate('/login');
      return;
    }

    // Fetch dashboard data
    fetchDashboardData();
  }, [navigate]);

  const fetchDashboardData = async () => {
    try {
      // Fetch stats
      const statsResponse = await authAPI.getDashboardStats();
      setStats(statsResponse.data);

      // Fetch tasks
      const tasksResponse = await authAPI.getTasks();
      const allTasks = tasksResponse.data;
      
      // Categorize tasks
      setTasks({
        pending: allTasks.filter(task => task.status === 'PENDING'),
        inProgress: allTasks.filter(task => task.status === 'IN_PROGRESS'),
        completed: allTasks.filter(task => task.status === 'COMPLETED'),
      });
    } catch (error) {
      console.error('Error fetching dashboard data:', error);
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
    return name ? name.split(' ').map(n => n[0]).join('').toUpperCase() : 'E';
  };

  const formatDate = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', { month: 'short', day: 'numeric' });
  };

  const getPriorityColor = (priority) => {
    switch (priority) {
      case 'HIGH':
        return '#f56565';
      case 'MEDIUM':
        return '#ed8936';
      case 'LOW':
        return '#48bb78';
      default:
        return '#718096';
    }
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
          TaskFlow
        </Logo>
        
        <UserProfile>
          <UserInfo>
            <div className="user-name">{user?.name}</div>
            <div className="user-role">Employee</div>
          </UserInfo>
          <Avatar onClick={handleLogout}>
            {getInitials(user?.name)}
          </Avatar>
        </UserProfile>
      </Header>

      <MainContent>
        <WelcomeSection>
          <h1>Welcome back, {user?.name}! 👋</h1>
          <p>Here's your task overview for today.</p>
        </WelcomeSection>

        <StatsGrid>
          <StatCard delay="0s">
            <div className="stat-icon" style={{ background: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)', color: 'white' }}>
              📋
            </div>
            <div className="stat-value">{stats.totalTasks}</div>
            <p className="stat-label">Total Tasks</p>
          </StatCard>

          <StatCard delay="0.1s">
            <div className="stat-icon" style={{ background: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)', color: 'white' }}>
              ✅
            </div>
            <div className="stat-value">{stats.completedTasks}</div>
            <p className="stat-label">Completed</p>
          </StatCard>

          <StatCard delay="0.2s">
            <div className="stat-icon" style={{ background: 'linear-gradient(135deg, #fa709a 0%, #fee140 100%)', color: 'white' }}>
              🔄
            </div>
            <div className="stat-value">{stats.inProgressTasks}</div>
            <p className="stat-label">In Progress</p>
          </StatCard>

          <StatCard delay="0.3s">
            <div className="stat-icon" style={{ background: 'linear-gradient(135deg, #a8edea 0%, #fed6e3 100%)', color: 'white' }}>
              ⏳
            </div>
            <div className="stat-value">{stats.pendingTasks}</div>
            <p className="stat-label">Pending</p>
          </StatCard>
        </StatsGrid>

        <TaskSection>
          <TaskCard>
            <h2>
              📋 Pending Tasks ({tasks.pending.length})
            </h2>
            <TaskList>
              {tasks.pending.slice(0, 3).map(task => (
                <TaskItem key={task.id} priority={task.priority?.toLowerCase()}>
                  <div className="task-title">{task.title}</div>
                  <div className="task-meta">
                    <span className="task-date">{formatDate(task.createdAt)}</span>
                    <span 
                      className="task-priority" 
                      style={{ 
                        backgroundColor: getPriorityColor(task.priority) + '20', 
                        color: getPriorityColor(task.priority) 
                      }}
                    >
                      {task.priority}
                    </span>
                  </div>
                </TaskItem>
              ))}
              {tasks.pending.length === 0 && (
                <div style={{ textAlign: 'center', color: '#718096', padding: '20px' }}>
                  No pending tasks
                </div>
              )}
            </TaskList>
          </TaskCard>

          <TaskCard>
            <h2>
              🔄 In Progress ({tasks.inProgress.length})
            </h2>
            <TaskList>
              {tasks.inProgress.slice(0, 3).map(task => (
                <TaskItem key={task.id} priority={task.priority?.toLowerCase()}>
                  <div className="task-title">{task.title}</div>
                  <div className="task-meta">
                    <span className="task-date">{formatDate(task.createdAt)}</span>
                    <span 
                      className="task-priority" 
                      style={{ 
                        backgroundColor: getPriorityColor(task.priority) + '20', 
                        color: getPriorityColor(task.priority) 
                      }}
                    >
                      {task.priority}
                    </span>
                  </div>
                </TaskItem>
              ))}
              {tasks.inProgress.length === 0 && (
                <div style={{ textAlign: 'center', color: '#718096', padding: '20px' }}>
                  No tasks in progress
                </div>
              )}
            </TaskList>
          </TaskCard>
        </TaskSection>

        <QuickActions>
          <h2>Quick Actions</h2>
          <ActionButtons>
            <ActionButton>
              <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                <path d="M12 5v14M5 12h14"/>
              </svg>
              Create New Task
            </ActionButton>
            <ActionButton>
              <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                <path d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/>
              </svg>
              View All Tasks
            </ActionButton>
            <ActionButton>
              <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                <path d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"/>
              </svg>
              Time Tracking
            </ActionButton>
          </ActionButtons>
        </QuickActions>
      </MainContent>
    </DashboardContainer>
  );
}

export default EmployeeDashboard;
