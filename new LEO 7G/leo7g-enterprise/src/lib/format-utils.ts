/**
 * Consistent number formatting utilities to prevent hydration mismatches
 * These functions ensure server and client render identical strings
 */

// Format price with consistent comma separation (no locale dependency)
export const formatPrice = (price: number): string => {
  return '₹' + price.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ',');
};

// Format number with consistent comma separation (no locale dependency)
export const formatNumber = (num: number): string => {
  return num.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ',');
};

// Format currency without symbol (just the number part)
export const formatCurrency = (amount: number): string => {
  return amount.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ',');
};

// Safe date formatting that works consistently across server/client
export const formatDate = (date: Date): string => {
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  const hours = String(date.getHours()).padStart(2, '0');
  const minutes = String(date.getMinutes()).padStart(2, '0');
  
  return `${day}/${month}/${year} ${hours}:${minutes}`;
};

// Format percentage consistently
export const formatPercentage = (value: number, decimals: number = 0): string => {
  return value.toFixed(decimals) + '%';
};