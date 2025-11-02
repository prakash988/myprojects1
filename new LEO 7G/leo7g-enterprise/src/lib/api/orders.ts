/**
 * Orders API Service Layer
 * All order-related API calls
 */

export interface Order {
  id: string;
  orderNumber: string;
  createdAt: string;
  status: string;
  total: number;
  items: number;
  trackingNumber?: string;
}

export interface OrderItem {
  id: string;
  productId: string;
  quantity: number;
  price: number;
  totalPrice: number;
  product: {
    id: string;
    name: string;
    images: string[];
    price: number;
  };
}

export interface OrderDetails {
  id: string;
  orderNumber: string;
  createdAt: string;
  status: string;
  total: number;
  trackingNumber?: string;
  shippingAddress: string;
  billingAddress: string;
  paymentMethod: string;
  paymentStatus: string;
  shippingCost: number;
  taxAmount: number;
  discountAmount: number;
  items: OrderItem[];
}

export interface OrderFilters {
  status?: string;
  page?: number;
  limit?: number;
}

export interface OrdersResponse {
  orders: Order[];
  pagination: {
    page: number;
    limit: number;
    total: number;
    totalPages: number;
  };
}

export interface CreateOrderData {
  items: {
    productId: string;
    quantity: number;
    price: number;
  }[];
  shippingAddress: string;
  billingAddress?: string;
  paymentMethod?: string;
  paymentId?: string;
}

/**
 * Fetch user orders with optional filters
 */
export async function fetchOrders(filters: OrderFilters = {}): Promise<OrdersResponse> {
  const params = new URLSearchParams();
  
  if (filters.status) params.append('status', filters.status);
  if (filters.page) params.append('page', filters.page.toString());
  if (filters.limit) params.append('limit', filters.limit.toString());

  const response = await fetch(`/api/orders?${params.toString()}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch orders');
  }

  return response.json();
}

/**
 * Fetch single order details
 */
export async function fetchOrder(orderId: string): Promise<OrderDetails> {
  const response = await fetch(`/api/orders/${orderId}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch order details');
  }

  return response.json();
}

/**
 * Create a new order
 */
export async function createOrder(orderData: CreateOrderData): Promise<{ message: string; order: OrderDetails }> {
  const response = await fetch('/api/orders', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(orderData),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to create order');
  }

  return response.json();
}

/**
 * Update order status (admin only)
 */
export async function updateOrderStatus(orderId: string, status: string): Promise<{ message: string }> {
  const response = await fetch(`/api/orders/${orderId}/status`, {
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
 * Cancel an order (if allowed)
 */
export async function cancelOrder(orderId: string): Promise<{ message: string }> {
  const response = await fetch(`/api/orders/${orderId}/cancel`, {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json',
    },
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to cancel order');
  }

  return response.json();
}

/**
 * Get order statistics
 */
export async function fetchOrderStats(): Promise<{
  totalOrders: number;
  totalRevenue: number;
  pendingOrders: number;
  completedOrders: number;
  recentOrders: Order[];
}> {
  const response = await fetch('/api/orders/stats');
  
  if (!response.ok) {
    throw new Error('Failed to fetch order statistics');
  }

  return response.json();
}

/**
 * Track order by tracking number
 */
export async function trackOrder(trackingNumber: string): Promise<{
  order: OrderDetails;
  trackingInfo: {
    status: string;
    location: string;
    timestamp: string;
    description: string;
  }[];
}> {
  const response = await fetch(`/api/orders/track/${trackingNumber}`);
  
  if (!response.ok) {
    throw new Error('Failed to track order');
  }

  return response.json();
}