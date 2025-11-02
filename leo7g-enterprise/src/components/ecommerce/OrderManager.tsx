'use client'

import { useState, useEffect } from 'react'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from '@/components/ui/select'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs'
import { Dialog, DialogContent, DialogDescription, DialogHeader, DialogTitle, DialogTrigger } from '@/components/ui/dialog'
import { Label } from '@/components/ui/label'
import { Textarea } from '@/components/ui/textarea'
import { ShoppingCart, Package, Truck, CheckCircle, Clock, AlertCircle, Eye, Edit } from 'lucide-react'

interface Order {
  id: string
  customer: {
    name: string
    email: string
    phone: string
    address: string
  }
  items: {
    id: string
    name: string
    sku: string
    quantity: number
    price: number
    image?: string
  }[]
  status: 'Pending' | 'Processing' | 'Shipped' | 'Delivered' | 'Cancelled' | 'Returned'
  paymentStatus: 'Pending' | 'Paid' | 'Failed' | 'Refunded'
  total: number
  subtotal: number
  tax: number
  shipping: number
  discount: number
  createdAt: string
  updatedAt: string
  trackingId?: string
  estimatedDelivery?: string
  notes?: string
}

const mockOrders: Order[] = [
  {
    id: 'ORD-001',
    customer: {
      name: 'ABC Textiles Pvt. Ltd.',
      email: 'contact@abctextiles.com',
      phone: '+91 98765 43210',
      address: '123 Textile Street, Mumbai, Maharashtra - 400001'
    },
    items: [
      {
        id: '1',
        name: 'Brother XM2701 Lightweight Sewing Machine',
        sku: 'BR-XM2701',
        quantity: 2,
        price: 15999
      }
    ],
    status: 'Processing',
    paymentStatus: 'Paid',
    subtotal: 31998,
    tax: 5759.64,
    shipping: 0,
    discount: 1600,
    total: 36157.64,
    createdAt: '2024-10-13T10:30:00Z',
    updatedAt: '2024-10-13T14:20:00Z',
    trackingId: 'TRK-XM2701-001'
  },
  {
    id: 'ORD-002',
    customer: {
      name: 'Fashion Hub',
      email: 'info@fashionhub.com',
      phone: '+91 87654 32109',
      address: '456 Fashion Street, Delhi - 110001'
    },
    items: [
      {
        id: '2',
        name: 'Singer Heavy Duty 4452',
        sku: 'SG-HD4452',
        quantity: 1,
        price: 12999
      },
      {
        id: '5',
        name: 'Madeira Rayon Thread Set',
        sku: 'MDR-RAYON-40',
        quantity: 3,
        price: 2499
      }
    ],
    status: 'Shipped',
    paymentStatus: 'Paid',
    subtotal: 20496,
    tax: 3689.28,
    shipping: 200,
    discount: 0,
    total: 24385.28,
    createdAt: '2024-10-12T15:45:00Z',
    updatedAt: '2024-10-13T09:15:00Z',
    trackingId: 'TRK-MIX-002',
    estimatedDelivery: '2024-10-16'
  },
  {
    id: 'ORD-003',
    customer: {
      name: 'Craft Corner',
      email: 'hello@craftcorner.com',
      phone: '+91 76543 21098',
      address: '789 Craft Lane, Bangalore - 560001'
    },
    items: [
      {
        id: '4',
        name: 'Brother PE770 Embroidery Machine',
        sku: 'BR-PE770',
        quantity: 1,
        price: 89999
      }
    ],
    status: 'Delivered',
    paymentStatus: 'Paid',
    subtotal: 89999,
    tax: 16199.82,
    shipping: 0,
    discount: 9000,
    total: 97198.82,
    createdAt: '2024-10-10T11:20:00Z',
    updatedAt: '2024-10-13T16:30:00Z',
    trackingId: 'TRK-PE770-003'
  }
]

const statusColors = {
  'Pending': 'destructive',
  'Processing': 'default',
  'Shipped': 'secondary',
  'Delivered': 'outline',
  'Cancelled': 'destructive',
  'Returned': 'destructive'
} as const

const paymentStatusColors = {
  'Pending': 'destructive',
  'Paid': 'outline',
  'Failed': 'destructive',
  'Refunded': 'secondary'
} as const

export function OrderManager() {
  const [orders, setOrders] = useState<Order[]>(mockOrders)
  const [selectedOrder, setSelectedOrder] = useState<Order | null>(null)
  const [statusFilter, setStatusFilter] = useState<string>('all')
  const [searchQuery, setSearchQuery] = useState('')
  
  const filteredOrders = orders.filter(order => {
    const matchesStatus = statusFilter === 'all' || order.status === statusFilter
    const matchesSearch = order.id.toLowerCase().includes(searchQuery.toLowerCase()) ||
                         order.customer.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
                         order.customer.email.toLowerCase().includes(searchQuery.toLowerCase())
    return matchesStatus && matchesSearch
  })

  const orderStats = {
    total: orders.length,
    pending: orders.filter(o => o.status === 'Pending').length,
    processing: orders.filter(o => o.status === 'Processing').length,
    shipped: orders.filter(o => o.status === 'Shipped').length,
    delivered: orders.filter(o => o.status === 'Delivered').length,
    totalRevenue: orders.reduce((sum, o) => sum + o.total, 0)
  }

  const updateOrderStatus = (orderId: string, newStatus: Order['status']) => {
    setOrders(orders.map(order => 
      order.id === orderId 
        ? { ...order, status: newStatus, updatedAt: new Date().toISOString() }
        : order
    ))
  }

  const getStatusIcon = (status: Order['status']) => {
    switch (status) {
      case 'Pending':
        return <Clock className="h-4 w-4" />
      case 'Processing':
        return <Package className="h-4 w-4" />
      case 'Shipped':
        return <Truck className="h-4 w-4" />
      case 'Delivered':
        return <CheckCircle className="h-4 w-4" />
      case 'Cancelled':
      case 'Returned':
        return <AlertCircle className="h-4 w-4" />
      default:
        return <Clock className="h-4 w-4" />
    }
  }

  return (
    <div className="space-y-6">
      {/* Order Stats */}
      <div className="grid grid-cols-1 md:grid-cols-3 lg:grid-cols-6 gap-4">
        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Total Orders</CardTitle>
            <ShoppingCart className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{orderStats.total}</div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Pending</CardTitle>
            <Clock className="h-4 w-4 text-orange-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{orderStats.pending}</div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Processing</CardTitle>
            <Package className="h-4 w-4 text-blue-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{orderStats.processing}</div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Shipped</CardTitle>
            <Truck className="h-4 w-4 text-purple-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{orderStats.shipped}</div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Delivered</CardTitle>
            <CheckCircle className="h-4 w-4 text-green-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{orderStats.delivered}</div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Revenue</CardTitle>
            <ShoppingCart className="h-4 w-4 text-green-500" />
          </CardHeader>
          <CardContent>
            <div className="text-lg font-bold">₹{orderStats.totalRevenue.toLocaleString()}</div>
          </CardContent>
        </Card>
      </div>

      {/* Order Management */}
      <Card>
        <CardHeader>
          <div className="flex justify-between items-center">
            <div>
              <CardTitle>Order Management</CardTitle>
              <CardDescription>Track and manage customer orders</CardDescription>
            </div>
          </div>
          <div className="flex space-x-4">
            <Input
              placeholder="Search orders..."
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
              className="max-w-sm"
            />
            <Select value={statusFilter} onValueChange={setStatusFilter}>
              <SelectTrigger className="w-40">
                <SelectValue placeholder="Filter by status" />
              </SelectTrigger>
              <SelectContent>
                <SelectItem value="all">All Orders</SelectItem>
                <SelectItem value="Pending">Pending</SelectItem>
                <SelectItem value="Processing">Processing</SelectItem>
                <SelectItem value="Shipped">Shipped</SelectItem>
                <SelectItem value="Delivered">Delivered</SelectItem>
                <SelectItem value="Cancelled">Cancelled</SelectItem>
              </SelectContent>
            </Select>
          </div>
        </CardHeader>
        <CardContent>
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Order ID</TableHead>
                <TableHead>Customer</TableHead>
                <TableHead>Items</TableHead>
                <TableHead>Total</TableHead>
                <TableHead>Status</TableHead>
                <TableHead>Payment</TableHead>
                <TableHead>Date</TableHead>
                <TableHead>Actions</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {filteredOrders.map((order) => (
                <TableRow key={order.id}>
                  <TableCell className="font-medium">{order.id}</TableCell>
                  <TableCell>
                    <div>
                      <div className="font-medium">{order.customer.name}</div>
                      <div className="text-sm text-muted-foreground">{order.customer.email}</div>
                    </div>
                  </TableCell>
                  <TableCell>
                    <div className="text-sm">
                      {order.items.length} item{order.items.length > 1 ? 's' : ''}
                    </div>
                    <div className="text-xs text-muted-foreground">
                      {order.items.map(item => item.name).join(', ').substring(0, 50)}...
                    </div>
                  </TableCell>
                  <TableCell className="font-medium">₹{order.total.toLocaleString()}</TableCell>
                  <TableCell>
                    <div className="flex items-center space-x-2">
                      {getStatusIcon(order.status)}
                      <Badge variant={statusColors[order.status]}>
                        {order.status}
                      </Badge>
                    </div>
                  </TableCell>
                  <TableCell>
                    <Badge variant={paymentStatusColors[order.paymentStatus]}>
                      {order.paymentStatus}
                    </Badge>
                  </TableCell>
                  <TableCell className="text-sm">
                    {new Date(order.createdAt).toLocaleDateString()}
                  </TableCell>
                  <TableCell>
                    <div className="flex space-x-2">
                      <Dialog>
                        <DialogTrigger asChild>
                          <Button 
                            size="sm" 
                            variant="outline"
                            onClick={() => setSelectedOrder(order)}
                          >
                            <Eye className="h-3 w-3 mr-1" />
                            View
                          </Button>
                        </DialogTrigger>
                        <DialogContent className="max-w-4xl">
                          <DialogHeader>
                            <DialogTitle>Order Details - {selectedOrder?.id}</DialogTitle>
                            <DialogDescription>Complete order information and management</DialogDescription>
                          </DialogHeader>
                          
                          {selectedOrder && (
                            <Tabs defaultValue="details" className="w-full">
                              <TabsList className="grid w-full grid-cols-3">
                                <TabsTrigger value="details">Order Details</TabsTrigger>
                                <TabsTrigger value="items">Items</TabsTrigger>
                                <TabsTrigger value="tracking">Tracking</TabsTrigger>
                              </TabsList>
                              
                              <TabsContent value="details" className="space-y-4">
                                <div className="grid grid-cols-2 gap-6">
                                  <Card>
                                    <CardHeader>
                                      <CardTitle className="text-lg">Customer Information</CardTitle>
                                    </CardHeader>
                                    <CardContent className="space-y-2">
                                      <div><strong>Name:</strong> {selectedOrder.customer.name}</div>
                                      <div><strong>Email:</strong> {selectedOrder.customer.email}</div>
                                      <div><strong>Phone:</strong> {selectedOrder.customer.phone}</div>
                                      <div><strong>Address:</strong> {selectedOrder.customer.address}</div>
                                    </CardContent>
                                  </Card>
                                  
                                  <Card>
                                    <CardHeader>
                                      <CardTitle className="text-lg">Order Summary</CardTitle>
                                    </CardHeader>
                                    <CardContent className="space-y-2">
                                      <div className="flex justify-between">
                                        <span>Subtotal:</span>
                                        <span>₹{selectedOrder.subtotal.toLocaleString()}</span>
                                      </div>
                                      <div className="flex justify-between">
                                        <span>Tax:</span>
                                        <span>₹{selectedOrder.tax.toLocaleString()}</span>
                                      </div>
                                      <div className="flex justify-between">
                                        <span>Shipping:</span>
                                        <span>₹{selectedOrder.shipping.toLocaleString()}</span>
                                      </div>
                                      <div className="flex justify-between">
                                        <span>Discount:</span>
                                        <span>-₹{selectedOrder.discount.toLocaleString()}</span>
                                      </div>
                                      <div className="flex justify-between font-bold border-t pt-2">
                                        <span>Total:</span>
                                        <span>₹{selectedOrder.total.toLocaleString()}</span>
                                      </div>
                                    </CardContent>
                                  </Card>
                                </div>
                                
                                <Card>
                                  <CardHeader>
                                    <CardTitle className="text-lg">Update Order Status</CardTitle>
                                  </CardHeader>
                                  <CardContent>
                                    <div className="flex items-center space-x-4">
                                      <Select 
                                        value={selectedOrder.status} 
                                        onValueChange={(value) => updateOrderStatus(selectedOrder.id, value as Order['status'])}
                                      >
                                        <SelectTrigger className="w-48">
                                          <SelectValue />
                                        </SelectTrigger>
                                        <SelectContent>
                                          <SelectItem value="Pending">Pending</SelectItem>
                                          <SelectItem value="Processing">Processing</SelectItem>
                                          <SelectItem value="Shipped">Shipped</SelectItem>
                                          <SelectItem value="Delivered">Delivered</SelectItem>
                                          <SelectItem value="Cancelled">Cancelled</SelectItem>
                                          <SelectItem value="Returned">Returned</SelectItem>
                                        </SelectContent>
                                      </Select>
                                      <Button>Update Status</Button>
                                    </div>
                                  </CardContent>
                                </Card>
                              </TabsContent>
                              
                              <TabsContent value="items" className="space-y-4">
                                <Table>
                                  <TableHeader>
                                    <TableRow>
                                      <TableHead>Product</TableHead>
                                      <TableHead>SKU</TableHead>
                                      <TableHead>Quantity</TableHead>
                                      <TableHead>Price</TableHead>
                                      <TableHead>Total</TableHead>
                                    </TableRow>
                                  </TableHeader>
                                  <TableBody>
                                    {selectedOrder.items.map((item) => (
                                      <TableRow key={item.id}>
                                        <TableCell className="font-medium">{item.name}</TableCell>
                                        <TableCell>{item.sku}</TableCell>
                                        <TableCell>{item.quantity}</TableCell>
                                        <TableCell>₹{item.price.toLocaleString()}</TableCell>
                                        <TableCell>₹{(item.price * item.quantity).toLocaleString()}</TableCell>
                                      </TableRow>
                                    ))}
                                  </TableBody>
                                </Table>
                              </TabsContent>
                              
                              <TabsContent value="tracking" className="space-y-4">
                                <Card>
                                  <CardHeader>
                                    <CardTitle className="text-lg">Shipping & Tracking</CardTitle>
                                  </CardHeader>
                                  <CardContent className="space-y-4">
                                    <div>
                                      <Label htmlFor="tracking">Tracking ID</Label>
                                      <Input 
                                        id="tracking" 
                                        value={selectedOrder.trackingId || ''} 
                                        placeholder="Enter tracking ID"
                                      />
                                    </div>
                                    <div>
                                      <Label htmlFor="delivery">Estimated Delivery</Label>
                                      <Input 
                                        id="delivery" 
                                        type="date"
                                        value={selectedOrder.estimatedDelivery?.split('T')[0] || ''} 
                                      />
                                    </div>
                                    <div>
                                      <Label htmlFor="notes">Internal Notes</Label>
                                      <Textarea 
                                        id="notes" 
                                        value={selectedOrder.notes || ''} 
                                        placeholder="Add internal notes..."
                                      />
                                    </div>
                                    <Button>Update Tracking Info</Button>
                                  </CardContent>
                                </Card>
                              </TabsContent>
                            </Tabs>
                          )}
                        </DialogContent>
                      </Dialog>
                    </div>
                  </TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </CardContent>
      </Card>
    </div>
  )
}