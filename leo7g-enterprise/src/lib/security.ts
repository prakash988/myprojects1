import crypto from 'crypto';
import { prisma } from './prisma';

// Password requirements and validation
export const PASSWORD_REQUIREMENTS = {
  minLength: 8,
  requireUppercase: true,
  requireLowercase: true,
  requireNumbers: true,
  requireSpecialChars: true,
  maxAttempts: 5,
  lockoutDuration: 15 * 60 * 1000 // 15 minutes
};

// Rate limiting configuration
export const RATE_LIMITS = {
  login: { windowMs: 15 * 60 * 1000, max: 5 }, // 5 attempts per 15 minutes
  api: { windowMs: 15 * 60 * 1000, max: 100 }, // 100 requests per 15 minutes
  passwordReset: { windowMs: 60 * 60 * 1000, max: 3 } // 3 attempts per hour
};

// Security headers for production
export const SECURITY_HEADERS = {
  'X-Frame-Options': 'DENY',
  'X-Content-Type-Options': 'nosniff',
  'X-XSS-Protection': '1; mode=block',
  'Strict-Transport-Security': 'max-age=31536000; includeSubDomains',
  'Content-Security-Policy': "default-src 'self'; script-src 'self' 'unsafe-inline' 'unsafe-eval' https://checkout.razorpay.com; style-src 'self' 'unsafe-inline'; img-src 'self' data: https:; connect-src 'self' https://api.razorpay.com;",
  'Referrer-Policy': 'strict-origin-when-cross-origin',
  'Permissions-Policy': 'camera=(), microphone=(), geolocation=()'
};

// Request sanitization
export const sanitizeInput = (input: any): any => {
  if (typeof input === 'string') {
    return input
      .trim()
      .replace(/<script\b[^<]*(?:(?!<\/script>)<[^<]*)*<\/script>/gi, '')
      .replace(/javascript:/gi, '')
      .replace(/on\w+=/gi, '');
  }
  if (Array.isArray(input)) {
    return input.map(item => sanitizeInput(item));
  }
  if (typeof input === 'object' && input !== null) {
    return Object.keys(input).reduce((acc, key) => {
      acc[key] = sanitizeInput(input[key]);
      return acc;
    }, {} as any);
  }
  return input;
};

// Data encryption utilities
export const DataSecurity = {
  // Encrypt sensitive data
  encrypt: (text: string): string => {
    if (!process.env.ENCRYPTION_KEY) {
      throw new Error('ENCRYPTION_KEY not configured');
    }
    
    const algorithm = 'aes-256-cbc';
    const key = process.env.ENCRYPTION_KEY;
    const cipher = crypto.createCipher(algorithm, key);
    
    let encrypted = cipher.update(text, 'utf8', 'hex');
    encrypted += cipher.final('hex');
    
    return encrypted;
  },

  // Decrypt sensitive data
  decrypt: (encryptedText: string): string => {
    if (!process.env.ENCRYPTION_KEY) {
      throw new Error('ENCRYPTION_KEY not configured');
    }
    
    const algorithm = 'aes-256-cbc';
    const key = process.env.ENCRYPTION_KEY;
    const decipher = crypto.createDecipher(algorithm, key);
    
    let decrypted = decipher.update(encryptedText, 'hex', 'utf8');
    decrypted += decipher.final('utf8');
    
    return decrypted;
  },

  // Hash sensitive data for comparison
  hash: (data: string): string => {
    return crypto.createHash('sha256').update(data).digest('hex');
  },

  // Generate secure random token
  generateToken: (length: number = 32): string => {
    return crypto.randomBytes(length).toString('hex');
  }
};

// PII masking for logs
export const maskPII = (data: any): any => {
  const sensitiveFields = ['password', 'email', 'phone', 'address', 'ssn', 'pan', 'token', 'secret'];
  
  if (typeof data === 'string') {
    return data.length > 0 ? '*'.repeat(Math.min(data.length, 8)) : '';
  }
  
  if (Array.isArray(data)) {
    return data.map(item => maskPII(item));
  }
  
  if (typeof data === 'object' && data !== null) {
    return Object.keys(data).reduce((acc, key) => {
      if (sensitiveFields.some(field => key.toLowerCase().includes(field))) {
        acc[key] = typeof data[key] === 'string' ? '*'.repeat(Math.min(data[key].length, 8)) : '[REDACTED]';
      } else {
        acc[key] = maskPII(data[key]);
      }
      return acc;
    }, {} as any);
  }
  
  return data;
};

// Security event logging
export const SecurityLogger = {
  logFailedLogin: (email: string, ip: string, userAgent: string) => {
    console.warn('SECURITY: Failed login attempt', {
      email: maskPII(email),
      ip,
      userAgent,
      timestamp: new Date().toISOString()
    });
  },

  logSuspiciousActivity: (userId: string, activity: string, metadata: any) => {
    console.warn('SECURITY: Suspicious activity detected', {
      userId,
      activity,
      metadata: maskPII(metadata),
      timestamp: new Date().toISOString()
    });
  },

  logDataAccess: (userId: string, resource: string, action: string) => {
    console.info('SECURITY: Data access logged', {
      userId,
      resource,
      action,
      timestamp: new Date().toISOString()
    });
  },

  logSecurityEvent: (event: string, severity: 'low' | 'medium' | 'high', details: any) => {
    const logLevel = severity === 'high' ? 'error' : severity === 'medium' ? 'warn' : 'info';
    console[logLevel](`SECURITY EVENT [${severity.toUpperCase()}]: ${event}`, {
      details: maskPII(details),
      timestamp: new Date().toISOString()
    });
  }
};

// Intrusion detection patterns
export const SECURITY_PATTERNS = {
  sqlInjection: /(\b(SELECT|INSERT|UPDATE|DELETE|DROP|CREATE|ALTER|EXEC|UNION|SCRIPT)\b)/i,
  xssAttempt: /<script|javascript:|onload=|onerror=|onclick=|onmouseover=/i,
  pathTraversal: /\.\.[\/\\]/,
  suspiciousUserAgent: /sqlmap|nmap|nikto|burp|metasploit|wget|curl/i,
  commandInjection: /[;&|`$(){}]/
};

// Security validation functions
export const SecurityValidation = {
  // Validate password strength
  validatePassword: (password: string): { isValid: boolean; errors: string[] } => {
    const errors: string[] = [];
    const requirements = PASSWORD_REQUIREMENTS;

    if (password.length < requirements.minLength) {
      errors.push(`Password must be at least ${requirements.minLength} characters long`);
    }

    if (requirements.requireUppercase && !/[A-Z]/.test(password)) {
      errors.push('Password must contain at least one uppercase letter');
    }

    if (requirements.requireLowercase && !/[a-z]/.test(password)) {
      errors.push('Password must contain at least one lowercase letter');
    }

    if (requirements.requireNumbers && !/\d/.test(password)) {
      errors.push('Password must contain at least one number');
    }

    if (requirements.requireSpecialChars && !/[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/.test(password)) {
      errors.push('Password must contain at least one special character');
    }

    return {
      isValid: errors.length === 0,
      errors
    };
  },

  // Check for suspicious patterns in input
  detectSuspiciousInput: (input: string): { isSuspicious: boolean; patterns: string[] } => {
    const detectedPatterns: string[] = [];

    if (SECURITY_PATTERNS.sqlInjection.test(input)) {
      detectedPatterns.push('SQL Injection');
    }

    if (SECURITY_PATTERNS.xssAttempt.test(input)) {
      detectedPatterns.push('XSS Attempt');
    }

    if (SECURITY_PATTERNS.pathTraversal.test(input)) {
      detectedPatterns.push('Path Traversal');
    }

    if (SECURITY_PATTERNS.commandInjection.test(input)) {
      detectedPatterns.push('Command Injection');
    }

    return {
      isSuspicious: detectedPatterns.length > 0,
      patterns: detectedPatterns
    };
  },

  // Validate file upload security
  validateFileUpload: (filename: string, mimetype: string, size: number): { isValid: boolean; error?: string } => {
    const allowedTypes = ['image/jpeg', 'image/png', 'image/gif', 'application/pdf', 'text/plain'];
    const maxSize = 10 * 1024 * 1024; // 10MB
    const allowedExtensions = ['.jpg', '.jpeg', '.png', '.gif', '.pdf', '.txt'];

    if (!allowedTypes.includes(mimetype)) {
      return { isValid: false, error: 'File type not allowed' };
    }

    if (size > maxSize) {
      return { isValid: false, error: 'File size too large' };
    }

    const extension = filename.toLowerCase().substring(filename.lastIndexOf('.'));
    if (!allowedExtensions.includes(extension)) {
      return { isValid: false, error: 'File extension not allowed' };
    }

    // Check for suspicious filenames
    if (SECURITY_PATTERNS.pathTraversal.test(filename)) {
      return { isValid: false, error: 'Suspicious filename detected' };
    }

    return { isValid: true };
  }
};

// GDPR Compliance utilities
export const GDPRCompliance = {
  // Export user data
  exportUserData: async (userId: string) => {
    const userData = await prisma.user.findUnique({
      where: { id: userId },
      include: {
        orders: {
          include: {
            items: {
              include: {
                product: {
                  select: { name: true, price: true }
                }
              }
            }
          }
        },
        supportTickets: {
          include: {
            messages: true
          }
        },
        leads: true
      }
    });
    
    return {
      personalData: userData,
      exportDate: new Date().toISOString(),
      dataRetentionPolicy: '7 years for financial records, 3 years for support data',
      rightsNotice: 'You have the right to request deletion of your personal data under GDPR Article 17'
    };
  },

  // Anonymize user data (soft delete)
  anonymizeUserData: async (userId: string) => {
    const randomSuffix = crypto.randomBytes(8).toString('hex');
    
    await prisma.user.update({
      where: { id: userId },
      data: {
        name: 'Anonymous User',
        email: `deleted-${randomSuffix}@anonymous.com`,
        phone: null,
        address: null,
        image: null,
        // Keep the record for business continuity but remove PII
      }
    });

    SecurityLogger.logSecurityEvent('User Data Anonymized', 'medium', { userId });
  }
};

// Incident response utilities
export const IncidentResponse = {
  // Lock user account
  lockUserAccount: async (userId: string, reason: string) => {
    // This would require adding isLocked field to User model
    SecurityLogger.logSecurityEvent('Account Lock Requested', 'high', { userId, reason });
    
    // For now, we'll just log the incident
    // In production, implement actual account locking
    console.error(`SECURITY: Account lock requested for user ${userId}: ${reason}`);
  },

  // Revoke all sessions for a user
  revokeAllSessions: async (userId: string) => {
    await prisma.session.deleteMany({
      where: { userId }
    });
    
    SecurityLogger.logSecurityEvent('Sessions Revoked', 'medium', { userId });
  },

  // Emergency system notification
  emergencyAlert: (reason: string, severity: 'low' | 'medium' | 'high' | 'critical') => {
    const logSeverity = severity === 'critical' ? 'high' : severity;
    SecurityLogger.logSecurityEvent('Emergency Alert', logSeverity, { reason });
    
    if (severity === 'critical') {
      console.error(`🚨 CRITICAL SECURITY ALERT: ${reason}`);
      // In production: Send alerts to security team, enable enhanced monitoring
    }
  }
};

export default {
  sanitizeInput,
  DataSecurity,
  maskPII,
  SecurityLogger,
  SecurityValidation,
  GDPRCompliance,
  IncidentResponse,
  SECURITY_HEADERS,
  RATE_LIMITS
};