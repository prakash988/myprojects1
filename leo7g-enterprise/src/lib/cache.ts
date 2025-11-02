// Cache implementation for LEO7G Enterprise
// Using Next.js revalidation + in-memory cache for optimal performance

interface CacheConfig {
  ttl: number; // Time to live in seconds
  maxSize: number; // Maximum number of items
}

interface CacheItem<T> {
  data: T;
  timestamp: number;
  ttl: number;
}

class MemoryCache {
  private cache = new Map<string, CacheItem<any>>();
  private readonly maxSize: number;

  constructor(maxSize: number = 1000) {
    this.maxSize = maxSize;
  }

  set<T>(key: string, data: T, ttl: number = 300): void {
    // Remove oldest items if cache is full
    if (this.cache.size >= this.maxSize) {
      const oldestKey = this.cache.keys().next().value;
      if (oldestKey) {
        this.cache.delete(oldestKey);
      }
    }

    this.cache.set(key, {
      data,
      timestamp: Date.now(),
      ttl: ttl * 1000 // Convert to milliseconds
    });
  }

  get<T>(key: string): T | null {
    const item = this.cache.get(key);
    
    if (!item) {
      return null;
    }

    // Check if item has expired
    if (Date.now() - item.timestamp > item.ttl) {
      this.cache.delete(key);
      return null;
    }

    return item.data as T;
  }

  delete(key: string): boolean {
    return this.cache.delete(key);
  }

  clear(): void {
    this.cache.clear();
  }

  size(): number {
    return this.cache.size;
  }

  // Clean up expired items
  cleanup(): void {
    const now = Date.now();
    for (const [key, item] of this.cache.entries()) {
      if (now - item.timestamp > item.ttl) {
        this.cache.delete(key);
      }
    }
  }
}

// Global cache instance
const cache = new MemoryCache(1000);

// Cache keys
export const CACHE_KEYS = {
  PRODUCTS: 'products',
  CATEGORIES: 'categories',
  FEATURED_PRODUCTS: 'featured_products',
  PRODUCT_BY_ID: (id: string) => `product_${id}`,
  CATEGORY_BY_ID: (id: string) => `category_${id}`,
  USER_ORDERS: (userId: string) => `user_orders_${userId}`,
  LEADS_STATS: 'leads_stats',
  SUPPORT_STATS: 'support_stats',
  DASHBOARD_STATS: 'dashboard_stats',
} as const;

// Cache TTL configurations (in seconds)
export const CACHE_TTL = {
  SHORT: 60,      // 1 minute
  MEDIUM: 300,    // 5 minutes
  LONG: 1800,     // 30 minutes
  VERY_LONG: 3600 // 1 hour
} as const;

// Cache utility functions
export const CacheUtils = {
  // Get from cache with fallback
  async getOrSet<T>(
    key: string,
    fetchFn: () => Promise<T>,
    ttl: number = CACHE_TTL.MEDIUM
  ): Promise<T> {
    // Try to get from cache first
    const cached = cache.get<T>(key);
    if (cached !== null) {
      console.log(`Cache HIT: ${key}`);
      return cached;
    }

    console.log(`Cache MISS: ${key}`);
    // Fetch fresh data
    const data = await fetchFn();
    
    // Store in cache
    cache.set(key, data, ttl);
    
    return data;
  },

  // Invalidate cache
  invalidate(key: string): boolean {
    console.log(`Cache INVALIDATE: ${key}`);
    return cache.delete(key);
  },

  // Invalidate multiple keys
  invalidatePattern(pattern: string): void {
    const keys = Array.from(cache['cache'].keys());
    const matchingKeys = keys.filter(key => key.includes(pattern));
    
    matchingKeys.forEach(key => {
      cache.delete(key);
      console.log(`Cache INVALIDATE: ${key}`);
    });
  },

  // Clear all cache
  clearAll(): void {
    cache.clear();
    console.log('Cache CLEARED');
  },

  // Get cache statistics
  getStats(): {
    size: number;
    maxSize: number;
    hitRate?: number;
  } {
    return {
      size: cache.size(),
      maxSize: 1000
    };
  },

  // Cleanup expired items
  cleanup(): void {
    cache.cleanup();
  }
};

// Auto cleanup every 5 minutes
if (typeof window === 'undefined') {
  setInterval(() => {
    CacheUtils.cleanup();
  }, 5 * 60 * 1000);
}

// Next.js specific caching helpers
export const NextjsCache = {
  // Revalidate tags for ISR
  revalidateTags: async (tags: string[]): Promise<void> => {
    try {
      const { revalidateTag } = await import('next/cache');
      tags.forEach(tag => revalidateTag(tag));
      console.log(`Revalidated tags: ${tags.join(', ')}`);
    } catch (error) {
      console.error('Failed to revalidate tags:', error);
    }
  },

  // Revalidate paths for ISR
  revalidatePaths: async (paths: string[]): Promise<void> => {
    try {
      const { revalidatePath } = await import('next/cache');
      paths.forEach(path => revalidatePath(path));
      console.log(`Revalidated paths: ${paths.join(', ')}`);
    } catch (error) {
      console.error('Failed to revalidate paths:', error);
    }
  }
};

// Cache tags for ISR
export const CACHE_TAGS = {
  PRODUCTS: 'products',
  CATEGORIES: 'categories',
  ORDERS: 'orders',
  LEADS: 'leads',
  SUPPORT: 'support',
  USERS: 'users'
} as const;

// Commonly cached data with optimized fetch functions
export const CachedData = {
  // Get all products with caching
  getProducts: async () => {
    return CacheUtils.getOrSet(
      CACHE_KEYS.PRODUCTS,
      async () => {
        const { prisma } = await import('./prisma');
        return prisma.product.findMany({
          where: { isActive: true },
          include: {
            category: {
              select: { name: true }
            }
          },
          orderBy: [
            { featured: 'desc' },
            { createdAt: 'desc' }
          ]
        });
      },
      CACHE_TTL.MEDIUM
    );
  },

  // Get featured products
  getFeaturedProducts: async () => {
    return CacheUtils.getOrSet(
      CACHE_KEYS.FEATURED_PRODUCTS,
      async () => {
        const { prisma } = await import('./prisma');
        return prisma.product.findMany({
          where: { 
            isActive: true,
            featured: true
          },
          include: {
            category: {
              select: { name: true }
            }
          },
          take: 8,
          orderBy: { rating: 'desc' }
        });
      },
      CACHE_TTL.LONG
    );
  },

  // Get categories with product count
  getCategories: async () => {
    return CacheUtils.getOrSet(
      CACHE_KEYS.CATEGORIES,
      async () => {
        const { prisma } = await import('./prisma');
        return prisma.category.findMany({
          where: { isActive: true },
          include: {
            _count: {
              select: {
                products: {
                  where: { isActive: true }
                }
              }
            }
          },
          orderBy: { name: 'asc' }
        });
      },
      CACHE_TTL.LONG
    );
  },

  // Get dashboard stats
  getDashboardStats: async () => {
    return CacheUtils.getOrSet(
      CACHE_KEYS.DASHBOARD_STATS,
      async () => {
        const { prisma } = await import('./prisma');
        
        const [
          totalProducts,
          totalOrders,
          totalLeads,
          totalTickets,
          pendingOrders,
          newLeads
        ] = await Promise.all([
          prisma.product.count({ where: { isActive: true } }),
          prisma.order.count(),
          prisma.lead.count(),
          prisma.supportTicket.count(),
          prisma.order.count({ where: { status: 'PENDING' } }),
          prisma.lead.count({ where: { status: 'NEW' } })
        ]);

        return {
          totalProducts,
          totalOrders,
          totalLeads,
          totalTickets,
          pendingOrders,
          newLeads,
          timestamp: new Date().toISOString()
        };
      },
      CACHE_TTL.SHORT
    );
  }
};

export default CacheUtils;