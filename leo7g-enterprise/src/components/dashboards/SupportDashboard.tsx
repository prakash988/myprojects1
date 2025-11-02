'use client'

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
import { AlertTriangle, CheckCircle, Clock, MessageSquare, Phone, Video } from 'lucide-react'

const supportTickets = [
  { 
    id: 1, 
    title: 'Brother XM2701 thread jamming issue', 
    customer: 'ABC Textiles', 
    priority: 'High', 
    status: 'Open', 
    created: '2 hours ago',
    lastUpdate: '30 mins ago',
    assignedTo: 'You'
  },
  { 
    id: 2, 
    title: 'Payment gateway error during checkout', 
    customer: 'Fashion Hub', 
    priority: 'Critical', 
    status: 'In Progress', 
    created: '4 hours ago',
    lastUpdate: '1 hour ago',
    assignedTo: 'You'
  },
  { 
    id: 3, 
    title: 'Request for bulk discount pricing', 
    customer: 'Craft Corner', 
    priority: 'Medium', 
    status: 'Pending', 
    created: '1 day ago',
    lastUpdate: '4 hours ago',
    assignedTo: 'Sales Team'
  },
  { 
    id: 4, 
    title: 'Machine maintenance training request', 
    customer: 'Design Studio', 
    priority: 'Low', 
    status: 'Resolved', 
    created: '2 days ago',
    lastUpdate: '6 hours ago',
    assignedTo: 'You'
  },
]

const activeChats = [
  { id: 1, customer: 'Meera Gupta', message: 'Hi, I need help with my sewing machine setup', time: '2 mins ago', unread: 2 },
  { id: 2, customer: 'Rajesh Sharma', message: 'Thank you for the quick response!', time: '15 mins ago', unread: 0 },
  { id: 3, customer: 'Priya Singh', message: 'Can you schedule a demo call?', time: '1 hour ago', unread: 1 },
]

const supportStats = {
  totalTickets: 156,
  openTickets: 23,
  resolvedToday: 8,
  avgResponseTime: '15 mins',
  customerSatisfaction: 94,
  activeChats: 12,
}

const knowledgeBase = [
  { id: 1, title: 'How to thread a Brother XM2701', category: 'Setup', views: 1234 },
  { id: 2, title: 'Troubleshooting thread jamming', category: 'Troubleshooting', views: 987 },
  { id: 3, title: 'Payment methods and refund policy', category: 'Billing', views: 756 },
  { id: 4, title: 'Machine maintenance schedule', category: 'Maintenance', views: 543 },
]

export function SupportDashboard() {
  return (
    <div className="space-y-6">
      {/* Support Stats Cards */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Open Tickets</CardTitle>
            <AlertTriangle className="h-4 w-4 text-orange-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{supportStats.openTickets}</div>
            <div className="text-xs text-muted-foreground">
              of {supportStats.totalTickets} total tickets
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Resolved Today</CardTitle>
            <CheckCircle className="h-4 w-4 text-green-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{supportStats.resolvedToday}</div>
            <div className="text-xs text-green-600">
              Great job today!
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Avg Response Time</CardTitle>
            <Clock className="h-4 w-4 text-blue-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{supportStats.avgResponseTime}</div>
            <div className="text-xs text-green-600">
              Under target of 30 mins
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Customer Satisfaction</CardTitle>
            <CheckCircle className="h-4 w-4 text-green-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{supportStats.customerSatisfaction}%</div>
            <div className="text-xs text-green-600">
              Above 90% target
            </div>
          </CardContent>
        </Card>
      </div>

      {/* Support Tabs */}
      <Tabs defaultValue="tickets" className="space-y-4">
        <TabsList className="grid w-full grid-cols-4">
          <TabsTrigger value="tickets">Support Tickets</TabsTrigger>
          <TabsTrigger value="chat">Live Chat</TabsTrigger>
          <TabsTrigger value="knowledge">Knowledge Base</TabsTrigger>
          <TabsTrigger value="reports">Reports</TabsTrigger>
        </TabsList>

        {/* Support Tickets Tab */}
        <TabsContent value="tickets" className="space-y-4">
          <Card>
            <CardHeader>
              <div className="flex justify-between items-center">
                <div>
                  <CardTitle>Support Tickets</CardTitle>
                  <CardDescription>Manage customer support requests</CardDescription>
                </div>
                <Dialog>
                  <DialogTrigger asChild>
                    <Button>Create Ticket</Button>
                  </DialogTrigger>
                  <DialogContent>
                    <DialogHeader>
                      <DialogTitle>Create New Ticket</DialogTitle>
                      <DialogDescription>Create a support ticket for a customer</DialogDescription>
                    </DialogHeader>
                    <div className="space-y-4">
                      <div>
                        <Label htmlFor="customer">Customer</Label>
                        <Input id="customer" placeholder="Customer name or email" />
                      </div>
                      <div>
                        <Label htmlFor="title">Title</Label>
                        <Input id="title" placeholder="Brief description of the issue" />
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
                        <Label htmlFor="description">Description</Label>
                        <Textarea id="description" placeholder="Detailed description of the issue" />
                      </div>
                      <div className="flex justify-end space-x-2">
                        <Button variant="outline">Cancel</Button>
                        <Button>Create Ticket</Button>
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
                    <TableHead>ID</TableHead>
                    <TableHead>Title</TableHead>
                    <TableHead>Customer</TableHead>
                    <TableHead>Priority</TableHead>
                    <TableHead>Status</TableHead>
                    <TableHead>Assigned To</TableHead>
                    <TableHead>Last Update</TableHead>
                    <TableHead>Actions</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {supportTickets.map((ticket) => (
                    <TableRow key={ticket.id}>
                      <TableCell className="font-medium">#{ticket.id}</TableCell>
                      <TableCell className="max-w-xs truncate">{ticket.title}</TableCell>
                      <TableCell>{ticket.customer}</TableCell>
                      <TableCell>
                        <Badge variant={
                          ticket.priority === 'Critical' ? 'destructive' :
                          ticket.priority === 'High' ? 'destructive' :
                          ticket.priority === 'Medium' ? 'default' : 'secondary'
                        }>
                          {ticket.priority}
                        </Badge>
                      </TableCell>
                      <TableCell>
                        <Badge variant={
                          ticket.status === 'Open' ? 'destructive' :
                          ticket.status === 'In Progress' ? 'default' :
                          ticket.status === 'Resolved' ? 'outline' : 'secondary'
                        }>
                          {ticket.status}
                        </Badge>
                      </TableCell>
                      <TableCell>{ticket.assignedTo}</TableCell>
                      <TableCell className="text-sm text-muted-foreground">{ticket.lastUpdate}</TableCell>
                      <TableCell>
                        <div className="flex space-x-2">
                          <Button size="sm" variant="outline">View</Button>
                          <Button size="sm" variant="outline">Update</Button>
                        </div>
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Live Chat Tab */}
        <TabsContent value="chat" className="space-y-4">
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
            <Card>
              <CardHeader>
                <CardTitle>Active Chats ({supportStats.activeChats})</CardTitle>
                <CardDescription>Customers currently online and seeking help</CardDescription>
              </CardHeader>
              <CardContent>
                <div className="space-y-4">
                  {activeChats.map((chat) => (
                    <div key={chat.id} className="flex items-center justify-between p-3 border rounded-lg hover:bg-gray-50">
                      <div className="flex-1">
                        <div className="flex items-center space-x-2">
                          <span className="font-medium">{chat.customer}</span>
                          {chat.unread > 0 && (
                            <Badge variant="destructive" className="h-5 w-5 rounded-full p-0 flex items-center justify-center text-xs">
                              {chat.unread}
                            </Badge>
                          )}
                        </div>
                        <p className="text-sm text-muted-foreground truncate">{chat.message}</p>
                        <p className="text-xs text-muted-foreground">{chat.time}</p>
                      </div>
                      <div className="flex space-x-2">
                        <Button size="sm" variant="outline">
                          <MessageSquare className="h-4 w-4" />
                        </Button>
                        <Button size="sm" variant="outline">
                          <Phone className="h-4 w-4" />
                        </Button>
                        <Button size="sm" variant="outline">
                          <Video className="h-4 w-4" />
                        </Button>
                      </div>
                    </div>
                  ))}
                </div>
              </CardContent>
            </Card>

            <Card>
              <CardHeader>
                <CardTitle>Quick Actions</CardTitle>
                <CardDescription>Common support actions and tools</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <Button className="w-full justify-start">
                  <MessageSquare className="mr-2 h-4 w-4" />
                  Start New Chat
                </Button>
                <Button className="w-full justify-start" variant="outline">
                  <Video className="mr-2 h-4 w-4" />
                  Schedule Video Call
                </Button>
                <Button className="w-full justify-start" variant="outline">
                  <Phone className="mr-2 h-4 w-4" />
                  Make Phone Call
                </Button>
                <Button className="w-full justify-start" variant="outline">
                  <AlertTriangle className="mr-2 h-4 w-4" />
                  Escalate to Manager
                </Button>
              </CardContent>
            </Card>
          </div>
        </TabsContent>

        {/* Knowledge Base Tab */}
        <TabsContent value="knowledge" className="space-y-4">
          <Card>
            <CardHeader>
              <div className="flex justify-between items-center">
                <div>
                  <CardTitle>Knowledge Base</CardTitle>
                  <CardDescription>Help articles and documentation</CardDescription>
                </div>
                <Button>Add Article</Button>
              </div>
            </CardHeader>
            <CardContent>
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead>Title</TableHead>
                    <TableHead>Category</TableHead>
                    <TableHead>Views</TableHead>
                    <TableHead>Actions</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {knowledgeBase.map((article) => (
                    <TableRow key={article.id}>
                      <TableCell className="font-medium">{article.title}</TableCell>
                      <TableCell>
                        <Badge variant="outline">{article.category}</Badge>
                      </TableCell>
                      <TableCell>{article.views.toLocaleString()}</TableCell>
                      <TableCell>
                        <div className="flex space-x-2">
                          <Button size="sm" variant="outline">View</Button>
                          <Button size="sm" variant="outline">Edit</Button>
                        </div>
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Reports Tab */}
        <TabsContent value="reports" className="space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
            <Card>
              <CardHeader>
                <CardTitle>Support Metrics</CardTitle>
                <CardDescription>Key performance indicators</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">First Response Time</span>
                  <span className="text-sm font-bold">12 mins</span>
                </div>
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Resolution Time</span>
                  <span className="text-sm font-bold">2.5 hours</span>
                </div>
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Customer Satisfaction</span>
                  <span className="text-sm font-bold text-green-600">94%</span>
                </div>
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Tickets Resolved</span>
                  <span className="text-sm font-bold">847</span>
                </div>
              </CardContent>
            </Card>

            <Card>
              <CardHeader>
                <CardTitle>Export Reports</CardTitle>
                <CardDescription>Generate and download support reports</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <Button className="w-full justify-start" variant="outline">
                  Daily Support Report
                </Button>
                <Button className="w-full justify-start" variant="outline">
                  Weekly Performance Report
                </Button>
                <Button className="w-full justify-start" variant="outline">
                  Customer Satisfaction Report
                </Button>
                <Button className="w-full justify-start" variant="outline">
                  Ticket Analytics Report
                </Button>
              </CardContent>
            </Card>
          </div>
        </TabsContent>
      </Tabs>
    </div>
  )
}