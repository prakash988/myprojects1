'use client'

import Link from 'next/link'
import { Button } from '@/components/ui/button'
import { Card, CardContent } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { useState } from 'react'
import { Search, ShoppingCart, Heart, User, Menu, MapPin, Star, Truck, Shield, RotateCcw, Award, Flame, TrendingUp } from 'lucide-react'

export default function HomePage() {
  const [currentBanner, setCurrentBanner] = useState(0)

  const banners = [
    { title: "Up to 70% OFF on Sewing Machines", description: "Premium brands", gradient: "from-blue-600 to-blue-800", icon: "" },
    { title: "Embroidery Equipment Sale", description: "Professional tools", gradient: "from-purple-600 to-purple-800", icon: "" },
    { title: "Threads & Accessories", description: "Stock up and save", gradient: "from-pink-600 to-red-600", icon: "" }
  ]

  const categories = [
    { id: 1, name: "Sewing Machines", icon: "", color: "bg-red-50" },
    { id: 2, name: "Embroidery", icon: "", color: "bg-blue-50" },
    { id: 3, name: "Threads", icon: "", color: "bg-green-50" },
    { id: 4, name: "Needles", icon: "", color: "bg-yellow-50" },
    { id: 5, name: "Accessories", icon: "", color: "bg-purple-50" },
    { id: 6, name: "Tools", icon: "", color: "bg-pink-50" }
  ]

  const flashDeals = [
    { id: 1, name: "Brother XM2701", price: 45000, originalPrice: 52000, rating: 4.8, reviews: 1247, discount: 13 },
    { id: 2, name: "Usha Janome", price: 89000, originalPrice: 99000, rating: 4.9, reviews: 856, discount: 10 },
    { id: 3, name: "Singer Heavy", price: 32000, originalPrice: 38000, rating: 4.7, reviews: 2341, discount: 16 },
    { id: 4, name: "Thread Set 50", price: 2499, originalPrice: 3500, rating: 4.6, reviews: 892, discount: 29 },
    { id: 5, name: "Hoop Set", price: 1899, originalPrice: 2999, rating: 4.5, reviews: 634, discount: 37 },
    { id: 6, name: "Scissors Pro", price: 1599, originalPrice: 2199, rating: 4.4, reviews: 512, discount: 27 }
  ]

  const bestSellers = [
    { id: 11, name: "Pro Sewing Machine", price: 65000, originalPrice: 75000, rating: 4.9, reviews: 3421, badge: "Best Seller", discount: 13 },
    { id: 12, name: "Embroidery 6-Head", price: 125000, originalPrice: 149000, rating: 4.8, reviews: 2156, badge: "Premium", discount: 16 },
    { id: 13, name: "Sewing Kit", price: 3999, originalPrice: 5999, rating: 4.7, reviews: 1876, badge: "Value", discount: 33 },
    { id: 14, name: "Serger Machine", price: 45000, originalPrice: 59000, rating: 4.6, reviews: 987, badge: "New", discount: 24 },
    { id: 15, name: "Thread Pack", price: 1299, originalPrice: 1799, rating: 4.5, reviews: 2341, badge: "Popular", discount: 28 },
    { id: 16, name: "Fabric Bundle", price: 4899, originalPrice: 6999, rating: 4.4, reviews: 1654, badge: "Limited", discount: 30 }
  ]

  return (
    <div className="bg-white min-h-screen">
      <div className="bg-gradient-to-r from-blue-600 to-blue-700 text-white py-2">
        <div className="max-w-7xl mx-auto px-4 flex justify-between items-center text-xs">
          <div className="flex items-center space-x-1">
            <MapPin className="h-3 w-3" />
            <span>Deliver to Mumbai 400001</span>
          </div>
          <div>Free Shipping Above ₹5000</div>
        </div>
      </div>

      <header className="bg-gradient-to-r from-blue-600 to-blue-500 text-white sticky top-0 z-40 shadow-lg">
        <div className="max-w-7xl mx-auto px-4 py-3 flex items-center gap-4">
          <Link href="/">
            <div className="bg-white text-blue-600 px-4 py-2 rounded font-bold">LEO7G</div>
          </Link>
          <div className="flex-1 max-w-2xl flex bg-white rounded-lg overflow-hidden">
            <Search className="h-5 w-5 text-gray-400 ml-3 my-auto" />
            <input type="text" placeholder="Search sewing machines..." className="flex-1 px-3 py-2 text-gray-700 text-sm focus:outline-none" />
          </div>
          <div className="flex items-center gap-6">
            <div className="text-center cursor-pointer text-xs">Notifications</div>
            <Link href="/cart" className="text-center cursor-pointer relative">
              <ShoppingCart className="h-5 w-5 mx-auto" />
              <Badge className="absolute -top-2 -right-3 bg-red-500 text-white text-xs h-5 w-5 flex items-center justify-center p-0">0</Badge>
            </Link>
            <Link href="/auth/signin" className="text-center cursor-pointer">
              <User className="h-5 w-5 mx-auto" />
              <div className="text-xs">Account</div>
            </Link>
          </div>
        </div>
        <div className="bg-blue-700 py-2 px-4 max-w-7xl mx-auto text-sm text-white flex gap-6">
          <div className="flex items-center gap-1">
            <Menu className="h-4 w-4" />
            All Categories
          </div>
          <Link href="/shop?filter=bestsellers">Best Sellers</Link>
          <Link href="/shop?filter=deals">Today's Deals</Link>
          <Link href="/support">Help</Link>
        </div>
      </header>

      <section className="bg-gradient-to-r from-blue-50 to-purple-50 py-8">
        <div className="max-w-7xl mx-auto px-4">
          <div className={`bg-gradient-to-r ${banners[currentBanner].gradient} text-white p-12 rounded-lg`}>
            <div className="flex items-center justify-between">
              <div>
                <h2 className="text-4xl font-bold mb-3">{banners[currentBanner].title}</h2>
                <p className="text-lg mb-4">{banners[currentBanner].description}</p>
                <Link href="/shop">
                  <Button className="bg-white text-blue-600 hover:bg-gray-100">Shop Now</Button>
                </Link>
              </div>
              <div className="text-8xl">{banners[currentBanner].icon}</div>
            </div>
          </div>
          <div className="flex justify-center gap-2 mt-4">
            {banners.map((_, idx) => (
              <button key={idx} onClick={() => setCurrentBanner(idx)} className={"h-2 rounded-full transition-all " + (idx === currentBanner ? "bg-blue-600 w-8" : "bg-gray-300 w-2")} />
            ))}
          </div>
        </div>
      </section>

      <section className="bg-white py-6 border-b">
        <div className="max-w-7xl mx-auto px-4 flex gap-4 overflow-x-auto pb-2">
          {categories.map((cat) => (
            <div key={cat.id} className={"flex flex-col items-center gap-2 p-4 rounded-lg " + cat.color + " cursor-pointer flex-shrink-0 hover:shadow-md transition-shadow"}>
              <div className="text-4xl">{cat.icon}</div>
              <span className="text-xs font-medium text-center w-16">{cat.name}</span>
            </div>
          ))}
        </div>
      </section>

      <section className="bg-gradient-to-r from-red-50 to-orange-50 py-8">
        <div className="max-w-7xl mx-auto px-4">
          <div className="flex items-center gap-3 mb-6">
            <Flame className="h-6 w-6 text-red-600" />
            <h2 className="text-2xl font-bold">Flash Deals</h2>
          </div>
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-6 gap-4">
            {flashDeals.map((p) => (
              <Card key={p.id} className="hover:shadow-xl border-0 cursor-pointer transition-shadow">
                <div className="relative bg-gray-200 aspect-square flex items-center justify-center text-5xl overflow-hidden">
                  <div className="text-center"></div>
                  <Badge className="absolute top-2 right-2 bg-red-600 text-white font-bold">{p.discount}%</Badge>
                </div>
                <CardContent className="p-3">
                  <h3 className="font-medium text-sm mb-2 line-clamp-2">{p.name}</h3>
                  <div className="flex gap-2 mb-2 items-center">
                    <span className="text-lg font-bold text-blue-600">₹{p.price}</span>
                    <span className="text-xs text-gray-500 line-through">₹{p.originalPrice}</span>
                  </div>
                  <div className="flex items-center gap-1">
                    <Star className="h-3 w-3 fill-yellow-400 text-yellow-400" />
                    <span className="text-xs text-gray-700">{p.rating}</span>
                  </div>
                </CardContent>
              </Card>
            ))}
          </div>
        </div>
      </section>

      <section className="py-12 bg-white">
        <div className="max-w-7xl mx-auto px-4">
          <div className="flex items-center gap-3 mb-8">
            <TrendingUp className="h-6 w-6 text-blue-600" />
            <h2 className="text-2xl font-bold">Best Sellers</h2>
          </div>
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-6 gap-4">
            {bestSellers.map((p) => (
              <Card key={p.id} className="hover:shadow-xl border-0 cursor-pointer transition-shadow">
                <div className="relative bg-gray-200 aspect-square flex items-center justify-center text-5xl overflow-hidden">
                  <div className="text-center"></div>
                  <Badge className="absolute top-2 left-2 bg-blue-600 text-white text-xs font-semibold">{p.badge}</Badge>
                </div>
                <CardContent className="p-3">
                  <h3 className="font-medium text-sm mb-2 line-clamp-2">{p.name}</h3>
                  <div className="flex gap-2 mb-2 items-center">
                    <span className="text-lg font-bold text-blue-600">₹{p.price}</span>
                    <span className="text-xs text-gray-500 line-through">₹{p.originalPrice}</span>
                  </div>
                  <span className="text-xs text-green-600 font-semibold">{p.discount}% OFF</span>
                </CardContent>
              </Card>
            ))}
          </div>
        </div>
      </section>

      <section className="py-10 bg-gray-50">
        <div className="max-w-7xl mx-auto px-4">
          <h2 className="text-2xl font-bold text-center mb-8">Why Shop with LEO7G?</h2>
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
            <div className="bg-white rounded-lg p-6 text-center hover:shadow-lg transition-shadow">
              <Truck className="h-10 w-10 text-blue-600 mx-auto mb-3" />
              <h3 className="font-semibold text-lg mb-1">Free Delivery</h3>
              <p className="text-sm text-gray-600">Above ₹5000</p>
            </div>
            <div className="bg-white rounded-lg p-6 text-center hover:shadow-lg transition-shadow">
              <Shield className="h-10 w-10 text-blue-600 mx-auto mb-3" />
              <h3 className="font-semibold text-lg mb-1">100% Secure</h3>
              <p className="text-sm text-gray-600">Safe payments & data</p>
            </div>
            <div className="bg-white rounded-lg p-6 text-center hover:shadow-lg transition-shadow">
              <RotateCcw className="h-10 w-10 text-blue-600 mx-auto mb-3" />
              <h3 className="font-semibold text-lg mb-1">Easy Returns</h3>
              <p className="text-sm text-gray-600">30 days return policy</p>
            </div>
            <div className="bg-white rounded-lg p-6 text-center hover:shadow-lg transition-shadow">
              <Award className="h-10 w-10 text-blue-600 mx-auto mb-3" />
              <h3 className="font-semibold text-lg mb-1">Quality Assured</h3>
              <p className="text-sm text-gray-600">100% authentic products</p>
            </div>
          </div>
        </div>
      </section>

      <footer className="bg-gray-900 text-gray-300 py-12">
        <div className="max-w-7xl mx-auto px-4">
          <div className="grid grid-cols-1 md:grid-cols-4 gap-8 mb-8">
            <div>
              <h4 className="text-white font-bold mb-4">About LEO7G</h4>
              <p className="text-sm">Your one-stop shop for quality sewing machines and accessories</p>
            </div>
            <div>
              <h4 className="text-white font-bold mb-4">Quick Links</h4>
              <ul className="text-sm space-y-2">
                <li><Link href="/shop" className="hover:text-white">Shop</Link></li>
                <li><Link href="/orders" className="hover:text-white">Orders</Link></li>
                <li><Link href="/support" className="hover:text-white">Support</Link></li>
              </ul>
            </div>
            <div>
              <h4 className="text-white font-bold mb-4">Customer Service</h4>
              <ul className="text-sm space-y-2">
                <li><Link href="/support" className="hover:text-white">Help Center</Link></li>
                <li><Link href="/support" className="hover:text-white">Contact Us</Link></li>
                <li><Link href="#" className="hover:text-white">Track Order</Link></li>
              </ul>
            </div>
            <div>
              <h4 className="text-white font-bold mb-4">Policies</h4>
              <ul className="text-sm space-y-2">
                <li><Link href="#" className="hover:text-white">Privacy Policy</Link></li>
                <li><Link href="#" className="hover:text-white">Terms & Conditions</Link></li>
                <li><Link href="#" className="hover:text-white">Return Policy</Link></li>
              </ul>
            </div>
          </div>
          <div className="border-t border-gray-700 pt-8 text-center text-sm">
            <p>&copy; 2024 LEO7G Enterprise. All rights reserved.</p>
          </div>
        </div>
      </footer>
    </div>
  )
}
