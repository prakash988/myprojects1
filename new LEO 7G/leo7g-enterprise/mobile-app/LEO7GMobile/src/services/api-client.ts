/**
 * Mobile API Client for LEO7G Enterprise
 * Provides mobile-specific API configuration and initialization
 */

import axios, { AxiosInstance, AxiosRequestConfig, AxiosError } from 'axios';
import { Platform } from 'react-native';
import Constants from 'expo-constants';
import * as Device from 'expo-device';

// Import shared types (these will be copied or linked)
export interface ApiConfig {
  baseURL: string;
  timeout?: number;
  headers?: Record<string, string>;
}

export interface ApiResponse<T = any> {
  success: boolean;
  data: T;
  message?: string;
  error?: string;
}

export interface ApiError {
  message: string;
  code: string;
  status: number;
  details?: any;
}

export interface AuthTokens {
  accessToken: string;
  refreshToken: string;
  expiresIn: number;
}

export interface DeviceInfo {
  platform: 'ios' | 'android';
  deviceId: string;
  appVersion: string;
  deviceName?: string;
  osVersion?: string;
  brand?: string;
  modelName?: string;
}

// ============================================================================
// Mobile-Specific Configuration
// ============================================================================

export const getMobileConfig = (): ApiConfig => {
  // Use environment variables or fallback to local development
  const baseURL = Constants.expoConfig?.extra?.apiUrl || 
                  Platform.select({
                    ios: 'http://localhost:3000',
                    android: 'http://10.0.2.2:3000', // Android emulator localhost
                    default: 'http://localhost:3000',
                  });

  return {
    baseURL,
    timeout: 30000,
    headers: {
      'Content-Type': 'application/json',
      'X-Platform': Platform.OS,
      'X-App-Version': Constants.expoConfig?.version || '1.0.0',
      'X-Device-Id': Constants.deviceId || 'unknown',
    },
  };
};

// ============================================================================
// Device Info Helper
// ============================================================================

export async function getDeviceInfo(): Promise<DeviceInfo> {
  return {
    platform: Platform.OS as 'ios' | 'android',
    deviceId: Constants.deviceId || 'unknown',
    appVersion: Constants.expoConfig?.version || '1.0.0',
    deviceName: Device.deviceName || 'Unknown Device',
    osVersion: Device.osVersion || 'Unknown',
    brand: Device.brand || 'Unknown',
    modelName: Device.modelName || 'Unknown',
  };
}

// ============================================================================
// Simplified Mobile API Client
// ============================================================================

class MobileApiClient {
  private client: AxiosInstance;
  private accessToken: string | null = null;
  private refreshToken: string | null = null;

  constructor(config: ApiConfig) {
    this.client = axios.create({
      baseURL: config.baseURL,
      timeout: config.timeout || 30000,
      headers: config.headers,
    });

    // Request interceptor
    this.client.interceptors.request.use(
      (config) => {
        if (this.accessToken) {
          config.headers.Authorization = `Bearer ${this.accessToken}`;
        }
        return config;
      },
      (error) => Promise.reject(error)
    );

    // Response interceptor
    this.client.interceptors.response.use(
      (response) => response,
      async (error: AxiosError) => {
        const originalRequest = error.config as AxiosRequestConfig & { _retry?: boolean };

        if (error.response?.status === 401 && !originalRequest._retry) {
          originalRequest._retry = true;
          try {
            const tokens = await this.refreshAccessToken();
            if (tokens && originalRequest.headers) {
              originalRequest.headers.Authorization = `Bearer ${tokens.accessToken}`;
              return this.client(originalRequest);
            }
          } catch (refreshError) {
            this.clearTokens();
            return Promise.reject(refreshError);
          }
        }

        return Promise.reject(this.handleError(error));
      }
    );
  }

  // Token management
  setTokens(accessToken: string, refreshToken: string): void {
    this.accessToken = accessToken;
    this.refreshToken = refreshToken;
  }

  clearTokens(): void {
    this.accessToken = null;
    this.refreshToken = null;
  }

  // Authentication
  async login(email: string, password: string) {
    const response = await this.client.post('/api/auth/login', { email, password });
    if (response.data.tokens) {
      this.setTokens(response.data.tokens.accessToken, response.data.tokens.refreshToken);
    }
    return response.data;
  }

  async register(data: { name: string; email: string; password: string; phone?: string }) {
    const response = await this.client.post('/api/auth/register', data);
    if (response.data.tokens) {
      this.setTokens(response.data.tokens.accessToken, response.data.tokens.refreshToken);
    }
    return response.data;
  }

  async logout() {
    try {
      await this.client.post('/api/auth/logout');
    } finally {
      this.clearTokens();
    }
  }

  async refreshAccessToken(): Promise<AuthTokens | null> {
    if (!this.refreshToken) return null;
    
    try {
      const response = await this.client.post('/api/auth/refresh', {
        refreshToken: this.refreshToken,
      });
      const tokens = response.data.data;
      this.setTokens(tokens.accessToken, tokens.refreshToken);
      return tokens;
    } catch (error) {
      this.clearTokens();
      return null;
    }
  }

  // Products
  async getProducts(params?: any) {
    const response = await this.client.get('/api/products', { params });
    return response.data;
  }

  async getProduct(id: string) {
    const response = await this.client.get(`/api/products/${id}`);
    return response.data;
  }

  async searchProducts(query: string) {
    const response = await this.client.get('/api/products/search', { params: { q: query } });
    return response.data;
  }

  // Cart
  async getCart() {
    const response = await this.client.get('/api/cart');
    return response.data;
  }

  async addToCart(productId: string, quantity: number = 1) {
    const response = await this.client.post('/api/cart/add', { productId, quantity });
    return response.data;
  }

  async updateCartItem(itemId: string, quantity: number) {
    const response = await this.client.put(`/api/cart/${itemId}`, { quantity });
    return response.data;
  }

  async removeFromCart(itemId: string) {
    const response = await this.client.delete(`/api/cart/${itemId}`);
    return response.data;
  }

  async syncCart(items: any[]) {
    const response = await this.client.post('/api/cart/sync', { items });
    return response.data;
  }

  // Orders
  async getOrders(params?: any) {
    const response = await this.client.get('/api/orders', { params });
    return response.data;
  }

  async getOrder(id: string) {
    const response = await this.client.get(`/api/orders/${id}`);
    return response.data;
  }

  async createOrder(data: any) {
    const response = await this.client.post('/api/orders', data);
    return response.data;
  }

  async trackOrder(id: string) {
    const response = await this.client.get(`/api/orders/${id}/track`);
    return response.data;
  }

  // Sync (Mobile-specific)
  async syncData(data: any) {
    const response = await this.client.post('/api/sync', data);
    return response.data;
  }

  async registerPushToken(token: string, deviceInfo: DeviceInfo) {
    const response = await this.client.post('/api/notifications/register', {
      token,
      ...deviceInfo,
    });
    return response.data;
  }

  // Error handling
  private handleError(error: AxiosError): ApiError {
    if (error.response) {
      const data = error.response.data as any;
      return {
        message: data?.message || error.message,
        code: data?.code || 'SERVER_ERROR',
        status: error.response.status,
        details: data,
      };
    } else if (error.request) {
      return {
        message: 'No response from server. Please check your connection.',
        code: 'NETWORK_ERROR',
        status: 0,
      };
    } else {
      return {
        message: error.message || 'An unexpected error occurred',
        code: 'CLIENT_ERROR',
        status: 0,
      };
    }
  }
}

// ============================================================================
// Singleton Instance
// ============================================================================

let apiClientInstance: MobileApiClient | null = null;

export function createMobileApiClient(): MobileApiClient {
  if (!apiClientInstance) {
    apiClientInstance = new MobileApiClient(getMobileConfig());
  }
  return apiClientInstance;
}

export function getMobileApiClient(): MobileApiClient {
  if (!apiClientInstance) {
    apiClientInstance = createMobileApiClient();
  }
  return apiClientInstance;
}

// Default export
export const mobileApiClient = getMobileApiClient();
export default mobileApiClient;
