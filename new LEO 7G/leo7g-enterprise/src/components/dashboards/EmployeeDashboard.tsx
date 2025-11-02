'use client'

import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { Button } from '@/components/ui/button'
import { Progress } from '@/components/ui/progress'
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer, LineChart, Line } from 'recharts'
import { Target, TrendingUp, Users, Phone, Calendar, DollarSign } from 'lucide-react'

const salesData = [
  { month: 'Jan', sales: 450000, target: 500000, calls: 145, meetings: 32 },
  { month: 'Feb', sales: 520000, target: 500000, calls: 167, meetings: 38 },
  { month: 'Mar', sales: 480000, target: 550000, calls: 152, meetings: 35 },
  { month: 'Apr', sales: 610000, target: 550000, calls: 189, meetings: 42 },
  { month: 'May', sales: 575000, target: 600000, calls: 178, meetings: 39 },
  { month: 'Jun', sales: 650000, target: 600000, calls: 201, meetings: 45 },
]

const leads = [
  { id: 1, company: 'Fashion Design Studio', contact: 'Meera Gupta', phone: '+91 98765 43210', source: 'IndiaMART', status: 'Hot', value: 85000, lastContact: '2 hours ago' },
  { id: 2, company: 'Textile Manufacturing', contact: 'Rajesh Sharma', phone: '+91 87654 32109', source: 'Website', status: 'Warm', value: 65000, lastContact: '1 day ago' },
  { id: 3, company: 'Embroidery Works', contact: 'Priya Singh', phone: '+91 76543 21098', source: 'Referral', status: 'Cold', value: 45000, lastContact: '3 days ago' },
  { id: 4, company: 'Craft Corner Hub', contact: 'Amit Patel', phone: '+91 65432 10987', source: 'IndiaMART', status: 'Hot', value: 120000, lastContact: '4 hours ago' },
]

const appointments = [
  { id: 1, client: 'ABC Textiles', time: '10:00 AM', date: 'Today', type: 'Demo', status: 'Confirmed' },
  { id: 2, client: 'Fashion Hub', time: '2:30 PM', date: 'Today', type: 'Follow-up', status: 'Confirmed' },
  { id: 3, client: 'Design Studio', time: '11:00 AM', date: 'Tomorrow', type: 'Quote Discussion', status: 'Tentative' },
  { id: 4, client: 'Craft Center', time: '3:00 PM', date: 'Tomorrow', type: 'Demo', status: 'Confirmed' },
]

const recentOrders = [
  { id: 1, customer: 'ABC Textiles', product: 'Brother XM2701', amount: 45000, status: 'Processing', date: '2 hours ago' },
  { id: 2, customer: 'Fashion Studio', product: 'Singer Heavy Duty', amount: 32000, status: 'Shipped', date: '1 day ago' },
  { id: 3, customer: 'Embroidery Works', product: 'Brother PE770', amount: 89000, status: 'Delivered', date: '2 days ago' },
]

const currentMonthStats = {
  target: 600000,
  achieved: 575000,
  leads: 47,
  meetings: 39,
  closingRate: 78,
  callsMade: 178,
}

export function EmployeeDashboard() {
  const achievementPercentage = (currentMonthStats.achieved / currentMonthStats.target) * 100

  return (
    <div className="space-y-6">
      {/* Performance Overview Cards */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Monthly Target</CardTitle>
            <Target className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">₹{currentMonthStats.achieved.toLocaleString()}</div>
            <div className="text-xs text-muted-foreground">
              of ₹{currentMonthStats.target.toLocaleString()} target
            </div>
            <Progress value={achievementPercentage} className="mt-2" />
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Active Leads</CardTitle>
            <Users className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{currentMonthStats.leads}</div>
            <div className="text-xs text-green-600">
              +12 new this week
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Meetings</CardTitle>
            <Calendar className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{currentMonthStats.meetings}</div>
            <div className="text-xs text-muted-foreground">
              {currentMonthStats.closingRate}% closing rate
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Calls Made</CardTitle>
            <Phone className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{currentMonthStats.callsMade}</div>
            <div className="text-xs text-muted-foreground">
              This month
            </div>
          </CardContent>
        </Card>
      </div>

      {/* Sales Performance Chart */}
      <Card>
        <CardHeader>
          <CardTitle>Sales Performance Trend</CardTitle>
          <CardDescription>Monthly sales vs targets over the last 6 months</CardDescription>
        </CardHeader>
        <CardContent>
          <ResponsiveContainer width="100%" height={300}>
            <BarChart data={salesData}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="month" />
              <YAxis />
              <Tooltip formatter={(value) => [`₹${value.toLocaleString()}`, '']} />
              <Bar dataKey="target" fill="#e2e8f0" name="Target" />
              <Bar dataKey="sales" fill="#3b82f6" name="Sales" />
            </BarChart>
          </ResponsiveContainer>
        </CardContent>
      </Card>

      {/* Employee Tabs */}
      <Tabs defaultValue="leads" className="space-y-4">
        <TabsList className="grid w-full grid-cols-4">
          <TabsTrigger value="leads">My Leads</TabsTrigger>
          <TabsTrigger value="appointments">Appointments</TabsTrigger>
          <TabsTrigger value="orders">Recent Orders</TabsTrigger>
          <TabsTrigger value="performance">Performance</TabsTrigger>
        </TabsList>

        {/* Leads Tab */}
        <TabsContent value="leads" className="space-y-4">
          <Card>
            <CardHeader>
              <div className="flex justify-between items-center">
                <div>
                  <CardTitle>My Leads</CardTitle>
                  <CardDescription>Track and manage your sales leads</CardDescription>
                </div>
                <Button>Add Lead</Button>
              </div>
            </CardHeader>
            <CardContent>
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead>Company</TableHead>
                    <TableHead>Contact</TableHead>
                    <TableHead>Phone</TableHead>
                    <TableHead>Source</TableHead>
                    <TableHead>Status</TableHead>
                    <TableHead>Value</TableHead>
                    <TableHead>Last Contact</TableHead>
                    <TableHead>Actions</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {leads.map((lead) => (
                    <TableRow key={lead.id}>
                      <TableCell className="font-medium">{lead.company}</TableCell>
                      <TableCell>{lead.contact}</TableCell>
                      <TableCell>{lead.phone}</TableCell>
                      <TableCell>
                        <Badge variant="outline">{lead.source}</Badge>
                      </TableCell>
                      <TableCell>
                        <Badge variant={
                          lead.status === 'Hot' ? 'destructive' :
                          lead.status === 'Warm' ? 'default' : 'secondary'
                        }>
                          {lead.status}
                        </Badge>
                      </TableCell>
                      <TableCell>₹{lead.value.toLocaleString()}</TableCell>
                      <TableCell className="text-sm text-muted-foreground">{lead.lastContact}</TableCell>
                      <TableCell>
                        <div className="flex space-x-2">
                          <Button size="sm" variant="outline">Call</Button>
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

        {/* Appointments Tab */}
        <TabsContent value="appointments" className="space-y-4">
          <Card>
            <CardHeader>
              <div className="flex justify-between items-center">
                <div>
                  <CardTitle>Upcoming Appointments</CardTitle>
                  <CardDescription>Your scheduled meetings and demos</CardDescription>
                </div>
                <Button>Schedule Meeting</Button>
              </div>
            </CardHeader>
            <CardContent>
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead>Client</TableHead>
                    <TableHead>Date</TableHead>
                    <TableHead>Time</TableHead>
                    <TableHead>Type</TableHead>
                    <TableHead>Status</TableHead>
                    <TableHead>Actions</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {appointments.map((appointment) => (
                    <TableRow key={appointment.id}>
                      <TableCell className="font-medium">{appointment.client}</TableCell>
                      <TableCell>{appointment.date}</TableCell>
                      <TableCell>{appointment.time}</TableCell>
                      <TableCell>{appointment.type}</TableCell>
                      <TableCell>
                        <Badge variant={appointment.status === 'Confirmed' ? 'default' : 'secondary'}>
                          {appointment.status}
                        </Badge>
                      </TableCell>
                      <TableCell>
                        <div className="flex space-x-2">
                          <Button size="sm" variant="outline">Join Call</Button>
                          <Button size="sm" variant="outline">Reschedule</Button>
                        </div>
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Orders Tab */}
        <TabsContent value="orders" className="space-y-4">
          <Card>
            <CardHeader>
              <CardTitle>Recent Orders</CardTitle>
              <CardDescription>Orders from your customers</CardDescription>
            </CardHeader>
            <CardContent>
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead>Customer</TableHead>
                    <TableHead>Product</TableHead>
                    <TableHead>Amount</TableHead>
                    <TableHead>Status</TableHead>
                    <TableHead>Date</TableHead>
                    <TableHead>Actions</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {recentOrders.map((order) => (
                    <TableRow key={order.id}>
                      <TableCell className="font-medium">{order.customer}</TableCell>
                      <TableCell>{order.product}</TableCell>
                      <TableCell>₹{order.amount.toLocaleString()}</TableCell>
                      <TableCell>
                        <Badge variant={
                          order.status === 'Processing' ? 'default' :
                          order.status === 'Shipped' ? 'secondary' : 'outline'
                        }>
                          {order.status}
                        </Badge>
                      </TableCell>
                      <TableCell className="text-sm text-muted-foreground">{order.date}</TableCell>
                      <TableCell>
                        <Button size="sm" variant="outline">View Details</Button>
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Performance Tab */}
        <TabsContent value="performance" className="space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
            <Card>
              <CardHeader>
                <CardTitle>Monthly Performance</CardTitle>
                <CardDescription>Your performance metrics this month</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <div className="space-y-2">
                  <div className="flex justify-between">
                    <span className="text-sm font-medium">Sales Target Achievement</span>
                    <span className="text-sm">{achievementPercentage.toFixed(1)}%</span>
                  </div>
                  <Progress value={achievementPercentage} />
                </div>
                
                <div className="space-y-2">
                  <div className="flex justify-between">
                    <span className="text-sm font-medium">Lead Conversion Rate</span>
                    <span className="text-sm">{currentMonthStats.closingRate}%</span>
                  </div>
                  <Progress value={currentMonthStats.closingRate} />
                </div>

                <div className="space-y-2">
                  <div className="flex justify-between">
                    <span className="text-sm font-medium">Call Activity</span>
                    <span className="text-sm">{currentMonthStats.callsMade} calls</span>
                  </div>
                  <Progress value={85} />
                </div>
              </CardContent>
            </Card>

            <Card>
              <CardHeader>
                <CardTitle>Activity Overview</CardTitle>
                <CardDescription>Your daily activities this month</CardDescription>
              </CardHeader>
              <CardContent>
                <ResponsiveContainer width="100%" height={200}>
                  <LineChart data={salesData}>
                    <CartesianGrid strokeDasharray="3 3" />
                    <XAxis dataKey="month" />
                    <YAxis />
                    <Tooltip />
                    <Line type="monotone" dataKey="calls" stroke="#3b82f6" name="Calls" />
                    <Line type="monotone" dataKey="meetings" stroke="#10b981" name="Meetings" />
                  </LineChart>
                </ResponsiveContainer>
              </CardContent>
            </Card>
          </div>
        </TabsContent>
      </Tabs>
    </div>
  )
}