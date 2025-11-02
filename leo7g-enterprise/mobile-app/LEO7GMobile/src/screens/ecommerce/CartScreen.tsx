import React, { useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  Alert,
} from 'react-native';
import {
  Card,
  Title,
  Paragraph,
  Button,
  IconButton,
  Divider,
  Badge,
} from 'react-native-paper';
import { Ionicons } from '@expo/vector-icons';
import { CartItem } from '../../types/navigation';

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
    // Implementation for moving item to wishlist
    Alert.alert('Success', 'Item moved to wishlist');
    removeItem(itemId);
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
      <View style={styles.emptyContainer}>
        <Ionicons name="cart-outline" size={64} color="#94a3b8" />
        <Text style={styles.emptyTitle}>Your cart is empty</Text>
        <Text style={styles.emptySubtitle}>
          Add some products to get started
        </Text>
        <Button
          mode="contained"
          onPress={() => {}}
          style={styles.shopButton}
          icon="storefront"
        >
          Continue Shopping
        </Button>
      </View>
    );
  }

  return (
    <View style={styles.container}>
      {/* Header */}
      <View style={styles.header}>
        <Title style={styles.headerTitle}>
          Shopping Cart ({totalItems} item{totalItems !== 1 ? 's' : ''})
        </Title>
        <Button
          mode="text"
          onPress={clearCart}
          textColor="#ef4444"
          compact
        >
          Clear All
        </Button>
      </View>

      <ScrollView style={styles.content}>
        {/* Cart Items */}
        {cartItems.map((item) => (
          <Card key={item.id} style={styles.itemCard}>
            <Card.Content>
              <View style={styles.itemContainer}>
                {/* Product Image Placeholder */}
                <View style={styles.itemImagePlaceholder}>
                  <Ionicons name="image" size={32} color="#94a3b8" />
                </View>

                {/* Product Details */}
                <View style={styles.itemDetails}>
                  <View style={styles.itemHeader}>
                    <Text style={styles.itemName} numberOfLines={2}>
                      {item.product.name}
                    </Text>
                    <IconButton
                      icon="close"
                      size={20}
                      onPress={() => removeItem(item.id)}
                      style={styles.removeButton}
                    />
                  </View>

                  <Text style={styles.itemSku}>SKU: {item.product.sku}</Text>
                  <Text style={styles.itemBrand}>{item.product.brand}</Text>

                  {/* Stock Status */}
                  <View style={styles.stockContainer}>
                    {item.product.inStock ? (
                      <Badge style={styles.inStockBadge}>In Stock</Badge>
                    ) : (
                      <Badge style={styles.outOfStockBadge}>Out of Stock</Badge>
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
                      <IconButton
                        icon="minus"
                        size={16}
                        onPress={() => updateQuantity(item.id, item.quantity - 1)}
                        disabled={item.quantity <= 1}
                        style={styles.quantityButton}
                      />
                      <Text style={styles.quantityText}>{item.quantity}</Text>
                      <IconButton
                        icon="plus"
                        size={16}
                        onPress={() => updateQuantity(item.id, item.quantity + 1)}
                        disabled={item.quantity >= item.product.stock}
                        style={styles.quantityButton}
                      />
                    </View>
                    <Text style={styles.itemTotal}>
                      ₹{(item.selectedPrice * item.quantity).toLocaleString()}
                    </Text>
                  </View>

                  {/* Actions */}
                  <View style={styles.itemActions}>
                    <Button
                      mode="text"
                      onPress={() => moveToWishlist(item.id)}
                      icon="heart-outline"
                      compact
                    >
                      Move to Wishlist
                    </Button>
                  </View>
                </View>
              </View>
            </Card.Content>
          </Card>
        ))}

        {/* Price Summary */}
        <Card style={styles.summaryCard}>
          <Card.Content>
            <Title style={styles.summaryTitle}>Order Summary</Title>
            
            <View style={styles.summaryRow}>
              <Text style={styles.summaryLabel}>Subtotal ({totalItems} items):</Text>
              <Text style={styles.summaryValue}>₹{subtotal.toLocaleString()}</Text>
            </View>

            {totalDiscount > 0 && (
              <View style={styles.summaryRow}>
                <Text style={styles.summaryLabel}>
                  Discount ({discountPercentage}% off):
                </Text>
                <Text style={[styles.summaryValue, { color: '#10b981' }]}>
                  -₹{totalDiscount.toLocaleString()}
                </Text>
              </View>
            )}

            <View style={styles.summaryRow}>
              <Text style={styles.summaryLabel}>Tax (GST 18%):</Text>
              <Text style={styles.summaryValue}>₹{tax.toLocaleString()}</Text>
            </View>

            <View style={styles.summaryRow}>
              <Text style={styles.summaryLabel}>Shipping:</Text>
              <Text style={[styles.summaryValue, shipping === 0 && { color: '#10b981' }]}>
                {shipping === 0 ? 'FREE' : `₹${shipping.toLocaleString()}`}
              </Text>
            </View>

            {shipping > 0 && (
              <Text style={styles.freeShippingNote}>
                Add ₹{(50000 - subtotal).toLocaleString()} more for free shipping
              </Text>
            )}

            <Divider style={styles.totalDivider} />

            <View style={styles.totalRow}>
              <Text style={styles.totalLabel}>Total Amount:</Text>
              <Text style={styles.totalValue}>₹{total.toLocaleString()}</Text>
            </View>

            <Text style={styles.savingsText}>
              You save ₹{totalDiscount.toLocaleString()} on this order
            </Text>
          </Card.Content>
        </Card>

        <View style={styles.bottomPadding} />
      </ScrollView>

      {/* Checkout Button */}
      <View style={styles.checkoutContainer}>
        <Button
          mode="contained"
          onPress={() => {}}
          style={styles.checkoutButton}
          icon="credit-card"
          disabled={cartItems.some(item => !item.product.inStock)}
        >
          Proceed to Checkout - ₹{total.toLocaleString()}
        </Button>
      </View>
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#f8fafc',
  },
  header: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    padding: 16,
    backgroundColor: 'white',
    elevation: 2,
  },
  headerTitle: {
    fontSize: 18,
    fontWeight: 'bold',
    color: '#1e293b',
  },
  content: {
    flex: 1,
    padding: 16,
  },
  itemCard: {
    marginBottom: 12,
    elevation: 2,
  },
  itemContainer: {
    flexDirection: 'row',
  },
  itemImagePlaceholder: {
    width: 80,
    height: 80,
    backgroundColor: '#e2e8f0',
    borderRadius: 8,
    alignItems: 'center',
    justifyContent: 'center',
    marginRight: 12,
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
    fontSize: 16,
    fontWeight: '600',
    color: '#1e293b',
    marginRight: 8,
  },
  removeButton: {
    margin: 0,
    padding: 0,
  },
  itemSku: {
    fontSize: 12,
    color: '#64748b',
    marginBottom: 2,
  },
  itemBrand: {
    fontSize: 14,
    color: '#475569',
    marginBottom: 8,
  },
  stockContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 8,
  },
  inStockBadge: {
    backgroundColor: '#10b981',
    color: 'white',
    marginRight: 8,
  },
  outOfStockBadge: {
    backgroundColor: '#ef4444',
    color: 'white',
    marginRight: 8,
  },
  lowStockText: {
    fontSize: 12,
    color: '#f59e0b',
    fontWeight: '500',
  },
  priceContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 12,
  },
  currentPrice: {
    fontSize: 18,
    fontWeight: 'bold',
    color: '#1e293b',
    marginRight: 8,
  },
  originalPrice: {
    fontSize: 14,
    color: '#64748b',
    textDecorationLine: 'line-through',
    marginRight: 8,
  },
  discountBadge: {
    backgroundColor: '#10b981',
    paddingHorizontal: 6,
    paddingVertical: 2,
    borderRadius: 4,
  },
  discountText: {
    fontSize: 10,
    color: 'white',
    fontWeight: 'bold',
  },
  quantityContainer: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 8,
  },
  quantityControls: {
    flexDirection: 'row',
    alignItems: 'center',
    borderWidth: 1,
    borderColor: '#e2e8f0',
    borderRadius: 8,
  },
  quantityButton: {
    margin: 0,
    width: 32,
    height: 32,
  },
  quantityText: {
    fontSize: 16,
    fontWeight: '600',
    color: '#1e293b',
    paddingHorizontal: 16,
  },
  itemTotal: {
    fontSize: 16,
    fontWeight: 'bold',
    color: '#1e293b',
  },
  itemActions: {
    flexDirection: 'row',
    justifyContent: 'flex-start',
  },
  summaryCard: {
    marginTop: 8,
    elevation: 2,
  },
  summaryTitle: {
    fontSize: 18,
    fontWeight: 'bold',
    color: '#1e293b',
    marginBottom: 12,
  },
  summaryRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingVertical: 4,
  },
  summaryLabel: {
    fontSize: 14,
    color: '#64748b',
  },
  summaryValue: {
    fontSize: 14,
    color: '#1e293b',
    fontWeight: '500',
  },
  freeShippingNote: {
    fontSize: 12,
    color: '#10b981',
    textAlign: 'right',
    marginTop: 4,
  },
  totalDivider: {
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
    color: '#1e293b',
  },
  totalValue: {
    fontSize: 20,
    fontWeight: 'bold',
    color: '#1e293b',
  },
  savingsText: {
    fontSize: 14,
    color: '#10b981',
    fontWeight: '500',
    textAlign: 'center',
  },
  checkoutContainer: {
    padding: 16,
    backgroundColor: 'white',
    elevation: 8,
  },
  checkoutButton: {
    paddingVertical: 8,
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
    color: '#1e293b',
    marginTop: 16,
    marginBottom: 8,
  },
  emptySubtitle: {
    fontSize: 16,
    color: '#64748b',
    textAlign: 'center',
    marginBottom: 24,
  },
  shopButton: {
    paddingHorizontal: 24,
  },
  bottomPadding: {
    height: 20,
  },
});

export default CartScreen;