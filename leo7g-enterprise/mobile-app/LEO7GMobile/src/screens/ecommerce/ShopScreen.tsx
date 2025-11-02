import React, { useState, useEffect } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  RefreshControl,
  Image,
  Alert,
} from 'react-native';
import {
  Card,
  Title,
  Paragraph,
  Button,
  Searchbar,
  Chip,
  Badge,
  FAB,
  IconButton,
} from 'react-native-paper';
import { Ionicons } from '@expo/vector-icons';
import { Product, CartItem } from '../../types/navigation';

// Mock products data
const mockProducts: Product[] = [
  {
    id: '1',
    name: 'Brother XM2701 Lightweight Sewing Machine',
    sku: 'BR-XM2701',
    category: 'Sewing Machines',
    brand: 'Brother',
    price: 15999,
    mrp: 18999,
    discount: 16,
    rating: 4.5,
    reviews: 324,
    inStock: true,
    stock: 25,
    description: 'Professional lightweight sewing machine with 27 built-in stitches',
    features: ['27 Built-in Stitches', 'Automatic Needle Threader', 'Drop-in Bobbin System'],
    specifications: {
      'Weight': '5.5 kg',
      'Dimensions': '42 x 20 x 32 cm',
      'Warranty': '2 years',
    }
  },
  {
    id: '2',
    name: 'Singer Heavy Duty 4452 Sewing Machine',
    sku: 'SG-HD4452',
    category: 'Sewing Machines',
    brand: 'Singer',
    price: 12999,
    mrp: 15999,
    discount: 19,
    rating: 4.3,
    reviews: 198,
    inStock: true,
    stock: 5,
    description: 'Heavy duty sewing machine for professional use',
    features: ['Heavy Duty Metal Frame', '32 Built-in Stitches', 'High Speed Motor'],
    specifications: {
      'Weight': '7.2 kg',
      'Max Speed': '1100 SPM',
      'Warranty': '3 years',
    }
  },
  {
    id: '3',
    name: 'Brother PE770 Embroidery Machine',
    sku: 'BR-PE770',
    category: 'Embroidery Machines',
    brand: 'Brother',
    price: 89999,
    mrp: 99999,
    discount: 10,
    rating: 4.7,
    reviews: 89,
    inStock: true,
    stock: 12,
    description: 'Professional embroidery machine with built-in designs',
    features: ['Built-in Embroidery Designs', 'Large Embroidery Area', 'USB Connectivity'],
    specifications: {
      'Embroidery Area': '5" x 7"',
      'Built-in Designs': '136',
      'Warranty': '2 years',
    }
  },
  {
    id: '4',
    name: 'Madeira Rayon Thread Set',
    sku: 'MDR-RAYON-40',
    category: 'Threads',
    brand: 'Madeira',
    price: 2499,
    mrp: 2999,
    discount: 17,
    rating: 4.4,
    reviews: 67,
    inStock: true,
    stock: 156,
    description: 'High quality rayon embroidery thread set',
    features: ['40 Colors', 'High Quality Rayon', 'Machine Washable'],
    specifications: {
      'Colors': '40',
      'Length': '1000m each',
      'Weight': '40wt',
    }
  }
];

const categories = ['All', 'Sewing Machines', 'Embroidery Machines', 'Threads', 'Accessories'];

const ShopScreen: React.FC = () => {
  const [refreshing, setRefreshing] = useState(false);
  const [products, setProducts] = useState<Product[]>(mockProducts);
  const [filteredProducts, setFilteredProducts] = useState<Product[]>(mockProducts);
  const [searchQuery, setSearchQuery] = useState('');
  const [selectedCategory, setSelectedCategory] = useState('All');
  const [cart, setCart] = useState<CartItem[]>([]);
  const [wishlist, setWishlist] = useState<string[]>([]);

  useEffect(() => {
    filterProducts();
  }, [searchQuery, selectedCategory, products]);

  const filterProducts = () => {
    let filtered = products;

    if (selectedCategory !== 'All') {
      filtered = filtered.filter(product => product.category === selectedCategory);
    }

    if (searchQuery.trim()) {
      filtered = filtered.filter(product =>
        product.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
        product.brand.toLowerCase().includes(searchQuery.toLowerCase()) ||
        product.category.toLowerCase().includes(searchQuery.toLowerCase())
      );
    }

    setFilteredProducts(filtered);
  };

  const onRefresh = React.useCallback(() => {
    setRefreshing(true);
    setTimeout(() => {
      setRefreshing(false);
    }, 2000);
  }, []);

  const addToCart = (product: Product) => {
    const existingItem = cart.find(item => item.id === product.id);
    
    if (existingItem) {
      setCart(cart.map(item =>
        item.id === product.id
          ? { ...item, quantity: item.quantity + 1 }
          : item
      ));
    } else {
      const newItem: CartItem = {
        id: product.id,
        product,
        quantity: 1,
        selectedPrice: product.price,
        addedAt: new Date().toISOString(),
      };
      setCart([...cart, newItem]);
    }
    
    Alert.alert('Success', `${product.name} added to cart!`);
  };

  const toggleWishlist = (productId: string) => {
    if (wishlist.includes(productId)) {
      setWishlist(wishlist.filter(id => id !== productId));
      Alert.alert('Removed', 'Product removed from wishlist');
    } else {
      setWishlist([...wishlist, productId]);
      Alert.alert('Added', 'Product added to wishlist');
    }
  };

  const getCartQuantity = (productId: string): number => {
    const item = cart.find(item => item.id === productId);
    return item ? item.quantity : 0;
  };

  const renderStars = (rating: number) => {
    return Array(5).fill(0).map((_, i) => (
      <Ionicons
        key={i}
        name={i < rating ? 'star' : 'star-outline'}
        size={12}
        color="#fbbf24"
      />
    ));
  };

  return (
    <View style={styles.container}>
      {/* Search Bar */}
      <View style={styles.searchContainer}>
        <Searchbar
          placeholder="Search products..."
          onChangeText={setSearchQuery}
          value={searchQuery}
          style={styles.searchBar}
        />
      </View>

      {/* Category Filter */}
      <ScrollView
        horizontal
        showsHorizontalScrollIndicator={false}
        style={styles.categoryContainer}
      >
        {categories.map((category) => (
          <Chip
            key={category}
            mode={selectedCategory === category ? 'flat' : 'outlined'}
            selected={selectedCategory === category}
            onPress={() => setSelectedCategory(category)}
            style={styles.categoryChip}
          >
            {category}
          </Chip>
        ))}
      </ScrollView>

      {/* Products List */}
      <ScrollView
        style={styles.productsContainer}
        refreshControl={
          <RefreshControl refreshing={refreshing} onRefresh={onRefresh} />
        }
      >
        <Text style={styles.resultsText}>
          Showing {filteredProducts.length} products
        </Text>

        {filteredProducts.map((product) => (
          <Card key={product.id} style={styles.productCard}>
            <View style={styles.productContent}>
              {/* Product Image */}
              <View style={styles.imageContainer}>
                <View style={styles.imagePlaceholder}>
                  <Ionicons name="image" size={40} color="#94a3b8" />
                </View>
                {(product.discount && product.discount > 0) && (
                  <View style={styles.discountBadge}>
                    <Text style={{ color: 'white', fontSize: 10, fontWeight: 'bold' }}>
                      {product.discount}% OFF
                    </Text>
                  </View>
                )}
                <IconButton
                  icon={wishlist.includes(product.id) ? 'heart' : 'heart-outline'}
                  iconColor={wishlist.includes(product.id) ? '#ef4444' : '#94a3b8'}
                  size={20}
                  style={styles.wishlistButton}
                  onPress={() => toggleWishlist(product.id)}
                />
              </View>

              {/* Product Info */}
              <View style={styles.productInfo}>
                <Text style={styles.productName} numberOfLines={2}>
                  {product.name}
                </Text>
                <Text style={styles.brandName}>{product.brand}</Text>

                {/* Rating */}
                <View style={styles.ratingContainer}>
                  <View style={styles.stars}>
                    {renderStars(product.rating)}
                  </View>
                  <Text style={styles.reviewText}>({product.reviews})</Text>
                </View>

                {/* Price */}
                <View style={styles.priceContainer}>
                  <Text style={styles.price}>₹{product.price.toLocaleString()}</Text>
                  {(product.discount && product.discount > 0) && (
                    <Text style={styles.originalPrice}>
                      ₹{product.mrp.toLocaleString()}
                    </Text>
                  )}
                </View>

                {/* Stock Status */}
                <View style={styles.stockContainer}>
                  <Ionicons 
                    name={product.inStock ? 'checkmark-circle' : 'close-circle'} 
                    size={16} 
                    color={product.inStock ? '#10b981' : '#ef4444'} 
                  />
                  <Text style={[
                    styles.stockText,
                    { color: product.inStock ? '#10b981' : '#ef4444' }
                  ]}>
                    {product.inStock ? `In Stock (${product.stock})` : 'Out of Stock'}
                  </Text>
                </View>

                {/* Action Buttons */}
                <View style={styles.actionContainer}>
                  {getCartQuantity(product.id) > 0 ? (
                    <View style={styles.quantityContainer}>
                      <Button
                        mode="outlined"
                        compact
                        onPress={() => {
                          const item = cart.find(item => item.id === product.id);
                          if (item && item.quantity > 1) {
                            setCart(cart.map(cartItem =>
                              cartItem.id === product.id
                                ? { ...cartItem, quantity: cartItem.quantity - 1 }
                                : cartItem
                            ));
                          } else {
                            setCart(cart.filter(cartItem => cartItem.id !== product.id));
                          }
                        }}
                      >
                        -
                      </Button>
                      <Text style={styles.quantityText}>
                        {getCartQuantity(product.id)}
                      </Text>
                      <Button
                        mode="outlined"
                        compact
                        onPress={() => addToCart(product)}
                      >
                        +
                      </Button>
                    </View>
                  ) : (
                    <Button
                      mode="contained"
                      onPress={() => addToCart(product)}
                      disabled={!product.inStock}
                      style={styles.addToCartButton}
                    >
                      Add to Cart
                    </Button>
                  )}
                  <Button
                    mode="outlined"
                    onPress={() => Alert.alert('Buy Now', 'Redirecting to checkout...')}
                    disabled={!product.inStock}
                    style={styles.buyNowButton}
                  >
                    Buy Now
                  </Button>
                </View>
              </View>
            </View>
          </Card>
        ))}

        <View style={styles.bottomPadding} />
      </ScrollView>

      {/* Cart FAB */}
      {cart.length > 0 && (
        <FAB
          icon="cart"
          label={`Cart (${cart.reduce((sum, item) => sum + item.quantity, 0)})`}
          style={styles.fab}
          onPress={() => Alert.alert('Cart', 'Navigate to cart screen')}
        />
      )}
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#f8fafc',
  },
  searchContainer: {
    padding: 16,
    paddingBottom: 0,
  },
  searchBar: {
    elevation: 2,
  },
  categoryContainer: {
    paddingHorizontal: 16,
    paddingVertical: 12,
  },
  categoryChip: {
    marginRight: 8,
  },
  productsContainer: {
    flex: 1,
    paddingHorizontal: 16,
  },
  resultsText: {
    fontSize: 14,
    color: '#64748b',
    marginBottom: 12,
  },
  productCard: {
    marginBottom: 16,
    elevation: 2,
  },
  productContent: {
    flexDirection: 'row',
    padding: 16,
  },
  imageContainer: {
    position: 'relative',
    marginRight: 16,
  },
  imagePlaceholder: {
    width: 120,
    height: 120,
    backgroundColor: '#f1f5f9',
    borderRadius: 8,
    alignItems: 'center',
    justifyContent: 'center',
  },
  discountBadge: {
    position: 'absolute',
    top: 8,
    left: 8,
    backgroundColor: '#ef4444',
    paddingHorizontal: 6,
    paddingVertical: 2,
    borderRadius: 4,
  },
  wishlistButton: {
    position: 'absolute',
    top: 4,
    right: 4,
    margin: 0,
  },
  productInfo: {
    flex: 1,
  },
  productName: {
    fontSize: 16,
    fontWeight: 'bold',
    color: '#1e293b',
    marginBottom: 4,
  },
  brandName: {
    fontSize: 14,
    color: '#64748b',
    marginBottom: 8,
  },
  ratingContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 8,
  },
  stars: {
    flexDirection: 'row',
    marginRight: 8,
  },
  reviewText: {
    fontSize: 12,
    color: '#64748b',
  },
  priceContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 8,
  },
  price: {
    fontSize: 18,
    fontWeight: 'bold',
    color: '#1e293b',
    marginRight: 8,
  },
  originalPrice: {
    fontSize: 14,
    color: '#94a3b8',
    textDecorationLine: 'line-through',
  },
  stockContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 12,
  },
  stockText: {
    fontSize: 12,
    marginLeft: 4,
    fontWeight: '500',
  },
  actionContainer: {
    flexDirection: 'row',
    gap: 8,
  },
  quantityContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    flex: 1,
  },
  quantityText: {
    marginHorizontal: 12,
    fontSize: 16,
    fontWeight: 'bold',
  },
  addToCartButton: {
    flex: 1,
  },
  buyNowButton: {
    flex: 1,
  },
  fab: {
    position: 'absolute',
    margin: 16,
    right: 0,
    bottom: 0,
    backgroundColor: '#3b82f6',
  },
  bottomPadding: {
    height: 80,
  },
});

export default ShopScreen;