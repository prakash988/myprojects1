import React, { useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  RefreshControl,
} from 'react-native';
import {
  Card,
  Title,
  Paragraph,
  Button,
  Badge,
  Chip,
  Divider,
} from 'react-native-paper';
import { Ionicons } from '@expo/vector-icons';
import { Order } from '../../types/navigation';

// Mock orders data
const mockOrders: Order[] = [
  {
    id: 'ORD-001',
    items: [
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
          rating: 4.5,
          reviews: 324,
          inStock: true,
          stock: 25,
          description: 'Professional sewing machine',
          features: [],
          specifications: {}
        },
        quantity: 2,
        selectedPrice: 15999,
        addedAt: '2024-10-13T10:30:00Z'
      }
    ],
    customer: {
      id: '1',
      name: 'ABC Textiles',
      email: 'contact@abctextiles.com',
      role: 'CUSTOMER'
    },
    status: 'Processing',
    paymentStatus: 'Paid',
    total: 36157.64,
    subtotal: 31998,
    tax: 5759.64,
    shipping: 0,
    discount: 1600,
    createdAt: '2024-10-13T10:30:00Z',
    updatedAt: '2024-10-13T14:20:00Z',
    trackingId: 'TRK-XM2701-001',
    shippingAddress: '123 Textile Street, Mumbai, Maharashtra - 400001',
    billingAddress: '123 Textile Street, Mumbai, Maharashtra - 400001'
  },
  {
    id: 'ORD-002',
    items: [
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
          rating: 4.3,
          reviews: 198,
          inStock: true,
          stock: 5,
          description: 'Heavy duty sewing machine',
          features: [],
          specifications: {}
        },
        quantity: 1,
        selectedPrice: 12999,
        addedAt: '2024-10-12T15:45:00Z'
      }
    ],
    customer: {
      id: '1',
      name: 'ABC Textiles',
      email: 'contact@abctextiles.com',
      role: 'CUSTOMER'
    },
    status: 'Shipped',
    paymentStatus: 'Paid',
    total: 24385.28,
    subtotal: 20496,
    tax: 3689.28,
    shipping: 200,
    discount: 0,
    createdAt: '2024-10-12T15:45:00Z',
    updatedAt: '2024-10-13T09:15:00Z',
    trackingId: 'TRK-MIX-002',
    estimatedDelivery: '2024-10-16',
    shippingAddress: '123 Textile Street, Mumbai, Maharashtra - 400001',
    billingAddress: '123 Textile Street, Mumbai, Maharashtra - 400001'
  },
  {
    id: 'ORD-003',
    items: [
      {
        id: '3',
        product: {
          id: '3',
          name: 'Brother PE770 Embroidery Machine',
          sku: 'BR-PE770',
          category: 'Embroidery Machines',
          brand: 'Brother',
          price: 89999,
          mrp: 99999,
          rating: 4.7,
          reviews: 89,
          inStock: true,
          stock: 12,
          description: 'Professional embroidery machine',
          features: [],
          specifications: {}
        },
        quantity: 1,
        selectedPrice: 89999,
        addedAt: '2024-10-10T11:20:00Z'
      }
    ],
    customer: {
      id: '1',
      name: 'ABC Textiles',
      email: 'contact@abctextiles.com',
      role: 'CUSTOMER'
    },
    status: 'Delivered',
    paymentStatus: 'Paid',
    total: 97198.82,
    subtotal: 89999,
    tax: 16199.82,
    shipping: 0,
    discount: 9000,
    createdAt: '2024-10-10T11:20:00Z',
    updatedAt: '2024-10-13T16:30:00Z',
    trackingId: 'TRK-PE770-003',
    shippingAddress: '123 Textile Street, Mumbai, Maharashtra - 400001',
    billingAddress: '123 Textile Street, Mumbai, Maharashtra - 400001'
  }
];

const statusColors = {
  'Pending': '#f59e0b',
  'Processing': '#3b82f6',
  'Shipped': '#8b5cf6',
  'Delivered': '#10b981',
  'Cancelled': '#ef4444'
} as const;

const paymentStatusColors = {
  'Pending': '#f59e0b',
  'Paid': '#10b981',
  'Failed': '#ef4444',
  'Refunded': '#6b7280'
} as const;

const OrdersScreen: React.FC = () => {
  const [refreshing, setRefreshing] = useState(false);
  const [orders] = useState<Order[]>(mockOrders);
  const [selectedStatus, setSelectedStatus] = useState<string>('All');

  const statusFilters = ['All', 'Pending', 'Processing', 'Shipped', 'Delivered'];

  const filteredOrders = selectedStatus === 'All' 
    ? orders 
    : orders.filter(order => order.status === selectedStatus);

  const onRefresh = React.useCallback(() => {
    setRefreshing(true);
    setTimeout(() => {
      setRefreshing(false);
    }, 2000);
  }, []);

  const getStatusIcon = (status: Order['status']) => {
    switch (status) {
      case 'Pending':
        return 'time-outline';
      case 'Processing':
        return 'cog-outline';
      case 'Shipped':
        return 'car-outline';
      case 'Delivered':
        return 'checkmark-circle-outline';
      case 'Cancelled':
        return 'close-circle-outline';
      default:
        return 'help-circle-outline';
    }
  };

  const formatDate = (dateString: string) => {
    return new Date(dateString).toLocaleDateString('en-IN', {
      year: 'numeric',
      month: 'short',
      day: 'numeric',
    });
  };

  return (
    <View style={styles.container}>
      {/* Status Filter */}
      <ScrollView
        horizontal
        showsHorizontalScrollIndicator={false}
        style={styles.filterContainer}
      >
        {statusFilters.map((status) => (
          <Chip
            key={status}
            mode={selectedStatus === status ? 'flat' : 'outlined'}
            selected={selectedStatus === status}
            onPress={() => setSelectedStatus(status)}
            style={styles.filterChip}
          >
            {status}
          </Chip>
        ))}
      </ScrollView>

      {/* Orders List */}
      <ScrollView
        style={styles.ordersContainer}
        refreshControl={
          <RefreshControl refreshing={refreshing} onRefresh={onRefresh} />
        }
      >
        <Text style={styles.resultsText}>
          {filteredOrders.length} order{filteredOrders.length !== 1 ? 's' : ''} found
        </Text>

        {filteredOrders.map((order) => (
          <Card key={order.id} style={styles.orderCard}>
            <Card.Content>
              {/* Order Header */}
              <View style={styles.orderHeader}>
                <View style={styles.orderInfo}>
                  <Title style={styles.orderId}>{order.id}</Title>
                  <Paragraph style={styles.orderDate}>
                    {formatDate(order.createdAt)}
                  </Paragraph>
                </View>
                <View style={styles.statusContainer}>
                  <Badge 
                    style={[
                      styles.statusBadge, 
                      { backgroundColor: statusColors[order.status] }
                    ]}
                  >
                    {order.status}
                  </Badge>
                  <Badge 
                    style={[
                      styles.paymentBadge,
                      { backgroundColor: paymentStatusColors[order.paymentStatus] }
                    ]}
                  >
                    {order.paymentStatus}
                  </Badge>
                </View>
              </View>

              <Divider style={styles.divider} />

              {/* Order Items */}
              <View style={styles.itemsSection}>
                <Text style={styles.sectionTitle}>Items ({order.items.length})</Text>
                {order.items.map((item, index) => (
                  <View key={index} style={styles.orderItem}>
                    <View style={styles.itemImagePlaceholder}>
                      <Ionicons name="image" size={24} color="#94a3b8" />
                    </View>
                    <View style={styles.itemDetails}>
                      <Text style={styles.itemName} numberOfLines={2}>
                        {item.product.name}
                      </Text>
                      <Text style={styles.itemSku}>SKU: {item.product.sku}</Text>
                      <View style={styles.itemPriceContainer}>
                        <Text style={styles.itemQuantity}>Qty: {item.quantity}</Text>
                        <Text style={styles.itemPrice}>
                          ₹{(item.selectedPrice * item.quantity).toLocaleString()}
                        </Text>
                      </View>
                    </View>
                  </View>
                ))}
              </View>

              <Divider style={styles.divider} />

              {/* Order Summary */}
              <View style={styles.summarySection}>
                <View style={styles.summaryRow}>
                  <Text style={styles.summaryLabel}>Subtotal:</Text>
                  <Text style={styles.summaryValue}>₹{order.subtotal.toLocaleString()}</Text>
                </View>
                {order.discount > 0 && (
                  <View style={styles.summaryRow}>
                    <Text style={styles.summaryLabel}>Discount:</Text>
                    <Text style={[styles.summaryValue, { color: '#10b981' }]}>
                      -₹{order.discount.toLocaleString()}
                    </Text>
                  </View>
                )}
                <View style={styles.summaryRow}>
                  <Text style={styles.summaryLabel}>Tax:</Text>
                  <Text style={styles.summaryValue}>₹{order.tax.toLocaleString()}</Text>
                </View>
                {order.shipping > 0 && (
                  <View style={styles.summaryRow}>
                    <Text style={styles.summaryLabel}>Shipping:</Text>
                    <Text style={styles.summaryValue}>₹{order.shipping.toLocaleString()}</Text>
                  </View>
                )}
                <Divider style={styles.totalDivider} />
                <View style={styles.summaryRow}>
                  <Text style={styles.totalLabel}>Total:</Text>
                  <Text style={styles.totalValue}>₹{order.total.toLocaleString()}</Text>
                </View>
              </View>

              {/* Action Buttons */}
              <View style={styles.actionContainer}>
                {order.trackingId && (
                  <Button
                    mode="outlined"
                    onPress={() => {}}
                    style={styles.actionButton}
                    icon="location-outline"
                  >
                    Track Order
                  </Button>
                )}
                <Button
                  mode="contained"
                  onPress={() => {}}
                  style={styles.actionButton}
                  icon="receipt-outline"
                >
                  View Details
                </Button>
              </View>

              {/* Tracking Info */}
              {order.trackingId && (
                <View style={styles.trackingSection}>
                  <View style={styles.trackingHeader}>
                    <Ionicons 
                      name={getStatusIcon(order.status)} 
                      size={20} 
                      color={statusColors[order.status]} 
                    />
                    <Text style={styles.trackingTitle}>Tracking: {order.trackingId}</Text>
                  </View>
                  {order.estimatedDelivery && (
                    <Text style={styles.estimatedDelivery}>
                      Estimated delivery: {formatDate(order.estimatedDelivery)}
                    </Text>
                  )}
                </View>
              )}
            </Card.Content>
          </Card>
        ))}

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
  filterContainer: {
    paddingHorizontal: 16,
    paddingVertical: 12,
  },
  filterChip: {
    marginRight: 8,
  },
  ordersContainer: {
    flex: 1,
    paddingHorizontal: 16,
  },
  resultsText: {
    fontSize: 14,
    color: '#64748b',
    marginBottom: 12,
  },
  orderCard: {
    marginBottom: 16,
    elevation: 2,
  },
  orderHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'flex-start',
    marginBottom: 12,
  },
  orderInfo: {
    flex: 1,
  },
  orderId: {
    fontSize: 18,
    fontWeight: 'bold',
    color: '#1e293b',
    marginBottom: 4,
  },
  orderDate: {
    fontSize: 14,
    color: '#64748b',
  },
  statusContainer: {
    alignItems: 'flex-end',
    gap: 4,
  },
  statusBadge: {
    color: 'white',
  },
  paymentBadge: {
    color: 'white',
  },
  divider: {
    marginVertical: 12,
  },
  itemsSection: {
    marginBottom: 12,
  },
  sectionTitle: {
    fontSize: 16,
    fontWeight: '600',
    color: '#1e293b',
    marginBottom: 8,
  },
  orderItem: {
    flexDirection: 'row',
    marginBottom: 12,
    padding: 8,
    backgroundColor: '#f8fafc',
    borderRadius: 8,
  },
  itemImagePlaceholder: {
    width: 60,
    height: 60,
    backgroundColor: '#e2e8f0',
    borderRadius: 6,
    alignItems: 'center',
    justifyContent: 'center',
    marginRight: 12,
  },
  itemDetails: {
    flex: 1,
  },
  itemName: {
    fontSize: 14,
    fontWeight: '500',
    color: '#1e293b',
    marginBottom: 4,
  },
  itemSku: {
    fontSize: 12,
    color: '#64748b',
    marginBottom: 4,
  },
  itemPriceContainer: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
  },
  itemQuantity: {
    fontSize: 12,
    color: '#64748b',
  },
  itemPrice: {
    fontSize: 14,
    fontWeight: 'bold',
    color: '#1e293b',
  },
  summarySection: {
    marginBottom: 12,
  },
  summaryRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingVertical: 2,
  },
  summaryLabel: {
    fontSize: 14,
    color: '#64748b',
  },
  summaryValue: {
    fontSize: 14,
    color: '#1e293b',
  },
  totalDivider: {
    marginVertical: 8,
  },
  totalLabel: {
    fontSize: 16,
    fontWeight: 'bold',
    color: '#1e293b',
  },
  totalValue: {
    fontSize: 16,
    fontWeight: 'bold',
    color: '#1e293b',
  },
  actionContainer: {
    flexDirection: 'row',
    gap: 8,
    marginBottom: 12,
  },
  actionButton: {
    flex: 1,
  },
  trackingSection: {
    backgroundColor: '#f1f5f9',
    padding: 12,
    borderRadius: 8,
  },
  trackingHeader: {
    flexDirection: 'row',
    alignItems: 'center',
    marginBottom: 4,
  },
  trackingTitle: {
    fontSize: 14,
    fontWeight: '500',
    color: '#1e293b',
    marginLeft: 8,
  },
  estimatedDelivery: {
    fontSize: 12,
    color: '#64748b',
    marginLeft: 28,
  },
  bottomPadding: {
    height: 20,
  },
});

export default OrdersScreen;