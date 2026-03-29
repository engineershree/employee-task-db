import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { authAPI } from '../services/api';
import StyledButton from '../components/StyledButton';
import StyledInput from '../components/StyledInput';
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

const float = keyframes`
  0%, 100% {
    transform: translateY(0) rotate(0deg);
  }
  33% {
    transform: translateY(-20px) rotate(5deg);
  }
  66% {
    transform: translateY(10px) rotate(-3deg);
  }
`;

const gradientShift = keyframes`
  0% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
  100% {
    background-position: 0% 50%;
  }
`;

// Styled Components
const LoginContainer = styled.div`
  min-height: 100vh;
  display: flex;
  font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
  overflow: hidden;
  width: 100vw;
  height: 100vh;
`;

const LeftPanel = styled.div`
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
  padding: 20px;
  overflow-y: auto;
  min-height: 100vh;
  
  @media (max-width: 1024px) {
    padding: 16px;
  }
  
  @media (max-width: 768px) {
    padding: 12px;
    justify-content: center;
    align-items: center;
  }
  
  @media (max-width: 480px) {
    padding: 8px;
  }
`;

const RightPanel = styled.div`
  flex: 1;
  position: relative;
  background: linear-gradient(-45deg, #667eea, #764ba2, #f093fb, #f5576c);
  background-size: 400% 400%;
  animation: ${gradientShift} 15s ease infinite;
  overflow: hidden;
  min-height: 100vh;
  
  @media (max-width: 768px) {
    display: none;
  }
`;

const LoginCard = styled.div`
  background: white;
  border-radius: 24px;
  padding: 48px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.1);
  width: 100%;
  max-width: 420px;
  animation: ${fadeIn} 0.8s ease-out;
  margin: auto;
  
  @media (max-width: 1024px) {
    padding: 40px;
    max-width: 380px;
  }
  
  @media (max-width: 768px) {
    padding: 32px 24px;
    border-radius: 16px;
    max-width: 100%;
    width: 100%;
    max-height: 90vh;
    overflow-y: auto;
  }
  
  @media (max-width: 480px) {
    padding: 24px 20px;
    border-radius: 12px;
  }
  
  @media (max-height: 600px) {
    padding: 32px 24px;
    margin: 20px auto;
  }
`;

const Logo = styled.div`
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 32px;
  
  .logo-icon {
    width: 48px;
    height: 48px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border-radius: 12px;
    display: flex;
    align-items: center;
    justify-content: center;
    margin-right: 12px;
    box-shadow: 0 8px 20px rgba(102, 126, 234, 0.3);
  }
  
  .logo-text {
    font-size: 28px;
    font-weight: 800;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    background-clip: text;
  }
  
  @media (max-width: 768px) {
    margin-bottom: 24px;
    
    .logo-icon {
      width: 40px;
      height: 40px;
      margin-right: 10px;
    }
    
    .logo-text {
      font-size: 24px;
    }
  }
  
  @media (max-width: 480px) {
    margin-bottom: 20px;
    
    .logo-icon {
      width: 36px;
      height: 36px;
      margin-right: 8px;
    }
    
    .logo-text {
      font-size: 20px;
    }
  }
`;

const WelcomeText = styled.div`
  text-align: center;
  margin-bottom: 40px;
  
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
    margin-bottom: 32px;
    
    h1 {
      font-size: 28px;
    }
    
    p {
      font-size: 14px;
    }
  }
  
  @media (max-width: 480px) {
    margin-bottom: 24px;
    
    h1 {
      font-size: 24px;
    }
    
    p {
      font-size: 13px;
    }
  }
`;

const Form = styled.form`
  display: flex;
  flex-direction: column;
`;

const OptionsRow = styled.div`
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 32px;
  
  .checkbox-wrapper {
    display: flex;
    align-items: center;
    
    input[type="checkbox"] {
      width: 18px;
      height: 18px;
      margin-right: 8px;
      cursor: pointer;
    }
    
    label {
      font-size: 14px;
      color: #4a5568;
      cursor: pointer;
    }
  }
  
  .forgot-link {
    font-size: 14px;
    color: #667eea;
    text-decoration: none;
    font-weight: 500;
    transition: color 0.3s ease;
    
    &:hover {
      color: #5a67d8;
      text-decoration: underline;
    }
  }
`;

const Footer = styled.div`
  text-align: center;
  margin-top: 32px;
  padding-top: 32px;
  border-top: 1px solid #e2e8f0;
  
  p {
    font-size: 14px;
    color: #718096;
    margin: 0;
    
    a {
      color: #667eea;
      text-decoration: none;
      font-weight: 600;
      transition: color 0.3s ease;
      
      &:hover {
        color: #5a67d8;
        text-decoration: underline;
      }
    }
  }
`;

const Blob = styled.div`
  position: absolute;
  border-radius: 50%;
  filter: blur(40px);
  opacity: 0.7;
  animation: ${float} 6s ease-in-out infinite;
`;

const GlassCard = styled.div`
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 24px;
  padding: 40px;
  border: 1px solid rgba(255, 255, 255, 0.2);
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
  max-width: 400px;
  
  h2 {
    color: white;
    font-size: 28px;
    font-weight: 700;
    margin-bottom: 16px;
  }
  
  p {
    color: rgba(255, 255, 255, 0.9);
    font-size: 16px;
    line-height: 1.6;
    margin-bottom: 24px;
  }
  
  .feature-list {
    list-style: none;
    padding: 0;
    margin: 0;
    
    li {
      color: rgba(255, 255, 255, 0.9);
      font-size: 14px;
      margin-bottom: 12px;
      display: flex;
      align-items: center;
      
      &:before {
        content: '✓';
        color: white;
        font-weight: bold;
        margin-right: 8px;
      }
    }
  }
`;

function PremiumLogin() {
  const [formData, setFormData] = useState({
    email: '',
    password: '',
    rememberMe: false,
  });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    setFormData({
      ...formData,
      [name]: type === 'checkbox' ? checked : value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');

    try {
      const response = await authAPI.login(formData);
      const { token, email, name, role, employeeId } = response.data;
      
      localStorage.setItem('jwtToken', token);
      localStorage.setItem('user', JSON.stringify({ email, name, role, employeeId }));
      
      navigate('/dashboard');
    } catch (err) {
      setError(err.response?.data?.message || 'Login failed. Please check your credentials.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <LoginContainer>
      <LeftPanel>
        <LoginCard>
          <Logo>
            <div className="logo-icon">
              <svg width="24" height="24" viewBox="0 0 24 24" fill="white">
                <path d="M9 2a1 1 0 000 2h2a1 1 0 100-2H9z"/>
                <path fillRule="evenodd" d="M4 5a2 2 0 012-2 1 1 0 000 2H6a2 2 0 100 4h2a2 2 0 100 4h2a1 1 0 100 2 2 2 0 01-2 2H4a2 2 0 01-2-2V7a2 2 0 012-2z" clipRule="evenodd"/>
              </svg>
            </div>
            <div className="logo-text">TaskFlow</div>
          </Logo>

          <WelcomeText>
            <h1>Welcome Back 👋</h1>
            <p>Login to your account to continue</p>
          </WelcomeText>

          <Form onSubmit={handleSubmit}>
            <StyledInput
              label="Email Address"
              type="email"
              name="email"
              value={formData.email}
              onChange={handleChange}
              placeholder="Enter your email"
              required
              error={error && !formData.email ? 'Email is required' : ''}
              icon={
                <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                  <rect x="2" y="4" width="20" height="16" rx="2"/>
                  <path d="m22 7-10 5L2 7"/>
                </svg>
              }
            />

            <StyledInput
              label="Password"
              type="password"
              name="password"
              value={formData.password}
              onChange={handleChange}
              placeholder="Enter your password"
              required
              error={error && !formData.password ? 'Password is required' : ''}
              showPasswordToggle
            />

            {error && (
              <div style={{ 
                color: '#f56565', 
                fontSize: '14px', 
                marginBottom: '24px',
                padding: '12px',
                backgroundColor: '#fff5f5',
                border: '1px solid #fed7d7',
                borderRadius: '8px',
                display: 'flex',
                alignItems: 'center',
                gap: '8px'
              }}>
                <svg width="16" height="16" viewBox="0 0 24 24" fill="currentColor">
                  <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm1 15h-2v-2h2v2zm0-4h-2V7h2v6z"/>
                </svg>
                {error}
              </div>
            )}

            <OptionsRow>
              <div className="checkbox-wrapper">
                <input
                  type="checkbox"
                  id="rememberMe"
                  name="rememberMe"
                  checked={formData.rememberMe}
                  onChange={handleChange}
                />
                <label htmlFor="rememberMe">Remember me</label>
              </div>
              <a href="/forgot-password" className="forgot-link">
                Forgot password?
              </a>
            </OptionsRow>

            <StyledButton
              type="submit"
              variant="primary"
              fullWidth
              loading={loading}
              disabled={loading}
            >
              {loading ? 'Signing in...' : 'Sign in'}
            </StyledButton>
          </Form>

          <Footer>
            <p>
              Don't have an account? <a href="/register">Sign up</a>
            </p>
          </Footer>
        </LoginCard>
      </LeftPanel>

      <RightPanel>
        <Blob 
          style={{
            width: '300px',
            height: '300px',
            background: 'rgba(255, 255, 255, 0.2)',
            top: '10%',
            left: '10%',
            animationDelay: '0s'
          }}
        />
        <Blob 
          style={{
            width: '200px',
            height: '200px',
            background: 'rgba(255, 182, 193, 0.3)',
            top: '60%',
            right: '15%',
            animationDelay: '2s'
          }}
        />
        <Blob 
          style={{
            width: '250px',
            height: '250px',
            background: 'rgba(135, 206, 250, 0.3)',
            bottom: '20%',
            left: '20%',
            animationDelay: '4s'
          }}
        />

        <GlassCard>
          <h2>Streamline Your Workflow</h2>
          <p>
            Experience the future of task management with our intelligent platform designed for modern teams.
          </p>
          <ul className="feature-list">
            <li>Lightning fast performance</li>
            <li>Enterprise-grade security</li>
            <li>Designed for teams</li>
            <li>Real-time collaboration</li>
          </ul>
        </GlassCard>
      </RightPanel>
    </LoginContainer>
  );
}

export default PremiumLogin;
