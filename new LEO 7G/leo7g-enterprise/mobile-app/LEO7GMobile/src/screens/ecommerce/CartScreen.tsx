import React, { useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  Alert,
  Image,
  TouchableOpacity,
  SafeAreaView,
  Dimensions,
} from 'react-native';
import { Ionicons, MaterialIcons } from '@expo/vector-icons';
import { CartItem } from '../../types/navigation';
import { Colors } from '../../constants/Colors';
import CustomButton from '../../components/common/CustomButton';

// Mock cart data
const mockCartItems: CartItem[] = [
  {
    id: '1',
    product: {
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
      description: 'Professional sewing machine with automatic needle threader',
      features: [],
      specifications: {}
    },
    quantity: 2,
    selectedPrice: 15999,
    addedAt: '2024-10-13T14:30:00Z'
  },
  {
    id: '2',
    product: {
      id: '2',
      name: 'Singer Heavy Duty 4452',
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
      description: 'Heavy duty sewing machine for thick fabrics',
      features: [],
      specifications: {}
    },
    quantity: 1,
    selectedPrice: 12999,
    addedAt: '2024-10-13T15:45:00Z'
  },
  {
    id: '3',
    product: {
      id: '3',
      name: 'Overlock Thread Set (50 Colors)',
      sku: 'THR-OVL-50',
      category: 'Accessories',
      brand: 'Universal',
      price: 1299,
      mrp: 1899,
      discount: 32,
      rating: 4.2,
      reviews: 156,
      inStock: true,
      stock: 45,
      description: 'Premium quality overlock thread set',
      features: [],
      specifications: {}
    },
    quantity: 3,
    selectedPrice: 1299,
    addedAt: '2024-10-13T16:20:00Z'
  }
];

const { width } = Dimensions.get('window');

const CartScreen: React.FC = () => {
  const [cartItems, setCartItems] = useState<CartItem[]>(mockCartItems);

  const updateQuantity = (itemId: string, newQuantity: number) => {
    if (newQuantity <= 0) {
      removeItem(itemId);
      return;
    }

    setCartItems(items =>
      items.map(item =>
        item.id === itemId
          ? { ...item, quantity: newQuantity }
          : item
      )
    );
  };

  const removeItem = (itemId: string) => {
    Alert.alert(
      'Remove Item',
      'Are you sure you want to remove this item from your cart?',
      [
        {
          text: 'Cancel',
          style: 'cancel',
        },
        {
          text: 'Remove',
          style: 'destructive',
          onPress: () => {
            setCartItems(items => items.filter(item => item.id !== itemId));
          },
        },
      ]
    );
  };

  const clearCart = () => {
    Alert.alert(
      'Clear Cart',
      'Are you sure you want to remove all items from your cart?',
      [
        {
          text: 'Cancel',
          style: 'cancel',
        },
        {
          text: 'Clear All',
          style: 'destructive',
          onPress: () => {
            setCartItems([]);
          },
        },
      ]
    );
  };

  const moveToWishlist = (itemId: string) => {
    Alert.alert('Success', 'Item moved to wishlist');
    setCartItems(items => items.filter(item => item.id !== itemId));
  };

  const saveForLater = (itemId: string) => {
    Alert.alert('Success', 'Item saved for later');
    setCartItems(items => items.filter(item => item.id !== itemId));
  };

  // Calculate totals
  const subtotal = cartItems.reduce(
    (sum, item) => sum + (item.selectedPrice * item.quantity),
    0
  );
  const totalMrp = cartItems.reduce(
    (sum, item) => sum + (item.product.mrp * item.quantity),
    0
  );
  const totalDiscount = totalMrp - subtotal;
  const discountPercentage = totalMrp > 0 ? Math.round((totalDiscount / totalMrp) * 100) : 0;
  const tax = Math.round(subtotal * 0.18); // 18% GST
  const shipping = subtotal >= 50000 ? 0 : 500; // Free shipping above ₹50,000
  const total = subtotal + tax + shipping;

  const totalItems = cartItems.reduce((sum, item) => sum + item.quantity, 0);

  if (cartItems.length === 0) {
    return (
      <SafeAreaView style={styles.container}>
        <View style={styles.header}>
          <Text style={styles.headerTitle}>Shopping Cart</Text>
        </View>
        <View style={styles.emptyContainer}>
          <Ionicons name="cart-outline" size={80} color={Colors.textSecondary} />
          <Text style={styles.emptyTitle}>Your cart is empty</Text>
          <Text style={styles.emptySubtitle}>
            Add some products to get started
          </Text>
          <CustomButton
            title="Continue Shopping"
            onPress={() => {}}
            style={styles.shopButton}
            icon="storefront"
          />
        </View>
      </SafeAreaView>
    );
  }

  return (
    <SafeAreaView style={styles.container}>
      {/* Header */}
      <View style={styles.header}>
        <Text style={styles.headerTitle}>
          Shopping Cart ({totalItems})
        </Text>
        <TouchableOpacity onPress={clearCart} style={styles.clearButton}>
          <Text style={styles.clearButtonText}>Clear All</Text>
        </TouchableOpacity>
      </View>

      <ScrollView style={styles.content} showsVerticalScrollIndicator={false}>
        {/* Delivery Info */}
        <View style={styles.deliveryInfo}>
          <View style={styles.deliveryRow}>
            <Ionicons name="location-outline" size={18} color={Colors.primary} />
            <Text style={styles.deliveryText}>
              Deliver to: <Text style={styles.deliveryAddress}>Home - Mumbai 400001</Text>
            </Text>
            <TouchableOpacity>
              <Text style={styles.changeText}>Change</Text>
            </TouchableOpacity>
          </View>
        </View>

        {/* Cart Items */}
        {cartItems.map((item, index) => (
          <View key={item.id} style={styles.itemCard}>
            <View style={styles.itemContainer}>
              {/* Product Image */}
              <View style={styles.itemImageContainer}>
                <Image
                  source={{ uri: 'https://via.placeholder.com/80x80?text=Product' }}
                  style={styles.itemImage}
                  resizeMode="cover"
                />
              </View>

              {/* Product Details */}
              <View style={styles.itemDetails}>
                <View style={styles.itemHeader}>
                  <Text style={styles.itemName} numberOfLines={2}>
                    {item.product.name}
                  </Text>
                  <TouchableOpacity
                    onPress={() => removeItem(item.id)}
                    style={styles.removeButton}
                  >
                    <Ionicons name="close" size={20} color={Colors.textSecondary} />
                  </TouchableOpacity>
                </View>

                <Text style={styles.itemBrand}>{item.product.brand}</Text>

                {/* Stock Status */}
                <View style={styles.stockContainer}>
                  {item.product.inStock ? (
                    <View style={styles.inStockBadge}>
                      <Text style={styles.inStockText}>In Stock</Text>
                    </View>
                  ) : (
                    <View style={styles.outOfStockBadge}>
                      <Text style={styles.outOfStockText}>Out of Stock</Text>
                    </View>
                  )}
                  {item.product.stock <= 10 && item.product.inStock && (
                    <Text style={styles.lowStockText}>
                      Only {item.product.stock} left
                    </Text>
                  )}
                </View>

                {/* Price */}
                <View style={styles.priceContainer}>
                  <Text style={styles.currentPrice}>
                    ₹{item.selectedPrice.toLocaleString()}
                  </Text>
                  <Text style={styles.originalPrice}>
                    ₹{item.product.mrp.toLocaleString()}
                  </Text>
                  {item.product.discount && (
                    <View style={styles.discountBadge}>
                      <Text style={styles.discountText}>
                        {item.product.discount}% OFF
                      </Text>
                    </View>
                  )}
                </View>

                {/* Quantity Controls */}
                <View style={styles.quantityContainer}>
                  <View style={styles.quantityControls}>
                    <TouchableOpacity
                      onPress={() => updateQuantity(item.id, item.quantity - 1)}
                      style={[styles.quantityButton, item.quantity <= 1 && styles.quantityButtonDisabled]}
                      disabled={item.quantity <= 1}
                    >
                      <Ionicons name="remove" size={16} color={item.quantity <= 1 ? Colors.textSecondary : Colors.text} />
                    </TouchableOpacity>
                    <Text style={styles.quantityText}>{item.quantity}</Text>
                    <TouchableOpacity
                      onPress={() => updateQuantity(item.id, item.quantity + 1)}
                      style={[styles.quantityButton, item.quantity >= item.product.stock && styles.quantityButtonDisabled]}
                      disabled={item.quantity >= item.product.stock}
                    >
                      <Ionicons name="add" size={16} color={item.quantity >= item.product.stock ? Colors.textSecondary : Colors.text} />
                    </TouchableOpacity>
                  </View>
                  <Text style={styles.itemTotal}>
                    ₹{(item.selectedPrice * item.quantity).toLocaleString()}
                  </Text>
                </View>

                {/* Actions */}
                <View style={styles.itemActions}>
                  <TouchableOpacity
                    onPress={() => saveForLater(item.id)}
                    style={styles.actionButton}
                  >
                    <MaterialIcons name="watch-later" size={16} color={Colors.primary} />
                    <Text style={styles.actionText}>Save for later</Text>
                  </TouchableOpacity>
                  <TouchableOpacity
                    onPress={() => moveToWishlist(item.id)}
                    style={styles.actionButton}
                  >
                    <Ionicons name="heart-outline" size={16} color={Colors.primary} />
                    <Text style={styles.actionText}>Move to Wishlist</Text>
                  </TouchableOpacity>
                </View>
              </View>
            </View>
            {index < cartItems.length - 1 && <View style={styles.divider} />}
          </View>
        ))}

        {/* Price Summary */}
        <View style={styles.summaryCard}>
          <Text style={styles.summaryTitle}>Order Summary</Text>
          
          <View style={styles.summaryRow}>
            <Text style={styles.summaryLabel}>Subtotal ({totalItems} items)</Text>
            <Text style={styles.summaryValue}>₹{subtotal.toLocaleString()}</Text>
          </View>

          {totalDiscount > 0 && (
            <View style={styles.summaryRow}>
              <Text style={styles.summaryLabel}>
                Discount ({discountPercentage}% off)
              </Text>
              <Text style={[styles.summaryValue, { color: Colors.success }]}>
                -₹{totalDiscount.toLocaleString()}
              </Text>
            </View>
          )}

          <View style={styles.summaryRow}>
            <Text style={styles.summaryLabel}>Tax (GST 18%)</Text>
            <Text style={styles.summaryValue}>₹{tax.toLocaleString()}</Text>
          </View>

          <View style={styles.summaryRow}>
            <Text style={styles.summaryLabel}>Shipping</Text>
            <Text style={[styles.summaryValue, shipping === 0 && { color: Colors.success }]}>
              {shipping === 0 ? 'FREE' : `₹${shipping.toLocaleString()}`}
            </Text>
          </View>

          {shipping > 0 && (
            <Text style={styles.freeShippingNote}>
              Add ₹{(50000 - subtotal).toLocaleString()} more for free shipping
            </Text>
          )}

          <View style={styles.totalDivider} />

          <View style={styles.totalRow}>
            <Text style={styles.totalLabel}>Total Amount</Text>
            <Text style={styles.totalValue}>₹{total.toLocaleString()}</Text>
          </View>

          <Text style={styles.savingsText}>
            You save ₹{totalDiscount.toLocaleString()} on this order
          </Text>
        </View>

        <View style={styles.bottomPadding} />
      </ScrollView>

      {/* Checkout Button */}
      <View style={styles.checkoutContainer}>
        <CustomButton
          title={`Proceed to Checkout - ₹${total.toLocaleString()}`}
          onPress={() => {}}
          style={styles.checkoutButton}
          disabled={cartItems.some(item => !item.product.inStock)}
        />
      </View>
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
    justifyContent: 'space-between',
    alignItems: 'center',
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
  clearButton: {
    paddingVertical: 8,
    paddingHorizontal: 12,
  },
  clearButtonText: {
    color: Colors.error,
    fontSize: 14,
    fontWeight: '600',
  },
  content: {
    flex: 1,
  },
  deliveryInfo: {
    backgroundColor: Colors.background,
    paddingHorizontal: 16,
    paddingVertical: 12,
    marginBottom: 8,
  },
  deliveryRow: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  deliveryText: {
    flex: 1,
    marginLeft: 8,
    fontSize: 14,
    color: Colors.textSecondary,
  },
  deliveryAddress: {
    color: Colors.textPrimary,
    fontWeight: '600',
  },
  changeText: {
    color: Colors.primary,
    fontSize: 14,
    fontWeight: '600',
  },
  itemCard: {
    backgroundColor: Colors.background,
    marginBottom: 8,
  },
  itemContainer: {
    flexDirection: 'row',
    padding: 16,
  },
  itemImageContainer: {
    width: 80,
    height: 80,
    backgroundColor: Colors.backgroundSecondary,
    borderRadius: 8,
    marginRight: 12,
    overflow: 'hidden',
  },
  itemImage: {
    width: '100%',
    height: '100%',
  },
  itemDetails: {
    flex: 1,
  },
  itemHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'flex-start',
    marginBottom: 4,
  },
  itemName: {
    flex: 1,
    fontSize: 15,
    fontWeight: '600',
    color: Colors.textPrimary,
    lineHeight: 20,
    marginRight: 8,
  },
  removeButton: {
    padding: 4,
  },
  itemBrand: {
    fontSize: 13,
    color: Colors.textSecondary,
    marginBottom: 8,
  },
  stockContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 8,
  },
  inStockBadge: {
    backgroundColor: Colors.success,
    paddingHorizontal: 8,
    paddingVertical: 2,
    borderRadius: 4,
    marginRight: 8,
  },
  inStockText: {
    color: Colors.background,
    fontSize: 11,
    fontWeight: '600',
  },
  outOfStockBadge: {
    backgroundColor: Colors.error,
    paddingHorizontal: 8,
    paddingVertical: 2,
    borderRadius: 4,
    marginRight: 8,
  },
  outOfStockText: {
    color: Colors.background,
    fontSize: 11,
    fontWeight: '600',
  },
  lowStockText: {
    fontSize: 12,
    color: Colors.warning,
    fontWeight: '500',
  },
  priceContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 12,
  },
  currentPrice: {
    fontSize: 16,
    fontWeight: 'bold',
    color: Colors.textPrimary,
    marginRight: 8,
  },
  originalPrice: {
    fontSize: 13,
    color: Colors.textSecondary,
    textDecorationLine: 'line-through',
    marginRight: 8,
  },
  discountBadge: {
    backgroundColor: Colors.error,
    paddingHorizontal: 4,
    paddingVertical: 2,
    borderRadius: 3,
  },
  discountText: {
    fontSize: 10,
    color: Colors.background,
    fontWeight: 'bold',
  },
  quantityContainer: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 12,
  },
  quantityControls: {
    flexDirection: 'row',
    alignItems: 'center',
    borderWidth: 1,
    borderColor: Colors.border,
    borderRadius: 6,
    backgroundColor: Colors.backgroundSecondary,
  },
  quantityButton: {
    width: 32,
    height: 32,
    alignItems: 'center',
    justifyContent: 'center',
  },
  quantityButtonDisabled: {
    opacity: 0.5,
  },
  quantityText: {
    fontSize: 16,
    fontWeight: '600',
    color: Colors.textPrimary,
    paddingHorizontal: 16,
  },
  itemTotal: {
    fontSize: 16,
    fontWeight: 'bold',
    color: Colors.textPrimary,
  },
  itemActions: {
    flexDirection: 'row',
    justifyContent: 'flex-start',
  },
  actionButton: {
    flexDirection: 'row',
    alignItems: 'center',
    marginRight: 20,
    paddingVertical: 4,
  },
  actionText: {
    color: Colors.primary,
    fontSize: 13,
    fontWeight: '500',
    marginLeft: 4,
  },
  divider: {
    height: 1,
    backgroundColor: Colors.border,
    marginHorizontal: 16,
  },
  summaryCard: {
    backgroundColor: Colors.background,
    padding: 16,
    marginTop: 8,
  },
  summaryTitle: {
    fontSize: 18,
    fontWeight: 'bold',
    color: Colors.textPrimary,
    marginBottom: 16,
  },
  summaryRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingVertical: 4,
  },
  summaryLabel: {
    fontSize: 14,
    color: Colors.textSecondary,
  },
  summaryValue: {
    fontSize: 14,
    color: Colors.textPrimary,
    fontWeight: '600',
  },
  freeShippingNote: {
    fontSize: 12,
    color: Colors.success,
    textAlign: 'right',
    marginTop: 4,
  },
  totalDivider: {
    height: 1,
    backgroundColor: Colors.border,
    marginVertical: 12,
  },
  totalRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 8,
  },
  totalLabel: {
    fontSize: 18,
    fontWeight: 'bold',
    color: Colors.textPrimary,
  },
  totalValue: {
    fontSize: 20,
    fontWeight: 'bold',
    color: Colors.textPrimary,
  },
  savingsText: {
    fontSize: 14,
    color: Colors.success,
    fontWeight: '600',
    textAlign: 'center',
  },
  checkoutContainer: {
    backgroundColor: Colors.background,
    paddingHorizontal: 16,
    paddingVertical: 12,
    borderTopWidth: 1,
    borderTopColor: Colors.border,
  },
  checkoutButton: {
    marginTop: 0,
  },
  emptyContainer: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    padding: 32,
  },
  emptyTitle: {
    fontSize: 24,
    fontWeight: 'bold',
    color: Colors.textPrimary,
    marginTop: 16,
    marginBottom: 8,
  },
  emptySubtitle: {
    fontSize: 16,
    color: Colors.textSecondary,
    textAlign: 'center',
    marginBottom: 24,
  },
  shopButton: {
    marginTop: 8,
  },
  bottomPadding: {
    height: 20,
  },
});

export default CartScreen;