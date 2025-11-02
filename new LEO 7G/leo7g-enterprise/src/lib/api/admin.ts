/**
 * Admin API Service Layer
 * All admin panel related API calls
 */

export interface AdminUser {
  id: string;
  name: string;
  email: string;
  role: 'ADMIN' | 'EMPLOYEE' | 'SUPPORT';
  department?: string;
  isActive: boolean;
  target?: number;
  createdAt: string;
  updatedAt: string;
}

export interface AdminCustomer {
  id: string;
  name: string;
  email: string;
  phone?: string;
  orders: number;
  totalSpent: number;
  createdAt: string;
  lastOrderDate?: string;
}

export interface AdminProduct {
  id: string;
  name: string;
  sku: string;
  category: string;
  stock: number;
  price: number;
  status: 'Active' | 'Low Stock' | 'Out of Stock' | 'Inactive';
  isActive: boolean;
  createdAt: string;
}

export interface AdminOrder {
  id: string;
  orderNumber: string;
  customer: string;
  amount: number;
  status: string;
  date: string;
  items: number;
}

export interface AdminStats {
  totalEmployees: number;
  activeEmployees: number;
  totalCustomers: number;
  totalProducts: number;
  lowStockProducts: number;
  ordersToday: number;
  pendingOrders: number;
  totalRevenue: number;
  revenueGrowth: number;
}

export interface AdminFilters {
  search?: string;
  role?: string;
  department?: string;
  status?: string;
  page?: number;
  limit?: number;
}

export interface AdminResponse<T> {
  data: T[];
  pagination: {
    page: number;
    limit: number;
    total: number;
    totalPages: number;
  };
}

export interface CreateUserData {
  name: string;
  email: string;
  password: string;
  role: 'ADMIN' | 'EMPLOYEE' | 'SUPPORT';
  department?: string;
  target?: number;
}

export interface UpdateUserData {
  name?: string;
  email?: string;
  role?: 'ADMIN' | 'EMPLOYEE' | 'SUPPORT';
  department?: string;
  target?: number;
  isActive?: boolean;
}

/**
 * Fetch admin dashboard statistics
 */
export async function fetchAdminStats(): Promise<AdminStats> {
  const response = await fetch('/api/admin/stats');
  
  if (!response.ok) {
    throw new Error('Failed to fetch admin statistics');
  }

  return response.json();
}

/**
 * Fetch all users with filters
 */
export async function fetchAdminUsers(filters: AdminFilters = {}): Promise<AdminResponse<AdminUser>> {
  const params = new URLSearchParams();
  
  Object.entries(filters).forEach(([key, value]) => {
    if (value !== undefined && value !== null) {
      params.append(key, value.toString());
    }
  });

  const response = await fetch(`/api/admin/users?${params.toString()}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch users');
  }

  return response.json();
}

/**
 * Create new user
 */
export async function createAdminUser(userData: CreateUserData): Promise<AdminUser> {
  const response = await fetch('/api/admin/users', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(userData),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to create user');
  }

  return response.json();
}

/**
 * Update user
 */
export async function updateAdminUser(userId: string, updateData: UpdateUserData): Promise<AdminUser> {
  const response = await fetch(`/api/admin/users/${userId}`, {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(updateData),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to update user');
  }

  return response.json();
}

/**
 * Delete user
 */
export async function deleteAdminUser(userId: string): Promise<{ message: string }> {
  const response = await fetch(`/api/admin/users/${userId}`, {
    method: 'DELETE',
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to delete user');
  }

  return response.json();
}

/**
 * Fetch all customers
 */
export async function fetchAdminCustomers(filters: AdminFilters = {}): Promise<AdminResponse<AdminCustomer>> {
  const params = new URLSearchParams();
  
  Object.entries(filters).forEach(([key, value]) => {
    if (value !== undefined && value !== null) {
      params.append(key, value.toString());
    }
  });

  const response = await fetch(`/api/admin/customers?${params.toString()}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch customers');
  }

  return response.json();
}

/**
 * Fetch all products for admin
 */
export async function fetchAdminProducts(filters: AdminFilters = {}): Promise<AdminResponse<AdminProduct>> {
  const params = new URLSearchParams();
  
  Object.entries(filters).forEach(([key, value]) => {
    if (value !== undefined && value !== null) {
      params.append(key, value.toString());
    }
  });

  const response = await fetch(`/api/admin/products?${params.toString()}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch products');
  }

  return response.json();
}

/**
 * Update product stock
 */
export async function updateProductStock(productId: string, stock: number): Promise<{ message: string }> {
  const response = await fetch(`/api/admin/products/${productId}/stock`, {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ stock }),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to update stock');
  }

  return response.json();
}

/**
 * Toggle product active status
 */
export async function toggleProductStatus(productId: string, isActive: boolean): Promise<{ message: string }> {
  const response = await fetch(`/api/admin/products/${productId}/status`, {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ isActive }),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to update product status');
  }

  return response.json();
}

/**
 * Fetch all orders for admin
 */
export async function fetchAdminOrders(filters: AdminFilters = {}): Promise<AdminResponse<AdminOrder>> {
  const params = new URLSearchParams();
  
  Object.entries(filters).forEach(([key, value]) => {
    if (value !== undefined && value !== null) {
      params.append(key, value.toString());
    }
  });

  const response = await fetch(`/api/admin/orders?${params.toString()}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch orders');
  }

  return response.json();
}

/**
 * Update order status
 */
export async function updateOrderStatus(orderId: string, status: string): Promise<{ message: string }> {
  const response = await fetch(`/api/admin/orders/${orderId}/status`, {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ status }),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to update order status');
  }

  return response.json();
}

/**
 * Get system settings
 */
export async function fetchSystemSettings(): Promise<Record<string, any>> {
  const response = await fetch('/api/admin/settings');
  
  if (!response.ok) {
    throw new Error('Failed to fetch system settings');
  }

  return response.json();
}

/**
 * Update system settings
 */
export async function updateSystemSettings(settings: Record<string, any>): Promise<{ message: string }> {
  const response = await fetch('/api/admin/settings', {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(settings),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to update settings');
  }

  return response.json();
}

/**
 * Get admin activity logs
 */
export async function fetchAdminLogs(filters: {
  action?: string;
  userId?: string;
  startDate?: string;
  endDate?: string;
  page?: number;
  limit?: number;
} = {}): Promise<{
  logs: Array<{
    id: string;
    action: string;
    userId: string;
    userName: string;
    details: string;
    ipAddress: string;
    timestamp: string;
  }>;
  pagination: {
    page: number;
    limit: number;
    total: number;
    totalPages: number;
  };
}> {
  const params = new URLSearchParams();
  
  Object.entries(filters).forEach(([key, value]) => {
    if (value !== undefined && value !== null) {
      params.append(key, value.toString());
    }
  });

  const response = await fetch(`/api/admin/logs?${params.toString()}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch admin logs');
  }

  return response.json();
}

/**
 * Export data to CSV
 */
export async function exportData(type: 'users' | 'customers' | 'products' | 'orders'): Promise<Blob> {
  const response = await fetch(`/api/admin/export/${type}`);
  
  if (!response.ok) {
    throw new Error(`Failed to export ${type} data`);
  }

  return response.blob();
}

/**
 * Get user roles and departments
 */
export function getUserRoles(): Array<{ value: string; label: string }> {
  return [
    { value: 'ADMIN', label: 'Administrator' },
    { value: 'EMPLOYEE', label: 'Employee' },
    { value: 'SUPPORT', label: 'Support Staff' },
  ];
}

export function getDepartments(): Array<{ value: string; label: string }> {
  return [
    { value: 'Sales', label: 'Sales' },
    { value: 'Support', label: 'Customer Support' },
    { value: 'Technical', label: 'Technical' },
    { value: 'Marketing', label: 'Marketing' },
    { value: 'Operations', label: 'Operations' },
  ];
}