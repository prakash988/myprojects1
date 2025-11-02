import Link from 'next/link'
import { Button } from '@/components/ui/button'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'

export default function HomePage() {
  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-orange-50">
      <div className="container mx-auto px-4 py-16">
        <div className="text-center mb-16">
          <h1 className="text-6xl font-bold text-gray-900 mb-4">
            LEO<span className="text-blue-600">7</span><span className="text-orange-500">G</span>
          </h1>
          <p className="text-xl text-gray-600 mb-2">Ananya Sewing Machines</p>
          <p className="text-lg text-gray-500">Enterprise ERP + CRM + eCommerce Platform</p>
        </div>
        
        <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-8 max-w-6xl mx-auto">
          <Card className="hover:shadow-lg transition-shadow">
            <CardHeader>
              <CardTitle className="text-blue-600">Customer Portal</CardTitle>
              <CardDescription>Shop for sewing machines, threads, and accessories</CardDescription>
            </CardHeader>
            <CardContent>
              <Link href="/shop">
                <Button className="w-full">Browse Products</Button>
              </Link>
            </CardContent>
          </Card>
          
          <Card className="hover:shadow-lg transition-shadow">
            <CardHeader>
              <CardTitle className="text-green-600">Employee Dashboard</CardTitle>
              <CardDescription>CRM, Sales, and Product Management</CardDescription>
            </CardHeader>
            <CardContent>
              <Link href="/employee">
                <Button variant="outline" className="w-full">Employee Login</Button>
              </Link>
            </CardContent>
          </Card>
          
          <Card className="hover:shadow-lg transition-shadow">
            <CardHeader>
              <CardTitle className="text-purple-600">Admin Panel</CardTitle>
              <CardDescription>System Administration and Management</CardDescription>
            </CardHeader>
            <CardContent>
              <Link href="/admin">
                <Button variant="outline" className="w-full">Admin Access</Button>
              </Link>
            </CardContent>
          </Card>
        </div>
        
        <div className="text-center mt-16">
          <h2 className="text-3xl font-semibold text-gray-800 mb-8">Our Products</h2>
          <div className="grid md:grid-cols-4 gap-6">
            <div className="text-center p-4">
              <h3 className="font-semibold text-lg">Sewing Machines</h3>
              <p className="text-gray-600">Usha, Brother, Singer, Janome</p>
            </div>
            <div className="text-center p-4">
              <h3 className="font-semibold text-lg">Embroidery Machines</h3>
              <p className="text-gray-600">Single & Multi-head machines</p>
            </div>
            <div className="text-center p-4">
              <h3 className="font-semibold text-lg">Threads & Accessories</h3>
              <p className="text-gray-600">All types and colors</p>
            </div>
            <div className="text-center p-4">
              <h3 className="font-semibold text-lg">Spare Parts</h3>
              <p className="text-gray-600">Needles, bobbins, parts</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}