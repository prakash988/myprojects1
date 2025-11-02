import React, { useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  Alert,
  TouchableOpacity,
  SafeAreaView,
  Image,
  Switch,
} from 'react-native';
import { Ionicons, MaterialIcons } from '@expo/vector-icons';
import { Colors } from '../../constants/Colors';
import { User } from '../../types/navigation';

interface ProfileMenuItem {
  id: string;
  title: string;
  subtitle?: string;
  icon: string;
  iconType: 'ionicons' | 'material';
  rightText?: string;
  hasSwitch?: boolean;
  switchValue?: boolean;
  onPress?: () => void;
  onSwitchChange?: (value: boolean) => void;
}

interface OrderSummary {
  total: number;
  delivered: number;
  pending: number;
  cancelled: number;
}

// Mock user data
const mockUser: User = {
  id: '1',
  name: 'John Doe',
  email: 'john.doe@example.com',
  role: 'CUSTOMER',
  company: 'LEO7G Enterprise',
  phone: '+91 98765 43210',
  avatar: undefined
};

const ProfileScreen: React.FC = () => {
  const [notificationsEnabled, setNotificationsEnabled] = useState(true);
  const [darkModeEnabled, setDarkModeEnabled] = useState(false);

  const userProfile = {
    name: 'John Doe',
    email: 'john.doe@example.com',
    phone: '+91 9876543210',
    avatar: 'https://via.placeholder.com/80x80?text=JD',
    memberSince: 'Member since Jan 2023',
    premiumMember: true,
  };

  const orderSummary: OrderSummary = {
    total: 24,
    delivered: 18,
    pending: 4,
    cancelled: 2,
  };

  const profileMenuItems: ProfileMenuItem[] = [
    {
      id: 'orders',
      title: 'Your Orders',
      subtitle: 'Track, return or buy things again',
      icon: 'bag-outline',
      iconType: 'ionicons',
      rightText: `${orderSummary.total}`,
      onPress: () => Alert.alert('Orders', 'Navigate to orders screen'),
    },
    {
      id: 'wishlist',
      title: 'Your Wishlist',
      subtitle: 'Your saved items',
      icon: 'heart-outline',
      iconType: 'ionicons',
      onPress: () => Alert.alert('Wishlist', 'Navigate to wishlist screen'),
    },
    {
      id: 'addresses',
      title: 'Your Addresses',
      subtitle: 'Edit addresses for orders and gifts',
      icon: 'location-outline',
      iconType: 'ionicons',
      onPress: () => Alert.alert('Addresses', 'Navigate to addresses screen'),
    },
    {
      id: 'payments',
      title: 'Payment Methods',
      subtitle: 'Manage your payment methods',
      icon: 'card-outline',
      iconType: 'ionicons',
      onPress: () => Alert.alert('Payment Methods', 'Navigate to payment methods screen'),
    },
    {
      id: 'notifications',
      title: 'Notifications',
      subtitle: 'Push notifications, emails & SMS',
      icon: 'notifications-outline',
      iconType: 'ionicons',
      hasSwitch: true,
      switchValue: notificationsEnabled,
      onSwitchChange: setNotificationsEnabled,
    },
    {
      id: 'darkmode',
      title: 'Dark Mode',
      subtitle: 'Change app appearance',
      icon: 'moon-outline',
      iconType: 'ionicons',
      hasSwitch: true,
      switchValue: darkModeEnabled,
      onSwitchChange: setDarkModeEnabled,
    },
    {
      id: 'language',
      title: 'Language',
      subtitle: 'English (India)',
      icon: 'language-outline',
      iconType: 'ionicons',
      onPress: () => Alert.alert('Language', 'Select language'),
    },
    {
      id: 'support',
      title: 'Customer Service',
      subtitle: 'Help & support',
      icon: 'headset-outline',
      iconType: 'ionicons',
      onPress: () => Alert.alert('Support', 'Navigate to support screen'),
    },
    {
      id: 'legal',
      title: 'Legal & Policies',
      subtitle: 'Terms, privacy policy & more',
      icon: 'document-text-outline',
      iconType: 'ionicons',
      onPress: () => Alert.alert('Legal', 'Navigate to legal screen'),
    },
    {
      id: 'about',
      title: 'About LEO7G',
      subtitle: 'Version 1.0.0',
      icon: 'information-circle-outline',
      iconType: 'ionicons',
      onPress: () => Alert.alert('About', 'App information'),
    },
  ];

  const handleLogout = () => {
    Alert.alert(
      'Sign Out',
      'Are you sure you want to sign out?',
      [
        {
          text: 'Cancel',
          style: 'cancel',
        },
        {
          text: 'Sign Out',
          style: 'destructive',
          onPress: () => {
            Alert.alert('Success', 'You have been signed out successfully');
          },
        },
      ]
    );
  };

  const renderIcon = (item: ProfileMenuItem) => {
    const IconComponent = item.iconType === 'material' ? MaterialIcons : Ionicons;
    return (
      <IconComponent
        name={item.icon as any}
        size={22}
        color={Colors.primary}
        style={styles.menuItemIcon}
      />
    );
  };

  return (
    <SafeAreaView style={styles.container}>
      {/* Header */}
      <View style={styles.header}>
        <Text style={styles.headerTitle}>Your Account</Text>
        <TouchableOpacity style={styles.settingsButton}>
          <Ionicons name="settings-outline" size={24} color={Colors.textPrimary} />
        </TouchableOpacity>
      </View>

      <ScrollView style={styles.content} showsVerticalScrollIndicator={false}>
        {/* User Profile Section */}
        <View style={styles.profileSection}>
          <View style={styles.profileHeader}>
            <Image source={{ uri: userProfile.avatar }} style={styles.avatar} />
            <View style={styles.profileInfo}>
              <View style={styles.nameContainer}>
                <Text style={styles.userName}>{userProfile.name}</Text>
                {userProfile.premiumMember && (
                  <View style={styles.premiumBadge}>
                    <Ionicons name="star" size={12} color={Colors.background} />
                    <Text style={styles.premiumText}>Prime</Text>
                  </View>
                )}
              </View>
              <Text style={styles.userEmail}>{userProfile.email}</Text>
              <Text style={styles.userPhone}>{userProfile.phone}</Text>
              <Text style={styles.memberSince}>{userProfile.memberSince}</Text>
            </View>
            <TouchableOpacity style={styles.editButton}>
              <Text style={styles.editButtonText}>Edit</Text>
            </TouchableOpacity>
          </View>
        </View>

        {/* Order Summary */}
        <View style={styles.orderSummarySection}>
          <Text style={styles.sectionTitle}>Your Orders</Text>
          <View style={styles.orderSummaryGrid}>
            <TouchableOpacity style={styles.orderSummaryItem}>
              <Text style={styles.orderSummaryNumber}>{orderSummary.total}</Text>
              <Text style={styles.orderSummaryLabel}>Total Orders</Text>
            </TouchableOpacity>
            <TouchableOpacity style={styles.orderSummaryItem}>
              <Text style={[styles.orderSummaryNumber, { color: Colors.success }]}>
                {orderSummary.delivered}
              </Text>
              <Text style={styles.orderSummaryLabel}>Delivered</Text>
            </TouchableOpacity>
            <TouchableOpacity style={styles.orderSummaryItem}>
              <Text style={[styles.orderSummaryNumber, { color: Colors.warning }]}>
                {orderSummary.pending}
              </Text>
              <Text style={styles.orderSummaryLabel}>Pending</Text>
            </TouchableOpacity>
            <TouchableOpacity style={styles.orderSummaryItem}>
              <Text style={[styles.orderSummaryNumber, { color: Colors.error }]}>
                {orderSummary.cancelled}
              </Text>
              <Text style={styles.orderSummaryLabel}>Cancelled</Text>
            </TouchableOpacity>
          </View>
        </View>

        {/* Quick Actions */}
        <View style={styles.quickActionsSection}>
          <Text style={styles.sectionTitle}>Quick Actions</Text>
          <View style={styles.quickActionsGrid}>
            <TouchableOpacity style={styles.quickActionItem}>
              <View style={styles.quickActionIcon}>
                <Ionicons name="repeat-outline" size={24} color={Colors.primary} />
              </View>
              <Text style={styles.quickActionText}>Reorder</Text>
            </TouchableOpacity>
            <TouchableOpacity style={styles.quickActionItem}>
              <View style={styles.quickActionIcon}>
                <Ionicons name="eye-outline" size={24} color={Colors.primary} />
              </View>
              <Text style={styles.quickActionText}>Recently Viewed</Text>
            </TouchableOpacity>
            <TouchableOpacity style={styles.quickActionItem}>
              <View style={styles.quickActionIcon}>
                <Ionicons name="gift-outline" size={24} color={Colors.primary} />
              </View>
              <Text style={styles.quickActionText}>Gift Cards</Text>
            </TouchableOpacity>
            <TouchableOpacity style={styles.quickActionItem}>
              <View style={styles.quickActionIcon}>
                <Ionicons name="star-outline" size={24} color={Colors.primary} />
              </View>
              <Text style={styles.quickActionText}>Reviews</Text>
            </TouchableOpacity>
          </View>
        </View>

        {/* Menu Items */}
        <View style={styles.menuSection}>
          {profileMenuItems.map((item) => (
            <TouchableOpacity
              key={item.id}
              style={styles.menuItem}
              onPress={item.onPress}
              disabled={item.hasSwitch}
            >
              <View style={styles.menuItemLeft}>
                {renderIcon(item)}
                <View style={styles.menuItemText}>
                  <Text style={styles.menuItemTitle}>{item.title}</Text>
                  {item.subtitle && (
                    <Text style={styles.menuItemSubtitle}>{item.subtitle}</Text>
                  )}
                </View>
              </View>
              <View style={styles.menuItemRight}>
                {item.rightText && (
                  <Text style={styles.menuItemRightText}>{item.rightText}</Text>
                )}
                {item.hasSwitch ? (
                  <Switch
                    value={item.switchValue}
                    onValueChange={item.onSwitchChange}
                    trackColor={{ false: Colors.border, true: Colors.primary }}
                    thumbColor={Colors.background}
                  />
                ) : (
                  <Ionicons name="chevron-forward" size={18} color={Colors.textSecondary} />
                )}
              </View>
            </TouchableOpacity>
          ))}
        </View>

        {/* Sign Out Button */}
        <View style={styles.signOutSection}>
          <TouchableOpacity style={styles.signOutButton} onPress={handleLogout}>
            <Ionicons name="log-out-outline" size={20} color={Colors.error} />
            <Text style={styles.signOutText}>Sign Out</Text>
          </TouchableOpacity>
        </View>

        <View style={styles.bottomPadding} />
      </ScrollView>
    </SafeAreaView>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: Colors.backgroundGray,
  },
  header: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: 16,
    paddingVertical: 12,
    backgroundColor: Colors.background,
    borderBottomWidth: 1,
    borderBottomColor: Colors.border,
  },
  headerTitle: {
    fontSize: 18,
    fontWeight: '700',
    color: Colors.textPrimary,
  },
  settingsButton: {
    padding: 4,
  },
  content: {
    flex: 1,
  },
  profileSection: {
    backgroundColor: Colors.background,
    marginBottom: 8,
  },
  profileHeader: {
    flexDirection: 'row',
    alignItems: 'center',
    padding: 16,
  },
  avatar: {
    width: 80,
    height: 80,
    borderRadius: 40,
    backgroundColor: Colors.backgroundSecondary,
    marginRight: 16,
  },
  profileInfo: {
    flex: 1,
  },
  nameContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 4,
  },
  userName: {
    fontSize: 18,
    fontWeight: '700',
    color: Colors.textPrimary,
    marginRight: 8,
  },
  premiumBadge: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: Colors.primary,
    paddingHorizontal: 6,
    paddingVertical: 2,
    borderRadius: 4,
  },
  premiumText: {
    fontSize: 10,
    fontWeight: 'bold',
    color: Colors.background,
    marginLeft: 2,
  },
  userEmail: {
    fontSize: 14,
    color: Colors.textSecondary,
    marginBottom: 2,
  },
  userPhone: {
    fontSize: 14,
    color: Colors.textSecondary,
    marginBottom: 2,
  },
  memberSince: {
    fontSize: 12,
    color: Colors.textSecondary,
  },
  editButton: {
    paddingHorizontal: 16,
    paddingVertical: 8,
    borderWidth: 1,
    borderColor: Colors.primary,
    borderRadius: 6,
  },
  editButtonText: {
    color: Colors.primary,
    fontSize: 14,
    fontWeight: '600',
  },
  orderSummarySection: {
    backgroundColor: Colors.background,
    padding: 16,
    marginBottom: 8,
  },
  sectionTitle: {
    fontSize: 16,
    fontWeight: '700',
    color: Colors.textPrimary,
    marginBottom: 12,
  },
  orderSummaryGrid: {
    flexDirection: 'row',
    justifyContent: 'space-between',
  },
  orderSummaryItem: {
    alignItems: 'center',
    flex: 1,
    paddingVertical: 8,
  },
  orderSummaryNumber: {
    fontSize: 20,
    fontWeight: 'bold',
    color: Colors.textPrimary,
    marginBottom: 4,
  },
  orderSummaryLabel: {
    fontSize: 12,
    color: Colors.textSecondary,
    textAlign: 'center',
  },
  quickActionsSection: {
    backgroundColor: Colors.background,
    padding: 16,
    marginBottom: 8,
  },
  quickActionsGrid: {
    flexDirection: 'row',
    justifyContent: 'space-between',
  },
  quickActionItem: {
    alignItems: 'center',
    flex: 1,
    paddingVertical: 8,
  },
  quickActionIcon: {
    width: 48,
    height: 48,
    borderRadius: 24,
    backgroundColor: Colors.backgroundSecondary,
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: 8,
  },
  quickActionText: {
    fontSize: 12,
    color: Colors.textSecondary,
    textAlign: 'center',
  },
  menuSection: {
    backgroundColor: Colors.background,
    paddingVertical: 8,
  },
  menuItem: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: 16,
    paddingVertical: 12,
  },
  menuItemLeft: {
    flexDirection: 'row',
    alignItems: 'center',
    flex: 1,
  },
  menuItemIcon: {
    marginRight: 12,
  },
  menuItemText: {
    flex: 1,
  },
  menuItemTitle: {
    fontSize: 15,
    fontWeight: '500',
    color: Colors.textPrimary,
    marginBottom: 2,
  },
  menuItemSubtitle: {
    fontSize: 13,
    color: Colors.textSecondary,
  },
  menuItemRight: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  menuItemRightText: {
    fontSize: 14,
    color: Colors.textSecondary,
    marginRight: 8,
  },
  signOutSection: {
    backgroundColor: Colors.background,
    padding: 16,
    marginTop: 8,
  },
  signOutButton: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
    paddingVertical: 12,
    borderWidth: 1,
    borderColor: Colors.error,
    borderRadius: 8,
    backgroundColor: Colors.backgroundSecondary,
  },
  signOutText: {
    color: Colors.error,
    fontSize: 16,
    fontWeight: '600',
    marginLeft: 8,
  },
  bottomPadding: {
    height: 20,
  },
});

export default ProfileScreen;