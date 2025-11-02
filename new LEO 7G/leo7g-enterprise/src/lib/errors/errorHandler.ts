/**
 * Global Error Handler Service
 * Centralized error handling, logging, and retry mechanisms
 */

import { toast } from 'sonner';

export interface ApiError {
  message: string;
  status?: number;
  code?: string;
  details?: any;
}

export interface RetryOptions {
  maxAttempts?: number;
  delay?: number;
  backoff?: 'linear' | 'exponential';
  shouldRetry?: (error: any, attempt: number) => boolean;
}

/**
 * Error Types
 */
export enum ErrorType {
  NETWORK = 'NETWORK',
  AUTHENTICATION = 'AUTHENTICATION',
  AUTHORIZATION = 'AUTHORIZATION',
  VALIDATION = 'VALIDATION',
  SERVER = 'SERVER',
  CLIENT = 'CLIENT',
  UNKNOWN = 'UNKNOWN'
}

/**
 * Error Classification
 */
export const classifyError = (error: any): ErrorType => {
  if (!error) return ErrorType.UNKNOWN;

  // Network errors
  if (error.name === 'NetworkError' || error.message?.includes('fetch')) {
    return ErrorType.NETWORK;
  }

  // HTTP status based classification
  if (error.status) {
    if (error.status === 401) return ErrorType.AUTHENTICATION;
    if (error.status === 403) return ErrorType.AUTHORIZATION;
    if (error.status >= 400 && error.status < 500) return ErrorType.CLIENT;
    if (error.status >= 500) return ErrorType.SERVER;
  }

  // Validation errors
  if (error.message?.includes('validation') || error.code?.includes('VALIDATION')) {
    return ErrorType.VALIDATION;
  }

  return ErrorType.UNKNOWN;
};

/**
 * Format Error Message
 */
export const formatErrorMessage = (error: any): string => {
  if (typeof error === 'string') return error;
  
  if (error?.message) return error.message;
  
  if (error?.response?.data?.message) return error.response.data.message;
  
  if (error?.status) {
    switch (error.status) {
      case 400: return 'Bad request. Please check your input.';
      case 401: return 'Please log in to continue.';
      case 403: return 'You do not have permission to perform this action.';
      case 404: return 'The requested resource was not found.';
      case 429: return 'Too many requests. Please try again later.';
      case 500: return 'Server error. Please try again later.';
      case 502: return 'Service temporarily unavailable.';
      case 503: return 'Service unavailable. Please try again later.';
      default: return `Error ${error.status}: Something went wrong.`;
    }
  }

  return 'An unexpected error occurred.';
};

/**
 * Global Error Handler
 */
export class ErrorHandler {
  private static instance: ErrorHandler;
  private errorQueue: Array<{ error: any; timestamp: Date }> = [];
  private maxQueueSize = 100;

  static getInstance(): ErrorHandler {
    if (!ErrorHandler.instance) {
      ErrorHandler.instance = new ErrorHandler();
    }
    return ErrorHandler.instance;
  }

  /**
   * Handle error with appropriate user feedback
   */
  handle(error: any, options: {
    showToast?: boolean;
    toastType?: 'error' | 'warning' | 'info';
    customMessage?: string;
    logError?: boolean;
    onError?: (error: any) => void;
  } = {}): void {
    const {
      showToast = true,
      toastType = 'error',
      customMessage,
      logError = true,
      onError
    } = options;

    // Log error
    if (logError) {
      this.logError(error);
    }

    // Get user-friendly message
    const message = customMessage || formatErrorMessage(error);
    const errorType = classifyError(error);

    // Show toast notification
    if (showToast) {
      switch (toastType) {
        case 'error':
          toast.error(message);
          break;
        case 'warning':
          toast.warning(message);
          break;
        case 'info':
          toast.info(message);
          break;
      }
    }

    // Handle specific error types
    switch (errorType) {
      case ErrorType.AUTHENTICATION:
        // Redirect to login
        if (typeof window !== 'undefined') {
          window.location.href = '/auth/signin';
        }
        break;
      
      case ErrorType.NETWORK:
        // Could implement offline handling here
        break;
    }

    // Call custom error handler
    onError?.(error);
  }

  /**
   * Log error to console and queue
   */
  private logError(error: any): void {
    const errorLog = {
      error,
      timestamp: new Date(),
      url: typeof window !== 'undefined' ? window.location.href : 'unknown',
      userAgent: typeof window !== 'undefined' ? window.navigator.userAgent : 'unknown'
    };

    // Console log in development
    if (process.env.NODE_ENV === 'development') {
      console.error('Error Handler:', errorLog);
    }

    // Add to queue
    this.errorQueue.push(errorLog);
    
    // Maintain queue size
    if (this.errorQueue.length > this.maxQueueSize) {
      this.errorQueue.shift();
    }

    // In production, you could send to external logging service
    if (process.env.NODE_ENV === 'production') {
      this.sendToLoggingService(errorLog);
    }
  }

  /**
   * Send error to external logging service
   */
  private sendToLoggingService(errorLog: any): void {
    // Implement your logging service integration here
    // Examples: Sentry, LogRocket, DataDog, etc.
    
    try {
      // Example implementation:
      // Sentry.captureException(errorLog.error, {
      //   extra: {
      //     timestamp: errorLog.timestamp,
      //     url: errorLog.url,
      //     userAgent: errorLog.userAgent
      //   }
      // });
    } catch (loggingError) {
      console.error('Failed to send error to logging service:', loggingError);
    }
  }

  /**
   * Get recent errors
   */
  getRecentErrors(limit = 10): Array<{ error: any; timestamp: Date }> {
    return this.errorQueue.slice(-limit);
  }

  /**
   * Clear error queue
   */
  clearErrors(): void {
    this.errorQueue = [];
  }
}

/**
 * Retry Function with Exponential Backoff
 */
export const withRetry = async <T>(
  fn: () => Promise<T>,
  options: RetryOptions = {}
): Promise<T> => {
  const {
    maxAttempts = 3,
    delay = 1000,
    backoff = 'exponential',
    shouldRetry = (error, attempt) => {
      // Default: retry on network errors and 5xx server errors
      const errorType = classifyError(error);
      return (
        attempt < maxAttempts &&
        (errorType === ErrorType.NETWORK || errorType === ErrorType.SERVER)
      );
    }
  } = options;

  let lastError: any;

  for (let attempt = 1; attempt <= maxAttempts; attempt++) {
    try {
      return await fn();
    } catch (error) {
      lastError = error;

      if (!shouldRetry(error, attempt)) {
        throw error;
      }

      if (attempt < maxAttempts) {
        const waitTime = backoff === 'exponential' 
          ? delay * Math.pow(2, attempt - 1)
          : delay * attempt;

        await new Promise(resolve => setTimeout(resolve, waitTime));
      }
    }
  }

  throw lastError;
};

/**
 * API Request Wrapper with Error Handling
 */
export const apiRequest = async <T>(
  url: string,
  options: RequestInit = {},
  retryOptions?: RetryOptions
): Promise<T> => {
  const errorHandler = ErrorHandler.getInstance();

  const makeRequest = async (): Promise<T> => {
    try {
      const response = await fetch(url, {
        headers: {
          'Content-Type': 'application/json',
          ...options.headers,
        },
        ...options,
      });

      if (!response.ok) {
        const errorData = await response.json().catch(() => ({}));
        throw {
          status: response.status,
          message: errorData.message || response.statusText,
          ...errorData
        };
      }

      return await response.json();
    } catch (error) {
      // Let the retry mechanism handle retryable errors
      throw error;
    }
  };

  try {
    if (retryOptions) {
      return await withRetry(makeRequest, retryOptions);
    } else {
      return await makeRequest();
    }
  } catch (error) {
    errorHandler.handle(error, { 
      showToast: false, // Let the calling component decide about toasts
      logError: true 
    });
    throw error;
  }
};

/**
 * Simple error handling utilities for React components
 */
export const handleComponentError = (
  error: any,
  options?: Parameters<ErrorHandler['handle']>[1]
) => {
  const handler = ErrorHandler.getInstance();
  handler.handle(error, options);
};

// Export singleton instance
export const errorHandler = ErrorHandler.getInstance();