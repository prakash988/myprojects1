import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { Progress } from '@/components/ui/progress'
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer, LineChart, Line, PieChart, Pie, Cell } from 'recharts'

// Mock data for demonstration
const revenueData = [
  { month: 'Jan', revenue: 850000 },
  { month: 'Feb', revenue: 920000 },
  { month: 'Mar', revenue: 1100000 },
  { month: 'Apr', revenue: 980000 },
  { month: 'May', revenue: 1250000 },
  { month: 'Jun', revenue: 1400000 },
]

const employeePerformance = [
  { name: 'Rajesh Kumar', sales: 250000, leads: 45, conversion: 85 },
  { name: 'Priya Sharma', sales: 180000, leads: 32, conversion: 78 },
  { name: 'Amit Singh', sales: 220000, leads: 38, conversion: 82 },
  { name: 'Sneha Patel', sales: 165000, leads: 28, conversion: 71 },
]

const productSales = [
  { name: 'Sewing Machines', value: 45, color: '#0088FE' },
  { name: 'Embroidery Machines', value: 30, color: '#00C49F' },
  { name: 'Threads', value: 15, color: '#FFBB28' },
  { name: 'Parts & Accessories', value: 10, color: '#FF8042' },
]

const pendingApprovals = [
  { id: 1, product: 'Brother XM2701', customer: 'ABC Textiles', discount: 15, amount: 45000 },
  { id: 2, product: 'Singer Heavy Duty', customer: 'Fashion Hub', discount: 20, amount: 32000 },
  { id: 3, product: 'Usha Janome', customer: 'Craft Corner', discount: 12, amount: 28000 },
]

export default function CEODashboard() {
  return (
    <div className="min-h-screen bg-gray-50">
      {/* Header */}
      <div className="bg-white shadow-sm border-b">
        <div className="px-6 py-4">
          <h1 className="text-2xl font-bold text-gray-900">CEO Dashboard</h1>
          <p className="text-gray-600">Executive Analytics & Business Intelligence</p>
        </div>
      </div>

      <div className="p-6 space-y-6">
        {/* Key Metrics */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Total Revenue</CardTitle>
              <span className="text-2xl">₹</span>
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">₹14,50,000</div>
              <p className="text-xs text-muted-foreground">
                +12.5% from last month
              </p>
            </CardContent>
          </Card>

          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Active Leads</CardTitle>
              <span className="text-2xl">🎯</span>
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">143</div>
              <p className="text-xs text-muted-foreground">
                +8 new leads today
              </p>
            </CardContent>
          </Card>

          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Conversion Rate</CardTitle>
              <span className="text-2xl">📈</span>
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">79%</div>
              <p className="text-xs text-muted-foreground">
                +2.1% from last month
              </p>
            </CardContent>
          </Card>

          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Pending Approvals</CardTitle>
              <Badge variant="destructive">{pendingApprovals.length}</Badge>
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">{pendingApprovals.length}</div>
              <p className="text-xs text-muted-foreground">
                Price discount requests
              </p>
            </CardContent>
          </Card>
        </div>

        {/* Charts Row */}
        <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
          {/* Revenue Chart */}
          <Card>
            <CardHeader>
              <CardTitle>Monthly Revenue Trend</CardTitle>
              <CardDescription>Revenue performance over last 6 months</CardDescription>
            </CardHeader>
            <CardContent>
              <ResponsiveContainer width="100%" height={300}>
                <BarChart data={revenueData}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="month" />
                  <YAxis />
                  <Tooltip formatter={(value) => [`₹${value.toLocaleString()}`, 'Revenue']} />
                  <Bar dataKey="revenue" fill="#3B82F6" />
                </BarChart>
              </ResponsiveContainer>
            </CardContent>
          </Card>

          {/* Product Sales Distribution */}
          <Card>
            <CardHeader>
              <CardTitle>Product Sales Distribution</CardTitle>
              <CardDescription>Sales breakdown by product category</CardDescription>
            </CardHeader>
            <CardContent>
              <ResponsiveContainer width="100%" height={300}>
                <PieChart>
                  <Pie
                    data={productSales}
                    cx="50%"
                    cy="50%"
                    outerRadius={80}
                    fill="#8884d8"
                    dataKey="value"
                    label={({ name, percent }) => `${name} ${(percent * 100).toFixed(0)}%`}
                  >
                    {productSales.map((entry, index) => (
                      <Cell key={`cell-${index}`} fill={entry.color} />
                    ))}
                  </Pie>
                  <Tooltip />
                </PieChart>
              </ResponsiveContainer>
            </CardContent>
          </Card>
        </div>

        {/* Employee Performance & Price Approvals */}
        <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
          {/* Employee Performance */}
          <Card>
            <CardHeader>
              <CardTitle>Employee Performance</CardTitle>
              <CardDescription>Top performing sales team members</CardDescription>
            </CardHeader>
            <CardContent>
              <div className="space-y-4">
                {employeePerformance.map((employee, index) => (
                  <div key={index} className="flex items-center justify-between p-4 bg-gray-50 rounded-lg">
                    <div>
                      <h4 className="font-semibold">{employee.name}</h4>
                      <p className="text-sm text-gray-600">₹{employee.sales.toLocaleString()} • {employee.leads} leads</p>
                    </div>
                    <div className="text-right">
                      <div className="text-sm font-medium">{employee.conversion}% conversion</div>
                      <Progress value={employee.conversion} className="w-20 h-2 mt-1" />
                    </div>
                  </div>
                ))}
              </div>
            </CardContent>
          </Card>

          {/* Price Approvals */}
          <Card>
            <CardHeader>
              <CardTitle>Pending Price Approvals</CardTitle>
              <CardDescription>Discount requests requiring CEO approval</CardDescription>
            </CardHeader>
            <CardContent>
              <div className="space-y-4">
                {pendingApprovals.map((approval) => (
                  <div key={approval.id} className="flex items-center justify-between p-4 border rounded-lg">
                    <div>
                      <h4 className="font-semibold">{approval.product}</h4>
                      <p className="text-sm text-gray-600">{approval.customer}</p>
                    </div>
                    <div className="text-right">
                      <Badge variant="outline">{approval.discount}% off</Badge>
                      <p className="text-sm font-medium mt-1">₹{approval.amount.toLocaleString()}</p>
                    </div>
                  </div>
                ))}
                <div className="flex gap-2 pt-4">
                  <button className="flex-1 bg-green-600 text-white py-2 px-4 rounded hover:bg-green-700">
                    Approve All
                  </button>
                  <button className="flex-1 bg-gray-600 text-white py-2 px-4 rounded hover:bg-gray-700">
                    Review Individual
                  </button>
                </div>
              </div>
            </CardContent>
          </Card>
        </div>
      </div>
    </div>
  )
}