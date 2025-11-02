'use client'

import { useState, useEffect } from 'react';
import { useSession } from 'next-auth/react';
import useSWR from 'swr';
import { fetchProducts, fetchCategories, fetchBrands, transformProduct, ShopProduct } from '@/lib/api/products';
import { addToCart } from '@/lib/api/cart';
import { toast } from 'sonner';
import { Loader2 } from 'lucide-react';
import ModernShop from '@/components/shop/ModernShop'
import { useNotificationHelpers } from '@/components/ui/NotificationSystem'

export default function ShopPage() {
  const { data: session, status } = useSession()
  const { showSuccess } = useNotificationHelpers()
  const [selectedCategory, setSelectedCategory] = useState<string>('all')
  const [searchQuery, setSearchQuery] = useState<string>('')
  const [priceRange, setPriceRange] = useState<{ min?: number; max?: number }>({})

  // Show loading while checking authentication
  if (status === 'loading') {
    return (
      <div className="min-h-screen flex items-center justify-center">
        <Loader2 className="h-8 w-8 animate-spin" />
      </div>
    )
  }

  // Fetch products with filters
  const { data: productsData, error: productsError, isLoading: productsLoading } = useSWR(
    `/api/products?category=${selectedCategory}&search=${searchQuery}&minPrice=${priceRange.min || ''}&maxPrice=${priceRange.max || ''}`,
    () => fetchProducts({ 
      category: selectedCategory, 
      search: searchQuery,
      minPrice: priceRange.min,
      maxPrice: priceRange.max,
      inStock: true,
      limit: 20
    })
  )

  // Fetch categories and brands
  const { data: categories = [] } = useSWR('/api/products/categories', fetchCategories)
  const { data: brands = [] } = useSWR('/api/products/brands', fetchBrands)

  // Transform products for shop component
  const products = productsData?.products ? productsData.products.map(transformProduct) : []

  const handleAddToCart = async (product: ShopProduct) => {
    // Check authentication before adding to cart
    if (!session) {
      toast.error('Please log in to add items to cart');
      return;
    }

    try {
      await addToCart({ productId: product.id, quantity: 1 });
      toast.success(`${product.name} added to cart`);
    } catch (error: any) {
      if (error.message.includes('log in') || error.status === 401) {
        toast.error('Please log in to add items to cart');
      } else {
        toast.error(error.message || 'Failed to add item to cart');
      }
    }
  }

  const handleAddToWishlist = (product: ShopProduct) => {
    try {
      // TODO: Implement actual wishlist API call
      toast.success(`${product.name} added to wishlist`)
    } catch (error) {
      toast.error('Failed to add item to wishlist')
    }
  }

  const handleQuickView = (product: ShopProduct) => {
    console.log('Quick view:', product)
  }

  const handleFilterChange = (filters: { category?: string; search?: string; priceRange?: { min?: number; max?: number } }) => {
    if (filters.category !== undefined) setSelectedCategory(filters.category)
    if (filters.search !== undefined) setSearchQuery(filters.search)
    if (filters.priceRange !== undefined) setPriceRange(filters.priceRange)
  }

  // Loading state
  if (productsLoading) {
    return (
      <div className="bg-white min-h-screen">
        <div className="container mx-auto px-4 py-8">
          <div className="animate-pulse">
            <div className="h-8 bg-gray-200 rounded w-1/4 mb-6"></div>
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
              {Array(8).fill(0).map((_, i) => (
                <div key={i} className="border rounded-lg p-4">
                  <div className="h-48 bg-gray-200 rounded mb-4"></div>
                  <div className="h-4 bg-gray-200 rounded w-3/4 mb-2"></div>
                  <div className="h-4 bg-gray-200 rounded w-1/2 mb-2"></div>
                  <div className="h-6 bg-gray-200 rounded w-1/4"></div>
                </div>
              ))}
            </div>
          </div>
        </div>
      </div>
    )
  }

  // Error state
  if (productsError) {
    return (
      <div className="bg-white min-h-screen">
        <div className="container mx-auto px-4 py-8">
          <div className="text-center">
            <h1 className="text-2xl font-bold text-red-600 mb-4">Failed to Load Products</h1>
            <p className="text-gray-600 mb-4">{productsError.message}</p>
            <button 
              onClick={() => window.location.reload()}
              className="bg-blue-600 text-white px-6 py-2 rounded hover:bg-blue-700"
            >
              Try Again
            </button>
          </div>
        </div>
      </div>
    )
  }

  return (
    <div className="bg-white">
      <ModernShop
        products={products}
        categories={categories}
        brands={brands}
        onAddToCart={handleAddToCart}
        onAddToWishlist={handleAddToWishlist}
        onQuickView={handleQuickView}
      />
    </div>
  )
}