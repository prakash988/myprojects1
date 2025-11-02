import React, { useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  Alert,
  TouchableOpacity,
} from 'react-native';
import {
  Card,
  Title,
  Paragraph,
  Button,
  TextInput,
  Avatar,
  List,
  Switch,
  Divider,
} from 'react-native-paper';
import { Ionicons } from '@expo/vector-icons';
import { User } from '../../types/navigation';

// Mock user data
const mockUser: User = {
  id: '1',
  name: 'Rajesh Kumar',
  email: 'rajesh.kumar@abctextiles.com',
  role: 'CUSTOMER',
  company: 'ABC Textiles Pvt Ltd',
  phone: '+91 98765 43210',
  avatar: undefined
};

const ProfileScreen: React.FC = () => {
  const [user, setUser] = useState<User>(mockUser);
  const [isEditing, setIsEditing] = useState(false);
  const [editedUser, setEditedUser] = useState<User>(mockUser);
  const [notifications, setNotifications] = useState({
    orderUpdates: true,
    promotions: false,
    newsletter: true,
    priceAlerts: false,
  });

  const handleSave = () => {
    setUser(editedUser);
    setIsEditing(false);
    Alert.alert('Success', 'Profile updated successfully');
  };

  const handleCancel = () => {
    setEditedUser(user);
    setIsEditing(false);
  };

  const handleLogout = () => {
    Alert.alert(
      'Logout',
      'Are you sure you want to logout?',
      [
        {
          text: 'Cancel',
          style: 'cancel',
        },
        {
          text: 'Logout',
          style: 'destructive',
          onPress: () => {
            // Navigate to login screen
            Alert.alert('Logged out', 'You have been logged out successfully');
          },
        },
      ]
    );
  };

  const handleDeleteAccount = () => {
    Alert.alert(
      'Delete Account',
      'Are you sure you want to delete your account? This action cannot be undone.',
      [
        {
          text: 'Cancel',
          style: 'cancel',
        },
        {
          text: 'Delete',
          style: 'destructive',
          onPress: () => {
            Alert.alert('Account Deleted', 'Your account has been deleted');
          },
        },
      ]
    );
  };

  const getRoleColor = (role: User['role']) => {
    switch (role) {
      case 'CEO':
        return '#8b5cf6';
      case 'ADMIN':
        return '#3b82f6';
      case 'EMPLOYEE':
        return '#10b981';
      case 'SUPPORT':
        return '#f59e0b';
      case 'CUSTOMER':
        return '#6b7280';
      default:
        return '#6b7280';
    }
  };

  const getInitials = (name: string) => {
    return name
      .split(' ')
      .map(n => n[0])
      .join('')
      .toUpperCase()
      .slice(0, 2);
  };

  return (
    <View style={styles.container}>
      <ScrollView style={styles.content}>
        {/* Profile Header */}
        <Card style={styles.profileCard}>
          <Card.Content style={styles.profileContent}>
            <View style={styles.avatarContainer}>
              <Avatar.Text
                size={80}
                label={getInitials(user.name)}
                style={[styles.avatar, { backgroundColor: getRoleColor(user.role) }]}
              />
              <TouchableOpacity style={styles.editAvatarButton}>
                <Ionicons name="camera" size={20} color="white" />
              </TouchableOpacity>
            </View>
            
            <View style={styles.userInfo}>
              <Title style={styles.userName}>{user.name}</Title>
              <Paragraph style={styles.userEmail}>{user.email}</Paragraph>
              <View style={styles.roleContainer}>
                <Text style={[styles.roleText, { color: getRoleColor(user.role) }]}>
                  {user.role}
                </Text>
              </View>
              {user.company && (
                <Text style={styles.companyText}>{user.company}</Text>
              )}
            </View>
          </Card.Content>
        </Card>

        {/* Edit Profile Section */}
        <Card style={styles.card}>
          <Card.Content>
            <View style={styles.sectionHeader}>
              <Title style={styles.sectionTitle}>Personal Information</Title>
              <Button
                mode={isEditing ? 'contained' : 'outlined'}
                onPress={() => setIsEditing(!isEditing)}
                compact
              >
                {isEditing ? 'Cancel' : 'Edit'}
              </Button>
            </View>

            {isEditing ? (
              <View style={styles.editForm}>
                <TextInput
                  label="Full Name"
                  value={editedUser.name}
                  onChangeText={(text) => setEditedUser({ ...editedUser, name: text })}
                  style={styles.input}
                />
                <TextInput
                  label="Email"
                  value={editedUser.email}
                  onChangeText={(text) => setEditedUser({ ...editedUser, email: text })}
                  keyboardType="email-address"
                  style={styles.input}
                />
                <TextInput
                  label="Phone"
                  value={editedUser.phone || ''}
                  onChangeText={(text) => setEditedUser({ ...editedUser, phone: text })}
                  keyboardType="phone-pad"
                  style={styles.input}
                />
                <TextInput
                  label="Company"
                  value={editedUser.company || ''}
                  onChangeText={(text) => setEditedUser({ ...editedUser, company: text })}
                  style={styles.input}
                />
                <View style={styles.editActions}>
                  <Button
                    mode="outlined"
                    onPress={handleCancel}
                    style={styles.actionButton}
                  >
                    Cancel
                  </Button>
                  <Button
                    mode="contained"
                    onPress={handleSave}
                    style={styles.actionButton}
                  >
                    Save Changes
                  </Button>
                </View>
              </View>
            ) : (
              <View style={styles.infoList}>
                <View style={styles.infoItem}>
                  <Text style={styles.infoLabel}>Full Name</Text>
                  <Text style={styles.infoValue}>{user.name}</Text>
                </View>
                <View style={styles.infoItem}>
                  <Text style={styles.infoLabel}>Email</Text>
                  <Text style={styles.infoValue}>{user.email}</Text>
                </View>
                <View style={styles.infoItem}>
                  <Text style={styles.infoLabel}>Phone</Text>
                  <Text style={styles.infoValue}>{user.phone || 'Not provided'}</Text>
                </View>
                <View style={styles.infoItem}>
                  <Text style={styles.infoLabel}>Company</Text>
                  <Text style={styles.infoValue}>{user.company || 'Not provided'}</Text>
                </View>
                <View style={styles.infoItem}>
                  <Text style={styles.infoLabel}>Role</Text>
                  <Text style={[styles.infoValue, { color: getRoleColor(user.role) }]}>
                    {user.role}
                  </Text>
                </View>
              </View>
            )}
          </Card.Content>
        </Card>

        {/* Notification Preferences */}
        <Card style={styles.card}>
          <Card.Content>
            <Title style={styles.sectionTitle}>Notification Preferences</Title>
            
            <View style={styles.notificationItem}>
              <View style={styles.notificationText}>
                <Text style={styles.notificationTitle}>Order Updates</Text>
                <Text style={styles.notificationSubtitle}>
                  Get notified about order status changes
                </Text>
              </View>
              <Switch
                value={notifications.orderUpdates}
                onValueChange={(value) =>
                  setNotifications({ ...notifications, orderUpdates: value })
                }
              />
            </View>

            <View style={styles.notificationItem}>
              <View style={styles.notificationText}>
                <Text style={styles.notificationTitle}>Promotions</Text>
                <Text style={styles.notificationSubtitle}>
                  Receive offers and promotional notifications
                </Text>
              </View>
              <Switch
                value={notifications.promotions}
                onValueChange={(value) =>
                  setNotifications({ ...notifications, promotions: value })
                }
              />
            </View>

            <View style={styles.notificationItem}>
              <View style={styles.notificationText}>
                <Text style={styles.notificationTitle}>Newsletter</Text>
                <Text style={styles.notificationSubtitle}>
                  Stay updated with our latest news
                </Text>
              </View>
              <Switch
                value={notifications.newsletter}
                onValueChange={(value) =>
                  setNotifications({ ...notifications, newsletter: value })
                }
              />
            </View>

            <View style={styles.notificationItem}>
              <View style={styles.notificationText}>
                <Text style={styles.notificationTitle}>Price Alerts</Text>
                <Text style={styles.notificationSubtitle}>
                  Get notified when prices drop on saved items
                </Text>
              </View>
              <Switch
                value={notifications.priceAlerts}
                onValueChange={(value) =>
                  setNotifications({ ...notifications, priceAlerts: value })
                }
              />
            </View>
          </Card.Content>
        </Card>

        {/* Account Actions */}
        <Card style={styles.card}>
          <Card.Content>
            <Title style={styles.sectionTitle}>Account Settings</Title>
            
            <List.Item
              title="Change Password"
              description="Update your account password"
              left={props => <List.Icon {...props} icon="lock" />}
              right={props => <List.Icon {...props} icon="chevron-right" />}
              onPress={() => Alert.alert('Change Password', 'This feature will be implemented')}
            />
            
            <Divider />
            
            <List.Item
              title="Privacy Settings"
              description="Manage your privacy preferences"
              left={props => <List.Icon {...props} icon="shield-account" />}
              right={props => <List.Icon {...props} icon="chevron-right" />}
              onPress={() => Alert.alert('Privacy Settings', 'This feature will be implemented')}
            />
            
            <Divider />
            
            <List.Item
              title="Download Data"
              description="Export your account data"
              left={props => <List.Icon {...props} icon="download" />}
              right={props => <List.Icon {...props} icon="chevron-right" />}
              onPress={() => Alert.alert('Download Data', 'This feature will be implemented')}
            />
          </Card.Content>
        </Card>

        {/* App Information */}
        <Card style={styles.card}>
          <Card.Content>
            <Title style={styles.sectionTitle}>App Information</Title>
            
            <View style={styles.infoItem}>
              <Text style={styles.infoLabel}>Version</Text>
              <Text style={styles.infoValue}>1.0.0</Text>
            </View>
            <View style={styles.infoItem}>
              <Text style={styles.infoLabel}>Build</Text>
              <Text style={styles.infoValue}>2024.10.13</Text>
            </View>
            <View style={styles.infoItem}>
              <Text style={styles.infoLabel}>Last Updated</Text>
              <Text style={styles.infoValue}>October 13, 2024</Text>
            </View>
          </Card.Content>
        </Card>

        {/* Danger Zone */}
        <Card style={[styles.card, styles.dangerCard]}>
          <Card.Content>
            <Title style={[styles.sectionTitle, styles.dangerTitle]}>
              Danger Zone
            </Title>
            
            <Button
              mode="outlined"
              onPress={handleLogout}
              style={[styles.dangerButton, styles.logoutButton]}
              textColor="#f59e0b"
              icon="logout"
            >
              Logout
            </Button>
            
            <Button
              mode="outlined"
              onPress={handleDeleteAccount}
              style={[styles.dangerButton, styles.deleteButton]}
              textColor="#ef4444"
              icon="delete"
            >
              Delete Account
            </Button>
          </Card.Content>
        </Card>

        <View style={styles.bottomPadding} />
      </ScrollView>
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#f8fafc',
  },
  content: {
    flex: 1,
    padding: 16,
  },
  profileCard: {
    marginBottom: 16,
    elevation: 2,
  },
  profileContent: {
    alignItems: 'center',
    paddingVertical: 20,
  },
  avatarContainer: {
    position: 'relative',
    marginBottom: 16,
  },
  avatar: {
    elevation: 2,
  },
  editAvatarButton: {
    position: 'absolute',
    bottom: 0,
    right: 0,
    backgroundColor: '#3b82f6',
    borderRadius: 16,
    width: 32,
    height: 32,
    alignItems: 'center',
    justifyContent: 'center',
    elevation: 4,
  },
  userInfo: {
    alignItems: 'center',
  },
  userName: {
    fontSize: 24,
    fontWeight: 'bold',
    color: '#1e293b',
    marginBottom: 4,
  },
  userEmail: {
    fontSize: 16,
    color: '#64748b',
    marginBottom: 8,
  },
  roleContainer: {
    backgroundColor: '#f1f5f9',
    paddingHorizontal: 12,
    paddingVertical: 4,
    borderRadius: 16,
    marginBottom: 4,
  },
  roleText: {
    fontSize: 12,
    fontWeight: 'bold',
    textTransform: 'uppercase',
  },
  companyText: {
    fontSize: 14,
    color: '#475569',
    fontStyle: 'italic',
  },
  card: {
    marginBottom: 16,
    elevation: 2,
  },
  sectionHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 16,
  },
  sectionTitle: {
    fontSize: 18,
    fontWeight: 'bold',
    color: '#1e293b',
  },
  editForm: {
    gap: 12,
  },
  input: {
    backgroundColor: 'white',
  },
  editActions: {
    flexDirection: 'row',
    gap: 12,
    marginTop: 16,
  },
  actionButton: {
    flex: 1,
  },
  infoList: {
    gap: 12,
  },
  infoItem: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingVertical: 8,
  },
  infoLabel: {
    fontSize: 14,
    color: '#64748b',
    fontWeight: '500',
    flex: 1,
  },
  infoValue: {
    fontSize: 14,
    color: '#1e293b',
    fontWeight: '400',
    flex: 2,
    textAlign: 'right',
  },
  notificationItem: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingVertical: 12,
  },
  notificationText: {
    flex: 1,
    marginRight: 16,
  },
  notificationTitle: {
    fontSize: 16,
    fontWeight: '500',
    color: '#1e293b',
    marginBottom: 2,
  },
  notificationSubtitle: {
    fontSize: 14,
    color: '#64748b',
  },
  dangerCard: {
    borderColor: '#fee2e2',
    borderWidth: 1,
  },
  dangerTitle: {
    color: '#dc2626',
  },
  dangerButton: {
    marginBottom: 12,
  },
  logoutButton: {
    borderColor: '#f59e0b',
  },
  deleteButton: {
    borderColor: '#ef4444',
  },
  bottomPadding: {
    height: 20,
  },
});

export default ProfileScreen;