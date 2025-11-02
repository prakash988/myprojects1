import * as LocalAuthentication from 'expo-local-authentication';
import { Alert, Platform } from 'react-native';
import AsyncStorage from '@react-native-async-storage/async-storage';

export interface BiometricAuthResult {
  success: boolean;
  error?: string;
  authType?: 'fingerprint' | 'face' | 'iris' | 'none';
}

export interface BiometricSettings {
  enabled: boolean;
  type: 'fingerprint' | 'face' | 'iris' | 'none';
  autoLogin: boolean;
  requireForPayments: boolean;
  requireForSensitiveData: boolean;
}

export class BiometricAuthService {
  private static readonly SETTINGS_KEY = '@biometric_settings';
  private static readonly AUTH_TOKEN_KEY = '@biometric_auth_token';

  /**
   * Check if biometric authentication is available on the device
   */
  static async isAvailable(): Promise<boolean> {
    try {
      const hasHardware = await LocalAuthentication.hasHardwareAsync();
      const isEnrolled = await LocalAuthentication.isEnrolledAsync();
      
      return hasHardware && isEnrolled;
    } catch (error) {
      console.error('Error checking biometric availability:', error);
      return false;
    }
  }

  /**
   * Get available biometric types
   */
  static async getAvailableTypes(): Promise<LocalAuthentication.AuthenticationType[]> {
    try {
      if (!(await this.isAvailable())) {
        return [];
      }

      return await LocalAuthentication.supportedAuthenticationTypesAsync();
    } catch (error) {
      console.error('Error getting available biometric types:', error);
      return [];
    }
  }

  /**
   * Get human-readable biometric type name
   */
  static getAuthTypeName(type: LocalAuthentication.AuthenticationType): string {
    switch (type) {
      case LocalAuthentication.AuthenticationType.FINGERPRINT:
        return 'Fingerprint';
      case LocalAuthentication.AuthenticationType.FACIAL_RECOGNITION:
        return 'Face Recognition';
      case LocalAuthentication.AuthenticationType.IRIS:
        return 'Iris Recognition';
      default:
        return 'Biometric';
    }
  }

  /**
   * Authenticate using biometrics
   */
  static async authenticate(
    promptMessage: string = 'Please authenticate to continue',
    cancelLabel: string = 'Cancel'
  ): Promise<BiometricAuthResult> {
    try {
      const isAvailable = await this.isAvailable();
      if (!isAvailable) {
        return {
          success: false,
          error: 'Biometric authentication is not available on this device',
          authType: 'none',
        };
      }

      const availableTypes = await this.getAvailableTypes();
      const primaryType = availableTypes[0];

      const result = await LocalAuthentication.authenticateAsync({
        promptMessage,
        cancelLabel,
        fallbackLabel: 'Use Passcode',
        disableDeviceFallback: false,
      });

      if (result.success) {
        return {
          success: true,
          authType: this.mapAuthType(primaryType),
        };
      } else {
        return {
          success: false,
          error: result.error || 'Authentication failed',
          authType: this.mapAuthType(primaryType),
        };
      }
    } catch (error) {
      console.error('Error during biometric authentication:', error);
      return {
        success: false,
        error: 'Authentication error occurred',
        authType: 'none',
      };
    }
  }

  /**
   * Map LocalAuthentication type to our custom type
   */
  private static mapAuthType(type: LocalAuthentication.AuthenticationType): 'fingerprint' | 'face' | 'iris' | 'none' {
    switch (type) {
      case LocalAuthentication.AuthenticationType.FINGERPRINT:
        return 'fingerprint';
      case LocalAuthentication.AuthenticationType.FACIAL_RECOGNITION:
        return 'face';
      case LocalAuthentication.AuthenticationType.IRIS:
        return 'iris';
      default:
        return 'none';
    }
  }

  /**
   * Setup biometric authentication for the app
   */
  static async setupBiometricAuth(): Promise<boolean> {
    try {
      const isAvailable = await this.isAvailable();
      if (!isAvailable) {
        Alert.alert(
          'Biometric Authentication Unavailable',
          'Your device does not support biometric authentication or no biometrics are enrolled.',
          [{ text: 'OK' }]
        );
        return false;
      }

      const availableTypes = await this.getAvailableTypes();
      const typeNames = availableTypes.map(type => this.getAuthTypeName(type)).join(', ');

      return new Promise((resolve) => {
        Alert.alert(
          'Enable Biometric Authentication',
          `Would you like to enable ${typeNames} for quick and secure access to LEO7G Mobile?`,
          [
            {
              text: 'Not Now',
              style: 'cancel',
              onPress: () => resolve(false),
            },
            {
              text: 'Enable',
              onPress: async () => {
                const authResult = await this.authenticate(
                  'Please authenticate to enable biometric login',
                  'Cancel'
                );

                if (authResult.success) {
                  const settings: BiometricSettings = {
                    enabled: true,
                    type: authResult.authType || 'none',
                    autoLogin: true,
                    requireForPayments: true,
                    requireForSensitiveData: true,
                  };

                  const saved = await this.saveBiometricSettings(settings);
                  resolve(saved);
                } else {
                  Alert.alert('Setup Failed', authResult.error || 'Authentication failed');
                  resolve(false);
                }
              },
            },
          ]
        );
      });
    } catch (error) {
      console.error('Error setting up biometric auth:', error);
      return false;
    }
  }

  /**
   * Authenticate for login
   */
  static async authenticateForLogin(): Promise<BiometricAuthResult> {
    const settings = await this.getBiometricSettings();
    if (!settings.enabled) {
      return { success: false, error: 'Biometric authentication is disabled' };
    }

    return await this.authenticate(
      'Authenticate to sign in to LEO7G Mobile',
      'Use Password'
    );
  }

  /**
   * Authenticate for payments
   */
  static async authenticateForPayment(amount: number): Promise<BiometricAuthResult> {
    const settings = await this.getBiometricSettings();
    if (!settings.enabled || !settings.requireForPayments) {
      return { success: true }; // Skip if not required
    }

    return await this.authenticate(
      `Authenticate to confirm payment of ₹${amount.toLocaleString()}`,
      'Cancel Payment'
    );
  }

  /**
   * Authenticate for sensitive data access
   */
  static async authenticateForSensitiveData(dataType: string = 'sensitive data'): Promise<BiometricAuthResult> {
    const settings = await this.getBiometricSettings();
    if (!settings.enabled || !settings.requireForSensitiveData) {
      return { success: true }; // Skip if not required
    }

    return await this.authenticate(
      `Authenticate to access ${dataType}`,
      'Cancel'
    );
  }

  /**
   * Save biometric settings
   */
  static async saveBiometricSettings(settings: BiometricSettings): Promise<boolean> {
    try {
      await AsyncStorage.setItem(this.SETTINGS_KEY, JSON.stringify(settings));
      return true;
    } catch (error) {
      console.error('Error saving biometric settings:', error);
      return false;
    }
  }

  /**
   * Get biometric settings
   */
  static async getBiometricSettings(): Promise<BiometricSettings> {
    try {
      const settings = await AsyncStorage.getItem(this.SETTINGS_KEY);
      if (settings) {
        return JSON.parse(settings);
      }

      // Default settings
      return {
        enabled: false,
        type: 'none',
        autoLogin: false,
        requireForPayments: true,
        requireForSensitiveData: true,
      };
    } catch (error) {
      console.error('Error getting biometric settings:', error);
      return {
        enabled: false,
        type: 'none',
        autoLogin: false,
        requireForPayments: true,
        requireForSensitiveData: true,
      };
    }
  }

  /**
   * Disable biometric authentication
   */
  static async disableBiometricAuth(): Promise<boolean> {
    try {
      const settings = await this.getBiometricSettings();
      settings.enabled = false;
      settings.autoLogin = false;

      await this.saveBiometricSettings(settings);
      await AsyncStorage.removeItem(this.AUTH_TOKEN_KEY);
      return true;
    } catch (error) {
      console.error('Error disabling biometric auth:', error);
      return false;
    }
  }

  /**
   * Check if biometric authentication is enabled
   */
  static async isBiometricEnabled(): Promise<boolean> {
    const settings = await this.getBiometricSettings();
    return settings.enabled && (await this.isAvailable());
  }

  /**
   * Update biometric settings
   */
  static async updateBiometricSettings(updates: Partial<BiometricSettings>): Promise<boolean> {
    try {
      const currentSettings = await this.getBiometricSettings();
      const newSettings = { ...currentSettings, ...updates };
      
      return await this.saveBiometricSettings(newSettings);
    } catch (error) {
      console.error('Error updating biometric settings:', error);
      return false;
    }
  }

  /**
   * Get biometric capability info
   */
  static async getBiometricInfo(): Promise<{
    available: boolean;
    enrolled: boolean;
    types: string[];
    securityLevel: 'none' | 'biometric' | 'device_credential';
  }> {
    try {
      const hasHardware = await LocalAuthentication.hasHardwareAsync();
      const isEnrolled = await LocalAuthentication.isEnrolledAsync();
      const availableTypes = await this.getAvailableTypes();
      const securityLevel = await LocalAuthentication.getEnrolledLevelAsync();

      return {
        available: hasHardware && isEnrolled,
        enrolled: isEnrolled,
        types: availableTypes.map(type => this.getAuthTypeName(type)),
        securityLevel: this.mapSecurityLevel(securityLevel),
      };
    } catch (error) {
      console.error('Error getting biometric info:', error);
      return {
        available: false,
        enrolled: false,
        types: [],
        securityLevel: 'none',
      };
    }
  }

  /**
   * Map security level
   */
  private static mapSecurityLevel(level: LocalAuthentication.SecurityLevel): 'none' | 'biometric' | 'device_credential' {
    switch (level) {
      case LocalAuthentication.SecurityLevel.NONE:
        return 'none';
      case LocalAuthentication.SecurityLevel.SECRET:
      case LocalAuthentication.SecurityLevel.BIOMETRIC:
        return 'biometric';
      default:
        return 'device_credential';
    }
  }

  /**
   * Show biometric prompt for specific feature
   */
  static async promptForFeature(
    featureName: string,
    description: string,
    onSuccess: () => void,
    onCancel?: () => void
  ): Promise<void> {
    try {
      const isEnabled = await this.isBiometricEnabled();
      if (!isEnabled) {
        onSuccess(); // Skip if biometric is not enabled
        return;
      }

      const result = await this.authenticate(
        `${description}\n\nAuthenticate to continue with ${featureName}`,
        'Cancel'
      );

      if (result.success) {
        onSuccess();
      } else {
        if (onCancel) {
          onCancel();
        } else {
          Alert.alert('Authentication Failed', result.error || 'Please try again');
        }
      }
    } catch (error) {
      console.error('Error in biometric prompt:', error);
      if (onCancel) {
        onCancel();
      }
    }
  }

  /**
   * Reset biometric data
   */
  static async resetBiometricData(): Promise<boolean> {
    try {
      await AsyncStorage.removeItem(this.SETTINGS_KEY);
      await AsyncStorage.removeItem(this.AUTH_TOKEN_KEY);
      return true;
    } catch (error) {
      console.error('Error resetting biometric data:', error);
      return false;
    }
  }
}

export default BiometricAuthService;