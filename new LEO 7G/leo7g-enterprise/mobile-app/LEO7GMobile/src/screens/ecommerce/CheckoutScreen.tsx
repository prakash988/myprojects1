import React, { useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  TouchableOpacity,
  SafeAreaView,
  Alert,
  Image,
} from 'react-native';
import { Ionicons, MaterialIcons } from '@expo/vector-icons';
import { Colors } from '../../constants/Colors';
import CustomButton from '../../components/common/CustomButton';

interface CheckoutItem {
  id: string;
  name: string;
  price: number;
  quantity: number;
  image: string;
}

interface PaymentMethod {
  id: string;
  type: 'card' | 'upi' | 'netbanking' | 'wallet' | 'cod';
  name: string;
  icon: string;
  details?: string;
}

const CheckoutScreen: React.FC = () => {
  const [selectedPaymentMethod, setSelectedPaymentMethod] = useState<string>('razorpay');
  
  // Mock data
  const checkoutItems: CheckoutItem[] = [
    {
      id: '1',
      name: 'Brother XM2701 Lightweight Sewing Machine',
      price: 15999,
      quantity: 2,
      image: 'https://via.placeholder.com/60x60?text=Product'
    },
    {
      id: '2',
      name: 'Singer Heavy Duty 4452',
      price: 12999,
      quantity: 1,
      image: 'https://via.placeholder.com/60x60?text=Product'
    }
  ];

  const paymentMethods: PaymentMethod[] = [
    {
      id: 'razorpay',
      type: 'card',
      name: 'Razorpay (Cards, UPI, NetBanking)',
      icon: 'card',
      details: 'Secure payment gateway'
    },
    {
      id: 'upi',
      type: 'upi',
      name: 'UPI',
      icon: 'phone-portrait',
      details: 'GooglePay, PhonePe, Paytm & more'
    },
    {
      id: 'netbanking',
      type: 'netbanking',
      name: 'Net Banking',
      icon: 'business',
      details: 'All major banks supported'
    },
    {
      id: 'cod',
      type: 'cod',
      name: 'Cash on Delivery',
      icon: 'cash',
      details: 'Pay when you receive'
    }
  ];

  const deliveryAddress = {
    name: 'John Doe',
    address: '123 Main Street, Apartment 4B',
    city: 'Mumbai',
    state: 'Maharashtra',
    pincode: '400001',
    phone: '+91 9876543210'
  };

  // Calculate totals
  const subtotal = checkoutItems.reduce((sum, item) => sum + (item.price * item.quantity), 0);
  const discount = Math.round(subtotal * 0.15); // 15% discount
  const tax = Math.round((subtotal - discount) * 0.18); // 18% GST
  const shipping = subtotal >= 50000 ? 0 : 500;
  const total = subtotal - discount + tax + shipping;

  const handlePlaceOrder = () => {
    Alert.alert(
      'Order Placed Successfully!',
      `Your order of ₹${total.toLocaleString()} has been placed. You will receive a confirmation email shortly.`,
      [
        {
          text: 'Track Order',
          onPress: () => {
            // Navigate to order tracking
          }
        },
        {
          text: 'Continue Shopping',
          onPress: () => {
            // Navigate back to shop
          }
        }
      ]
    );
  };

  return (
    <SafeAreaView style={styles.container}>
      {/* Header */}
      <View style={styles.header}>
        <TouchableOpacity style={styles.backButton}>
          <Ionicons name="arrow-back" size={24} color={Colors.textPrimary} />
        </TouchableOpacity>
        <Text style={styles.headerTitle}>Checkout</Text>
        <View style={styles.placeholder} />
      </View>

      <ScrollView style={styles.content} showsVerticalScrollIndicator={false}>
        {/* Delivery Address */}
        <View style={styles.section}>
          <View style={styles.sectionHeader}>
            <View style={styles.sectionTitleContainer}>
              <Ionicons name="location" size={20} color={Colors.primary} />
              <Text style={styles.sectionTitle}>Delivery Address</Text>
            </View>
            <TouchableOpacity>
              <Text style={styles.changeText}>Change</Text>
            </TouchableOpacity>
          </View>
          <View style={styles.addressCard}>
            <Text style={styles.addressName}>{deliveryAddress.name}</Text>
            <Text style={styles.addressText}>
              {deliveryAddress.address}{'\n'}
              {deliveryAddress.city}, {deliveryAddress.state} - {deliveryAddress.pincode}
            </Text>
            <Text style={styles.phoneText}>Phone: {deliveryAddress.phone}</Text>
          </View>
        </View>

        {/* Order Summary */}
        <View style={styles.section}>
          <View style={styles.sectionHeader}>
            <View style={styles.sectionTitleContainer}>
              <Ionicons name="bag" size={20} color={Colors.primary} />
              <Text style={styles.sectionTitle}>Order Summary</Text>
            </View>
            <Text style={styles.itemCount}>{checkoutItems.length} items</Text>
          </View>
          
          {checkoutItems.map((item) => (
            <View key={item.id} style={styles.orderItem}>
              <Image source={{ uri: item.image }} style={styles.itemImage} />
              <View style={styles.itemDetails}>
                <Text style={styles.itemName} numberOfLines={2}>
                  {item.name}
                </Text>
                <View style={styles.itemPriceRow}>
                  <Text style={styles.itemQuantity}>Qty: {item.quantity}</Text>
                  <Text style={styles.itemPrice}>
                    ₹{(item.price * item.quantity).toLocaleString()}
                  </Text>
                </View>
              </View>
            </View>
          ))}
          
          <View style={styles.orderSummary}>
            <View style={styles.summaryRow}>
              <Text style={styles.summaryLabel}>Subtotal</Text>
              <Text style={styles.summaryValue}>₹{subtotal.toLocaleString()}</Text>
            </View>
            <View style={styles.summaryRow}>
              <Text style={styles.summaryLabel}>Discount</Text>
              <Text style={[styles.summaryValue, { color: Colors.success }]}>
                -₹{discount.toLocaleString()}
              </Text>
            </View>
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
            <View style={styles.totalDivider} />
            <View style={styles.summaryRow}>
              <Text style={styles.totalLabel}>Total Amount</Text>
              <Text style={styles.totalValue}>₹{total.toLocaleString()}</Text>
            </View>
          </View>
        </View>

        {/* Payment Methods */}
        <View style={styles.section}>
          <View style={styles.sectionHeader}>
            <View style={styles.sectionTitleContainer}>
              <Ionicons name="card" size={20} color={Colors.primary} />
              <Text style={styles.sectionTitle}>Payment Method</Text>
            </View>
          </View>
          
          {paymentMethods.map((method) => (
            <TouchableOpacity
              key={method.id}
              style={[
                styles.paymentMethod,
                selectedPaymentMethod === method.id && styles.selectedPaymentMethod
              ]}
              onPress={() => setSelectedPaymentMethod(method.id)}
            >
              <View style={styles.paymentMethodContent}>
                <View style={styles.paymentMethodLeft}>
                  <View style={[
                    styles.radioButton,
                    selectedPaymentMethod === method.id && styles.radioButtonSelected
                  ]}>
                    {selectedPaymentMethod === method.id && (
                      <View style={styles.radioButtonInner} />
                    )}
                  </View>
                  <Ionicons name={method.icon as any} size={20} color={Colors.primary} />
                  <View style={styles.paymentMethodText}>
                    <Text style={styles.paymentMethodName}>{method.name}</Text>
                    <Text style={styles.paymentMethodDetails}>{method.details}</Text>
                  </View>
                </View>
                {method.type === 'cod' && (
                  <View style={styles.codBadge}>
                    <Text style={styles.codBadgeText}>COD</Text>
                  </View>
                )}
              </View>
            </TouchableOpacity>
          ))}
        </View>

        {/* Delivery Information */}
        <View style={styles.section}>
          <View style={styles.sectionHeader}>
            <View style={styles.sectionTitleContainer}>
              <Ionicons name="time" size={20} color={Colors.primary} />
              <Text style={styles.sectionTitle}>Delivery Information</Text>
            </View>
          </View>
          <View style={styles.deliveryInfo}>
            <View style={styles.deliveryRow}>
              <MaterialIcons name="local-shipping" size={18} color={Colors.success} />
              <Text style={styles.deliveryText}>
                Estimated delivery: <Text style={styles.deliveryDate}>3-5 business days</Text>
              </Text>
            </View>
            <View style={styles.deliveryRow}>
              <Ionicons name="shield-checkmark" size={18} color={Colors.success} />
              <Text style={styles.deliveryText}>7-day return policy</Text>
            </View>
            <View style={styles.deliveryRow}>
              <Ionicons name="call" size={18} color={Colors.success} />
              <Text style={styles.deliveryText}>24/7 customer support</Text>
            </View>
          </View>
        </View>

        <View style={styles.bottomPadding} />
      </ScrollView>

      {/* Place Order Button */}
      <View style={styles.checkoutContainer}>
        <View style={styles.totalContainer}>
          <Text style={styles.totalText}>Total: ₹{total.toLocaleString()}</Text>
          <Text style={styles.savingsText}>You save ₹{discount.toLocaleString()}</Text>
        </View>
        <CustomButton
          title="Place Order"
          onPress={handlePlaceOrder}
          style={styles.placeOrderButton}
          icon="checkmark-circle"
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
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: 16,
    paddingVertical: 12,
    backgroundColor: Colors.background,
    borderBottomWidth: 1,
    borderBottomColor: Colors.border,
  },
  backButton: {
    padding: 4,
  },
  headerTitle: {
    fontSize: 18,
    fontWeight: '700',
    color: Colors.textPrimary,
  },
  placeholder: {
    width: 32,
  },
  content: {
    flex: 1,
  },
  section: {
    backgroundColor: Colors.background,
    marginBottom: 8,
    paddingHorizontal: 16,
    paddingVertical: 16,
  },
  sectionHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 12,
  },
  sectionTitleContainer: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  sectionTitle: {
    fontSize: 16,
    fontWeight: '700',
    color: Colors.textPrimary,
    marginLeft: 8,
  },
  changeText: {
    color: Colors.primary,
    fontSize: 14,
    fontWeight: '600',
  },
  itemCount: {
    color: Colors.textSecondary,
    fontSize: 14,
  },
  addressCard: {
    backgroundColor: Colors.backgroundSecondary,
    padding: 12,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: Colors.border,
  },
  addressName: {
    fontSize: 16,
    fontWeight: '600',
    color: Colors.textPrimary,
    marginBottom: 4,
  },
  addressText: {
    fontSize: 14,
    color: Colors.textSecondary,
    lineHeight: 20,
    marginBottom: 4,
  },
  phoneText: {
    fontSize: 14,
    color: Colors.textSecondary,
  },
  orderItem: {
    flexDirection: 'row',
    paddingVertical: 8,
    borderBottomWidth: 1,
    borderBottomColor: Colors.border,
  },
  itemImage: {
    width: 60,
    height: 60,
    borderRadius: 8,
    backgroundColor: Colors.backgroundSecondary,
    marginRight: 12,
  },
  itemDetails: {
    flex: 1,
  },
  itemName: {
    fontSize: 14,
    fontWeight: '500',
    color: Colors.textPrimary,
    lineHeight: 18,
    marginBottom: 8,
  },
  itemPriceRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
  },
  itemQuantity: {
    fontSize: 13,
    color: Colors.textSecondary,
  },
  itemPrice: {
    fontSize: 14,
    fontWeight: '600',
    color: Colors.textPrimary,
  },
  orderSummary: {
    marginTop: 12,
    paddingTop: 12,
    borderTopWidth: 1,
    borderTopColor: Colors.border,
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
    fontWeight: '600',
    color: Colors.textPrimary,
  },
  totalDivider: {
    height: 1,
    backgroundColor: Colors.border,
    marginVertical: 8,
  },
  totalLabel: {
    fontSize: 16,
    fontWeight: '700',
    color: Colors.textPrimary,
  },
  totalValue: {
    fontSize: 18,
    fontWeight: '700',
    color: Colors.textPrimary,
  },
  paymentMethod: {
    borderWidth: 1,
    borderColor: Colors.border,
    borderRadius: 8,
    marginBottom: 8,
    backgroundColor: Colors.backgroundSecondary,
  },
  selectedPaymentMethod: {
    borderColor: Colors.primary,
    backgroundColor: Colors.backgroundSecondary,
  },
  paymentMethodContent: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    padding: 12,
  },
  paymentMethodLeft: {
    flexDirection: 'row',
    alignItems: 'center',
    flex: 1,
  },
  radioButton: {
    width: 18,
    height: 18,
    borderRadius: 9,
    borderWidth: 2,
    borderColor: Colors.border,
    marginRight: 12,
    alignItems: 'center',
    justifyContent: 'center',
  },
  radioButtonSelected: {
    borderColor: Colors.primary,
  },
  radioButtonInner: {
    width: 8,
    height: 8,
    borderRadius: 4,
    backgroundColor: Colors.primary,
  },
  paymentMethodText: {
    marginLeft: 8,
    flex: 1,
  },
  paymentMethodName: {
    fontSize: 14,
    fontWeight: '600',
    color: Colors.textPrimary,
    marginBottom: 2,
  },
  paymentMethodDetails: {
    fontSize: 12,
    color: Colors.textSecondary,
  },
  codBadge: {
    backgroundColor: Colors.warning,
    paddingHorizontal: 6,
    paddingVertical: 2,
    borderRadius: 4,
  },
  codBadgeText: {
    fontSize: 10,
    fontWeight: 'bold',
    color: Colors.background,
  },
  deliveryInfo: {
    backgroundColor: Colors.backgroundSecondary,
    padding: 12,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: Colors.border,
  },
  deliveryRow: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 8,
  },
  deliveryText: {
    marginLeft: 8,
    fontSize: 14,
    color: Colors.textSecondary,
    flex: 1,
  },
  deliveryDate: {
    fontWeight: '600',
    color: Colors.textPrimary,
  },
  checkoutContainer: {
    backgroundColor: Colors.background,
    paddingHorizontal: 16,
    paddingVertical: 12,
    borderTopWidth: 1,
    borderTopColor: Colors.border,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
  },
  totalContainer: {
    flex: 1,
    marginRight: 16,
  },
  totalText: {
    fontSize: 16,
    fontWeight: '700',
    color: Colors.textPrimary,
  },
  savingsText: {
    fontSize: 12,
    color: Colors.success,
    fontWeight: '500',
  },
  placeOrderButton: {
    minWidth: 120,
    marginTop: 0,
  },
  bottomPadding: {
    height: 20,
  },
});

export default CheckoutScreen;