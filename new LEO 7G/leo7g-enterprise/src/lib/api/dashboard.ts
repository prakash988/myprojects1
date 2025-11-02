/**
 * Dashboard API Service Layer
 * All dashboard statistics and analytics API calls
 */

export interface DashboardStats {
  totalRevenue: number;
  revenueChange: number;
  totalOrders: number;
  ordersChange: number;
  totalCustomers: number;
  customersChange: number;
  totalProducts: number;
  productsChange: number;
  conversionRate: number;
  conversionChange: number;
  avgOrderValue: number;
  avgOrderChange: number;
}

export interface RecentOrder {
  id: string;
  customer: string;
  amount: number;
  status: 'completed' | 'pending' | 'cancelled';
  date: string;
}

export interface TopProduct {
  id: string;
  name: string;
  sales: number;
  revenue: number;
  growth: number;
}

export interface DashboardData {
  stats: DashboardStats;
  recentOrders: RecentOrder[];
  topProducts: TopProduct[];
  supportTickets: {
    total: number;
    open: number;
    inProgress: number;
    resolved: number;
  };
  indiamartLeads: {
    total: number;
    today: number;
    conversion: number;
  };
}

/**
 * Fetch complete dashboard data
 */
export async function fetchDashboardData(): Promise<DashboardData> {
  const response = await fetch('/api/dashboard');
  
  if (!response.ok) {
    throw new Error('Failed to fetch dashboard data');
  }

  return response.json();
}

/**
 * Fetch dashboard statistics only
 */
export async function fetchDashboardStats(): Promise<DashboardStats> {
  const response = await fetch('/api/dashboard/stats');
  
  if (!response.ok) {
    throw new Error('Failed to fetch dashboard statistics');
  }

  return response.json();
}

/**
 * Fetch recent orders for dashboard
 */
export async function fetchRecentOrders(limit: number = 10): Promise<RecentOrder[]> {
  const response = await fetch(`/api/dashboard/recent-orders?limit=${limit}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch recent orders');
  }

  const data = await response.json();
  return data.orders || [];
}

/**
 * Fetch top products for dashboard
 */
export async function fetchTopProducts(limit: number = 10): Promise<TopProduct[]> {
  const response = await fetch(`/api/dashboard/top-products?limit=${limit}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch top products');
  }

  const data = await response.json();
  return data.products || [];
}

/**
 * Fetch revenue analytics
 */
export async function fetchRevenueAnalytics(
  period: 'day' | 'week' | 'month' | 'year' = 'month'
): Promise<{
  labels: string[];
  revenue: number[];
  orders: number[];
}> {
  const response = await fetch(`/api/dashboard/analytics/revenue?period=${period}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch revenue analytics');
  }

  return response.json();
}

/**
 * Fetch support ticket summary
 */
export async function fetchSupportSummary(): Promise<{
  total: number;
  open: number;
  inProgress: number;
  resolved: number;
  avgResponseTime: number;
}> {
  try {
    const response = await fetch('/api/dashboard/support-summary');
    
    if (!response.ok) {
      throw new Error('Failed to fetch support summary');
    }

    return response.json();
  } catch (error) {
    // Return mock data if API not available
    return {
      total: 45,
      open: 12,
      inProgress: 8,
      resolved: 25,
      avgResponseTime: 2.4
    };
  }
}

/**
 * Fetch IndiaMART leads summary
 */
export async function fetchIndiamartSummary(): Promise<{
  total: number;
  today: number;
  thisWeek: number;
  conversion: number;
  avgLeadValue: number;
}> {
  try {
    const response = await fetch('/api/dashboard/indiamart-summary');
    
    if (!response.ok) {
      throw new Error('Failed to fetch IndiaMART summary');
    }

    return response.json();
  } catch (error) {
    // Return mock data if API not available
    return {
      total: 128,
      today: 8,
      thisWeek: 34,
      conversion: 15.5,
      avgLeadValue: 25000
    };
  }
}

/**
 * Fetch inventory alerts
 */
export async function fetchInventoryAlerts(): Promise<{
  lowStock: Array<{
    id: string;
    name: string;
    currentStock: number;
    minStock: number;
  }>;
  outOfStock: Array<{
    id: string;
    name: string;
  }>;
}> {
  try {
    const response = await fetch('/api/dashboard/inventory-alerts');
    
    if (!response.ok) {
      throw new Error('Failed to fetch inventory alerts');
    }

    return response.json();
  } catch (error) {
    // Return empty data if API not available
    return {
      lowStock: [],
      outOfStock: []
    };
  }
}

/**
 * Calculate percentage change
 */
export function calculatePercentageChange(current: number, previous: number): number {
  if (previous === 0) return current > 0 ? 100 : 0;
  return ((current - previous) / previous) * 100;
}

/**
 * Format currency for dashboard display
 */
export function formatDashboardCurrency(amount: number): string {
  return new Intl.NumberFormat('en-IN', {
    style: 'currency',
    currency: 'INR',
    notation: amount > 100000 ? 'compact' : 'standard',
    maximumFractionDigits: amount > 1000 ? 0 : 2
  }).format(amount);
}

/**
 * Format number with suffix (K, M, B)
 */
export function formatNumber(num: number): string {
  if (num >= 1000000) {
    return (num / 1000000).toFixed(1) + 'M';
  } else if (num >= 1000) {
    return (num / 1000).toFixed(1) + 'K';
  }
  return num.toString();
}

/**
 * Get trend color based on change value
 */
export function getTrendColor(change: number): string {
  if (change > 0) return 'text-green-600';
  if (change < 0) return 'text-red-600';
  return 'text-gray-600';
}

/**
 * Get trend icon based on change value
 */
export function getTrendIcon(change: number): '↗' | '↘' | '→' {
  if (change > 0) return '↗';
  if (change < 0) return '↘';
  return '→';
}