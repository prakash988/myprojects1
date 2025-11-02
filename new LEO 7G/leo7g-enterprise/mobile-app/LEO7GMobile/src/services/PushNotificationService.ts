import * as Notifications from 'expo-notifications';
import * as Device from 'expo-device';
import { Platform } from 'react-native';
import AsyncStorage from '@react-native-async-storage/async-storage';

// Configure notification behavior
Notifications.setNotificationHandler({
  handleNotification: async () => ({
    shouldShowAlert: true,
    shouldPlaySound: true,
    shouldSetBadge: true,
    shouldShowBanner: true,
    shouldShowList: true,
  }),
});

export interface NotificationData {
  title: string;
  body: string;
  data?: any;
  categoryId?: string;
}

export class PushNotificationService {
  private static expoPushToken: string | null = null;

  /**
   * Initialize push notifications and request permissions
   */
  static async initialize(): Promise<string | null> {
    if (!Device.isDevice) {
      console.log('Push notifications only work on physical devices');
      return null;
    }

    try {
      // Request notification permissions
      const { status: existingStatus } = await Notifications.getPermissionsAsync();
      let finalStatus = existingStatus;

      if (existingStatus !== 'granted') {
        const { status } = await Notifications.requestPermissionsAsync();
        finalStatus = status;
      }

      if (finalStatus !== 'granted') {
        console.log('Push notification permission denied');
        return null;
      }

      // Get push token
      const token = await Notifications.getExpoPushTokenAsync({
        projectId: 'your-project-id', // Replace with your Expo project ID
      });

      this.expoPushToken = token.data;
      await this.saveTokenToStorage(token.data);

      // Configure Android notification channel
      if (Platform.OS === 'android') {
        await Notifications.setNotificationChannelAsync('default', {
          name: 'LEO7G Notifications',
          importance: Notifications.AndroidImportance.MAX,
          vibrationPattern: [0, 250, 250, 250],
          lightColor: '#FF231F7C',
        });

        // Create specific channels for different notification types
        await this.createNotificationChannels();
      }

      console.log('Push notifications initialized successfully');
      return token.data;
    } catch (error) {
      console.error('Error initializing push notifications:', error);
      return null;
    }
  }

  /**
   * Create notification channels for Android
   */
  private static async createNotificationChannels() {
    const channels = [
      {
        id: 'orders',
        name: 'Order Updates',
        description: 'Notifications about order status changes',
        importance: Notifications.AndroidImportance.HIGH,
      },
      {
        id: 'promotions',
        name: 'Promotions & Offers',
        description: 'Special offers and promotional notifications',
        importance: Notifications.AndroidImportance.DEFAULT,
      },
      {
        id: 'support',
        name: 'Customer Support',
        description: 'Support and service notifications',
        importance: Notifications.AndroidImportance.HIGH,
      },
      {
        id: 'general',
        name: 'General Updates',
        description: 'General app notifications',
        importance: Notifications.AndroidImportance.DEFAULT,
      },
    ];

    for (const channel of channels) {
      await Notifications.setNotificationChannelAsync(channel.id, {
        name: channel.name,
        description: channel.description,
        importance: channel.importance,
        vibrationPattern: [0, 250, 250, 250],
        lightColor: '#0066CC',
      });
    }
  }

  /**
   * Schedule a local notification
   */
  static async scheduleLocalNotification(
    notification: NotificationData,
    trigger?: Notifications.NotificationTriggerInput
  ): Promise<string | null> {
    try {
      const identifier = await Notifications.scheduleNotificationAsync({
        content: {
          title: notification.title,
          body: notification.body,
          data: notification.data || {},
          categoryIdentifier: notification.categoryId,
        },
        trigger: trigger || null, // null means immediate
      });

      return identifier;
    } catch (error) {
      console.error('Error scheduling local notification:', error);
      return null;
    }
  }

  /**
   * Send immediate local notification
   */
  static async sendLocalNotification(notification: NotificationData): Promise<void> {
    await this.scheduleLocalNotification(notification);
  }

  /**
   * Cancel a scheduled notification
   */
  static async cancelNotification(identifier: string): Promise<void> {
    await Notifications.cancelScheduledNotificationAsync(identifier);
  }

  /**
   * Cancel all scheduled notifications
   */
  static async cancelAllNotifications(): Promise<void> {
    await Notifications.cancelAllScheduledNotificationsAsync();
  }

  /**
   * Get the current push token
   */
  static getPushToken(): string | null {
    return this.expoPushToken;
  }

  /**
   * Save push token to local storage
   */
  private static async saveTokenToStorage(token: string): Promise<void> {
    try {
      await AsyncStorage.setItem('@push_token', token);
    } catch (error) {
      console.error('Error saving push token:', error);
    }
  }

  /**
   * Get saved push token from storage
   */
  static async getTokenFromStorage(): Promise<string | null> {
    try {
      return await AsyncStorage.getItem('@push_token');
    } catch (error) {
      console.error('Error getting push token:', error);
      return null;
    }
  }

  /**
   * Set up notification listeners
   */
  static setupNotificationListeners() {
    // Handle notification received while app is in foreground
    const foregroundSubscription = Notifications.addNotificationReceivedListener(
      (notification) => {
        console.log('Notification received in foreground:', notification);
        // You can handle foreground notifications here
      }
    );

    // Handle notification response (user tapped notification)
    const responseSubscription = Notifications.addNotificationResponseReceivedListener(
      (response) => {
        console.log('Notification response:', response);
        // Handle navigation or other actions based on notification data
        const data = response.notification.request.content.data;
        
        // Example: Navigate to specific screen based on notification type
        if (data.type === 'order') {
          // Navigate to order details
        } else if (data.type === 'promotion') {
          // Navigate to offers screen
        }
      }
    );

    return {
      foregroundSubscription,
      responseSubscription,
    };
  }

  /**
   * Remove notification listeners
   */
  static removeNotificationListeners(subscriptions: {
    foregroundSubscription: any;
    responseSubscription: any;
  }) {
    subscriptions.foregroundSubscription.remove();
    subscriptions.responseSubscription.remove();
  }

  /**
   * Send notification for order updates
   */
  static async sendOrderNotification(orderId: string, status: string): Promise<void> {
    const statusMessages = {
      confirmed: 'Your order has been confirmed!',
      shipped: 'Your order has been shipped!',
      delivered: 'Your order has been delivered!',
      cancelled: 'Your order has been cancelled.',
    };

    await this.sendLocalNotification({
      title: 'Order Update',
      body: statusMessages[status as keyof typeof statusMessages] || 'Order status updated',
      data: { 
        type: 'order', 
        orderId, 
        status 
      },
      categoryId: 'orders',
    });
  }

  /**
   * Send promotional notification
   */
  static async sendPromotionalNotification(title: string, message: string, data?: any): Promise<void> {
    await this.sendLocalNotification({
      title,
      body: message,
      data: { 
        type: 'promotion', 
        ...data 
      },
      categoryId: 'promotions',
    });
  }

  /**
   * Send support notification
   */
  static async sendSupportNotification(message: string, ticketId?: string): Promise<void> {
    await this.sendLocalNotification({
      title: 'Customer Support',
      body: message,
      data: { 
        type: 'support', 
        ticketId 
      },
      categoryId: 'support',
    });
  }
}

export default PushNotificationService;