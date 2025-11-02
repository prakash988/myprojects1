'use client'

import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { Button } from '@/components/ui/button'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs'
import { Input } from '@/components/ui/input'
import { Textarea } from '@/components/ui/textarea'
import { Dialog, DialogContent, DialogDescription, DialogHeader, DialogTitle, DialogTrigger } from '@/components/ui/dialog'
import { Label } from '@/components/ui/label'
import { ShoppingBag, Package, CreditCard, Phone, MessageSquare, Heart, Star } from 'lucide-react'

const customerOrders = [
  { 
    id: 'ORD-001', 
    product: 'Brother XM2701 Lightweight Sewing Machine', 
    amount: 45000, 
    status: 'Delivered', 
    date: '2024-10-10',
    trackingId: 'TRK-XM2701-001'
  },
  { 
    id: 'ORD-002', 
    product: 'Singer Heavy Duty 4452', 
    amount: 32000, 
    status: 'Shipped', 
    date: '2024-10-12',
    trackingId: 'TRK-SG4452-002'
  },
  { 
    id: 'ORD-003', 
    product: 'Madeira Rayon Thread Set', 
    amount: 2499, 
    status: 'Processing', 
    date: '2024-10-13',
    trackingId: 'TRK-MDR-003'
  },
]

const customerProfile = {
  name: 'ABC Textiles Pvt. Ltd.',
  email: 'contact@abctextiles.com',
  phone: '+91 98765 43210',
  address: '123 Textile Street, Mumbai, Maharashtra - 400001',
  customerSince: '2020-03-15',
  totalOrders: 47,
  totalSpent: 1850000,
  loyaltyPoints: 4200,
  preferredPayment: 'Net Banking',
}

const wishlist = [
  { id: 1, name: 'Brother PE770 Embroidery Machine', price: 89999, inStock: true },
  { id: 2, name: 'Janome Memory Craft 6500P', price: 125000, inStock: false },
  { id: 3, name: 'Professional Thread Organizer', price: 1299, inStock: true },
]

const supportTickets = [
  { id: 'SUP-001', subject: 'Thread jamming issue', status: 'Resolved', created: '2024-10-08', priority: 'Medium' },
  { id: 'SUP-002', subject: 'Machine maintenance query', status: 'Open', created: '2024-10-13', priority: 'Low' },
]

const recommendations = [
  { id: 1, name: 'Universal Needles Pack', price: 199, reason: 'Based on your recent purchases' },
  { id: 2, name: 'Sewing Machine Oil', price: 299, reason: 'Recommended for machine maintenance' },
  { id: 3, name: 'Embroidery Hoop Set', price: 899, reason: 'Perfect with your embroidery machine' },
]

export function CustomerDashboard() {
  return (
    <div className="space-y-6">
      {/* Customer Overview Cards */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Total Orders</CardTitle>
            <ShoppingBag className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{customerProfile.totalOrders}</div>
            <div className="text-xs text-muted-foreground">
              Since {new Date(customerProfile.customerSince).toLocaleDateString()}
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Total Spent</CardTitle>
            <CreditCard className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">₹{customerProfile.totalSpent.toLocaleString()}</div>
            <div className="text-xs text-green-600">
              VIP Customer Status
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Loyalty Points</CardTitle>
            <Star className="h-4 w-4 text-yellow-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{customerProfile.loyaltyPoints.toLocaleString()}</div>
            <div className="text-xs text-muted-foreground">
              ≈ ₹{(customerProfile.loyaltyPoints * 0.5).toLocaleString()} value
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Active Support</CardTitle>
            <MessageSquare className="h-4 w-4 text-blue-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{supportTickets.filter(t => t.status === 'Open').length}</div>
            <div className="text-xs text-muted-foreground">
              Open tickets
            </div>
          </CardContent>
        </Card>
      </div>

      {/* Customer Tabs */}
      <Tabs defaultValue="orders" className="space-y-4">
        <TabsList className="grid w-full grid-cols-5">
          <TabsTrigger value="orders">My Orders</TabsTrigger>
          <TabsTrigger value="wishlist">Wishlist</TabsTrigger>
          <TabsTrigger value="support">Support</TabsTrigger>
          <TabsTrigger value="profile">Profile</TabsTrigger>
          <TabsTrigger value="recommendations">For You</TabsTrigger>
        </TabsList>

        {/* Orders Tab */}
        <TabsContent value="orders" className="space-y-4">
          <Card>
            <CardHeader>
              <CardTitle>Order History</CardTitle>
              <CardDescription>Track and manage your orders</CardDescription>
            </CardHeader>
            <CardContent>
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead>Order ID</TableHead>
                    <TableHead>Product</TableHead>
                    <TableHead>Amount</TableHead>
                    <TableHead>Status</TableHead>
                    <TableHead>Date</TableHead>
                    <TableHead>Actions</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {customerOrders.map((order) => (
                    <TableRow key={order.id}>
                      <TableCell className="font-medium">{order.id}</TableCell>
                      <TableCell className="max-w-xs truncate">{order.product}</TableCell>
                      <TableCell>₹{order.amount.toLocaleString()}</TableCell>
                      <TableCell>
                        <Badge variant={
                          order.status === 'Delivered' ? 'outline' :
                          order.status === 'Shipped' ? 'default' : 'secondary'
                        }>
                          {order.status}
                        </Badge>
                      </TableCell>
                      <TableCell>{new Date(order.date).toLocaleDateString()}</TableCell>
                      <TableCell>
                        <div className="flex space-x-2">
                          <Button size="sm" variant="outline">Track</Button>
                          {order.status === 'Delivered' && (
                            <Button size="sm" variant="outline">Review</Button>
                          )}
                        </div>
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Wishlist Tab */}
        <TabsContent value="wishlist" className="space-y-4">
          <Card>
            <CardHeader>
              <CardTitle>My Wishlist ({wishlist.length})</CardTitle>
              <CardDescription>Items you want to purchase later</CardDescription>
            </CardHeader>
            <CardContent>
              <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                {wishlist.map((item) => (
                  <Card key={item.id} className="relative">
                    <CardContent className="p-4">
                      <div className="absolute top-2 right-2">
                        <Button size="sm" variant="ghost" className="h-8 w-8 p-0">
                          <Heart className="h-4 w-4 fill-red-500 text-red-500" />
                        </Button>
                      </div>
                      <div className="aspect-square bg-gray-200 rounded-md mb-4 flex items-center justify-center">
                        <Package className="h-8 w-8 text-gray-400" />
                      </div>
                      <h3 className="font-semibold text-sm mb-2">{item.name}</h3>
                      <div className="flex items-center justify-between mb-3">
                        <span className="text-lg font-bold">₹{item.price.toLocaleString()}</span>
                        <Badge variant={item.inStock ? 'default' : 'destructive'}>
                          {item.inStock ? 'In Stock' : 'Out of Stock'}
                        </Badge>
                      </div>
                      <div className="flex space-x-2">
                        <Button size="sm" className="flex-1" disabled={!item.inStock}>
                          Add to Cart
                        </Button>
                        <Button size="sm" variant="outline">Remove</Button>
                      </div>
                    </CardContent>
                  </Card>
                ))}
              </div>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Support Tab */}
        <TabsContent value="support" className="space-y-4">
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
            <Card>
              <CardHeader>
                <div className="flex justify-between items-center">
                  <div>
                    <CardTitle>Support Tickets</CardTitle>
                    <CardDescription>Your support requests and queries</CardDescription>
                  </div>
                  <Dialog>
                    <DialogTrigger asChild>
                      <Button>New Ticket</Button>
                    </DialogTrigger>
                    <DialogContent>
                      <DialogHeader>
                        <DialogTitle>Create Support Ticket</DialogTitle>
                        <DialogDescription>Describe your issue and we'll help you resolve it</DialogDescription>
                      </DialogHeader>
                      <div className="space-y-4">
                        <div>
                          <Label htmlFor="subject">Subject</Label>
                          <Input id="subject" placeholder="Brief description of your issue" />
                        </div>
                        <div>
                          <Label htmlFor="description">Description</Label>
                          <Textarea id="description" placeholder="Please provide detailed information about your issue" />
                        </div>
                        <div className="flex justify-end space-x-2">
                          <Button variant="outline">Cancel</Button>
                          <Button>Submit Ticket</Button>
                        </div>
                      </div>
                    </DialogContent>
                  </Dialog>
                </div>
              </CardHeader>
              <CardContent>
                <Table>
                  <TableHeader>
                    <TableRow>
                      <TableHead>Ticket ID</TableHead>
                      <TableHead>Subject</TableHead>
                      <TableHead>Status</TableHead>
                      <TableHead>Created</TableHead>
                      <TableHead>Actions</TableHead>
                    </TableRow>
                  </TableHeader>
                  <TableBody>
                    {supportTickets.map((ticket) => (
                      <TableRow key={ticket.id}>
                        <TableCell className="font-medium">{ticket.id}</TableCell>
                        <TableCell>{ticket.subject}</TableCell>
                        <TableCell>
                          <Badge variant={ticket.status === 'Open' ? 'destructive' : 'outline'}>
                            {ticket.status}
                          </Badge>
                        </TableCell>
                        <TableCell>{new Date(ticket.created).toLocaleDateString()}</TableCell>
                        <TableCell>
                          <Button size="sm" variant="outline">View</Button>
                        </TableCell>
                      </TableRow>
                    ))}
                  </TableBody>
                </Table>
              </CardContent>
            </Card>

            <Card>
              <CardHeader>
                <CardTitle>Quick Support</CardTitle>
                <CardDescription>Get immediate assistance</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <Button className="w-full justify-start">
                  <MessageSquare className="mr-2 h-4 w-4" />
                  Start Live Chat
                </Button>
                <Button className="w-full justify-start" variant="outline">
                  <Phone className="mr-2 h-4 w-4" />
                  Request Callback
                </Button>
                <Button className="w-full justify-start" variant="outline">
                  <Package className="mr-2 h-4 w-4" />
                  Track Order
                </Button>
                <div className="pt-4 border-t">
                  <h4 className="font-semibold mb-2">Contact Information</h4>
                  <p className="text-sm text-muted-foreground">Phone: +91 1800-LEO-7G7G</p>
                  <p className="text-sm text-muted-foreground">Email: support@leo7g.com</p>
                  <p className="text-sm text-muted-foreground">Hours: 9 AM - 7 PM (Mon-Sat)</p>
                </div>
              </CardContent>
            </Card>
          </div>
        </TabsContent>

        {/* Profile Tab */}
        <TabsContent value="profile" className="space-y-4">
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
            <Card>
              <CardHeader>
                <CardTitle>Profile Information</CardTitle>
                <CardDescription>Manage your account details</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <div>
                  <Label htmlFor="company">Company Name</Label>
                  <Input id="company" value={customerProfile.name} />
                </div>
                <div>
                  <Label htmlFor="email">Email</Label>
                  <Input id="email" type="email" value={customerProfile.email} />
                </div>
                <div>
                  <Label htmlFor="phone">Phone</Label>
                  <Input id="phone" value={customerProfile.phone} />
                </div>
                <div>
                  <Label htmlFor="address">Address</Label>
                  <Textarea id="address" value={customerProfile.address} />
                </div>
                <Button>Update Profile</Button>
              </CardContent>
            </Card>

            <Card>
              <CardHeader>
                <CardTitle>Account Summary</CardTitle>
                <CardDescription>Your account statistics</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <div className="flex justify-between items-center py-2 border-b">
                  <span className="text-sm font-medium">Customer Since</span>
                  <span className="text-sm">{new Date(customerProfile.customerSince).toLocaleDateString()}</span>
                </div>
                <div className="flex justify-between items-center py-2 border-b">
                  <span className="text-sm font-medium">Total Orders</span>
                  <span className="text-sm font-bold">{customerProfile.totalOrders}</span>
                </div>
                <div className="flex justify-between items-center py-2 border-b">
                  <span className="text-sm font-medium">Total Spent</span>
                  <span className="text-sm font-bold">₹{customerProfile.totalSpent.toLocaleString()}</span>
                </div>
                <div className="flex justify-between items-center py-2 border-b">
                  <span className="text-sm font-medium">Loyalty Points</span>
                  <span className="text-sm font-bold text-yellow-600">{customerProfile.loyaltyPoints}</span>
                </div>
                <div className="flex justify-between items-center py-2">
                  <span className="text-sm font-medium">Customer Status</span>
                  <Badge>VIP Customer</Badge>
                </div>
              </CardContent>
            </Card>
          </div>
        </TabsContent>

        {/* Recommendations Tab */}
        <TabsContent value="recommendations" className="space-y-4">
          <Card>
            <CardHeader>
              <CardTitle>Recommended for You</CardTitle>
              <CardDescription>Products selected based on your purchase history</CardDescription>
            </CardHeader>
            <CardContent>
              <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                {recommendations.map((product) => (
                  <Card key={product.id}>
                    <CardContent className="p-4">
                      <div className="aspect-square bg-gray-200 rounded-md mb-4 flex items-center justify-center">
                        <Package className="h-8 w-8 text-gray-400" />
                      </div>
                      <h3 className="font-semibold text-sm mb-2">{product.name}</h3>
                      <p className="text-xs text-muted-foreground mb-3">{product.reason}</p>
                      <div className="flex items-center justify-between mb-3">
                        <span className="text-lg font-bold">₹{product.price.toLocaleString()}</span>
                      </div>
                      <div className="flex space-x-2">
                        <Button size="sm" className="flex-1">Add to Cart</Button>
                        <Button size="sm" variant="outline">
                          <Heart className="h-4 w-4" />
                        </Button>
                      </div>
                    </CardContent>
                  </Card>
                ))}
              </div>
            </CardContent>
          </Card>
        </TabsContent>
      </Tabs>
    </div>
  )
}