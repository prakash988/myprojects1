/**
 * Unified API Client for LEO7G Enterprise
 * Shared between web and mobile applications
 */

import axios, { AxiosInstance, AxiosRequestConfig, AxiosError } from 'axios';
import type {
  ApiConfig,
  ApiResponse,
  ApiError,
  PaginatedResponse,
  AuthTokens,
  User,
  Product,
  CartItem,
  Order,
  Address,
  SyncData,
  DeviceInfo,
  Notification,
  SupportTicket,
  OrderTracking,
} from '../types/api';

// Re-export types for convenience
export type {
  ApiConfig,
  ApiResponse,
  ApiError,
  PaginatedResponse,
  AuthTokens,
  User,
  Product,
  CartItem,
  Order,
  Address,
  SyncData,
  DeviceInfo,
};

// ============================================================================
// API Client Class
// ============================================================================

export class ApiClient {
  private client: AxiosInstance;
  private accessToken: string | null = null;
  private refreshToken: string | null = null;
  private onTokenRefresh?: (tokens: AuthTokens) => void;
  private onAuthError?: () => void;

  constructor(config: ApiConfig) {
    this.client = axios.create({
      baseURL: config.baseURL,
      timeout: config.timeout || 30000,
      headers: {
        'Content-Type': 'application/json',
        ...config.headers,
      },
    });

    // Request interceptor - add auth token
    this.client.interceptors.request.use(
      (config) => {
        if (this.accessToken) {
          config.headers.Authorization = `Bearer ${this.accessToken}`;
        }
        return config;
      },
      (error) => Promise.reject(error)
    );

    // Response interceptor - handle errors and token refresh
    this.client.interceptors.response.use(
      (response) => response,
      async (error: AxiosError) => {
        const originalRequest = error.config as AxiosRequestConfig & { _retry?: boolean };

        // Handle 401 - try to refresh token
        if (error.response?.status === 401 && !originalRequest._retry) {
          originalRequest._retry = true;

          try {
            const tokens = await this.refreshAccessToken();
            if (tokens && originalRequest.headers) {
              originalRequest.headers.Authorization = `Bearer ${tokens.accessToken}`;
              return this.client(originalRequest);
            }
          } catch (refreshError) {
            // Token refresh failed - trigger auth error callback
            this.onAuthError?.();
            return Promise.reject(refreshError);
          }
        }

        return Promise.reject(this.handleError(error));
      }
    );
  }

  // ============================================================================
  // Authentication Methods
  // ============================================================================

  setTokens(accessToken: string, refreshToken: string): void {
    this.accessToken = accessToken;
    this.refreshToken = refreshToken;
  }

  clearTokens(): void {
    this.accessToken = null;
    this.refreshToken = null;
  }

  onTokenRefreshCallback(callback: (tokens: AuthTokens) => void): void {
    this.onTokenRefresh = callback;
  }

  onAuthErrorCallback(callback: () => void): void {
    this.onAuthError = callback;
  }

  async login(email: string, password: string): Promise<ApiResponse<{ user: User; tokens: AuthTokens }>> {
    const response = await this.client.post('/api/auth/login', { email, password });
    const { user, tokens } = response.data;
    this.setTokens(tokens.accessToken, tokens.refreshToken);
    return response.data;
  }

  async register(data: {
    name: string;
    email: string;
    password: string;
    phone?: string;
  }): Promise<ApiResponse<{ user: User; tokens: AuthTokens }>> {
    const response = await this.client.post('/api/auth/register', data);
    const { user, tokens } = response.data;
    this.setTokens(tokens.accessToken, tokens.refreshToken);
    return response.data;
  }

  async logout(): Promise<void> {
    try {
      await this.client.post('/api/auth/logout');
    } finally {
      this.clearTokens();
    }
  }

  async refreshAccessToken(): Promise<AuthTokens | null> {
    if (!this.refreshToken) {
      return null;
    }

    try {
      const response = await this.client.post('/api/auth/refresh', {
        refreshToken: this.refreshToken,
      });
      const tokens = response.data.data;
      this.setTokens(tokens.accessToken, tokens.refreshToken);
      this.onTokenRefresh?.(tokens);
      return tokens;
    } catch (error) {
      this.clearTokens();
      return null;
    }
  }

  async getCurrentUser(): Promise<ApiResponse<User>> {
    const response = await this.client.get('/api/auth/me');
    return response.data;
  }

  // ============================================================================
  // Product Methods
  // ============================================================================

  async getProducts(params?: {
    page?: number;
    pageSize?: number;
    category?: string;
    search?: string;
    minPrice?: number;
    maxPrice?: number;
  }): Promise<ApiResponse<PaginatedResponse<Product>>> {
    const response = await this.client.get('/api/products', { params });
    return response.data;
  }

  async getProduct(id: string): Promise<ApiResponse<Product>> {
    const response = await this.client.get(`/api/products/${id}`);
    return response.data;
  }

  async searchProducts(query: string): Promise<ApiResponse<Product[]>> {
    const response = await this.client.get('/api/products/search', {
      params: { q: query },
    });
    return response.data;
  }

  // ============================================================================
  // Cart Methods
  // ============================================================================

  async getCart(): Promise<ApiResponse<CartItem[]>> {
    const response = await this.client.get('/api/cart');
    return response.data;
  }

  async addToCart(productId: string, quantity: number = 1): Promise<ApiResponse<CartItem>> {
    const response = await this.client.post('/api/cart/add', { productId, quantity });
    return response.data;
  }

  async updateCartItem(itemId: string, quantity: number): Promise<ApiResponse<CartItem>> {
    const response = await this.client.put(`/api/cart/${itemId}`, { quantity });
    return response.data;
  }

  async removeFromCart(itemId: string): Promise<ApiResponse<void>> {
    const response = await this.client.delete(`/api/cart/${itemId}`);
    return response.data;
  }

  async clearCart(): Promise<ApiResponse<void>> {
    const response = await this.client.delete('/api/cart');
    return response.data;
  }

  async syncCart(items: CartItem[]): Promise<ApiResponse<CartItem[]>> {
    const response = await this.client.post('/api/cart/sync', { items });
    return response.data;
  }

  // ============================================================================
  // Order Methods
  // ============================================================================

  async getOrders(params?: {
    page?: number;
    pageSize?: number;
    status?: string;
  }): Promise<ApiResponse<PaginatedResponse<Order>>> {
    const response = await this.client.get('/api/orders', { params });
    return response.data;
  }

  async getOrder(id: string): Promise<ApiResponse<Order>> {
    const response = await this.client.get(`/api/orders/${id}`);
    return response.data;
  }

  async createOrder(data: {
    items: CartItem[];
    shippingAddress: Address;
    paymentMethod: string;
  }): Promise<ApiResponse<Order>> {
    const response = await this.client.post('/api/orders', data);
    return response.data;
  }

  async cancelOrder(id: string): Promise<ApiResponse<Order>> {
    const response = await this.client.post(`/api/orders/${id}/cancel`);
    return response.data;
  }

  async trackOrder(id: string): Promise<ApiResponse<{
    order: Order;
    tracking: {
      status: string;
      location: string;
      timestamp: Date;
      events: Array<{ status: string; timestamp: Date; location: string }>;
    };
  }>> {
    const response = await this.client.get(`/api/orders/${id}/track`);
    return response.data;
  }

  // ============================================================================
  // User Profile Methods
  // ============================================================================

  async updateProfile(data: Partial<User>): Promise<ApiResponse<User>> {
    const response = await this.client.put('/api/users/profile', data);
    return response.data;
  }

  async updatePassword(currentPassword: string, newPassword: string): Promise<ApiResponse<void>> {
    const response = await this.client.put('/api/users/password', {
      currentPassword,
      newPassword,
    });
    return response.data;
  }

  async uploadAvatar(file: File | Blob): Promise<ApiResponse<{ url: string }>> {
    const formData = new FormData();
    formData.append('avatar', file);
    const response = await this.client.post('/api/users/avatar', formData, {
      headers: { 'Content-Type': 'multipart/form-data' },
    });
    return response.data;
  }

  // ============================================================================
  // Wishlist Methods
  // ============================================================================

  async getWishlist(): Promise<ApiResponse<Product[]>> {
    const response = await this.client.get('/api/wishlist');
    return response.data;
  }

  async addToWishlist(productId: string): Promise<ApiResponse<void>> {
    const response = await this.client.post('/api/wishlist', { productId });
    return response.data;
  }

  async removeFromWishlist(productId: string): Promise<ApiResponse<void>> {
    const response = await this.client.delete(`/api/wishlist/${productId}`);
    return response.data;
  }

  async syncWishlist(productIds: string[]): Promise<ApiResponse<Product[]>> {
    const response = await this.client.post('/api/wishlist/sync', { productIds });
    return response.data;
  }

  // ============================================================================
  // Sync Methods (Mobile)
  // ============================================================================

  async syncData(data: SyncData): Promise<ApiResponse<SyncData>> {
    const response = await this.client.post('/api/sync', data);
    return response.data;
  }

  async getLastSync(): Promise<ApiResponse<{ timestamp: Date; data: SyncData }>> {
    const response = await this.client.get('/api/sync/last');
    return response.data;
  }

  // ============================================================================
  // Push Notifications (Mobile)
  // ============================================================================

  async registerPushToken(token: string, deviceInfo: {
    platform: 'ios' | 'android';
    deviceId: string;
    appVersion: string;
  }): Promise<ApiResponse<void>> {
    const response = await this.client.post('/api/notifications/register', {
      token,
      ...deviceInfo,
    });
    return response.data;
  }

  async unregisterPushToken(token: string): Promise<ApiResponse<void>> {
    const response = await this.client.post('/api/notifications/unregister', { token });
    return response.data;
  }

  async getNotifications(params?: {
    page?: number;
    pageSize?: number;
    unreadOnly?: boolean;
  }): Promise<ApiResponse<PaginatedResponse<any>>> {
    const response = await this.client.get('/api/notifications', { params });
    return response.data;
  }

  async markNotificationRead(id: string): Promise<ApiResponse<void>> {
    const response = await this.client.put(`/api/notifications/${id}/read`);
    return response.data;
  }

  // ============================================================================
  // Support Methods
  // ============================================================================

  async createSupportTicket(data: {
    subject: string;
    message: string;
    category: string;
    priority?: 'low' | 'medium' | 'high';
  }): Promise<ApiResponse<any>> {
    const response = await this.client.post('/api/support/tickets', data);
    return response.data;
  }

  async getSupportTickets(params?: {
    page?: number;
    pageSize?: number;
    status?: string;
  }): Promise<ApiResponse<PaginatedResponse<any>>> {
    const response = await this.client.get('/api/support/tickets', { params });
    return response.data;
  }

  async getSupportTicket(id: string): Promise<ApiResponse<any>> {
    const response = await this.client.get(`/api/support/tickets/${id}`);
    return response.data;
  }

  // ============================================================================
  // Error Handling
  // ============================================================================

  private handleError(error: AxiosError): ApiError {
    if (error.response) {
      // Server responded with error
      const data = error.response.data as any;
      return {
        message: data?.message || error.message,
        code: data?.code || 'SERVER_ERROR',
        status: error.response.status,
        details: data,
      };
    } else if (error.request) {
      // Request made but no response
      return {
        message: 'No response from server. Please check your connection.',
        code: 'NETWORK_ERROR',
        status: 0,
      };
    } else {
      // Request setup error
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

let apiClientInstance: ApiClient | null = null;

export function createApiClient(config: ApiConfig): ApiClient {
  apiClientInstance = new ApiClient(config);
  return apiClientInstance;
}

export function getApiClient(): ApiClient {
  if (!apiClientInstance) {
    throw new Error('API Client not initialized. Call createApiClient first.');
  }
  return apiClientInstance;
}

// ============================================================================
// Default Export
// ============================================================================

export default ApiClient;
