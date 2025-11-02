/**
 * Products API Service Layer
 * All product-related API calls
 */

export interface Product {
  id: string;
  name: string;
  description?: string;
  price: number;
  images: string[];
  category: string;
  inStock: boolean;
  stockQuantity: number;
  sku?: string;
  specifications?: Record<string, string>;
  tags?: string[];
  isActive?: boolean;
  createdAt: string;
  updatedAt: string;
  // Additional computed fields for shop display
  mrp?: number;
  discount?: number;
  rating?: number;
  reviews?: number;
  image?: string; // Primary image
  brand?: string;
  features?: string[];
  isBestseller?: boolean;
  isNew?: boolean;
  freeShipping?: boolean;
  warranty?: string;
}

// Shop component compatible Product interface
export interface ShopProduct {
  id: string;
  name: string;
  sku: string;
  category: string;
  brand: string;
  price: number;
  mrp: number;
  discount?: number;
  rating: number;
  reviews: number;
  image?: string;
  images?: string[];
  inStock: boolean;
  stock: number; // Maps from API stockQuantity
  description: string;
  features: string[];
  specifications: { [key: string]: string };
  isBestseller?: boolean;
  isNew?: boolean;
  freeShipping?: boolean;
  warranty?: string;
}

export interface ProductFilters {
  category?: string;
  search?: string;
  minPrice?: number;
  maxPrice?: number;
  inStock?: boolean;
  page?: number;
  limit?: number;
}

export interface ProductsResponse {
  products: Product[];
  pagination: {
    page: number;
    limit: number;
    total: number;
    totalPages: number;
  };
}

/**
 * Fetch products with filters and pagination
 */
export async function fetchProducts(filters: ProductFilters = {}): Promise<ProductsResponse> {
  const queryParams = new URLSearchParams();
  
  if (filters.category && filters.category !== 'all') {
    queryParams.set('category', filters.category);
  }
  if (filters.search) {
    queryParams.set('search', filters.search);
  }
  if (filters.minPrice) {
    queryParams.set('minPrice', filters.minPrice.toString());
  }
  if (filters.maxPrice) {
    queryParams.set('maxPrice', filters.maxPrice.toString());
  }
  if (filters.inStock !== undefined) {
    queryParams.set('inStock', filters.inStock.toString());
  }
  if (filters.page) {
    queryParams.set('page', filters.page.toString());
  }
  if (filters.limit) {
    queryParams.set('limit', filters.limit.toString());
  }

  const response = await fetch(`/api/products?${queryParams}`);
  if (!response.ok) throw new Error('Failed to fetch products');
  return response.json();
}

/**
 * Fetch single product by ID
 */
export async function fetchProduct(id: string): Promise<Product> {
  const response = await fetch(`/api/products/${id}`);
  if (!response.ok) throw new Error('Failed to fetch product');
  const data = await response.json();
  return data.product;
}

/**
 * Create new product
 */
export async function createProduct(data: Partial<Product>): Promise<Product> {
  const response = await fetch('/api/products', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to create product');
  const result = await response.json();
  return result.product;
}

/**
 * Update product
 */
export async function updateProduct(id: string, data: Partial<Product>): Promise<Product> {
  const response = await fetch(`/api/products/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to update product');
  const result = await response.json();
  return result.product;
}

/**
 * Delete product
 */
export async function deleteProduct(id: string): Promise<void> {
  const response = await fetch(`/api/products/${id}`, {
    method: 'DELETE',
  });
  if (!response.ok) throw new Error('Failed to delete product');
}

/**
 * Get product categories
 */
export async function fetchCategories(): Promise<string[]> {
  const response = await fetch('/api/products/categories');
  if (!response.ok) {
    // Fallback to common categories if API doesn't exist
    return [
      'Sewing Machines',
      'Embroidery Machines', 
      'Threads',
      'Accessories',
      'Spare Parts'
    ];
  }
  const data = await response.json();
  return data.categories;
}

/**
 * Get product brands
 */
export async function fetchBrands(): Promise<string[]> {
  const response = await fetch('/api/products/brands');
  if (!response.ok) {
    // Fallback to common brands if API doesn't exist
    return [
      'Brother',
      'Singer', 
      'Usha',
      'Janome',
      'Madeira',
      'Schmetz',
      'LEO 7G'
    ];
  }
  const data = await response.json();
  return data.brands;
}

/**
 * Transform API product to match shop component expectations
 */
export function transformProduct(product: Product): ShopProduct {
  return {
    id: product.id,
    name: product.name,
    sku: product.sku || `SKU-${product.id}`,
    category: product.category,
    brand: extractBrandFromName(product.name),
    price: product.price,
    mrp: product.price * 1.2, // Estimate 20% markup
    discount: Math.floor(Math.random() * 30 + 5), // Random discount 5-35%
    rating: Math.round((4 + Math.random()) * 10) / 10, // Random rating 4-5
    reviews: Math.floor(Math.random() * 500 + 50), // Random reviews 50-550
    image: product.images?.[0] || '/images/placeholder-product.svg',
    images: product.images || [],
    inStock: product.inStock,
    stock: product.stockQuantity, // Map stockQuantity to stock
    description: product.description || '',
    features: extractFeaturesFromDescription(product.description),
    specifications: product.specifications || {},
    isBestseller: Math.random() > 0.7, // 30% chance
    isNew: isNewProduct(product.createdAt),
    freeShipping: product.price > 1000, // Free shipping over 1000
    warranty: estimateWarranty(product.category),
  };
}

/**
 * Helper function to extract brand from product name
 */
function extractBrandFromName(name: string): string {
  const brands = ['Brother', 'Singer', 'Usha', 'Janome', 'Madeira', 'Schmetz', 'LEO 7G'];
  const foundBrand = brands.find(brand => name.toLowerCase().includes(brand.toLowerCase()));
  return foundBrand || 'Generic';
}

/**
 * Helper function to extract features from description
 */
function extractFeaturesFromDescription(description?: string): string[] {
  if (!description) return [];
  
  // Simple feature extraction based on common patterns
  const features = [];
  if (description.includes('automatic')) features.push('Automatic Operation');
  if (description.includes('built-in')) features.push('Built-in Features');
  if (description.includes('LED') || description.includes('light')) features.push('LED Light');
  if (description.includes('computerized')) features.push('Computerized');
  if (description.includes('embroidery')) features.push('Embroidery Capable');
  
  return features.length > 0 ? features : ['High Quality', 'Durable', 'Professional Grade'];
}

/**
 * Helper function to check if product is new (created within last 30 days)
 */
function isNewProduct(createdAt: string): boolean {
  const created = new Date(createdAt);
  const now = new Date();
  const diffTime = Math.abs(now.getTime() - created.getTime());
  const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
  return diffDays <= 30;
}

/**
 * Helper function to estimate warranty based on category
 */
function estimateWarranty(category: string): string {
  const categoryWarranty: Record<string, string> = {
    'Sewing Machines': '2 Years',
    'Embroidery Machines': '3 Years',
    'Threads': '1 Year',
    'Accessories': '6 Months',
    'Spare Parts': '1 Year',
  };
  
  return categoryWarranty[category] || '1 Year';
}