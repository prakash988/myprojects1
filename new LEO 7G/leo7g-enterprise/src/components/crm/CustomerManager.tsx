'use client'

import { useState } from 'react'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Textarea } from '@/components/ui/textarea'
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from '@/components/ui/select'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs'
import { Dialog, DialogContent, DialogDescription, DialogHeader, DialogTitle, DialogTrigger } from '@/components/ui/dialog'
import { Label } from '@/components/ui/label'
import { Progress } from '@/components/ui/progress'
import { Users, UserPlus, Phone, Mail, MapPin, Calendar, DollarSign, TrendingUp, Star, Activity } from 'lucide-react'

interface Customer {
  id: string
  name: string
  email: string
  phone: string
  company?: string
  address: string
  city: string
  state: string
  pincode: string
  customerType: 'Individual' | 'Business' | 'Enterprise'
  status: 'Active' | 'Inactive' | 'Lead' | 'Prospect'
  source: 'Website' | 'IndiaMART' | 'Referral' | 'Social Media' | 'Cold Call'
  assignedTo: string
  totalOrders: number
  totalSpent: number
  lastOrderDate?: string
  lastContactDate?: string
  notes: string
  tags: string[]
  createdAt: string
  updatedAt: string
}

interface Lead {
  id: string
  name: string
  email: string
  phone: string
  company?: string
  source: string
  status: 'New' | 'Contacted' | 'Qualified' | 'Proposal' | 'Negotiation' | 'Won' | 'Lost'
  priority: 'Low' | 'Medium' | 'High' | 'Critical'
  estimatedValue: number
  probability: number
  expectedCloseDate?: string
  assignedTo: string
  lastActivity?: string
  notes: string
  createdAt: string
  updatedAt: string
}

const mockCustomers: Customer[] = [
  {
    id: '1',
    name: 'ABC Textiles Pvt. Ltd.',
    email: 'contact@abctextiles.com',
    phone: '+91 98765 43210',
    company: 'ABC Textiles Pvt. Ltd.',
    address: '123 Textile Street',
    city: 'Mumbai',
    state: 'Maharashtra',
    pincode: '400001',
    customerType: 'Enterprise',
    status: 'Active',
    source: 'IndiaMART',
    assignedTo: 'Rajesh Kumar',
    totalOrders: 47,
    totalSpent: 1850000,
    lastOrderDate: '2024-10-10',
    lastContactDate: '2024-10-13',
    notes: 'VIP customer, prefers bulk orders',
    tags: ['VIP', 'Bulk Orders', 'Textiles'],
    createdAt: '2020-03-15T10:00:00Z',
    updatedAt: '2024-10-13T16:30:00Z'
  },
  {
    id: '2',
    name: 'Fashion Hub',
    email: 'info@fashionhub.com',
    phone: '+91 87654 32109',
    company: 'Fashion Hub',
    address: '456 Fashion Street',
    city: 'Delhi',
    state: 'Delhi',
    pincode: '110001',
    customerType: 'Business',
    status: 'Active',
    source: 'Website',
    assignedTo: 'Priya Sharma',
    totalOrders: 23,
    totalSpent: 950000,
    lastOrderDate: '2024-10-12',
    lastContactDate: '2024-10-12',
    notes: 'Interested in embroidery machines',
    tags: ['Fashion', 'Embroidery'],
    createdAt: '2021-07-20T14:30:00Z',
    updatedAt: '2024-10-12T18:45:00Z'
  }
]

const mockLeads: Lead[] = [
  {
    id: '1',
    name: 'Design Studio Pro',
    email: 'contact@designstudiopro.com',
    phone: '+91 99887 76655',
    company: 'Design Studio Pro',
    source: 'IndiaMART',
    status: 'Qualified',
    priority: 'High',
    estimatedValue: 250000,
    probability: 75,
    expectedCloseDate: '2024-10-25',
    assignedTo: 'Amit Singh',
    lastActivity: 'Demo scheduled for tomorrow',
    notes: 'Looking for industrial sewing machines',
    createdAt: '2024-10-10T09:15:00Z',
    updatedAt: '2024-10-13T11:20:00Z'
  },
  {
    id: '2',
    name: 'Craft Corner Ltd.',
    email: 'hello@craftcorner.com',
    phone: '+91 88776 65544',
    company: 'Craft Corner Ltd.',
    source: 'Website',
    status: 'Proposal',
    priority: 'Medium',
    estimatedValue: 180000,
    probability: 60,
    expectedCloseDate: '2024-10-30',
    assignedTo: 'Sneha Patel',
    lastActivity: 'Proposal sent, awaiting response',
    notes: 'Interested in Brother embroidery machines',
    createdAt: '2024-10-08T16:45:00Z',
    updatedAt: '2024-10-13T14:10:00Z'
  }
]

const statusColors = {
  'Active': 'default',
  'Inactive': 'secondary',
  'Lead': 'destructive',
  'Prospect': 'secondary'
} as const

const leadStatusColors = {
  'New': 'destructive',
  'Contacted': 'secondary',
  'Qualified': 'default',
  'Proposal': 'secondary',
  'Negotiation': 'default',
  'Won': 'outline',
  'Lost': 'destructive'
} as const

const priorityColors = {
  'Low': 'secondary',
  'Medium': 'default',
  'High': 'destructive',
  'Critical': 'destructive'
} as const

export function CustomerManager() {
  const [customers, setCustomers] = useState<Customer[]>(mockCustomers)
  const [leads, setLeads] = useState<Lead[]>(mockLeads)
  const [selectedCustomer, setSelectedCustomer] = useState<Customer | null>(null)
  const [selectedLead, setSelectedLead] = useState<Lead | null>(null)
  const [isAddCustomerOpen, setIsAddCustomerOpen] = useState(false)
  const [isAddLeadOpen, setIsAddLeadOpen] = useState(false)

  const customerStats = {
    totalCustomers: customers.length,
    activeCustomers: customers.filter(c => c.status === 'Active').length,
    totalRevenue: customers.reduce((sum, c) => sum + c.totalSpent, 0),
    avgOrderValue: customers.reduce((sum, c) => sum + c.totalSpent, 0) / customers.reduce((sum, c) => sum + c.totalOrders, 0) || 0
  }

  const leadStats = {
    totalLeads: leads.length,
    qualifiedLeads: leads.filter(l => l.status === 'Qualified' || l.status === 'Proposal' || l.status === 'Negotiation').length,
    totalPipeline: leads.reduce((sum, l) => sum + l.estimatedValue, 0),
    avgProbability: leads.reduce((sum, l) => sum + l.probability, 0) / leads.length || 0
  }

  return (
    <div className="space-y-6">
      {/* CRM Stats */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Total Customers</CardTitle>
            <Users className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{customerStats.totalCustomers}</div>
            <div className="text-xs text-green-600">
              {customerStats.activeCustomers} active customers
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Total Revenue</CardTitle>
            <DollarSign className="h-4 w-4 text-green-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">₹{customerStats.totalRevenue.toLocaleString()}</div>
            <div className="text-xs text-muted-foreground">
              Avg: ₹{customerStats.avgOrderValue.toLocaleString()}
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Active Leads</CardTitle>
            <TrendingUp className="h-4 w-4 text-blue-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{leadStats.totalLeads}</div>
            <div className="text-xs text-muted-foreground">
              {leadStats.qualifiedLeads} qualified
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Pipeline Value</CardTitle>
            <DollarSign className="h-4 w-4 text-purple-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">₹{leadStats.totalPipeline.toLocaleString()}</div>
            <div className="text-xs text-muted-foreground">
              {leadStats.avgProbability.toFixed(0)}% avg probability
            </div>
          </CardContent>
        </Card>
      </div>

      {/* CRM Tabs */}
      <Tabs defaultValue="customers" className="space-y-4">
        <TabsList className="grid w-full grid-cols-3">
          <TabsTrigger value="customers">Customers</TabsTrigger>
          <TabsTrigger value="leads">Leads</TabsTrigger>
          <TabsTrigger value="analytics">Analytics</TabsTrigger>
        </TabsList>

        {/* Customers Tab */}
        <TabsContent value="customers" className="space-y-4">
          <Card>
            <CardHeader>
              <div className="flex justify-between items-center">
                <div>
                  <CardTitle>Customer Management</CardTitle>
                  <CardDescription>Manage your customer relationships</CardDescription>
                </div>
                <Dialog open={isAddCustomerOpen} onOpenChange={setIsAddCustomerOpen}>
                  <DialogTrigger asChild>
                    <Button>
                      <UserPlus className="mr-2 h-4 w-4" />
                      Add Customer
                    </Button>
                  </DialogTrigger>
                  <DialogContent className="max-w-2xl">
                    <DialogHeader>
                      <DialogTitle>Add New Customer</DialogTitle>
                      <DialogDescription>Enter customer information</DialogDescription>
                    </DialogHeader>
                    <div className="grid grid-cols-2 gap-4 py-4">
                      <div>
                        <Label htmlFor="name">Name/Company</Label>
                        <Input id="name" placeholder="Customer name" />
                      </div>
                      <div>
                        <Label htmlFor="email">Email</Label>
                        <Input id="email" type="email" placeholder="customer@email.com" />
                      </div>
                      <div>
                        <Label htmlFor="phone">Phone</Label>
                        <Input id="phone" placeholder="+91 99999 99999" />
                      </div>
                      <div>
                        <Label htmlFor="customerType">Customer Type</Label>
                        <Select>
                          <SelectTrigger>
                            <SelectValue placeholder="Select type" />
                          </SelectTrigger>
                          <SelectContent>
                            <SelectItem value="Individual">Individual</SelectItem>
                            <SelectItem value="Business">Business</SelectItem>
                            <SelectItem value="Enterprise">Enterprise</SelectItem>
                          </SelectContent>
                        </Select>
                      </div>
                      <div className="col-span-2">
                        <Label htmlFor="address">Address</Label>
                        <Textarea id="address" placeholder="Complete address" />
                      </div>
                      <div>
                        <Label htmlFor="city">City</Label>
                        <Input id="city" placeholder="City" />
                      </div>
                      <div>
                        <Label htmlFor="state">State</Label>
                        <Input id="state" placeholder="State" />
                      </div>
                    </div>
                    <div className="flex justify-end space-x-2">
                      <Button variant="outline" onClick={() => setIsAddCustomerOpen(false)}>
                        Cancel
                      </Button>
                      <Button>Add Customer</Button>
                    </div>
                  </DialogContent>
                </Dialog>
              </div>
            </CardHeader>
            <CardContent>
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead>Customer</TableHead>
                    <TableHead>Contact</TableHead>
                    <TableHead>Type</TableHead>
                    <TableHead>Status</TableHead>
                    <TableHead>Orders</TableHead>
                    <TableHead>Total Spent</TableHead>
                    <TableHead>Last Contact</TableHead>
                    <TableHead>Actions</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {customers.map((customer) => (
                    <TableRow key={customer.id}>
                      <TableCell>
                        <div>
                          <div className="font-medium">{customer.name}</div>
                          <div className="text-sm text-muted-foreground">{customer.company}</div>
                        </div>
                      </TableCell>
                      <TableCell>
                        <div className="space-y-1">
                          <div className="flex items-center text-sm">
                            <Mail className="mr-1 h-3 w-3" />
                            {customer.email}
                          </div>
                          <div className="flex items-center text-sm">
                            <Phone className="mr-1 h-3 w-3" />
                            {customer.phone}
                          </div>
                        </div>
                      </TableCell>
                      <TableCell>
                        <Badge variant="outline">{customer.customerType}</Badge>
                      </TableCell>
                      <TableCell>
                        <Badge variant={statusColors[customer.status]}>
                          {customer.status}
                        </Badge>
                      </TableCell>
                      <TableCell className="font-medium">{customer.totalOrders}</TableCell>
                      <TableCell className="font-medium">₹{customer.totalSpent.toLocaleString()}</TableCell>
                      <TableCell className="text-sm">
                        {customer.lastContactDate ? new Date(customer.lastContactDate).toLocaleDateString() : 'Never'}
                      </TableCell>
                      <TableCell>
                        <div className="flex space-x-2">
                          <Button size="sm" variant="outline">View</Button>
                          <Button size="sm" variant="outline">Contact</Button>
                        </div>
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Leads Tab */}
        <TabsContent value="leads" className="space-y-4">
          <Card>
            <CardHeader>
              <div className="flex justify-between items-center">
                <div>
                  <CardTitle>Lead Management</CardTitle>
                  <CardDescription>Track and convert leads to customers</CardDescription>
                </div>
                <Dialog open={isAddLeadOpen} onOpenChange={setIsAddLeadOpen}>
                  <DialogTrigger asChild>
                    <Button>
                      <UserPlus className="mr-2 h-4 w-4" />
                      Add Lead
                    </Button>
                  </DialogTrigger>
                  <DialogContent className="max-w-2xl">
                    <DialogHeader>
                      <DialogTitle>Add New Lead</DialogTitle>
                      <DialogDescription>Enter lead information</DialogDescription>
                    </DialogHeader>
                    <div className="grid grid-cols-2 gap-4 py-4">
                      <div>
                        <Label htmlFor="leadName">Name/Company</Label>
                        <Input id="leadName" placeholder="Lead name" />
                      </div>
                      <div>
                        <Label htmlFor="leadEmail">Email</Label>
                        <Input id="leadEmail" type="email" placeholder="lead@email.com" />
                      </div>
                      <div>
                        <Label htmlFor="leadPhone">Phone</Label>
                        <Input id="leadPhone" placeholder="+91 99999 99999" />
                      </div>
                      <div>
                        <Label htmlFor="source">Source</Label>
                        <Select>
                          <SelectTrigger>
                            <SelectValue placeholder="Lead source" />
                          </SelectTrigger>
                          <SelectContent>
                            <SelectItem value="Website">Website</SelectItem>
                            <SelectItem value="IndiaMART">IndiaMART</SelectItem>
                            <SelectItem value="Referral">Referral</SelectItem>
                            <SelectItem value="Social Media">Social Media</SelectItem>
                            <SelectItem value="Cold Call">Cold Call</SelectItem>
                          </SelectContent>
                        </Select>
                      </div>
                      <div>
                        <Label htmlFor="priority">Priority</Label>
                        <Select>
                          <SelectTrigger>
                            <SelectValue placeholder="Select priority" />
                          </SelectTrigger>
                          <SelectContent>
                            <SelectItem value="Low">Low</SelectItem>
                            <SelectItem value="Medium">Medium</SelectItem>
                            <SelectItem value="High">High</SelectItem>
                            <SelectItem value="Critical">Critical</SelectItem>
                          </SelectContent>
                        </Select>
                      </div>
                      <div>
                        <Label htmlFor="estimatedValue">Estimated Value (₹)</Label>
                        <Input id="estimatedValue" type="number" placeholder="0" />
                      </div>
                      <div className="col-span-2">
                        <Label htmlFor="leadNotes">Notes</Label>
                        <Textarea id="leadNotes" placeholder="Lead requirements and notes" />
                      </div>
                    </div>
                    <div className="flex justify-end space-x-2">
                      <Button variant="outline" onClick={() => setIsAddLeadOpen(false)}>
                        Cancel
                      </Button>
                      <Button>Add Lead</Button>
                    </div>
                  </DialogContent>
                </Dialog>
              </div>
            </CardHeader>
            <CardContent>
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead>Lead</TableHead>
                    <TableHead>Contact</TableHead>
                    <TableHead>Source</TableHead>
                    <TableHead>Status</TableHead>
                    <TableHead>Priority</TableHead>
                    <TableHead>Value</TableHead>
                    <TableHead>Probability</TableHead>
                    <TableHead>Actions</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {leads.map((lead) => (
                    <TableRow key={lead.id}>
                      <TableCell>
                        <div>
                          <div className="font-medium">{lead.name}</div>
                          <div className="text-sm text-muted-foreground">{lead.company}</div>
                        </div>
                      </TableCell>
                      <TableCell>
                        <div className="space-y-1">
                          <div className="flex items-center text-sm">
                            <Mail className="mr-1 h-3 w-3" />
                            {lead.email}
                          </div>
                          <div className="flex items-center text-sm">
                            <Phone className="mr-1 h-3 w-3" />
                            {lead.phone}
                          </div>
                        </div>
                      </TableCell>
                      <TableCell>
                        <Badge variant="outline">{lead.source}</Badge>
                      </TableCell>
                      <TableCell>
                        <Badge variant={leadStatusColors[lead.status]}>
                          {lead.status}
                        </Badge>
                      </TableCell>
                      <TableCell>
                        <Badge variant={priorityColors[lead.priority]}>
                          {lead.priority}
                        </Badge>
                      </TableCell>
                      <TableCell className="font-medium">₹{lead.estimatedValue.toLocaleString()}</TableCell>
                      <TableCell>
                        <div className="flex items-center space-x-2">
                          <Progress value={lead.probability} className="w-16 h-2" />
                          <span className="text-sm">{lead.probability}%</span>
                        </div>
                      </TableCell>
                      <TableCell>
                        <div className="flex space-x-2">
                          <Button size="sm" variant="outline">Update</Button>
                          <Button size="sm" variant="outline">Convert</Button>
                        </div>
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Analytics Tab */}
        <TabsContent value="analytics" className="space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
            <Card>
              <CardHeader>
                <CardTitle>Customer Insights</CardTitle>
                <CardDescription>Key customer analytics</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Customer Retention Rate</span>
                  <span className="text-sm font-bold">87%</span>
                </div>
                <Progress value={87} className="h-2" />
                
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Customer Satisfaction</span>
                  <span className="text-sm font-bold">94%</span>
                </div>
                <Progress value={94} className="h-2" />
                
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Repeat Purchase Rate</span>
                  <span className="text-sm font-bold">76%</span>
                </div>
                <Progress value={76} className="h-2" />
              </CardContent>
            </Card>

            <Card>
              <CardHeader>
                <CardTitle>Lead Conversion</CardTitle>
                <CardDescription>Lead pipeline performance</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Lead to Customer Rate</span>
                  <span className="text-sm font-bold">42%</span>
                </div>
                <Progress value={42} className="h-2" />
                
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Avg. Sales Cycle</span>
                  <span className="text-sm font-bold">18 days</span>
                </div>
                
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Pipeline Health</span>
                  <span className="text-sm font-bold text-green-600">Excellent</span>
                </div>
                <Progress value={92} className="h-2" />
              </CardContent>
            </Card>
          </div>
        </TabsContent>
      </Tabs>
    </div>
  )
}