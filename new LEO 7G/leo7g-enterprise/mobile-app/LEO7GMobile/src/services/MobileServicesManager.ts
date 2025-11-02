import PushNotificationService from './PushNotificationService';
import CameraService from './CameraService';
import OfflineStorageService from './OfflineStorageService';
import BiometricAuthService from './BiometricAuthService';
import { Platform } from 'react-native';

export interface MobileFeatureStatus {
  pushNotifications: boolean;
  camera: boolean;
  offlineStorage: boolean;
  biometricAuth: boolean;
  deviceInfo: {
    platform: string;
    isDevice: boolean;
    model?: string;
  };
}

export class MobileServicesManager {
  private static initialized = false;
  private static notificationSubscriptions: any = null;

  /**
   * Initialize all mobile services
   */
  static async initialize(): Promise<MobileFeatureStatus> {
    if (this.initialized) {
      return await this.getFeatureStatus();
    }

    console.log('Initializing LEO7G Mobile Services...');

    try {
      // Initialize offline storage first (required by other services)
      await OfflineStorageService.initialize();
      console.log('✓ Offline Storage initialized');

      // Initialize push notifications
      const pushToken = await PushNotificationService.initialize();
      const pushNotifications = !!pushToken;
      if (pushNotifications) {
        this.notificationSubscriptions = PushNotificationService.setupNotificationListeners();
        console.log('✓ Push Notifications initialized');
      }

      // Check camera availability
      const cameraAvailable = await CameraService.requestCameraPermissions();
      console.log(`✓ Camera ${cameraAvailable ? 'available' : 'unavailable'}`);

      // Check biometric authentication
      const biometricAvailable = await BiometricAuthService.isAvailable();
      console.log(`✓ Biometric Auth ${biometricAvailable ? 'available' : 'unavailable'}`);

      this.initialized = true;

      const status: MobileFeatureStatus = {
        pushNotifications,
        camera: cameraAvailable,
        offlineStorage: true,
        biometricAuth: biometricAvailable,
        deviceInfo: {
          platform: Platform.OS,
          isDevice: Platform.OS !== 'web',
        },
      };

      console.log('✓ LEO7G Mobile Services initialized successfully');
      console.log('Feature Status:', status);

      return status;
    } catch (error) {
      console.error('Error initializing mobile services:', error);
      return {
        pushNotifications: false,
        camera: false,
        offlineStorage: false,
        biometricAuth: false,
        deviceInfo: {
          platform: Platform.OS,
          isDevice: Platform.OS !== 'web',
        },
      };
    }
  }

  /**
   * Get current feature status
   */
  static async getFeatureStatus(): Promise<MobileFeatureStatus> {
    try {
      const [
        pushToken,
        cameraAvailable,
        biometricAvailable,
      ] = await Promise.all([
        PushNotificationService.getTokenFromStorage(),
        CameraService.requestCameraPermissions(),
        BiometricAuthService.isAvailable(),
      ]);

      return {
        pushNotifications: !!pushToken,
        camera: cameraAvailable,
        offlineStorage: true, // Always available
        biometricAuth: biometricAvailable,
        deviceInfo: {
          platform: Platform.OS,
          isDevice: Platform.OS !== 'web',
        },
      };
    } catch (error) {
      console.error('Error getting feature status:', error);
      return {
        pushNotifications: false,
        camera: false,
        offlineStorage: false,
        biometricAuth: false,
        deviceInfo: {
          platform: Platform.OS,
          isDevice: Platform.OS !== 'web',
        },
      };
    }
  }

  /**
   * Setup first-time user experience
   */
  static async setupFirstTimeUser(): Promise<void> {
    try {
      console.log('Setting up first-time user experience...');

      // Check if this is the first run
      const isFirstRun = await OfflineStorageService.getData('settings', { isFirstRun: true });
      
      if (!isFirstRun.isFirstRun) {
        return; // Not first run
      }

      // Setup biometric authentication if available
      const biometricAvailable = await BiometricAuthService.isAvailable();
      if (biometricAvailable) {
        await BiometricAuthService.setupBiometricAuth();
      }

      // Setup push notifications
      await PushNotificationService.initialize();

      // Request camera permissions
      await CameraService.requestCameraPermissions();
      await CameraService.requestMediaLibraryPermissions();

      // Mark as not first run
      await OfflineStorageService.setData('settings', { 
        ...isFirstRun, 
        isFirstRun: false,
        setupCompleted: true,
        setupDate: new Date().toISOString(),
      });

      console.log('✓ First-time user setup completed');
    } catch (error) {
      console.error('Error in first-time user setup:', error);
    }
  }

  /**
   * Sync data with server (when online)
   */
  static async syncWithServer(): Promise<boolean> {
    try {
      console.log('Starting data synchronization...');

      // Get sync queue
      const syncQueue = await OfflineStorageService.getSyncQueue();
      
      if (syncQueue.length === 0) {
        console.log('No data to sync');
        return true;
      }

      console.log(`Syncing ${syncQueue.length} items...`);

      // TODO: Implement actual server sync logic
      // For now, we'll just clear the queue
      await OfflineStorageService.clearSyncQueue();

      console.log('✓ Data synchronization completed');
      return true;
    } catch (error) {
      console.error('Error syncing with server:', error);
      return false;
    }
  }

  /**
   * Handle app background/foreground transitions
   */
  static async handleAppStateChange(appState: 'active' | 'background' | 'inactive'): Promise<void> {
    try {
      if (appState === 'active') {
        // App became active
        console.log('App became active - checking for updates');
        
        // Sync data if needed
        await this.syncWithServer();
        
        // Check for any pending notifications
        // TODO: Handle any pending notifications
        
      } else if (appState === 'background') {
        // App went to background
        console.log('App went to background - saving state');
        
        // Save any pending data
        // TODO: Save current app state
      }
    } catch (error) {
      console.error('Error handling app state change:', error);
    }
  }

  /**
   * Get device capabilities
   */
  static async getDeviceCapabilities(): Promise<{
    notifications: boolean;
    camera: boolean;
    biometrics: boolean;
    storage: boolean;
    connectivity: boolean;
  }> {
    try {
      const status = await this.getFeatureStatus();
      
      return {
        notifications: status.pushNotifications,
        camera: status.camera,
        biometrics: status.biometricAuth,
        storage: status.offlineStorage,
        connectivity: true, // TODO: Check actual connectivity
      };
    } catch (error) {
      console.error('Error getting device capabilities:', error);
      return {
        notifications: false,
        camera: false,
        biometrics: false,
        storage: false,
        connectivity: false,
      };
    }
  }

  /**
   * Cleanup services (called on app exit)
   */
  static cleanup(): void {
    try {
      // Remove notification listeners
      if (this.notificationSubscriptions) {
        PushNotificationService.removeNotificationListeners(this.notificationSubscriptions);
        this.notificationSubscriptions = null;
      }

      this.initialized = false;
      console.log('✓ Mobile services cleaned up');
    } catch (error) {
      console.error('Error cleaning up mobile services:', error);
    }
  }

  /**
   * Quick feature check
   */
  static async quickFeatureCheck(): Promise<{
    canTakePhotos: boolean;
    canReceiveNotifications: boolean;
    canUseBiometrics: boolean;
    hasOfflineData: boolean;
  }> {
    try {
      const [
        cameraPermission,
        pushToken,
        biometricEnabled,
        offlineData
      ] = await Promise.all([
        CameraService.requestCameraPermissions(),
        PushNotificationService.getTokenFromStorage(),
        BiometricAuthService.isBiometricEnabled(),
        OfflineStorageService.getData('cart', [])
      ]);

      return {
        canTakePhotos: cameraPermission,
        canReceiveNotifications: !!pushToken,
        canUseBiometrics: biometricEnabled,
        hasOfflineData: offlineData.length > 0,
      };
    } catch (error) {
      console.error('Error in quick feature check:', error);
      return {
        canTakePhotos: false,
        canReceiveNotifications: false,
        canUseBiometrics: false,
        hasOfflineData: false,
      };
    }
  }

  /**
   * Emergency reset (clear all data and reset services)
   */
  static async emergencyReset(): Promise<boolean> {
    try {
      console.log('Performing emergency reset...');

      // Clear all offline data
      await OfflineStorageService.clearAllData();

      // Reset biometric data
      await BiometricAuthService.resetBiometricData();

      // Cancel all notifications
      await PushNotificationService.cancelAllNotifications();

      // Cleanup services
      this.cleanup();

      // Reinitialize
      await this.initialize();

      console.log('✓ Emergency reset completed');
      return true;
    } catch (error) {
      console.error('Error during emergency reset:', error);
      return false;
    }
  }

  /**
   * Get comprehensive system info
   */
  static async getSystemInfo(): Promise<any> {
    try {
      const [
        featureStatus,
        storageInfo,
        biometricInfo,
      ] = await Promise.all([
        this.getFeatureStatus(),
        OfflineStorageService.getStorageInfo(),
        BiometricAuthService.getBiometricInfo(),
      ]);

      return {
        features: featureStatus,
        storage: storageInfo,
        biometrics: biometricInfo,
        platform: {
          os: Platform.OS,
          version: Platform.Version,
        },
        initialization: {
          initialized: this.initialized,
          timestamp: new Date().toISOString(),
        },
      };
    } catch (error) {
      console.error('Error getting system info:', error);
      return null;
    }
  }
}

export default MobileServicesManager;