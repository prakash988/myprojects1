'use client'

import { useState, useEffect } from 'react'
import { useSession } from 'next-auth/react'
import { useRouter } from 'next/navigation'
import { toast } from 'sonner'
import { Loader2 } from 'lucide-react'
import ModernDashboard from '@/components/dashboard/ModernDashboard'
import { DashboardStatsSkeleton, ContentLoader } from '@/components/common/LoadingStates'
import { 
  fetchDashboardStats, 
  fetchRecentOrders, 
  fetchTopProducts,
  fetchSupportSummary,
  fetchIndiamartSummary,
  DashboardStats,
  RecentOrder,
  TopProduct
} from '@/lib/api/dashboard'

export default function DashboardPage() {
  const { data: session, status } = useSession()
  const router = useRouter()
  const [stats, setStats] = useState<DashboardStats | null>(null)
  const [recentOrders, setRecentOrders] = useState<RecentOrder[]>([])
  const [topProducts, setTopProducts] = useState<TopProduct[]>([])
  const [isLoading, setIsLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    if (status === 'unauthenticated') {
      router.push('/auth/login?callbackUrl=/dashboard')
    } else if (status === 'authenticated') {
      loadDashboardData()
    }
  }, [status, router])

  const loadDashboardData = async () => {
    try {
      setIsLoading(true)
      setError('')
      
      // Load all dashboard data in parallel
      const [statsData, ordersData, productsData] = await Promise.all([
        fetchDashboardStats(),
        fetchRecentOrders(5),
        fetchTopProducts(5)
      ])
      
      setStats(statsData)
      setRecentOrders(ordersData)
      setTopProducts(productsData)
    } catch (err: any) {
      console.error('Dashboard data error:', err)
      setError(err.message || 'Failed to load dashboard data')
      toast.error('Failed to load dashboard data')
      
      // Use fallback mock data
      setStats({
        totalRevenue: 1450000,
        revenueChange: 12.5,
        totalOrders: 342,
        ordersChange: 8.3,
        totalCustomers: 1245,
        customersChange: 5.7,
        totalProducts: 156,
        productsChange: 3.2,
        conversionRate: 79,
        conversionChange: 2.1,
        avgOrderValue: 4245,
        avgOrderChange: 6.8
      })
      
      setRecentOrders([
        { id: 'ORD001', customer: 'ABC Textiles', amount: 45000, status: 'completed', date: '2025-10-14' },
        { id: 'ORD002', customer: 'Fashion Hub', amount: 32000, status: 'pending', date: '2025-10-13' },
        { id: 'ORD003', customer: 'Craft Corner', amount: 28000, status: 'completed', date: '2025-10-13' }
      ])
      
      setTopProducts([
        { id: 'PROD001', name: 'Brother XM2701', sales: 156, revenue: 780000, growth: 15.5 },
        { id: 'PROD002', name: 'Singer Heavy Duty', sales: 98, revenue: 490000, growth: 8.2 },
        { id: 'PROD003', name: 'Usha Janome Wonder', sales: 76, revenue: 380000, growth: -2.1 }
      ])
    } finally {
      setIsLoading(false)
    }
  }

  if (status === 'loading') {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <Loader2 className="h-12 w-12 animate-spin text-blue-600" />
      </div>
    )
  }

  if (isLoading) {
    return (
      <div className="min-h-screen bg-gray-50 p-6">
        <div className="max-w-7xl mx-auto">
          <div className="mb-8">
            <div className="h-8 bg-gray-200 rounded animate-pulse w-64 mb-2" />
            <div className="h-4 bg-gray-200 rounded animate-pulse w-96" />
          </div>
          <DashboardStatsSkeleton />
          <div className="mt-8 grid grid-cols-1 lg:grid-cols-2 gap-6">
            <ContentLoader text="Loading recent orders..." />
            <ContentLoader text="Loading top products..." />
          </div>
        </div>
      </div>
    )
  }

  if (!stats) {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <div className="text-center">
          <p className="text-red-600 mb-4">Failed to load dashboard</p>
          <button
            onClick={loadDashboardData}
            className="px-4 py-2 bg-blue-600 text-white rounded hover:bg-blue-700"
          >
            Retry
          </button>
        </div>
      </div>
    )
  }

  return (
    <div className="min-h-screen bg-gray-50">
      <ModernDashboard 
        userRole="CEO"
        userName={session?.user?.name || "User"}
        stats={stats}
        recentOrders={recentOrders}
        topProducts={topProducts}
      />
    </div>
  )
}