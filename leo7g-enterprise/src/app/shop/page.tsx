'use client'

import { useState, useEffect } from 'react'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Badge } from '@/components/ui/badge'
import { Slider } from '@/components/ui/slider'
import { Checkbox } from '@/components/ui/checkbox'
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from '@/components/ui/select'
import { Breadcrumb, BreadcrumbItem, BreadcrumbLink, BreadcrumbList, BreadcrumbPage, BreadcrumbSeparator } from '@/components/ui/breadcrumb'
import { ShoppingCart, Heart, Plus, Minus } from 'lucide-react'
import Link from 'next/link'
import { toast } from 'sonner'
import { UserProfile } from '@/components/auth/UserProfile'

// Mock product data
const products = [
  {
    id: 1,
    name: 'Brother XM2701 Lightweight Sewing Machine',
    brand: 'Brother',
    price: 15999,
    mrp: 18999,
    discount: 16,
    rating: 4.5,
    reviews: 324,
    image: '/images/brother-xm2701.jpg',
    inStock: true,
    category: 'Sewing Machines',
    features: ['27 Built-in Stitches', 'Automatic Needle Threader', 'Drop-in Bobbin System']
  },
  {
    id: 2,
    name: 'Singer Heavy Duty 4452 Sewing Machine',
    brand: 'Singer',
    price: 12999,
    mrp: 15999,
    discount: 19,
    rating: 4.3,
    reviews: 198,
    image: '/images/singer-4452.jpg',
    inStock: true,
    category: 'Sewing Machines',
    features: ['Heavy Duty Metal Frame', '32 Built-in Stitches', 'High Speed Motor']
  },
  {
    id: 3,
    name: 'Usha Janome Wonder Stitch Plus',
    brand: 'Usha',
    price: 8999,
    mrp: 11999,
    discount: 25,
    rating: 4.2,
    reviews: 156,
    image: '/images/usha-janome.jpg',
    inStock: true,
    category: 'Sewing Machines',
    features: ['Automatic Threading', '13 Built-in Stitches', 'Free Arm']
  },
  {
    id: 4,
    name: 'Brother PE770 Embroidery Machine',
    brand: 'Brother',
    price: 89999,
    mrp: 99999,
    discount: 10,
    rating: 4.7,
    reviews: 89,
    image: '/images/brother-pe770.jpg',
    inStock: true,
    category: 'Embroidery Machines',
    features: ['Built-in Embroidery Designs', 'Large Embroidery Area', 'USB Connectivity']
  },
  {
    id: 5,
    name: 'Madeira Rayon Embroidery Thread Set',
    brand: 'Madeira',
    price: 2499,
    mrp: 2999,
    discount: 17,
    rating: 4.4,
    reviews: 67,
    image: '/images/madeira-thread.jpg',
    inStock: true,
    category: 'Threads',
    features: ['40 Colors', 'High Quality Rayon', 'Machine Washable']
  },
  {
    id: 6,
    name: 'Universal Sewing Machine Needles Pack',
    brand: 'Schmetz',
    price: 199,
    mrp: 299,
    discount: 33,
    rating: 4.1,
    reviews: 234,
    image: '/images/needles-pack.jpg',
    inStock: true,
    category: 'Accessories',
    features: ['Assorted Sizes', 'Universal Type', 'Pack of 25']
  }
]

const categories = [
  { name: 'Sewing Machines', count: 45 },
  { name: 'Embroidery Machines', count: 23 },
  { name: 'Threads', count: 156 },
  { name: 'Accessories', count: 89 },
  { name: 'Spare Parts', count: 67 }
]

const brands = [
  { name: 'Brother', count: 34 },
  { name: 'Singer', count: 28 },
  { name: 'Usha', count: 21 },
  { name: 'Janome', count: 15 },
  { name: 'Madeira', count: 12 }
]

interface CartItem {
  id: string;
  name: string;
  price: number;
  quantity: number;
  image?: string;
  brand: string;
}

export default function ShopPage() {
  const [priceRange, setPriceRange] = useState([0, 100000])
  const [selectedCategories, setSelectedCategories] = useState<string[]>([])
  const [selectedBrands, setSelectedBrands] = useState<string[]>([])
  const [sortBy, setSortBy] = useState('relevance')
  const [searchQuery, setSearchQuery] = useState('')
  const [cart, setCart] = useState<CartItem[]>([])
  const [wishlist, setWishlist] = useState<number[]>([])

  // Load cart and wishlist from localStorage on component mount
  useEffect(() => {
    const savedCart = localStorage.getItem('leo7g-cart')
    const savedWishlist = localStorage.getItem('leo7g-wishlist')
    
    if (savedCart) {
      try {
        setCart(JSON.parse(savedCart))
      } catch (error) {
        console.error('Error loading cart:', error)
      }
    }
    
    if (savedWishlist) {
      try {
        setWishlist(JSON.parse(savedWishlist))
      } catch (error) {
        console.error('Error loading wishlist:', error)
      }
    }
  }, [])

  // Save cart to localStorage whenever it changes
  useEffect(() => {
    localStorage.setItem('leo7g-cart', JSON.stringify(cart))
  }, [cart])

  // Save wishlist to localStorage whenever it changes
  useEffect(() => {
    localStorage.setItem('leo7g-wishlist', JSON.stringify(wishlist))
  }, [wishlist])

  const addToCart = (product: any) => {
    const existingItem = cart.find(item => item.id === product.id.toString())
    
    if (existingItem) {
      setCart(cart.map(item => 
        item.id === product.id.toString()
          ? { ...item, quantity: item.quantity + 1 }
          : item
      ))
      toast.success(`${product.name} quantity updated in cart`)
    } else {
      const newItem: CartItem = {
        id: product.id.toString(),
        name: product.name,
        price: product.price,
        quantity: 1,
        image: product.image,
        brand: product.brand,
      }
      setCart([...cart, newItem])
      toast.success(`${product.name} added to cart`)
    }
  }

  const toggleWishlist = (productId: number) => {
    if (wishlist.includes(productId)) {
      setWishlist(wishlist.filter(id => id !== productId))
      toast.success('Removed from wishlist')
    } else {
      setWishlist([...wishlist, productId])
      toast.success('Added to wishlist')
    }
  }

  const getCartItemCount = (productId: number): number => {
    const item = cart.find(item => item.id === productId.toString())
    return item ? item.quantity : 0
  }

  const getTotalCartItems = (): number => {
    return cart.reduce((total, item) => total + item.quantity, 0)
  }

  const getTotalCartValue = (): number => {
    return cart.reduce((total, item) => total + (item.price * item.quantity), 0)
  }

  const renderStars = (rating: number) => {
    return Array(5).fill(0).map((_, i) => (
      <span key={i} className={i < rating ? 'text-yellow-400' : 'text-gray-300'}>★</span>
    ))
  }

  return (
    <div className="min-h-screen bg-gray-50">
      {/* Header */}
      <div className="bg-white shadow-sm border-b sticky top-0 z-50">
        <div className="container mx-auto px-4 py-4">
          <div className="flex items-center justify-between mb-4">
            <div className="flex items-center space-x-4">
              <h1 className="text-3xl font-bold">
                LEO<span className="text-blue-600">7</span><span className="text-orange-500">G</span>
              </h1>
              <div className="flex-1 max-w-2xl">
                <div className="relative">
                  <Input
                    placeholder="Search for sewing machines, threads, accessories..."
                    value={searchQuery}
                    onChange={(e) => setSearchQuery(e.target.value)}
                    className="pl-4 pr-12"
                  />
                  <Button size="sm" className="absolute right-1 top-1">Search</Button>
                </div>
              </div>
            </div>
            <div className="flex items-center space-x-4">
              <Link href="/checkout">
                <Button variant="outline" className="relative">
                  <ShoppingCart className="mr-2 h-4 w-4" />
                  Cart ({getTotalCartItems()})
                  {getTotalCartItems() > 0 && (
                    <Badge className="absolute -top-2 -right-2 h-5 w-5 rounded-full p-0 flex items-center justify-center text-xs">
                      {getTotalCartItems()}
                    </Badge>
                  )}
                </Button>
              </Link>
              <UserProfile />
            </div>
          </div>
          
          <Breadcrumb>
            <BreadcrumbList>
              <BreadcrumbItem>
                <BreadcrumbLink href="/">Home</BreadcrumbLink>
              </BreadcrumbItem>
              <BreadcrumbSeparator />
              <BreadcrumbItem>
                <BreadcrumbPage>Shop</BreadcrumbPage>
              </BreadcrumbItem>
            </BreadcrumbList>
          </Breadcrumb>
        </div>
      </div>

      <div className="container mx-auto px-4 py-6">
        <div className="grid grid-cols-1 lg:grid-cols-4 gap-6">
          {/* Filters Sidebar */}
          <div className="lg:col-span-1">
            <Card className="sticky top-24">
              <CardHeader>
                <CardTitle>Filters</CardTitle>
                <CardDescription>Refine your search</CardDescription>
              </CardHeader>
              <CardContent className="space-y-6">
                {/* Price Range */}
                <div>
                  <h3 className="font-semibold mb-3">Price Range</h3>
                  <Slider
                    value={priceRange}
                    onValueChange={setPriceRange}
                    max={100000}
                    step={1000}
                    className="mb-3"
                  />
                  <div className="flex justify-between text-sm text-gray-600">
                    <span>₹{priceRange[0].toLocaleString()}</span>
                    <span>₹{priceRange[1].toLocaleString()}</span>
                  </div>
                </div>

                {/* Categories */}
                <div>
                  <h3 className="font-semibold mb-3">Categories</h3>
                  <div className="space-y-2">
                    {categories.map((category) => (
                      <div key={category.name} className="flex items-center space-x-2">
                        <Checkbox 
                          id={category.name}
                          checked={selectedCategories.includes(category.name)}
                          onCheckedChange={(checked) => {
                            if (checked) {
                              setSelectedCategories([...selectedCategories, category.name])
                            } else {
                              setSelectedCategories(selectedCategories.filter(c => c !== category.name))
                            }
                          }}
                        />
                        <label htmlFor={category.name} className="text-sm cursor-pointer flex-1">
                          {category.name}
                        </label>
                        <span className="text-xs text-gray-500">({category.count})</span>
                      </div>
                    ))}
                  </div>
                </div>

                {/* Brands */}
                <div>
                  <h3 className="font-semibold mb-3">Brands</h3>
                  <div className="space-y-2">
                    {brands.map((brand) => (
                      <div key={brand.name} className="flex items-center space-x-2">
                        <Checkbox 
                          id={brand.name}
                          checked={selectedBrands.includes(brand.name)}
                          onCheckedChange={(checked) => {
                            if (checked) {
                              setSelectedBrands([...selectedBrands, brand.name])
                            } else {
                              setSelectedBrands(selectedBrands.filter(b => b !== brand.name))
                            }
                          }}
                        />
                        <label htmlFor={brand.name} className="text-sm cursor-pointer flex-1">
                          {brand.name}
                        </label>
                        <span className="text-xs text-gray-500">({brand.count})</span>
                      </div>
                    ))}
                  </div>
                </div>

                {/* Availability */}
                <div>
                  <h3 className="font-semibold mb-3">Availability</h3>
                  <div className="space-y-2">
                    <div className="flex items-center space-x-2">
                      <Checkbox id="in-stock" defaultChecked />
                      <label htmlFor="in-stock" className="text-sm cursor-pointer">
                        In Stock
                      </label>
                    </div>
                  </div>
                </div>

                <Button className="w-full" variant="outline">Clear All Filters</Button>
              </CardContent>
            </Card>
          </div>

          {/* Products Grid */}
          <div className="lg:col-span-3">
            {/* Sort and Results Info */}
            <div className="flex justify-between items-center mb-6">
              <p className="text-sm text-gray-600">
                Showing {products.length} results for "sewing machines"
              </p>
              <div className="flex items-center space-x-2">
                <span className="text-sm">Sort by:</span>
                <Select value={sortBy} onValueChange={setSortBy}>
                  <SelectTrigger className="w-48">
                    <SelectValue />
                  </SelectTrigger>
                  <SelectContent>
                    <SelectItem value="relevance">Relevance</SelectItem>
                    <SelectItem value="price-low">Price: Low to High</SelectItem>
                    <SelectItem value="price-high">Price: High to Low</SelectItem>
                    <SelectItem value="rating">Customer Rating</SelectItem>
                    <SelectItem value="newest">Newest First</SelectItem>
                  </SelectContent>
                </Select>
              </div>
            </div>

            {/* Products Grid */}
            <div className="grid grid-cols-1 md:grid-cols-2 xl:grid-cols-3 gap-6">
              {products.map((product) => (
                <Card key={product.id} className="hover:shadow-lg transition-shadow">
                  <CardContent className="p-0">
                    {/* Product Image */}
                    <div className="relative">
                      <div className="aspect-square bg-gray-200 flex items-center justify-center">
                        <span className="text-gray-400">Product Image</span>
                      </div>
                      {product.discount > 0 && (
                        <Badge className="absolute top-2 left-2 bg-red-500">
                          {product.discount}% OFF
                        </Badge>
                      )}
                      <Button
                        size="sm"
                        variant="outline"
                        className="absolute top-2 right-2 w-8 h-8 p-0"
                        onClick={() => toggleWishlist(product.id)}
                      >
                        <Heart className={`h-4 w-4 ${wishlist.includes(product.id) ? 'fill-red-500 text-red-500' : ''}`} />
                      </Button>
                    </div>

                    <div className="p-4">
                      <h3 className="font-semibold text-sm mb-1 line-clamp-2">
                        {product.name}
                      </h3>
                      <p className="text-xs text-gray-600 mb-2">{product.brand}</p>
                      
                      {/* Rating */}
                      <div className="flex items-center space-x-1 mb-2">
                        <div className="flex text-xs">
                          {renderStars(product.rating)}
                        </div>
                        <span className="text-xs text-gray-600">
                          ({product.reviews})
                        </span>
                      </div>

                      {/* Price */}
                      <div className="flex items-center space-x-2 mb-3">
                        <span className="text-lg font-bold">₹{product.price.toLocaleString()}</span>
                        <span className="text-sm text-gray-500 line-through">
                          ₹{product.mrp.toLocaleString()}
                        </span>
                      </div>

                      {/* Features */}
                      <div className="mb-3">
                        {product.features.slice(0, 2).map((feature, index) => (
                          <p key={index} className="text-xs text-gray-600">• {feature}</p>
                        ))}
                      </div>

                      {/* Actions */}
                      <div className="flex space-x-2">
                        {getCartItemCount(product.id) > 0 ? (
                          <div className="flex items-center space-x-2 flex-1">
                            <Button
                              size="sm"
                              variant="outline"
                              onClick={() => {
                                const item = cart.find(item => item.id === product.id.toString())
                                if (item && item.quantity > 1) {
                                  setCart(cart.map(cartItem => 
                                    cartItem.id === product.id.toString()
                                      ? { ...cartItem, quantity: cartItem.quantity - 1 }
                                      : cartItem
                                  ))
                                } else {
                                  setCart(cart.filter(cartItem => cartItem.id !== product.id.toString()))
                                }
                              }}
                            >
                              <Minus className="h-3 w-3" />
                            </Button>
                            <span className="text-sm font-medium">{getCartItemCount(product.id)}</span>
                            <Button
                              size="sm"
                              variant="outline"
                              onClick={() => addToCart(product)}
                            >
                              <Plus className="h-3 w-3" />
                            </Button>
                          </div>
                        ) : (
                          <Button 
                            className="flex-1" 
                            size="sm"
                            onClick={() => addToCart(product)}
                          >
                            <ShoppingCart className="mr-1 h-3 w-3" />
                            Add to Cart
                          </Button>
                        )}
                        <Link href="/checkout" className="flex-1">
                          <Button variant="outline" className="w-full" size="sm">Buy Now</Button>
                        </Link>
                      </div>
                    </div>
                  </CardContent>
                </Card>
              ))}
            </div>

            {/* Pagination */}
            <div className="flex justify-center mt-8">
              <div className="flex space-x-2">
                <Button variant="outline" size="sm">Previous</Button>
                <Button size="sm">1</Button>
                <Button variant="outline" size="sm">2</Button>
                <Button variant="outline" size="sm">3</Button>
                <Button variant="outline" size="sm">Next</Button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}