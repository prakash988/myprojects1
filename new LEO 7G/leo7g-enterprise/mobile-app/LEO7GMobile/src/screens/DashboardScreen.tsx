import React, { useEffect, useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  Alert,
  RefreshControl,
  Image,
  TouchableOpacity,
  FlatList,
  Dimensions,
} from 'react-native';
import { Ionicons } from '@expo/vector-icons';
import { MobileServicesManager } from '../services';
import { Colors, CommonStyles } from '../constants/Colors';
import SearchBar from '../components/common/SearchBar';
import ProductCard from '../components/common/ProductCard';
import CustomButton from '../components/common/CustomButton';

const { width } = Dimensions.get('window');

// Sample data inspired by Flutterzon
const carouselData = [
  {
    id: '1',
    image: 'https://via.placeholder.com/400x200/FF9900/FFFFFF?text=Industrial+Sewing+Sale',
    title: 'Industrial Sewing Machines',
    subtitle: 'Up to 40% OFF',
  },
  {
    id: '2', 
    image: 'https://via.placeholder.com/400x200/146EB4/FFFFFF?text=Overlock+Special',
    title: 'Overlock Machines',
    subtitle: 'Best Deals Available',
  },
  {
    id: '3',
    image: 'https://via.placeholder.com/400x200/067D3B/FFFFFF?text=Accessories+Hub',
    title: 'Sewing Accessories',
    subtitle: 'Complete Your Setup',
  },
];

const categories = [
  {
    id: '1',
    title: 'Industrial\nSewing',
    icon: 'construct',
    color: '#FF9900',
    bgColor: '#FFF3E6',
  },
  {
    id: '2',
    title: 'Overlock\nMachines',
    icon: 'settings',
    color: '#146EB4',
    bgColor: '#E6F2FF',
  },
  {
    id: '3',
    title: 'Cutting\nTools',
    icon: 'cut',
    color: '#067D3B',
    bgColor: '#E6F7ED',
  },
  {
    id: '4',
    title: 'Accessories',
    icon: 'extension-puzzle',
    color: '#D13313',
    bgColor: '#FFE6E6',
  },
];

const dealOfTheDay = {
  id: '1',
  title: 'JUKI DDL-8700-7 Industrial Sewing Machine',
  price: 65000,
  originalPrice: 85000,
  discount: 24,
  rating: 4.5,
  ratingCount: 128,
  imageUrl: 'https://via.placeholder.com/200x200/CCCCCC/000000?text=JUKI+Machine',
  isWishlisted: false,
};

const featuredProducts = [
  {
    id: '1',
    title: 'Brother Lock Machine Overlock',
    price: 18500,
    originalPrice: 22000,
    discount: 16,
    rating: 4.2,
    ratingCount: 87,
    imageUrl: 'https://via.placeholder.com/150x150/CCCCCC/000000?text=Brother',
    isWishlisted: false,
  },
  {
    id: '2',
    title: 'Singer Heavy Duty Commercial',
    price: 45000,
    originalPrice: 52000,
    discount: 13,
    rating: 4.7,
    ratingCount: 156,
    imageUrl: 'https://via.placeholder.com/150x150/CCCCCC/000000?text=Singer',
    isWishlisted: true,
  },
];

interface Props {
  navigation: any;
}

const DashboardScreen: React.FC<Props> = ({ navigation }) => {
  const [refreshing, setRefreshing] = useState(false);
  const [currentCarouselIndex, setCurrentCarouselIndex] = useState(0);

  const onRefresh = async () => {
    setRefreshing(true);
    // Simulate API call
    await new Promise(resolve => setTimeout(resolve, 1000));
    setRefreshing(false);
  };

  const handleSearch = (query: string) => {
    Alert.alert('Search', `Searching for: ${query}`);
  };

  const handleCategoryPress = (category: any) => {
    Alert.alert('Category', `Selected: ${category.title}`);
  };

  const renderCarouselItem = ({ item }: { item: any }) => (
    <TouchableOpacity style={styles.carouselItem} activeOpacity={0.8}>
      <Image source={{ uri: item.image }} style={styles.carouselImage} />
      <View style={styles.carouselOverlay}>
        <Text style={styles.carouselTitle}>{item.title}</Text>
        <Text style={styles.carouselSubtitle}>{item.subtitle}</Text>
      </View>
    </TouchableOpacity>
  );

  const renderCategoryItem = ({ item }: { item: any }) => (
    <TouchableOpacity
      style={[styles.categoryItem, { backgroundColor: item.bgColor }]}
      onPress={() => handleCategoryPress(item)}
      activeOpacity={0.8}
    >
      <View style={[styles.categoryIconContainer, { backgroundColor: item.color }]}>
        <Ionicons name={item.icon as any} size={24} color={Colors.textWhite} />
      </View>
      <Text style={styles.categoryTitle}>{item.title}</Text>
    </TouchableOpacity>
  );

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