/**
 * Shared API Client Types and Interfaces
 * Used by both web and mobile applications
 */

// ============================================================================
// Configuration
// ============================================================================

export interface ApiConfig {
  baseURL: string;
  timeout?: number;
  headers?: Record<string, string>;
}

// ============================================================================
// Response Types
// ============================================================================

export interface ApiResponse<T = any> {
  success: boolean;
  data: T;
  message?: string;
  error?: string;
}

export interface PaginatedResponse<T> {
  items: T[];
  total: number;
  page: number;
  pageSize: number;
  hasMore: boolean;
}

export interface ApiError {
  message: string;
  code: string;
  status: number;
  details?: any;
}

// ============================================================================
// Authentication
// ============================================================================

export interface AuthTokens {
  accessToken: string;
  refreshToken: string;
  expiresIn: number;
}

export type UserRole = 'CEO' | 'ADMIN' | 'EMPLOYEE' | 'SUPPORT' | 'CUSTOMER';

export interface User {
  id: string;
  name: string;
  email: string;
  phone?: string;
  role: UserRole;
  avatar?: string;
  createdAt?: Date;
  updatedAt?: Date;
}

// ============================================================================
// Product & Catalog
// ============================================================================

export interface Product {
  id: string;
  name: string;
  description: string;
  price: number;
  images: string[];
  category: string;
  stock: number;
  specifications?: Record<string, any>;
  createdAt?: Date;
  updatedAt?: Date;
}

export interface ProductCategory {
  id: string;
  name: string;
  description?: string;
  image?: string;
  productCount?: number;
}

// ============================================================================
// Cart & Checkout
// ============================================================================

export interface CartItem {
  id: string;
  productId: string;
  quantity: number;
  price: number;
  product?: Product;
}

export interface Address {
  street: string;
  city: string;
  state: string;
  zipCode: string;
  country: string;
}

// ============================================================================
// Orders
// ============================================================================

export type OrderStatus = 'pending' | 'confirmed' | 'processing' | 'shipped' | 'delivered' | 'cancelled';
export type PaymentStatus = 'pending' | 'paid' | 'failed' | 'refunded';

export interface Order {
  id: string;
  userId: string;
  items: CartItem[];
  total: number;
  subtotal: number;
  tax: number;
  shipping: number;
  status: OrderStatus;
  shippingAddress: Address;
  billingAddress?: Address;
  paymentMethod: string;
  paymentStatus: PaymentStatus;
  trackingNumber?: string;
  notes?: string;
  createdAt: Date;
  updatedAt: Date;
}

export interface OrderTracking {
  status: string;
  location: string;
  timestamp: Date;
  events: Array<{
    status: string;
    timestamp: Date;
    location: string;
    description?: string;
  }>;
}

// ============================================================================
// Notifications
// ============================================================================

export type NotificationType = 'order' | 'payment' | 'shipping' | 'promotion' | 'support' | 'system';

export interface Notification {
  id: string;
  userId: string;
  type: NotificationType;
  title: string;
  message: string;
  data?: any;
  read: boolean;
  createdAt: Date;
}

// ============================================================================
// Support
// ============================================================================

export type TicketPriority = 'low' | 'medium' | 'high' | 'urgent';
export type TicketStatus = 'open' | 'in-progress' | 'resolved' | 'closed';

export interface SupportTicket {
  id: string;
  userId: string;
  subject: string;
  message: string;
  category: string;
  priority: TicketPriority;
  status: TicketStatus;
  assignedTo?: string;
  createdAt: Date;
  updatedAt: Date;
}

export interface TicketMessage {
  id: string;
  ticketId: string;
  userId: string;
  message: string;
  attachments?: string[];
  createdAt: Date;
}

// ============================================================================
// Sync Data (Mobile)
// ============================================================================

export interface SyncData {
  cart?: CartItem[];
  wishlist?: string[];
  recentlyViewed?: string[];
  searchHistory?: string[];
  timestamp?: Date;
}

// ============================================================================
// Device Info (Mobile)
// ============================================================================

export interface DeviceInfo {
  platform: 'ios' | 'android' | 'web';
  deviceId: string;
  appVersion: string;
  deviceName?: string;
  osVersion?: string;
  brand?: string;
  modelName?: string;
}
