'use client'

import { useState, useEffect } from 'react'
import { useSession } from 'next-auth/react'
import { redirect } from 'next/navigation'
import { toast } from 'sonner'
import Link from 'next/link'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Textarea } from '@/components/ui/textarea'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs'
import { Dialog, DialogContent, DialogDescription, DialogHeader, DialogTitle, DialogTrigger } from '@/components/ui/dialog'
import { Label } from '@/components/ui/label'
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from '@/components/ui/select'
import { Progress } from '@/components/ui/progress'
import { Video, Calendar, Phone, MessageCircle, Loader2 } from 'lucide-react'
import { fetchLeads, fetchTasks, updateLeadStatus, createTask, type Lead, type Task } from '@/lib/api/crm'

// Mock data for CRM
const leads = [
  { 
    id: 1, 
    name: 'Textile World Ltd', 
    contact: 'Ramesh Gupta', 
    phone: '+91 98765 43210', 
    email: 'ramesh@textileworld.com',
    status: 'NEW', 
    source: 'INDIAMART', 
    priority: 'HIGH', 
    value: 250000,
    requirements: 'Industrial embroidery machines for garment manufacturing'
  },
  { 
    id: 2, 
    name: 'Fashion Boutique', 
    contact: 'Sunita Sharma', 
    phone: '+91 87654 32109', 
    email: 'sunita@fashionboutique.com',
    status: 'CONTACTED', 
    source: 'WEBSITE', 
    priority: 'MEDIUM', 
    value: 150000,
    requirements: 'Home sewing machines and accessories'
  },
  { 
    id: 3, 
    name: 'Craft Studio', 
    contact: 'Anjali Patel', 
    phone: '+91 76543 21098', 
    email: 'anjali@craftstudio.com',
    status: 'PROPOSAL_SENT', 
    source: 'REFERRAL', 
    priority: 'HIGH', 
    value: 180000,
    requirements: 'Computerized embroidery machines with software'
  },
  { 
    id: 4, 
    name: 'Tailor Shop Network', 
    contact: 'Vikram Singh', 
    phone: '+91 65432 10987', 
    email: 'vikram@tailornetwork.com',
    status: 'NEGOTIATION', 
    source: 'DIRECT_CALL', 
    priority: 'MEDIUM', 
    value: 320000,
    requirements: 'Bulk order of sewing machines for franchise stores'
  }
]

const pipeline = {
  NEW: leads.filter(l => l.status === 'NEW'),
  CONTACTED: leads.filter(l => l.status === 'CONTACTED'),
  QUALIFIED: leads.filter(l => l.status === 'QUALIFIED'),
  PROPOSAL_SENT: leads.filter(l => l.status === 'PROPOSAL_SENT'),
  NEGOTIATION: leads.filter(l => l.status === 'NEGOTIATION'),
  WON: [],
  LOST: []
}

const activities = [
  { id: 1, leadId: 1, type: 'CALL', subject: 'Initial inquiry call', date: '2025-10-13', time: '10:30 AM' },
  { id: 2, leadId: 2, type: 'EMAIL', subject: 'Product catalog sent', date: '2025-10-13', time: '2:15 PM' },
  { id: 3, leadId: 3, type: 'MEETING', subject: 'Product demonstration scheduled', date: '2025-10-14', time: '11:00 AM' },
]

const quotations = [
  { id: 1, number: 'QUO-2025-001', customer: 'Textile World Ltd', amount: 250000, status: 'SENT', validUntil: '2025-10-20' },
  { id: 2, number: 'QUO-2025-002', customer: 'Fashion Boutique', amount: 150000, status: 'DRAFT', validUntil: '2025-10-18' },
  { id: 3, number: 'QUO-2025-003', customer: 'Craft Studio', amount: 180000, status: 'ACCEPTED', validUntil: '2025-10-25' },
]

const products = [
  { id: 1, name: 'Brother XM2701', price: 45000, category: 'Sewing Machines' },
  { id: 2, name: 'Singer Heavy Duty', price: 32000, category: 'Sewing Machines' },
  { id: 3, name: 'Usha Embroidery Pro', price: 85000, category: 'Embroidery Machines' },
  { id: 4, name: 'Janome Memory Craft', price: 95000, category: 'Computerized Machines' },
]

export default function EmployeeDashboard() {
  const { data: session, status } = useSession()
  const [selectedTab, setSelectedTab] = useState('pipeline')
  const [showAddLead, setShowAddLead] = useState(false)
  const [showActivity, setShowActivity] = useState(false)
  const [selectedLead, setSelectedLead] = useState<Lead | null>(null)
  
  // State for real CRM data
  const [leads, setLeads] = useState<Lead[]>([])
  const [tasks, setTasks] = useState<Task[]>([])
  const [loading, setLoading] = useState(true)

  // Authentication check
  if (status === 'loading') {
    return (
      <div className="min-h-screen flex items-center justify-center">
        <Loader2 className="h-8 w-8 animate-spin" />
      </div>
    )
  }

  if (status === 'unauthenticated') {
    redirect('/auth/signin')
  }

  // Load CRM data
  useEffect(() => {
    const loadCRMData = async () => {
      try {
        setLoading(true)
        
        const [leadsData, tasksData] = await Promise.all([
          fetchLeads(),
          fetchTasks()
        ])

        setLeads(leadsData)
        setTasks(tasksData)
      } catch (error) {
        console.error('Failed to load CRM data:', error)
        toast.error('Failed to load CRM data')
        
        // Fallback mock data
        setLeads([
          { 
            id: '1', 
            customerName: 'Textile World Ltd', 
            contactName: 'Ramesh Gupta', 
            phone: '+91 98765 43210', 
            email: 'ramesh@textileworld.com',
            status: 'NEW', 
            source: 'INDIAMART', 
            priority: 'HIGH', 
            estimatedValue: 250000,
            notes: 'Industrial embroidery machines for garment manufacturing',
            createdAt: new Date(),
            updatedAt: new Date()
          },
          { 
            id: '2', 
            customerName: 'Fashion Boutique', 
            contactName: 'Sunita Sharma', 
            phone: '+91 87654 32109', 
            email: 'sunita@fashionboutique.com',
            status: 'CONTACTED', 
            source: 'WEBSITE', 
            priority: 'MEDIUM', 
            estimatedValue: 150000,
            notes: 'Home sewing machines and accessories',
            createdAt: new Date(),
            updatedAt: new Date()
          }
        ])
        
        setTasks([
          {
            id: '1',
            title: 'Follow up with Textile World Ltd',
            description: 'Call to discuss requirements',
            status: 'PENDING',
            priority: 'HIGH',
            dueDate: new Date(Date.now() + 86400000),
            leadId: '1',
            createdAt: new Date(),
            updatedAt: new Date()
          }
        ])
      } finally {
        setLoading(false)
      }
    }

    if (session) {
      loadCRMData()
    }
  }, [session])

  // Lead status update handler
  const handleUpdateLeadStatus = async (leadId: string, newStatus: string) => {
    try {
      await updateLeadStatus(leadId, newStatus as any)
      
      // Update local state
      setLeads(prev => prev.map(lead => 
        lead.id === leadId ? { ...lead, status: newStatus as any } : lead
      ))
      
      toast.success('Lead status updated')
    } catch (error) {
      toast.error('Failed to update lead status')
    }
  }

  const getStatusColor = (status: string) => {
    const colors: Record<string, string> = {
      NEW: 'bg-blue-100 text-blue-800',
      CONTACTED: 'bg-yellow-100 text-yellow-800',
      QUALIFIED: 'bg-green-100 text-green-800',
      PROPOSAL_SENT: 'bg-purple-100 text-purple-800',
      NEGOTIATION: 'bg-orange-100 text-orange-800',
      WON: 'bg-green-100 text-green-800',
      LOST: 'bg-red-100 text-red-800'
    }
    return colors[status] || 'bg-gray-100 text-gray-800'
  }

  return (
    <div className="min-h-screen bg-gray-50">
      {/* Header */}
      <div className="bg-white shadow-sm border-b">
        <div className="px-6 py-4">
          <h1 className="text-2xl font-bold text-gray-900">Employee CRM Dashboard</h1>
          <p className="text-gray-600">Sales & Customer Relationship Management</p>
        </div>
      </div>

      <div className="p-6">
        {/* Performance Metrics */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-6">
          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">My Leads</CardTitle>
              <span className="text-2xl">🎯</span>
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">{leads.length}</div>
              <p className="text-xs text-muted-foreground">
                Active leads assigned
              </p>
            </CardContent>
          </Card>

          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Pipeline Value</CardTitle>
              <span className="text-2xl">💰</span>
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">₹9,00,000</div>
              <p className="text-xs text-muted-foreground">
                Total pipeline value
              </p>
            </CardContent>
          </Card>

          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Conversion Rate</CardTitle>
              <span className="text-2xl">📈</span>
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">75%</div>
              <p className="text-xs text-muted-foreground">
                This month's performance
              </p>
            </CardContent>
          </Card>

          <Card className="bg-gradient-to-r from-blue-500 to-blue-600">
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium text-white">Video Calls</CardTitle>
              <Video className="h-5 w-5 text-white" />
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold text-white">3</div>
              <p className="text-xs text-blue-100">
                Scheduled today
              </p>
              <Link href="/video-call">
                <Button variant="secondary" size="sm" className="mt-2 w-full">
                  View Calls
                </Button>
              </Link>
            </CardContent>
          </Card>

          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Target Progress</CardTitle>
              <span className="text-2xl">🏆</span>
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">₹3,50,000</div>
              <Progress value={70} className="mt-2" />
              <p className="text-xs text-muted-foreground mt-1">
                70% of monthly target
              </p>
            </CardContent>
          </Card>
        </div>

        {/* Main Content Tabs */}
        <Tabs value={selectedTab} onValueChange={setSelectedTab} className="w-full">
          <TabsList className="grid w-full grid-cols-6">
            <TabsTrigger value="pipeline">Pipeline</TabsTrigger>
            <TabsTrigger value="leads">Leads</TabsTrigger>
            <TabsTrigger value="quotations">Quotations</TabsTrigger>
            <TabsTrigger value="products">Products</TabsTrigger>
            <TabsTrigger value="videocalls">Video Calls</TabsTrigger>
            <TabsTrigger value="activities">Activities</TabsTrigger>
          </TabsList>

          {/* Pipeline Tab - Kanban Style */}
          <TabsContent value="pipeline" className="space-y-4">
            <div className="flex justify-between items-center">
              <h3 className="text-lg font-semibold">Sales Pipeline</h3>
              <Button onClick={() => setShowAddLead(true)}>Add Lead</Button>
            </div>
            
            <div className="grid grid-cols-1 md:grid-cols-3 lg:grid-cols-7 gap-4">
              {Object.entries(pipeline).map(([status, statusLeads]) => (
                <Card key={status} className="min-h-[400px]">
                  <CardHeader className="pb-3">
                    <CardTitle className="text-sm font-medium">
                      {status.replace('_', ' ')} ({statusLeads.length})
                    </CardTitle>
                  </CardHeader>
                  <CardContent>
                    <div className="space-y-3">
                      {statusLeads.map((lead) => (
                        <div key={lead.id} className="p-3 bg-white border rounded-lg shadow-sm cursor-pointer hover:shadow-md transition-shadow">
                          <h4 className="font-semibold text-sm">{lead.name}</h4>
                          <p className="text-xs text-gray-600">{lead.contact}</p>
                          <p className="text-xs font-medium text-green-600">₹{lead.value.toLocaleString()}</p>
                          <div className="flex justify-between items-center mt-2">
                            <Badge variant="outline" className={`text-xs ${lead.priority === 'HIGH' ? 'border-red-300 text-red-700' : lead.priority === 'MEDIUM' ? 'border-yellow-300 text-yellow-700' : 'border-blue-300 text-blue-700'}`}>
                              {lead.priority}
                            </Badge>
                            <span className="text-xs text-gray-500">{lead.source}</span>
                          </div>
                        </div>
                      ))}
                    </div>
                  </CardContent>
                </Card>
              ))}
            </div>
          </TabsContent>

          {/* Leads Tab */}
          <TabsContent value="leads" className="space-y-4">
            <div className="flex justify-between items-center">
              <h3 className="text-lg font-semibold">Lead Management</h3>
              <div className="flex gap-2">
                <Button variant="outline">Import Leads</Button>
                <Button onClick={() => setShowAddLead(true)}>Add Lead</Button>
              </div>
            </div>
            
            <Card>
              <CardContent>
                <Table>
                  <TableHeader>
                    <TableRow>
                      <TableHead>Company</TableHead>
                      <TableHead>Contact</TableHead>
                      <TableHead>Phone</TableHead>
                      <TableHead>Status</TableHead>
                      <TableHead>Source</TableHead>
                      <TableHead>Value</TableHead>
                      <TableHead>Priority</TableHead>
                      <TableHead>Actions</TableHead>
                    </TableRow>
                  </TableHeader>
                  <TableBody>
                    {loading ? (
                      Array.from({ length: 3 }).map((_, i) => (
                        <TableRow key={i}>
                          <TableCell><div className="h-4 bg-gray-200 rounded animate-pulse" /></TableCell>
                          <TableCell><div className="h-4 bg-gray-200 rounded animate-pulse" /></TableCell>
                          <TableCell><div className="h-4 bg-gray-200 rounded animate-pulse" /></TableCell>
                          <TableCell><div className="h-6 bg-gray-200 rounded animate-pulse w-20" /></TableCell>
                          <TableCell><div className="h-4 bg-gray-200 rounded animate-pulse" /></TableCell>
                          <TableCell><div className="h-4 bg-gray-200 rounded animate-pulse" /></TableCell>
                          <TableCell><div className="h-6 bg-gray-200 rounded animate-pulse w-16" /></TableCell>
                          <TableCell><div className="h-8 bg-gray-200 rounded animate-pulse w-24" /></TableCell>
                        </TableRow>
                      ))
                    ) : (
                      leads.map((lead) => (
                        <TableRow key={lead.id}>
                          <TableCell className="font-medium">{lead.customerName}</TableCell>
                          <TableCell>{lead.contactName}</TableCell>
                          <TableCell>{lead.phone}</TableCell>
                          <TableCell>
                            <Badge className={getStatusColor(lead.status)}>
                              {lead.status.replace('_', ' ')}
                            </Badge>
                          </TableCell>
                          <TableCell>{lead.source}</TableCell>
                          <TableCell>₹{lead.estimatedValue?.toLocaleString() || 'TBD'}</TableCell>
                          <TableCell>
                            <Badge variant={lead.priority === 'HIGH' ? 'destructive' : lead.priority === 'MEDIUM' ? 'secondary' : 'outline'}>
                              {lead.priority}
                            </Badge>
                          </TableCell>
                          <TableCell>
                            <div className="flex gap-2">
                              <Button 
                                variant="outline" 
                                size="sm" 
                                onClick={() => {setSelectedLead(lead); setShowActivity(true)}}
                              >
                                Log Activity
                              </Button>
                              <Select onValueChange={(value) => handleUpdateLeadStatus(lead.id, value)}>
                                <SelectTrigger className="w-32">
                                  <SelectValue placeholder="Update Status" />
                                </SelectTrigger>
                                <SelectContent>
                                  <SelectItem value="NEW">New</SelectItem>
                                  <SelectItem value="CONTACTED">Contacted</SelectItem>
                                  <SelectItem value="QUALIFIED">Qualified</SelectItem>
                                  <SelectItem value="PROPOSAL_SENT">Proposal Sent</SelectItem>
                                  <SelectItem value="NEGOTIATION">Negotiation</SelectItem>
                                  <SelectItem value="WON">Won</SelectItem>
                                  <SelectItem value="LOST">Lost</SelectItem>
                                </SelectContent>
                              </Select>
                            </div>
                          </TableCell>
                        </TableRow>
                      ))
                    )}
                  </TableBody>
                </Table>
              </CardContent>
            </Card>
          </TabsContent>

          {/* Quotations Tab */}
          <TabsContent value="quotations" className="space-y-4">
            <div className="flex justify-between items-center">
              <h3 className="text-lg font-semibold">Quotation Management</h3>
              <Button>Create Quotation</Button>
            </div>
            
            <Card>
              <CardContent>
                <Table>
                  <TableHeader>
                    <TableRow>
                      <TableHead>Quote Number</TableHead>
                      <TableHead>Customer</TableHead>
                      <TableHead>Amount</TableHead>
                      <TableHead>Status</TableHead>
                      <TableHead>Valid Until</TableHead>
                      <TableHead>Actions</TableHead>
                    </TableRow>
                  </TableHeader>
                  <TableBody>
                    {quotations.map((quote) => (
                      <TableRow key={quote.id}>
                        <TableCell className="font-medium">{quote.number}</TableCell>
                        <TableCell>{quote.customer}</TableCell>
                        <TableCell>₹{quote.amount.toLocaleString()}</TableCell>
                        <TableCell>
                          <Badge variant={quote.status === 'ACCEPTED' ? 'default' : quote.status === 'SENT' ? 'secondary' : 'outline'}>
                            {quote.status}
                          </Badge>
                        </TableCell>
                        <TableCell>{quote.validUntil}</TableCell>
                        <TableCell>
                          <div className="flex gap-2">
                            <Button variant="outline" size="sm">View</Button>
                            <Button variant="outline" size="sm">Send</Button>
                            <Button variant="outline" size="sm">Edit</Button>
                          </div>
                        </TableCell>
                      </TableRow>
                    ))}
                  </TableBody>
                </Table>
              </CardContent>
            </Card>
          </TabsContent>

          {/* Products Tab */}
          <TabsContent value="products" className="space-y-4">
            <div className="flex justify-between items-center">
              <h3 className="text-lg font-semibold">Product Catalog</h3>
              <Button>Add Product</Button>
            </div>
            
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
              {products.map((product) => (
                <Card key={product.id} className="hover:shadow-lg transition-shadow">
                  <CardHeader>
                    <CardTitle className="text-lg">{product.name}</CardTitle>
                    <CardDescription>{product.category}</CardDescription>
                  </CardHeader>
                  <CardContent>
                    <div className="text-2xl font-bold text-green-600 mb-4">
                      ₹{product.price.toLocaleString()}
                    </div>
                    <div className="flex gap-2">
                      <Button variant="outline" size="sm" className="flex-1">Add to Quote</Button>
                      <Button variant="outline" size="sm" className="flex-1">View Details</Button>
                    </div>
                  </CardContent>
                </Card>
              ))}
            </div>
          </TabsContent>

          {/* Activities Tab */}
          <TabsContent value="activities" className="space-y-4">
            <div className="flex justify-between items-center">
              <h3 className="text-lg font-semibold">Recent Activities</h3>
              <Button onClick={() => setShowActivity(true)}>Log Activity</Button>
            </div>
            
            <Card>
              <CardContent>
                <div className="space-y-4">
                  {activities.map((activity) => (
                    <div key={activity.id} className="flex items-center space-x-4 p-4 bg-gray-50 rounded-lg">
                      <div className="flex-shrink-0">
                        <div className={`w-10 h-10 rounded-full flex items-center justify-center ${
                          activity.type === 'CALL' ? 'bg-blue-100 text-blue-600' :
                          activity.type === 'EMAIL' ? 'bg-green-100 text-green-600' :
                          'bg-purple-100 text-purple-600'
                        }`}>
                          {activity.type === 'CALL' ? '📞' : activity.type === 'EMAIL' ? '📧' : '🤝'}
                        </div>
                      </div>
                      <div className="flex-1">
                        <h4 className="font-semibold">{activity.subject}</h4>
                        <p className="text-sm text-gray-600">
                          {activity.type} • {activity.date} at {activity.time}
                        </p>
                      </div>
                      <Badge variant="outline">{activity.type}</Badge>
                    </div>
                  ))}
                </div>
              </CardContent>
            </Card>
          </TabsContent>

          {/* Video Calls Tab */}
          <TabsContent value="videocalls" className="space-y-4">
            <div className="flex justify-between items-center">
              <h3 className="text-lg font-semibold">Video Call Management</h3>
              <div className="flex space-x-2">
                <Link href="/video-call">
                  <Button variant="outline">
                    <Video className="mr-2 h-4 w-4" />
                    View All Calls
                  </Button>
                </Link>
                <Button>
                  <Calendar className="mr-2 h-4 w-4" />
                  Schedule Call
                </Button>
              </div>
            </div>
            
            {/* Quick Actions */}
            <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
              <Card className="bg-gradient-to-br from-blue-50 to-blue-100">
                <CardHeader className="pb-3">
                  <CardTitle className="text-lg flex items-center">
                    <Video className="mr-2 h-5 w-5 text-blue-600" />
                    Product Demo
                  </CardTitle>
                  <CardDescription>
                    Schedule product demonstrations for customers
                  </CardDescription>
                </CardHeader>
                <CardContent>
                  <Button className="w-full bg-blue-600 hover:bg-blue-700">
                    Schedule Demo
                  </Button>
                </CardContent>
              </Card>

              <Card className="bg-gradient-to-br from-green-50 to-green-100">
                <CardHeader className="pb-3">
                  <CardTitle className="text-lg flex items-center">
                    <MessageCircle className="mr-2 h-5 w-5 text-green-600" />
                    Consultation
                  </CardTitle>
                  <CardDescription>
                    Business consultation and requirements gathering
                  </CardDescription>
                </CardHeader>
                <CardContent>
                  <Button className="w-full bg-green-600 hover:bg-green-700">
                    Schedule Consultation
                  </Button>
                </CardContent>
              </Card>

              <Card className="bg-gradient-to-br from-purple-50 to-purple-100">
                <CardHeader className="pb-3">
                  <CardTitle className="text-lg flex items-center">
                    <Phone className="mr-2 h-5 w-5 text-purple-600" />
                    Follow-up Call
                  </CardTitle>
                  <CardDescription>
                    Follow up with existing leads and customers
                  </CardDescription>
                </CardHeader>
                <CardContent>
                  <Button className="w-full bg-purple-600 hover:bg-purple-700">
                    Schedule Follow-up
                  </Button>
                </CardContent>
              </Card>
            </div>

            {/* Today's Scheduled Calls */}
            <Card>
              <CardHeader>
                <CardTitle>Today's Scheduled Calls</CardTitle>
                <CardDescription>
                  Video calls scheduled for today
                </CardDescription>
              </CardHeader>
              <CardContent>
                <div className="space-y-3">
                  <div className="flex items-center justify-between p-3 bg-gray-50 rounded-lg">
                    <div className="flex items-center space-x-3">
                      <div className="w-10 h-10 bg-blue-100 rounded-full flex items-center justify-center">
                        <Video className="h-5 w-5 text-blue-600" />
                      </div>
                      <div>
                        <p className="font-medium">Product Demo - Textile World Ltd</p>
                        <p className="text-sm text-gray-600">2:00 PM - 2:30 PM</p>
                      </div>
                    </div>
                    <div className="flex space-x-2">
                      <Badge variant="outline">Scheduled</Badge>
                      <Button size="sm">
                        Join Call
                      </Button>
                    </div>
                  </div>

                  <div className="flex items-center justify-between p-3 bg-gray-50 rounded-lg">
                    <div className="flex items-center space-x-3">
                      <div className="w-10 h-10 bg-green-100 rounded-full flex items-center justify-center">
                        <MessageCircle className="h-5 w-5 text-green-600" />
                      </div>
                      <div>
                        <p className="font-medium">Consultation - Fashion Boutique</p>
                        <p className="text-sm text-gray-600">4:00 PM - 4:45 PM</p>
                      </div>
                    </div>
                    <div className="flex space-x-2">
                      <Badge variant="outline">Scheduled</Badge>
                      <Button size="sm">
                        Join Call
                      </Button>
                    </div>
                  </div>

                  <div className="flex items-center justify-between p-3 bg-green-50 rounded-lg border border-green-200">
                    <div className="flex items-center space-x-3">
                      <div className="w-10 h-10 bg-green-500 rounded-full flex items-center justify-center">
                        <Phone className="h-5 w-5 text-white" />
                      </div>
                      <div>
                        <p className="font-medium">Follow-up - Craft Studio</p>
                        <p className="text-sm text-gray-600">Now - 3:30 PM</p>
                      </div>
                    </div>
                    <div className="flex space-x-2">
                      <Badge className="bg-green-100 text-green-800">Active</Badge>
                      <Button size="sm" className="bg-green-600 hover:bg-green-700">
                        Join Active Call
                      </Button>
                    </div>
                  </div>
                </div>
              </CardContent>
            </Card>
          </TabsContent>
        </Tabs>

        {/* Add Lead Dialog */}
        <Dialog open={showAddLead} onOpenChange={setShowAddLead}>
          <DialogContent className="max-w-md">
            <DialogHeader>
              <DialogTitle>Add New Lead</DialogTitle>
              <DialogDescription>Create a new lead entry in your CRM</DialogDescription>
            </DialogHeader>
            <div className="grid gap-4 py-4">
              <div>
                <Label htmlFor="company">Company Name</Label>
                <Input id="company" placeholder="Enter company name" />
              </div>
              <div>
                <Label htmlFor="contact">Contact Person</Label>
                <Input id="contact" placeholder="Enter contact person name" />
              </div>
              <div>
                <Label htmlFor="phone">Phone</Label>
                <Input id="phone" placeholder="+91 98765 43210" />
              </div>
              <div>
                <Label htmlFor="email">Email</Label>
                <Input id="email" type="email" placeholder="email@company.com" />
              </div>
              <div>
                <Label htmlFor="source">Lead Source</Label>
                <Select>
                  <SelectTrigger>
                    <SelectValue placeholder="Select source" />
                  </SelectTrigger>
                  <SelectContent>
                    <SelectItem value="INDIAMART">IndiaMART</SelectItem>
                    <SelectItem value="WEBSITE">Website</SelectItem>
                    <SelectItem value="DIRECT_CALL">Direct Call</SelectItem>
                    <SelectItem value="EMAIL">Email</SelectItem>
                    <SelectItem value="REFERRAL">Referral</SelectItem>
                    <SelectItem value="TRADE_SHOW">Trade Show</SelectItem>
                  </SelectContent>
                </Select>
              </div>
              <div>
                <Label htmlFor="requirements">Requirements</Label>
                <Textarea id="requirements" placeholder="Describe customer requirements" />
              </div>
            </div>
            <div className="flex justify-end gap-2">
              <Button variant="outline" onClick={() => setShowAddLead(false)}>Cancel</Button>
              <Button onClick={() => setShowAddLead(false)}>Create Lead</Button>
            </div>
          </DialogContent>
        </Dialog>

        {/* Log Activity Dialog */}
        <Dialog open={showActivity} onOpenChange={setShowActivity}>
          <DialogContent className="max-w-md">
            <DialogHeader>
              <DialogTitle>Log Activity</DialogTitle>
              <DialogDescription>Record interaction with lead</DialogDescription>
            </DialogHeader>
            <div className="grid gap-4 py-4">
              <div>
                <Label htmlFor="activityType">Activity Type</Label>
                <Select>
                  <SelectTrigger>
                    <SelectValue placeholder="Select activity type" />
                  </SelectTrigger>
                  <SelectContent>
                    <SelectItem value="CALL">Call</SelectItem>
                    <SelectItem value="EMAIL">Email</SelectItem>
                    <SelectItem value="MEETING">Meeting</SelectItem>
                    <SelectItem value="NOTE">Note</SelectItem>
                  </SelectContent>
                </Select>
              </div>
              <div>
                <Label htmlFor="subject">Subject</Label>
                <Input id="subject" placeholder="Brief description" />
              </div>
              <div>
                <Label htmlFor="description">Description</Label>
                <Textarea id="description" placeholder="Detailed notes about the interaction" />
              </div>
              <div>
                <Label htmlFor="nextAction">Next Action</Label>
                <Input id="nextAction" placeholder="What's the next step?" />
              </div>
            </div>
            <div className="flex justify-end gap-2">
              <Button variant="outline" onClick={() => setShowActivity(false)}>Cancel</Button>
              <Button onClick={() => setShowActivity(false)}>Log Activity</Button>
            </div>
          </DialogContent>
        </Dialog>
      </div>
    </div>
  )
}