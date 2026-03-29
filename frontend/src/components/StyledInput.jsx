import React, { useState } from 'react';
import styled from 'styled-components';

const InputWrapper = styled.div`
  position: relative;
  margin-bottom: 24px;
`;

const InputField = styled.input`
  width: 100%;
  padding: 20px 16px 8px 16px;
  font-size: 16px;
  font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
  border: 2px solid #e2e8f0;
  border-radius: 12px;
  background: white;
  transition: all 0.3s ease;
  outline: none;
  
  &:focus {
    border-color: #667eea;
    box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
  }
  
  &:focus + label,
  &:not(:placeholder-shown) + label {
    transform: translateY(-8px) scale(0.85);
    color: #667eea;
    background: white;
    padding: 0 4px;
  }
  
  ${props => props.hasError && `
    border-color: #f56565;
    
    &:focus {
      border-color: #f56565;
      box-shadow: 0 0 0 3px rgba(245, 101, 101, 0.1);
    }
    
    &:focus + label,
    &:not(:placeholder-shown) + label {
      color: #f56565;
    }
  `}
`;

const Label = styled.label`
  position: absolute;
  left: 16px;
  top: 16px;
  font-size: 16px;
  color: #718096;
  pointer-events: none;
  transition: all 0.3s ease;
  transform-origin: left;
  background: white;
`;

const IconWrapper = styled.div`
  position: absolute;
  right: 16px;
  top: 50%;
  transform: translateY(-50%);
  color: #a0aec0;
  cursor: pointer;
  transition: color 0.3s ease;
  
  &:hover {
    color: #4a5568;
  }
`;

const ErrorMessage = styled.div`
  color: #f56565;
  font-size: 14px;
  margin-top: 8px;
  display: flex;
  align-items: center;
  gap: 6px;
`;

const StyledInput = ({ 
  label, 
  type = 'text', 
  error, 
  icon, 
  showPasswordToggle, 
  onPasswordToggle, 
  ...props 
}) => {
  const [showPassword, setShowPassword] = useState(false);
  
  const handlePasswordToggle = () => {
    if (onPasswordToggle) {
      onPasswordToggle();
    } else {
      setShowPassword(!showPassword);
    }
  };
  
  const actualType = type === 'password' && showPassword ? 'text' : type;
  
  return (
    <InputWrapper>
      <InputField
        {...props}
        type={actualType}
        placeholder=" " // Required for floating label
        hasError={!!error}
      />
      <Label>{label}</Label>
      
      {showPasswordToggle && type === 'password' && (
        <IconWrapper onClick={handlePasswordToggle}>
          {showPassword ? (
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z" />
              <circle cx="12" cy="12" r="3" />
            </svg>
          ) : (
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <path d="M17.94 17.94A10.07 10.07 0 0 1 12 20c-7 0-11-8-11-8a18.45 18.45 0 0 1 5.06-5.94M9.9 4.24A9.12 9.12 0 0 1 12 4c7 0 11 8 11 8a18.5 18.5 0 0 1-2.16 3.19m-6.72-1.07a3 3 0 1 1-4.24-4.24" />
              <line x1="1" y1="1" x2="23" y2="23" />
            </svg>
          )}
        </IconWrapper>
      )}
      
      {icon && !showPasswordToggle && (
        <IconWrapper>
          {icon}
        </IconWrapper>
      )}
      
      {error && (
        <ErrorMessage>
          <svg width="16" height="16" viewBox="0 0 24 24" fill="currentColor">
            <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm1 15h-2v-2h2v2zm0-4h-2V7h2v6z"/>
          </svg>
          {error}
        </ErrorMessage>
      )}
    </InputWrapper>
  );
};

export default StyledInput;
