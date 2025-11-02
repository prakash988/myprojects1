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
import { StackNavigationProp } from '@react-navigation/stack';
import { RootStackParamList } from '../types/navigation';
import { MobileServicesManager } from '../services';
import { Colors, CommonStyles } from '../constants/Colors';
import SearchBar from '../components/common/SearchBar';
import ProductCard from '../components/common/ProductCard';
import CustomButton from '../components/common/CustomButton';

type DashboardScreenNavigationProp = StackNavigationProp<RootStackParamList, 'Main'>;

interface Props {
  navigation: DashboardScreenNavigationProp;
}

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
    navigation.navigate('Search', { initialQuery: query });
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
        <RefreshControl 
          refreshing={refreshing} 
          onRefresh={onRefresh}
          colors={[Colors.primary]}
        />
      }
      showsVerticalScrollIndicator={false}
    >
      {/* Search Bar */}
      <SearchBar
        onSearch={handleSearch}
        onFocus={() => navigation.navigate('Search')}
        showFilter
        onFilterPress={() => Alert.alert('Filter', 'Filter options')}
      />

      {/* Carousel Banner */}
      <View style={styles.carouselContainer}>
        <FlatList
          data={carouselData}
          renderItem={renderCarouselItem}
          keyExtractor={(item) => item.id}
          horizontal
          pagingEnabled
          showsHorizontalScrollIndicator={false}
          onMomentumScrollEnd={(event) => {
            const index = Math.round(event.nativeEvent.contentOffset.x / width);
            setCurrentCarouselIndex(index);
          }}
        />
        <View style={styles.carouselIndicators}>
          {carouselData.map((_, index) => (
            <View
              key={index}
              style={[
                styles.indicator,
                {
                  backgroundColor:
                    index === currentCarouselIndex
                      ? Colors.primary
                      : Colors.backgroundGray,
                },
              ]}
            />
          ))}
        </View>
      </View>

      {/* Categories */}
      <View style={styles.categoriesContainer}>
        <Text style={styles.sectionTitle}>Shop by Category</Text>
        <FlatList
          data={categories}
          renderItem={renderCategoryItem}
          keyExtractor={(item) => item.id}
          horizontal
          showsHorizontalScrollIndicator={false}
          contentContainerStyle={styles.categoriesList}
        />
      </View>

      {/* Deal of the Day */}
      <View style={styles.dealContainer}>
        <View style={styles.sectionHeader}>
          <Text style={styles.sectionTitle}>Deal of the Day</Text>
          <TouchableOpacity>
            <Text style={styles.seeAllText}>See all</Text>
          </TouchableOpacity>
        </View>
        
        <View style={styles.dealCard}>
          <Image source={{ uri: dealOfTheDay.imageUrl }} style={styles.dealImage} />
          <View style={styles.dealContent}>
            <Text style={styles.dealTitle} numberOfLines={2}>
              {dealOfTheDay.title}
            </Text>
            <View style={styles.dealRating}>
              <Ionicons name="star" size={14} color={Colors.rating} />
              <Text style={styles.ratingText}>{dealOfTheDay.rating}</Text>
              <Text style={styles.ratingCount}>({dealOfTheDay.ratingCount})</Text>
            </View>
            <View style={styles.dealPriceContainer}>
              <Text style={styles.dealPrice}>₹{dealOfTheDay.price.toLocaleString()}</Text>
              <Text style={styles.dealOriginalPrice}>₹{dealOfTheDay.originalPrice?.toLocaleString()}</Text>
              <Text style={styles.dealDiscount}>{dealOfTheDay.discount}% off</Text>
            </View>
            <CustomButton
              title="Add to Cart"
              onPress={() => Alert.alert('Cart', 'Added to cart')}
              size="small"
              icon="bag-add"
              style={styles.dealButton}
            />
          </View>
        </View>
      </View>

      {/* Featured Products */}
      <View style={styles.featuredContainer}>
        <View style={styles.sectionHeader}>
          <Text style={styles.sectionTitle}>Featured Products</Text>
          <TouchableOpacity>
            <Text style={styles.seeAllText}>See all</Text>
          </TouchableOpacity>
        </View>
        
        <FlatList
          data={featuredProducts}
          renderItem={({ item }) => (
            <ProductCard
              {...item}
              onPress={() => Alert.alert('Product', `Selected: ${item.title}`)}
              onWishlistPress={() => Alert.alert('Wishlist', 'Wishlist action')}
              onAddToCart={() => Alert.alert('Cart', 'Added to cart')}
              style={styles.featuredProductCard}
            />
          )}
          keyExtractor={(item) => item.id}
          horizontal
          showsHorizontalScrollIndicator={false}
          contentContainerStyle={styles.featuredProductsList}
        />
      </View>

      {/* Bottom Spacer */}
      <View style={styles.bottomSpacer} />
    </ScrollView>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: Colors.backgroundSecondary,
  },
  
  // Carousel Styles
  carouselContainer: {
    marginVertical: 16,
  },
  carouselItem: {
    width: width - 32,
    height: 180,
    marginHorizontal: 16,
    borderRadius: 12,
    overflow: 'hidden',
    ...CommonStyles.cardShadow,
  },
  carouselImage: {
    width: '100%',
    height: '100%',
    resizeMode: 'cover',
  },
  carouselOverlay: {
    position: 'absolute',
    bottom: 0,
    left: 0,
    right: 0,
    backgroundColor: 'rgba(0,0,0,0.4)',
    padding: 16,
  },
  carouselTitle: {
    color: Colors.textWhite,
    fontSize: 18,
    fontWeight: 'bold',
    marginBottom: 4,
  },
  carouselSubtitle: {
    color: Colors.textWhite,
    fontSize: 14,
    opacity: 0.9,
  },
  carouselIndicators: {
    flexDirection: 'row',
    justifyContent: 'center',
    marginTop: 12,
  },
  indicator: {
    width: 8,
    height: 8,
    borderRadius: 4,
    marginHorizontal: 4,
  },
  
  // Categories Styles
  categoriesContainer: {
    marginVertical: 16,
  },
  sectionTitle: {
    fontSize: 18,
    fontWeight: 'bold',
    color: Colors.textPrimary,
    marginHorizontal: 16,
    marginBottom: 12,
  },
  categoriesList: {
    paddingHorizontal: 12,
  },
  categoryItem: {
    alignItems: 'center',
    justifyContent: 'center',
    padding: 16,
    marginHorizontal: 4,
    borderRadius: 12,
    width: 100,
    height: 100,
    ...CommonStyles.cardShadow,
  },
  categoryIconContainer: {
    width: 40,
    height: 40,
    borderRadius: 20,
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: 8,
  },
  categoryTitle: {
    fontSize: 12,
    fontWeight: '600',
    color: Colors.textPrimary,
    textAlign: 'center',
    lineHeight: 14,
  },
  
  // Deal Styles
  dealContainer: {
    marginVertical: 16,
    paddingHorizontal: 16,
  },
  sectionHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 12,
  },
  seeAllText: {
    color: Colors.secondary,
    fontSize: 14,
    fontWeight: '600',
  },
  dealCard: {
    backgroundColor: Colors.background,
    borderRadius: 12,
    padding: 16,
    flexDirection: 'row',
    ...CommonStyles.cardShadow,
  },
  dealImage: {
    width: 120,
    height: 120,
    borderRadius: 8,
    backgroundColor: Colors.backgroundGray,
  },
  dealContent: {
    flex: 1,
    marginLeft: 16,
  },
  dealTitle: {
    fontSize: 14,
    fontWeight: '600',
    color: Colors.textPrimary,
    marginBottom: 8,
    lineHeight: 18,
  },
  dealRating: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 8,
  },
  ratingText: {
    fontSize: 12,
    color: Colors.textPrimary,
    marginLeft: 4,
  },
  ratingCount: {
    fontSize: 12,
    color: Colors.textLight,
    marginLeft: 4,
  },
  dealPriceContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 12,
    flexWrap: 'wrap',
  },
  dealPrice: {
    fontSize: 16,
    fontWeight: 'bold',
    color: Colors.textPrimary,
    marginRight: 8,
  },
  dealOriginalPrice: {
    fontSize: 12,
    color: Colors.textLight,
    textDecorationLine: 'line-through',
    marginRight: 4,
  },
  dealDiscount: {
    fontSize: 12,
    color: Colors.error,
    fontWeight: '600',
  },
  dealButton: {
    alignSelf: 'flex-start',
  },
  
  // Featured Products Styles
  featuredContainer: {
    marginVertical: 16,
  },
  featuredProductsList: {
    paddingHorizontal: 12,
  },
  featuredProductCard: {
    width: 180,
    marginHorizontal: 4,
  },
  
  bottomSpacer: {
    height: 32,
  },
});

export default DashboardScreen;