import AsyncStorage from '@react-native-async-storage/async-storage';
import * as SecureStore from 'expo-secure-store';
import { Platform } from 'react-native';

export interface OfflineData {
  orders: any[];
  products: any[];
  cart: any[];
  userProfile: any;
  wishlist: any[];
  searchHistory: string[];
  recentlyViewed: any[];
  settings: any;
}

export interface SyncQueueItem {
  id: string;
  type: 'CREATE' | 'UPDATE' | 'DELETE';
  entity: string;
  data: any;
  timestamp: number;
  retryCount: number;
}

export class OfflineStorageService {
  private static readonly STORAGE_KEYS = {
    ORDERS: '@offline_orders',
    PRODUCTS: '@offline_products',
    CART: '@offline_cart',
    USER_PROFILE: '@offline_user_profile',
    WISHLIST: '@offline_wishlist',
    SEARCH_HISTORY: '@offline_search_history',
    RECENTLY_VIEWED: '@offline_recently_viewed',
    SETTINGS: '@offline_settings',
    SYNC_QUEUE: '@offline_sync_queue',
    LAST_SYNC: '@offline_last_sync',
    CACHED_IMAGES: '@cached_images',
  };

  private static readonly SECURE_KEYS = {
    AUTH_TOKEN: 'auth_token',
    REFRESH_TOKEN: 'refresh_token',
    USER_CREDENTIALS: 'user_credentials',
  };

  /**
   * Initialize offline storage
   */
  static async initialize(): Promise<void> {
    try {
      // Check if this is the first run
      const isFirstRun = await AsyncStorage.getItem('@first_run');
      if (!isFirstRun) {
        await this.setupDefaultData();
        await AsyncStorage.setItem('@first_run', 'false');
      }

      console.log('Offline storage initialized successfully');
    } catch (error) {
      console.error('Error initializing offline storage:', error);
    }
  }

  /**
   * Setup default data structure
   */
  private static async setupDefaultData(): Promise<void> {
    const defaultData: Partial<OfflineData> = {
      orders: [],
      products: [],
      cart: [],
      wishlist: [],
      searchHistory: [],
      recentlyViewed: [],
      settings: {
        notifications: true,
        darkMode: false,
        language: 'en',
        currency: 'INR',
      },
    };

    for (const [key, value] of Object.entries(defaultData)) {
      const storageKey = this.STORAGE_KEYS[key.toUpperCase() as keyof typeof this.STORAGE_KEYS];
      if (storageKey) {
        await AsyncStorage.setItem(storageKey, JSON.stringify(value));
      }
    }
  }

  /**
   * Generic method to store data
   */
  static async setData<T>(key: keyof OfflineData, data: T): Promise<boolean> {
    try {
      const storageKey = this.STORAGE_KEYS[key.toUpperCase() as keyof typeof this.STORAGE_KEYS];
      if (!storageKey) {
        console.error(`Invalid storage key: ${key}`);
        return false;
      }

      await AsyncStorage.setItem(storageKey, JSON.stringify(data));
      return true;
    } catch (error) {
      console.error(`Error storing data for key ${key}:`, error);
      return false;
    }
  }

  /**
   * Generic method to retrieve data
   */
  static async getData<T>(key: keyof OfflineData, defaultValue: T): Promise<T> {
    try {
      const storageKey = this.STORAGE_KEYS[key.toUpperCase() as keyof typeof this.STORAGE_KEYS];
      if (!storageKey) {
        console.error(`Invalid storage key: ${key}`);
        return defaultValue;
      }

      const data = await AsyncStorage.getItem(storageKey);
      return data ? JSON.parse(data) : defaultValue;
    } catch (error) {
      console.error(`Error retrieving data for key ${key}:`, error);
      return defaultValue;
    }
  }

  /**
   * Store sensitive data securely
   */
  static async setSecureData(key: keyof typeof OfflineStorageService.SECURE_KEYS, value: string): Promise<boolean> {
    try {
      if (Platform.OS === 'web') {
        // Fallback to AsyncStorage for web
        await AsyncStorage.setItem(`@secure_${key}`, value);
      } else {
        await SecureStore.setItemAsync(this.SECURE_KEYS[key], value);
      }
      return true;
    } catch (error) {
      console.error(`Error storing secure data for key ${key}:`, error);
      return false;
    }
  }

  /**
   * Retrieve sensitive data securely
   */
  static async getSecureData(key: keyof typeof OfflineStorageService.SECURE_KEYS): Promise<string | null> {
    try {
      if (Platform.OS === 'web') {
        // Fallback to AsyncStorage for web
        return await AsyncStorage.getItem(`@secure_${key}`);
      } else {
        return await SecureStore.getItemAsync(this.SECURE_KEYS[key]);
      }
    } catch (error) {
      console.error(`Error retrieving secure data for key ${key}:`, error);
      return null;
    }
  }

  /**
   * Delete secure data
   */
  static async deleteSecureData(key: keyof typeof OfflineStorageService.SECURE_KEYS): Promise<boolean> {
    try {
      if (Platform.OS === 'web') {
        await AsyncStorage.removeItem(`@secure_${key}`);
      } else {
        await SecureStore.deleteItemAsync(this.SECURE_KEYS[key]);
      }
      return true;
    } catch (error) {
      console.error(`Error deleting secure data for key ${key}:`, error);
      return false;
    }
  }

  /**
   * Cart management
   */
  static async addToCart(product: any): Promise<boolean> {
    try {
      const cart: Array<any> = await this.getData('cart', []);
      const existingIndex = cart.findIndex((item: any) => item.id === product.id);
      
      if (existingIndex >= 0) {
        cart[existingIndex].quantity += 1;
      } else {
        cart.push({ ...product, quantity: 1 });
      }
      
      await this.setData('cart', cart);
      await this.addToSyncQueue('UPDATE', 'cart', { action: 'add', product });
      return true;
    } catch (error) {
      console.error('Error adding to cart:', error);
      return false;
    }
  }  static async removeFromCart(productId: string): Promise<boolean> {
    try {
      const cart = await this.getData('cart', []);
      const updatedCart = cart.filter((item: any) => item.id !== productId);
      
      await this.setData('cart', updatedCart);
      await this.addToSyncQueue('UPDATE', 'cart', { action: 'remove', productId });
      return true;
    } catch (error) {
      console.error('Error removing from cart:', error);
      return false;
    }
  }

  static async updateCartQuantity(productId: string, quantity: number): Promise<boolean> {
    try {
      const cart: any[] = await this.getData('cart', []);
      const itemIndex = cart.findIndex((item: any) => item.id === productId);
      
      if (itemIndex >= 0) {
        if (quantity <= 0) {
          cart.splice(itemIndex, 1);
        } else {
          cart[itemIndex].quantity = quantity;
        }
        
        await this.setData('cart', cart);
        await this.addToSyncQueue('UPDATE', 'cart', { action: 'updateQuantity', productId, quantity });
        return true;
      }
      return false;
    } catch (error) {
      console.error('Error updating cart quantity:', error);
      return false;
    }
  }

  /**
   * Wishlist management
   */
  static async addToWishlist(product: any): Promise<boolean> {
    try {
      const wishlist: any[] = await this.getData('wishlist', []);
      const exists = wishlist.some((item: any) => item.id === product.id);
      
      if (!exists) {
        wishlist.push(product);
        await this.setData('wishlist', wishlist);
        await this.addToSyncQueue('UPDATE', 'wishlist', { action: 'add', product });
      }
      return true;
    } catch (error) {
      console.error('Error adding to wishlist:', error);
      return false;
    }
  }

  static async removeFromWishlist(productId: string): Promise<boolean> {
    try {
      const wishlist = await this.getData('wishlist', []);
      const updatedWishlist = wishlist.filter((item: any) => item.id !== productId);
      
      await this.setData('wishlist', updatedWishlist);
      await this.addToSyncQueue('UPDATE', 'wishlist', { action: 'remove', productId });
      return true;
    } catch (error) {
      console.error('Error removing from wishlist:', error);
      return false;
    }
  }

  /**
   * Search history management
   */
  static async addSearchTerm(term: string): Promise<boolean> {
    try {
      const history: string[] = await this.getData('searchHistory', []);
      const filteredHistory = history.filter((item: string) => item !== term);
      filteredHistory.unshift(term);
      
      // Keep only last 20 searches
      const updatedHistory = filteredHistory.slice(0, 20);
      
      await this.setData('searchHistory', updatedHistory);
      return true;
    } catch (error) {
      console.error('Error adding search term:', error);
      return false;
    }
  }

  static async clearSearchHistory(): Promise<boolean> {
    try {
      await this.setData('searchHistory', []);
      return true;
    } catch (error) {
      console.error('Error clearing search history:', error);
      return false;
    }
  }

  /**
   * Recently viewed products
   */
  static async addRecentlyViewed(product: any): Promise<boolean> {
    try {
      const recentlyViewed: any[] = await this.getData('recentlyViewed', []);
      const filtered = recentlyViewed.filter((item: any) => item.id !== product.id);
      filtered.unshift(product);
      
      // Keep only last 50 products
      const updated = filtered.slice(0, 50);
      
      await this.setData('recentlyViewed', updated);
      return true;
    } catch (error) {
      console.error('Error adding recently viewed:', error);
      return false;
    }
  }

  /**
   * Sync queue management
   */
  static async addToSyncQueue(type: SyncQueueItem['type'], entity: string, data: any): Promise<boolean> {
    try {
      const queue = await AsyncStorage.getItem(this.STORAGE_KEYS.SYNC_QUEUE);
      const syncQueue: SyncQueueItem[] = queue ? JSON.parse(queue) : [];
      
      const item: SyncQueueItem = {
        id: Date.now().toString(),
        type,
        entity,
        data,
        timestamp: Date.now(),
        retryCount: 0,
      };
      
      syncQueue.push(item);
      await AsyncStorage.setItem(this.STORAGE_KEYS.SYNC_QUEUE, JSON.stringify(syncQueue));
      return true;
    } catch (error) {
      console.error('Error adding to sync queue:', error);
      return false;
    }
  }

  static async getSyncQueue(): Promise<SyncQueueItem[]> {
    try {
      const queue = await AsyncStorage.getItem(this.STORAGE_KEYS.SYNC_QUEUE);
      return queue ? JSON.parse(queue) : [];
    } catch (error) {
      console.error('Error getting sync queue:', error);
      return [];
    }
  }

  static async clearSyncQueue(): Promise<boolean> {
    try {
      await AsyncStorage.setItem(this.STORAGE_KEYS.SYNC_QUEUE, JSON.stringify([]));
      return true;
    } catch (error) {
      console.error('Error clearing sync queue:', error);
      return false;
    }
  }

  /**
   * Get storage info
   */
  static async getStorageInfo(): Promise<{
    totalSize: number;
    keys: string[];
    estimatedSize: string;
  }> {
    try {
      const keys = await AsyncStorage.getAllKeys();
      let totalSize = 0;
      
      for (const key of keys) {
        const value = await AsyncStorage.getItem(key);
        if (value) {
          totalSize += value.length;
        }
      }
      
      const estimatedSize = totalSize < 1024 ? `${totalSize} B` :
                           totalSize < 1024 * 1024 ? `${(totalSize / 1024).toFixed(1)} KB` :
                           `${(totalSize / (1024 * 1024)).toFixed(1)} MB`;
      
      return {
        totalSize,
        keys: [...keys],
        estimatedSize,
      };
    } catch (error) {
      console.error('Error getting storage info:', error);
      return { totalSize: 0, keys: [], estimatedSize: '0 B' };
    }
  }

  /**
   * Clear all offline data
   */
  static async clearAllData(): Promise<boolean> {
    try {
      const keys = Object.values(this.STORAGE_KEYS);
      for (const key of keys) {
        await AsyncStorage.removeItem(key);
      }
      
      // Clear secure data
      for (const key of Object.keys(this.SECURE_KEYS) as Array<keyof typeof this.SECURE_KEYS>) {
        await this.deleteSecureData(key);
      }
      
      // Reinitialize with default data
      await this.setupDefaultData();
      return true;
    } catch (error) {
      console.error('Error clearing all data:', error);
      return false;
    }
  }

  /**
   * Export data for backup
   */
  static async exportData(): Promise<any> {
    try {
      const data: any = {};
      
      for (const [key, storageKey] of Object.entries(this.STORAGE_KEYS)) {
        const value = await AsyncStorage.getItem(storageKey);
        if (value) {
          data[key.toLowerCase()] = JSON.parse(value);
        }
      }
      
      return {
        ...data,
        exportDate: new Date().toISOString(),
        version: '1.0.0',
      };
    } catch (error) {
      console.error('Error exporting data:', error);
      return null;
    }
  }

  /**
   * Import data from backup
   */
  static async importData(backupData: any): Promise<boolean> {
    try {
      for (const [key, value] of Object.entries(backupData)) {
        if (key === 'exportDate' || key === 'version') continue;
        
        const storageKey = this.STORAGE_KEYS[key.toUpperCase() as keyof typeof this.STORAGE_KEYS];
        if (storageKey) {
          await AsyncStorage.setItem(storageKey, JSON.stringify(value));
        }
      }
      
      return true;
    } catch (error) {
      console.error('Error importing data:', error);
      return false;
    }
  }
}

export default OfflineStorageService;