import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  FlatList,
  TouchableOpacity,
  TextInput,
  Modal,
  Alert,
  Dimensions,
} from 'react-native';
import { Ionicons } from '@expo/vector-icons';
import { StackNavigationProp } from '@react-navigation/stack';
import { RouteProp } from '@react-navigation/native';
import { RootStackParamList } from '../types/navigation';
import { Colors, CommonStyles } from '../constants/Colors';
import ProductCard from '../components/common/ProductCard';
import CustomButton from '../components/common/CustomButton';

type SearchScreenNavigationProp = StackNavigationProp<RootStackParamList, 'Search'>;
type SearchScreenRouteProp = RouteProp<RootStackParamList, 'Search'>;

interface Props {
  navigation: SearchScreenNavigationProp;
  route: SearchScreenRouteProp;
}

interface FilterState {
  category: string[];
  priceRange: { min: number; max: number };
  rating: number;
  brand: string[];
  sortBy: 'relevance' | 'price_low' | 'price_high' | 'rating' | 'newest';
}

const { width } = Dimensions.get('window');

// Sample data
const searchSuggestions = [
  'Industrial Sewing Machine',
  'Overlock Machine',
  'Brother Sewing',
  'JUKI Machine',
  'Cutting Tools',
  'Sewing Thread',
  'Machine Parts',
];

const categories = [
  'All Categories',
  'Industrial Sewing',
  'Overlock Machines',
  'Cutting Tools',
  'Accessories',
  'Parts & Repairs',
];

const brands = [
  'JUKI',
  'Brother',
  'Singer',
  'Janome',
  'Pfaff',
  'Bernina',
];

const sampleProducts = [
  {
    id: '1',
    title: 'JUKI DDL-8700-7 Industrial Sewing Machine',
    price: 65000,
    originalPrice: 85000,
    discount: 24,
    rating: 4.5,
    ratingCount: 128,
    imageUrl: 'https://via.placeholder.com/200x200/CCCCCC/000000?text=JUKI+Machine',
    isWishlisted: false,
    category: 'Industrial Sewing',
    brand: 'JUKI',
  },
  {
    id: '2',
    title: 'Brother Lock Machine Overlock',
    price: 18500,
    originalPrice: 22000,
    discount: 16,
    rating: 4.2,
    ratingCount: 87,
    imageUrl: 'https://via.placeholder.com/200x200/CCCCCC/000000?text=Brother',
    isWishlisted: false,
    category: 'Overlock Machines',
    brand: 'Brother',
  },
  {
    id: '3',
    title: 'Singer Heavy Duty Commercial',
    price: 45000,
    originalPrice: 52000,
    discount: 13,
    rating: 4.7,
    ratingCount: 156,
    imageUrl: 'https://via.placeholder.com/200x200/CCCCCC/000000?text=Singer',
    isWishlisted: true,
    category: 'Industrial Sewing',
    brand: 'Singer',
  },
  {
    id: '4',
    title: 'Professional Cutting Scissors Set',
    price: 2500,
    originalPrice: 3500,
    discount: 29,
    rating: 4.3,
    ratingCount: 45,
    imageUrl: 'https://via.placeholder.com/200x200/CCCCCC/000000?text=Scissors',
    isWishlisted: false,
    category: 'Cutting Tools',
    brand: 'Generic',
  },
];

const SearchScreen: React.FC<Props> = ({ navigation, route }) => {
  const [searchQuery, setSearchQuery] = useState(route?.params?.initialQuery || '');
  const [showSuggestions, setShowSuggestions] = useState(!route?.params?.initialQuery);
  const [showFilters, setShowFilters] = useState(false);
  const [filteredProducts, setFilteredProducts] = useState(sampleProducts);
  const [filters, setFilters] = useState<FilterState>({
    category: [],
    priceRange: { min: 0, max: 100000 },
    rating: 0,
    brand: [],
    sortBy: 'relevance',
  });

  useEffect(() => {
    applyFilters();
  }, [searchQuery, filters]);

  const applyFilters = () => {
    let filtered = sampleProducts.filter(product => {
      // Search query filter
      const matchesSearch = searchQuery === '' || 
        product.title.toLowerCase().includes(searchQuery.toLowerCase()) ||
        product.brand.toLowerCase().includes(searchQuery.toLowerCase()) ||
        product.category.toLowerCase().includes(searchQuery.toLowerCase());

      // Category filter
      const matchesCategory = filters.category.length === 0 || 
        filters.category.includes('All Categories') ||
        filters.category.includes(product.category);

      // Price range filter
      const matchesPrice = product.price >= filters.priceRange.min && 
        product.price <= filters.priceRange.max;

      // Rating filter
      const matchesRating = product.rating >= filters.rating;

      // Brand filter
      const matchesBrand = filters.brand.length === 0 || 
        filters.brand.includes(product.brand);

      return matchesSearch && matchesCategory && matchesPrice && matchesRating && matchesBrand;
    });

    // Apply sorting
    switch (filters.sortBy) {
      case 'price_low':
        filtered.sort((a, b) => a.price - b.price);
        break;
      case 'price_high':
        filtered.sort((a, b) => b.price - a.price);
        break;
      case 'rating':
        filtered.sort((a, b) => b.rating - a.rating);
        break;
      case 'newest':
        // Keep original order for newest
        break;
      default:
        // Relevance - keep original order
        break;
    }

    setFilteredProducts(filtered);
  };

  const handleSearch = (query: string) => {
    setSearchQuery(query);
    setShowSuggestions(false);
  };

  const handleSuggestionPress = (suggestion: string) => {
    setSearchQuery(suggestion);
    setShowSuggestions(false);
  };

  const toggleFilter = (filterType: keyof FilterState, value: any) => {
    setFilters(prev => {
      if (filterType === 'category' || filterType === 'brand') {
        const currentArray = prev[filterType] as string[];
        const newArray = currentArray.includes(value)
          ? currentArray.filter(item => item !== value)
          : [...currentArray, value];
        return { ...prev, [filterType]: newArray };
      }
      return { ...prev, [filterType]: value };
    });
  };

  const clearFilters = () => {
    setFilters({
      category: [],
      priceRange: { min: 0, max: 100000 },
      rating: 0,
      brand: [],
      sortBy: 'relevance',
    });
  };

  const renderFilterModal = () => (
    <Modal
      visible={showFilters}
      animationType="slide"
      presentationStyle="pageSheet"
    >
      <View style={styles.filterModal}>
        <View style={styles.filterHeader}>
          <TouchableOpacity onPress={() => setShowFilters(false)}>
            <Ionicons name="close" size={24} color={Colors.textPrimary} />
          </TouchableOpacity>
          <Text style={styles.filterTitle}>Filters</Text>
          <TouchableOpacity onPress={clearFilters}>
            <Text style={styles.clearFiltersText}>Clear All</Text>
          </TouchableOpacity>
        </View>

        <ScrollView style={styles.filterContent}>
          {/* Sort By */}
          <View style={styles.filterSection}>
            <Text style={styles.filterSectionTitle}>Sort By</Text>
            {[
              { key: 'relevance', label: 'Relevance' },
              { key: 'price_low', label: 'Price: Low to High' },
              { key: 'price_high', label: 'Price: High to Low' },
              { key: 'rating', label: 'Customer Rating' },
              { key: 'newest', label: 'Newest Arrivals' },
            ].map((sort) => (
              <TouchableOpacity
                key={sort.key}
                style={styles.filterOption}
                onPress={() => toggleFilter('sortBy', sort.key)}
              >
                <Text style={styles.filterOptionText}>{sort.label}</Text>
                <Ionicons
                  name={filters.sortBy === sort.key ? 'radio-button-on' : 'radio-button-off'}
                  size={20}
                  color={filters.sortBy === sort.key ? Colors.primary : Colors.textLight}
                />
              </TouchableOpacity>
            ))}
          </View>

          {/* Categories */}
          <View style={styles.filterSection}>
            <Text style={styles.filterSectionTitle}>Categories</Text>
            {categories.map((category) => (
              <TouchableOpacity
                key={category}
                style={styles.filterOption}
                onPress={() => toggleFilter('category', category)}
              >
                <Text style={styles.filterOptionText}>{category}</Text>
                <Ionicons
                  name={filters.category.includes(category) ? 'checkbox' : 'checkbox-outline'}
                  size={20}
                  color={filters.category.includes(category) ? Colors.primary : Colors.textLight}
                />
              </TouchableOpacity>
            ))}
          </View>

          {/* Brands */}
          <View style={styles.filterSection}>
            <Text style={styles.filterSectionTitle}>Brands</Text>
            {brands.map((brand) => (
              <TouchableOpacity
                key={brand}
                style={styles.filterOption}
                onPress={() => toggleFilter('brand', brand)}
              >
                <Text style={styles.filterOptionText}>{brand}</Text>
                <Ionicons
                  name={filters.brand.includes(brand) ? 'checkbox' : 'checkbox-outline'}
                  size={20}
                  color={filters.brand.includes(brand) ? Colors.primary : Colors.textLight}
                />
              </TouchableOpacity>
            ))}
          </View>

          {/* Rating */}
          <View style={styles.filterSection}>
            <Text style={styles.filterSectionTitle}>Minimum Rating</Text>
            {[4, 3, 2, 1].map((rating) => (
              <TouchableOpacity
                key={rating}
                style={styles.filterOption}
                onPress={() => toggleFilter('rating', rating)}
              >
                <View style={styles.ratingOption}>
                  <View style={styles.stars}>
                    {[...Array(5)].map((_, index) => (
                      <Ionicons
                        key={index}
                        name={index < rating ? 'star' : 'star-outline'}
                        size={16}
                        color={Colors.rating}
                      />
                    ))}
                  </View>
                  <Text style={styles.ratingText}>& up</Text>
                </View>
                <Ionicons
                  name={filters.rating === rating ? 'radio-button-on' : 'radio-button-off'}
                  size={20}
                  color={filters.rating === rating ? Colors.primary : Colors.textLight}
                />
              </TouchableOpacity>
            ))}
          </View>
        </ScrollView>

        <View style={styles.filterFooter}>
          <CustomButton
            title={`Apply Filters (${filteredProducts.length})`}
            onPress={() => setShowFilters(false)}
            style={styles.applyFiltersButton}
          />
        </View>
      </View>
    </Modal>
  );

  const renderProductItem = ({ item, index }: { item: any; index: number }) => (
    <View style={[styles.productItem, index % 2 === 0 ? styles.productLeft : styles.productRight]}>
      <ProductCard
        {...item}
        onPress={() => Alert.alert('Product', `Selected: ${item.title}`)}
        onWishlistPress={() => Alert.alert('Wishlist', 'Wishlist action')}
        onAddToCart={() => Alert.alert('Cart', 'Added to cart')}
        style={styles.productCard}
      />
    </View>
  );

  return (
    <View style={styles.container}>
      {/* Search Header */}
      <View style={styles.searchHeader}>
        <TouchableOpacity
          style={styles.backButton}
          onPress={() => navigation.goBack()}
        >
          <Ionicons name="arrow-back" size={24} color={Colors.textPrimary} />
        </TouchableOpacity>
        
        <View style={styles.searchInputContainer}>
          <TextInput
            style={styles.searchInput}
            placeholder="Search LEO7G products..."
            placeholderTextColor={Colors.textLight}
            value={searchQuery}
            onChangeText={setSearchQuery}
            onFocus={() => setShowSuggestions(true)}
            onSubmitEditing={() => handleSearch(searchQuery)}
            returnKeyType="search"
          />
          <TouchableOpacity
            style={styles.searchButton}
            onPress={() => handleSearch(searchQuery)}
          >
            <Ionicons name="search" size={20} color={Colors.textWhite} />
          </TouchableOpacity>
        </View>
      </View>

      {/* Search Suggestions */}
      {showSuggestions && searchQuery.length === 0 && (
        <View style={styles.suggestionsContainer}>
          <Text style={styles.suggestionsTitle}>Popular Searches</Text>
          {searchSuggestions.map((suggestion, index) => (
            <TouchableOpacity
              key={index}
              style={styles.suggestionItem}
              onPress={() => handleSuggestionPress(suggestion)}
            >
              <Ionicons name="search" size={16} color={Colors.textLight} />
              <Text style={styles.suggestionText}>{suggestion}</Text>
            </TouchableOpacity>
          ))}
        </View>
      )}

      {/* Results Header */}
      {!showSuggestions && (
        <View style={styles.resultsHeader}>
          <Text style={styles.resultsCount}>
            {filteredProducts.length} results{searchQuery ? ` for "${searchQuery}"` : ''}
          </Text>
          <TouchableOpacity
            style={styles.filterButton}
            onPress={() => setShowFilters(true)}
          >
            <Ionicons name="options" size={20} color={Colors.primary} />
            <Text style={styles.filterButtonText}>Filter</Text>
          </TouchableOpacity>
        </View>
      )}

      {/* Products Grid */}
      {!showSuggestions && (
        <FlatList
          data={filteredProducts}
          renderItem={renderProductItem}
          keyExtractor={(item) => item.id}
          numColumns={2}
          showsVerticalScrollIndicator={false}
          contentContainerStyle={styles.productsList}
          columnWrapperStyle={styles.productRow}
        />
      )}

      {/* Filter Modal */}
      {renderFilterModal()}
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: Colors.backgroundSecondary,
  },
  
  // Search Header
  searchHeader: {
    flexDirection: 'row',
    alignItems: 'center',
    padding: 16,
    backgroundColor: Colors.background,
    ...CommonStyles.cardShadow,
  },
  backButton: {
    marginRight: 12,
  },
  searchInputContainer: {
    flex: 1,
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: Colors.backgroundSecondary,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: Colors.borderLight,
  },
  searchInput: {
    flex: 1,
    paddingHorizontal: 12,
    paddingVertical: 12,
    fontSize: 16,
    color: Colors.textPrimary,
  },
  searchButton: {
    backgroundColor: Colors.primary,
    padding: 12,
    borderTopRightRadius: 8,
    borderBottomRightRadius: 8,
  },
  
  // Suggestions
  suggestionsContainer: {
    backgroundColor: Colors.background,
    paddingHorizontal: 16,
    paddingBottom: 16,
    ...CommonStyles.cardShadow,
  },
  suggestionsTitle: {
    fontSize: 16,
    fontWeight: '600',
    color: Colors.textPrimary,
    marginBottom: 12,
  },
  suggestionItem: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingVertical: 12,
    borderBottomWidth: 1,
    borderBottomColor: Colors.borderLight,
  },
  suggestionText: {
    marginLeft: 12,
    fontSize: 14,
    color: Colors.textPrimary,
  },
  
  // Results Header
  resultsHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingHorizontal: 16,
    paddingVertical: 12,
    backgroundColor: Colors.background,
    borderBottomWidth: 1,
    borderBottomColor: Colors.borderLight,
  },
  resultsCount: {
    fontSize: 14,
    color: Colors.textSecondary,
  },
  filterButton: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingHorizontal: 12,
    paddingVertical: 6,
    borderWidth: 1,
    borderColor: Colors.primary,
    borderRadius: 6,
  },
  filterButtonText: {
    marginLeft: 4,
    fontSize: 14,
    color: Colors.primary,
    fontWeight: '500',
  },
  
  // Products Grid
  productsList: {
    padding: 8,
  },
  productRow: {
    justifyContent: 'space-between',
  },
  productItem: {
    width: (width - 32) / 2,
    marginBottom: 8,
  },
  productLeft: {
    marginRight: 4,
  },
  productRight: {
    marginLeft: 4,
  },
  productCard: {
    margin: 0,
  },
  
  // Filter Modal
  filterModal: {
    flex: 1,
    backgroundColor: Colors.background,
  },
  filterHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    padding: 16,
    borderBottomWidth: 1,
    borderBottomColor: Colors.borderLight,
  },
  filterTitle: {
    fontSize: 18,
    fontWeight: 'bold',
    color: Colors.textPrimary,
  },
  clearFiltersText: {
    color: Colors.primary,
    fontSize: 14,
    fontWeight: '500',
  },
  filterContent: {
    flex: 1,
    padding: 16,
  },
  filterSection: {
    marginBottom: 24,
  },
  filterSectionTitle: {
    fontSize: 16,
    fontWeight: '600',
    color: Colors.textPrimary,
    marginBottom: 12,
  },
  filterOption: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingVertical: 12,
  },
  filterOptionText: {
    fontSize: 14,
    color: Colors.textPrimary,
  },
  ratingOption: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  stars: {
    flexDirection: 'row',
    marginRight: 8,
  },
  ratingText: {
    fontSize: 14,
    color: Colors.textPrimary,
  },
  filterFooter: {
    padding: 16,
    borderTopWidth: 1,
    borderTopColor: Colors.borderLight,
  },
  applyFiltersButton: {
    width: '100%',
  },
});

export default SearchScreen;