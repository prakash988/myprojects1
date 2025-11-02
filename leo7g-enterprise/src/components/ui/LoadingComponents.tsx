"use client";

import React from 'react';
import { Loader2, ShoppingBag, Package, Truck, CheckCircle } from 'lucide-react';

interface LoadingSpinnerProps {
  size?: 'sm' | 'md' | 'lg' | 'xl';
  variant?: 'default' | 'dots' | 'pulse' | 'bounce' | 'progress';
  className?: string;
}

interface LoadingPageProps {
  title?: string;
  description?: string;
  steps?: string[];
  currentStep?: number;
}

interface LoadingOverlayProps {
  isVisible: boolean;
  message?: string;
  progress?: number;
  children?: React.ReactNode;
}

// Basic Loading Spinner
export const LoadingSpinner: React.FC<LoadingSpinnerProps> = ({
  size = 'md',
  variant = 'default',
  className = ''
}) => {
  const sizeClasses = {
    sm: 'h-4 w-4',
    md: 'h-6 w-6',
    lg: 'h-8 w-8',
    xl: 'h-12 w-12'
  };

  if (variant === 'default') {
    return (
      <Loader2 
        className={`animate-spin text-blue-600 ${sizeClasses[size]} ${className}`} 
      />
    );
  }

  if (variant === 'dots') {
    return (
      <div className={`flex space-x-1 ${className}`}>
        {[0, 1, 2].map((i) => (
          <div
            key={i}
            className="w-2 h-2 bg-blue-600 rounded-full animate-pulse"
            style={{
              animationDelay: `${i * 0.2}s`,
              animationDuration: '1s'
            }}
          />
        ))}
      </div>
    );
  }

  if (variant === 'pulse') {
    return (
      <div className={`${sizeClasses[size]} bg-blue-600 rounded-full animate-pulse ${className}`} />
    );
  }

  if (variant === 'bounce') {
    return (
      <div className={`flex space-x-2 ${className}`}>
        {[0, 1, 2].map((i) => (
          <div
            key={i}
            className="w-3 h-3 bg-blue-600 rounded-full animate-bounce"
            style={{
              animationDelay: `${i * 0.1}s`
            }}
          />
        ))}
      </div>
    );
  }

  if (variant === 'progress') {
    return (
      <div className={`w-full max-w-md mx-auto ${className}`}>
        <div className="h-2 bg-gray-200 rounded-full overflow-hidden">
          <div 
            className="h-full bg-gradient-to-r from-blue-500 to-blue-600 rounded-full animate-pulse"
            style={{
              width: '100%',
              animation: 'progress 2s ease-in-out infinite'
            }}
          />
        </div>
        <style jsx>{`
          @keyframes progress {
            0% { transform: translateX(-100%); }
            50% { transform: translateX(0%); }
            100% { transform: translateX(100%); }
          }
        `}</style>
      </div>
    );
  }

  return <LoadingSpinner size={size} className={className} />;
};

// Full Page Loading Component
export const LoadingPage: React.FC<LoadingPageProps> = ({
  title = "Loading...",
  description = "Please wait while we prepare your content",
  steps = [],
  currentStep = 0
}) => {
  return (
    <div className="min-h-screen bg-gradient-to-br from-gray-50 to-white flex items-center justify-center p-4">
      <div className="max-w-md w-full text-center">
        {/* Logo */}
        <div className="mb-8">
          <div className="w-20 h-20 bg-gradient-to-br from-blue-600 to-blue-700 rounded-2xl flex items-center justify-center mx-auto mb-4 shadow-lg">
            <span className="text-white font-bold text-2xl">L7G</span>
          </div>
          <h1 className="text-2xl font-bold text-gray-900">LEO7G Enterprise</h1>
        </div>

        {/* Loading Animation */}
        <div className="mb-8">
          <div className="relative">
            <div className="w-16 h-16 border-4 border-blue-100 border-t-blue-600 rounded-full animate-spin mx-auto"></div>
            <div className="absolute inset-0 w-16 h-16 border-4 border-transparent border-r-blue-400 rounded-full animate-spin mx-auto" style={{ animationDirection: 'reverse', animationDuration: '3s' }}></div>
          </div>
        </div>

        {/* Title and Description */}
        <div className="mb-8">
          <h2 className="text-xl font-semibold text-gray-900 mb-2">{title}</h2>
          <p className="text-gray-600">{description}</p>
        </div>

        {/* Progress Steps */}
        {steps.length > 0 && (
          <div className="space-y-3">
            {steps.map((step, index) => (
              <div 
                key={index}
                className={`flex items-center space-x-3 p-3 rounded-lg transition-all duration-300 ${
                  index < currentStep
                    ? 'bg-green-50 text-green-700'
                    : index === currentStep
                    ? 'bg-blue-50 text-blue-700'
                    : 'bg-gray-50 text-gray-500'
                }`}
              >
                <div className="flex-shrink-0">
                  {index < currentStep ? (
                    <CheckCircle className="h-5 w-5 text-green-600" />
                  ) : index === currentStep ? (
                    <LoadingSpinner size="sm" />
                  ) : (
                    <div className="w-5 h-5 border-2 border-gray-300 rounded-full" />
                  )}
                </div>
                <span className="text-sm font-medium">{step}</span>
              </div>
            ))}
          </div>
        )}

        {/* Fun Loading Messages */}
        <div className="mt-8 text-sm text-gray-500">
          <div className="animate-pulse">
            {[
              "Preparing your sewing solutions...",
              "Loading premium machinery data...",
              "Setting up your workspace...",
              "Almost there..."
            ][Math.floor(Date.now() / 3000) % 4]}
          </div>
        </div>
      </div>
    </div>
  );
};

// Loading Overlay Component
export const LoadingOverlay: React.FC<LoadingOverlayProps> = ({
  isVisible,
  message = "Loading...",
  progress,
  children
}) => {
  if (!isVisible) return <>{children}</>;

  return (
    <div className="relative">
      {children}
      <div className="absolute inset-0 bg-white/80 backdrop-blur-sm flex items-center justify-center z-50">
        <div className="bg-white rounded-2xl shadow-2xl p-8 max-w-sm w-full mx-4 text-center border border-gray-100">
          {/* Loading Animation */}
          <div className="mb-6">
            <div className="relative">
              <div className="w-12 h-12 border-4 border-blue-100 border-t-blue-600 rounded-full animate-spin mx-auto"></div>
              <div className="absolute inset-0 w-12 h-12 border-4 border-transparent border-r-blue-400 rounded-full animate-spin mx-auto" style={{ animationDirection: 'reverse', animationDuration: '2s' }}></div>
            </div>
          </div>

          {/* Message */}
          <h3 className="text-lg font-semibold text-gray-900 mb-2">{message}</h3>

          {/* Progress Bar */}
          {typeof progress === 'number' && (
            <div className="mb-4">
              <div className="w-full bg-gray-200 rounded-full h-2 overflow-hidden">
                <div 
                  className="bg-gradient-to-r from-blue-500 to-blue-600 h-2 rounded-full transition-all duration-300 ease-out"
                  style={{ width: `${Math.min(100, Math.max(0, progress))}%` }}
                />
              </div>
              <p className="text-sm text-gray-600 mt-2">{Math.round(progress)}% complete</p>
            </div>
          )}

          {/* Loading Dots */}
          <div className="flex justify-center space-x-1">
            {[0, 1, 2].map((i) => (
              <div
                key={i}
                className="w-2 h-2 bg-blue-600 rounded-full animate-pulse"
                style={{
                  animationDelay: `${i * 0.2}s`,
                  animationDuration: '1.5s'
                }}
              />
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

// Skeleton Loading Components
export const SkeletonCard: React.FC<{ className?: string }> = ({ className = '' }) => (
  <div className={`animate-pulse ${className}`}>
    <div className="bg-gray-200 rounded-lg h-48 mb-4"></div>
    <div className="space-y-2">
      <div className="bg-gray-200 rounded h-4 w-3/4"></div>
      <div className="bg-gray-200 rounded h-4 w-1/2"></div>
    </div>
  </div>
);

export const SkeletonList: React.FC<{ items?: number; className?: string }> = ({ 
  items = 5, 
  className = '' 
}) => (
  <div className={`space-y-4 ${className}`}>
    {Array.from({ length: items }).map((_, i) => (
      <div key={i} className="animate-pulse flex space-x-4">
        <div className="bg-gray-200 rounded-lg h-16 w-16 flex-shrink-0"></div>
        <div className="flex-1 space-y-2 py-2">
          <div className="bg-gray-200 rounded h-4 w-3/4"></div>
          <div className="bg-gray-200 rounded h-4 w-1/2"></div>
        </div>
      </div>
    ))}
  </div>
);

// Order Processing Animation
export const OrderProcessingLoader: React.FC<{ currentStage?: number }> = ({ 
  currentStage = 0 
}) => {
  const stages = [
    { icon: ShoppingBag, label: 'Order Placed', color: 'text-green-600' },
    { icon: Package, label: 'Processing', color: 'text-blue-600' },
    { icon: Truck, label: 'Shipped', color: 'text-orange-600' },
    { icon: CheckCircle, label: 'Delivered', color: 'text-green-600' }
  ];

  return (
    <div className="flex justify-between items-center max-w-md mx-auto">
      {stages.map((stage, index) => {
        const Icon = stage.icon;
        const isActive = index <= currentStage;
        const isCurrent = index === currentStage;
        
        return (
          <div key={index} className="flex flex-col items-center">
            <div className={`relative p-3 rounded-full border-2 transition-all duration-300 ${
              isActive 
                ? `bg-white border-blue-600 ${stage.color}`
                : 'bg-gray-100 border-gray-300 text-gray-400'
            }`}>
              <Icon className="h-6 w-6" />
              {isCurrent && (
                <div className="absolute inset-0 rounded-full border-2 border-blue-600 animate-pulse"></div>
              )}
            </div>
            <span className={`mt-2 text-xs font-medium transition-colors duration-300 ${
              isActive ? 'text-gray-900' : 'text-gray-500'
            }`}>
              {stage.label}
            </span>
            {index < stages.length - 1 && (
              <div className={`absolute top-6 left-1/2 transform -translate-x-1/2 w-24 h-0.5 transition-colors duration-300 ${
                index < currentStage ? 'bg-blue-600' : 'bg-gray-300'
              }`} style={{ marginLeft: '2rem' }} />
            )}
          </div>
        );
      })}
    </div>
  );
};

export default {
  LoadingSpinner,
  LoadingPage,
  LoadingOverlay,
  SkeletonCard,
  SkeletonList,
  OrderProcessingLoader
};