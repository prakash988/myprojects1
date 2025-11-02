import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  RefreshControl,
  Dimensions,
} from 'react-native';
import {
  Card,
  Title,
  Paragraph,
  Button,
  Avatar,
  Badge,
  Chip,
  Surface,
} from 'react-native-paper';
import { LineChart, BarChart, PieChart } from 'react-native-chart-kit';
import { Ionicons } from '@expo/vector-icons';

const screenWidth = Dimensions.get('window').width;

// Mock data
const salesData = {
  labels: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun'],
  datasets: [
    {
      data: [45, 52, 48, 61, 57, 65],
      strokeWidth: 3,
    },
  ],
};

const categoryData = [
  {
    name: 'Sewing Machines',
    population: 45,
    color: '#3b82f6',
    legendFontColor: '#7F7F7F',
    legendFontSize: 12,
  },
  {
    name: 'Embroidery',
    population: 30,
    color: '#10b981',
    legendFontColor: '#7F7F7F',
    legendFontSize: 12,
  },
  {
    name: 'Threads',
    population: 15,
    color: '#f59e0b',
    legendFontColor: '#7F7F7F',
    legendFontSize: 12,
  },
  {
    name: 'Accessories',
    population: 10,
    color: '#ef4444',
    legendFontColor: '#7F7F7F',
    legendFontSize: 12,
  },
];

const DashboardScreen: React.FC = () => {
  const [refreshing, setRefreshing] = useState(false);
  const [userRole] = useState<'CEO' | 'ADMIN' | 'EMPLOYEE' | 'SUPPORT' | 'CUSTOMER'>('CUSTOMER');
  const [stats, setStats] = useState({
    totalOrders: 47,
    totalSpent: 1850000,
    activeTickets: 2,
    loyaltyPoints: 4200,
    monthlyRevenue: 1450000,
    activeCustomers: 2847,
    conversionRate: 79.2,
    pendingApprovals: 3,
  });

  const onRefresh = React.useCallback(() => {
    setRefreshing(true);
    // Simulate API call
    setTimeout(() => {
      setRefreshing(false);
    }, 2000);
  }, []);

  const renderRoleBasedStats = () => {
    switch (userRole) {
      case 'CEO':
        return (
          <View style={styles.statsGrid}>
            <StatCard
              title="Monthly Revenue"
              value={`₹${stats.monthlyRevenue.toLocaleString()}`}
              icon="trending-up"
              color="#10b981"
              subtitle="+12.5% from last month"
            />
            <StatCard
              title="Active Customers"
              value={stats.activeCustomers.toString()}
              icon="people"
              color="#3b82f6"
              subtitle="+8.2% this quarter"
            />
            <StatCard
              title="Conversion Rate"
              value={`${stats.conversionRate}%`}
              icon="target"
              color="#8b5cf6"
              subtitle="+2.1% improvement"
            />
            <StatCard
              title="Pending Approvals"
              value={stats.pendingApprovals.toString()}
              icon="alert-circle"
              color="#f59e0b"
              subtitle="Require attention"
            />
          </View>
        );
      
      case 'CUSTOMER':
      default:
        return (
          <View style={styles.statsGrid}>
            <StatCard
              title="Total Orders"
              value={stats.totalOrders.toString()}
              icon="receipt"
              color="#3b82f6"
              subtitle="Since 2020"
            />
            <StatCard
              title="Total Spent"
              value={`₹${stats.totalSpent.toLocaleString()}`}
              icon="card"
              color="#10b981"
              subtitle="VIP Customer"
            />
            <StatCard
              title="Support Tickets"
              value={stats.activeTickets.toString()}
              icon="help-circle"
              color="#f59e0b"
              subtitle="Active tickets"
            />
            <StatCard
              title="Loyalty Points"
              value={stats.loyaltyPoints.toLocaleString()}
              icon="star"
              color="#8b5cf6"
              subtitle={`≈ ₹${(stats.loyaltyPoints * 0.5).toLocaleString()}`}
            />
          </View>
        );
    }
  };

  return (
    <ScrollView
      style={styles.container}
      refreshControl={
        <RefreshControl refreshing={refreshing} onRefresh={onRefresh} />
      }
    >
      {/* Welcome Section */}
      <Card style={styles.welcomeCard}>
        <Card.Content>
          <View style={styles.welcomeHeader}>
            <View>
              <Title style={styles.welcomeTitle}>Welcome back!</Title>
              <Paragraph style={styles.welcomeSubtitle}>
                {userRole === 'CUSTOMER' ? 'ABC Textiles Pvt. Ltd.' : 'Admin Dashboard'}
              </Paragraph>
            </View>
            <Avatar.Icon size={60} icon="account" style={styles.avatar} />
          </View>
          
          {userRole === 'CUSTOMER' && (
            <View style={styles.statusRow}>
              <Chip icon="crown" style={styles.vipChip}>VIP Customer</Chip>
              <Badge style={styles.badge}>Level 5</Badge>
            </View>
          )}
        </Card.Content>
      </Card>

      {/* Statistics Cards */}
      {renderRoleBasedStats()}

      {/* Charts Section */}
      <Card style={styles.chartCard}>
        <Card.Content>
          <Title style={styles.chartTitle}>Sales Performance</Title>
          <LineChart
            data={salesData}
            width={screenWidth - 60}
            height={220}
            chartConfig={{
              backgroundColor: '#ffffff',
              backgroundGradientFrom: '#ffffff',
              backgroundGradientTo: '#ffffff',
              decimalPlaces: 0,
              color: (opacity = 1) => `rgba(59, 130, 246, ${opacity})`,
              labelColor: (opacity = 1) => `rgba(0, 0, 0, ${opacity})`,
              style: {
                borderRadius: 16,
              },
              propsForDots: {
                r: '6',
                strokeWidth: '2',
                stroke: '#3b82f6',
              },
            }}
            bezier
            style={styles.chart}
          />
        </Card.Content>
      </Card>

      {/* Category Distribution */}
      <Card style={styles.chartCard}>
        <Card.Content>
          <Title style={styles.chartTitle}>Product Categories</Title>
          <PieChart
            data={categoryData}
            width={screenWidth - 60}
            height={220}
            chartConfig={{
              color: (opacity = 1) => `rgba(0, 0, 0, ${opacity})`,
            }}
            accessor="population"
            backgroundColor="transparent"
            paddingLeft="15"
            absolute
            style={styles.chart}
          />
        </Card.Content>
      </Card>

      {/* Quick Actions */}
      <Card style={styles.actionsCard}>
        <Card.Content>
          <Title style={styles.sectionTitle}>Quick Actions</Title>
          <View style={styles.actionsGrid}>
            <ActionButton
              title="Browse Shop"
              icon="storefront"
              color="#3b82f6"
              onPress={() => {}}
            />
            <ActionButton
              title="Track Orders"
              icon="location"
              color="#10b981"
              onPress={() => {}}
            />
            <ActionButton
              title="Get Support"
              icon="help-circle"
              color="#f59e0b"
              onPress={() => {}}
            />
            <ActionButton
              title="Live Chat"
              icon="chatbubble"
              color="#8b5cf6"
              onPress={() => {}}
            />
          </View>
        </Card.Content>
      </Card>

      <View style={styles.bottomPadding} />
    </ScrollView>
  );
};

interface StatCardProps {
  title: string;
  value: string;
  icon: string;
  color: string;
  subtitle: string;
}

const StatCard: React.FC<StatCardProps> = ({ title, value, icon, color, subtitle }) => (
  <Surface style={styles.statCard}>
    <View style={styles.statHeader}>
      <View>
        <Text style={styles.statTitle}>{title}</Text>
        <Text style={[styles.statValue, { color }]}>{value}</Text>
      </View>
      <Ionicons name={icon as any} size={24} color={color} />
    </View>
    <Text style={styles.statSubtitle}>{subtitle}</Text>
  </Surface>
);

interface ActionButtonProps {
  title: string;
  icon: string;
  color: string;
  onPress: () => void;
}

const ActionButton: React.FC<ActionButtonProps> = ({ title, icon, color, onPress }) => (
  <Button
    mode="outlined"
    onPress={onPress}
    style={[styles.actionButton, { borderColor: color }]}
    labelStyle={{ color }}
    icon={icon}
  >
    {title}
  </Button>
);

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#f8fafc',
  },
  welcomeCard: {
    margin: 16,
    elevation: 2,
  },
  welcomeHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 16,
  },
  welcomeTitle: {
    fontSize: 24,
    fontWeight: 'bold',
    color: '#1e293b',
  },
  welcomeSubtitle: {
    color: '#64748b',
    fontSize: 16,
  },
  avatar: {
    backgroundColor: '#3b82f6',
  },
  statusRow: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 12,
  },
  vipChip: {
    backgroundColor: '#fef3c7',
  },
  badge: {
    backgroundColor: '#3b82f6',
  },
  statsGrid: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    paddingHorizontal: 16,
    gap: 12,
  },
  statCard: {
    flex: 1,
    minWidth: '45%',
    padding: 16,
    borderRadius: 12,
    elevation: 1,
    backgroundColor: '#ffffff',
  },
  statHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'flex-start',
    marginBottom: 8,
  },
  statTitle: {
    fontSize: 12,
    color: '#64748b',
    fontWeight: '500',
  },
  statValue: {
    fontSize: 20,
    fontWeight: 'bold',
    marginTop: 4,
  },
  statSubtitle: {
    fontSize: 11,
    color: '#94a3b8',
  },
  chartCard: {
    margin: 16,
    elevation: 2,
  },
  chartTitle: {
    marginBottom: 16,
    color: '#1e293b',
  },
  chart: {
    borderRadius: 16,
  },
  actionsCard: {
    margin: 16,
    elevation: 2,
  },
  sectionTitle: {
    marginBottom: 16,
    color: '#1e293b',
  },
  actionsGrid: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    gap: 12,
  },
  actionButton: {
    flex: 1,
    minWidth: '45%',
  },
  bottomPadding: {
    height: 20,
  },
});

export default DashboardScreen;