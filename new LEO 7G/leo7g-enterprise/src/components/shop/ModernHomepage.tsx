'use client';

import React from 'react';
import Link from 'next/link';
import ModernHeader from '@/components/layout/ModernHeader';
import ModernProductCard from '@/components/shop/ModernProductCard';
import { Button } from '@/components/ui/button';
import { Card, CardContent } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import {
  ChevronLeft,
  ChevronRight,
  TrendingUp,
  Star,
  Truck,
  Shield,
  Clock
} from 'lucide-react';

export default function ModernHomepage() {
  // Mock data - replace with actual data from API
  const bestSellers = [
    {
      id: '1',
      name: 'Brother XM2701 Lightweight Sewing Machine',
      price: 15999,
      comparePrice: 18999,
      rating: 4.5,
      reviews: 324,
      image: '/images/brother-xm2701.svg',
      inStock: true,
      freeShipping: true,
      prime: true
    },
    {
      id: '2',
      name: 'Singer Heavy Duty 4452',
      price: 12999,
      comparePrice: 15999,
      rating: 4.3,
      reviews: 198,
      image: '/images/singer-4452.svg',
      inStock: true,
      freeShipping: true
    },
    {
      id: '3',
      name: 'Usha Janome Wonder Stitch',
      price: 8999,
      comparePrice: 11999,
      rating: 4.2,
      reviews: 156,
      image: '/images/usha-janome.svg',
      inStock: true,
      badge: 'New'
    },
    {
      id: '4',
      name: 'Brother PE770 Embroidery',
      price: 89999,
      comparePrice: 99999,
      rating: 4.7,
      reviews: 89,
      image: '/images/brother-pe770.svg',
      inStock: true,
      freeShipping: true,
      prime: true
    }
  ];

  const categories = [
    {
      name: 'Sewing Machines',
      image: '🧵',
      link: '/shop?category=sewing',
      description: 'All types & brands'
    },
    {
      name: 'Embroidery Machines',
      image: '🎨',
      link: '/shop?category=embroidery',
      description: 'Single & Multi-head'
    },
    {
      name: 'Threads & Accessories',
      image: '🧶',
      link: '/shop?category=threads',
      description: 'All colors & types'
    },
    {
      name: 'Spare Parts',
      image: '⚙️',
      link: '/shop?category=parts',
      description: 'Needles, bobbins & more'
    },
    {
      name: 'Industrial Machines',
      image: '🏭',
      link: '/shop?category=industrial',
      description: 'Heavy-duty solutions'
    },
    {
      name: 'Fabric & Materials',
      image: '📏',
      link: '/shop?category=fabric',
      description: 'Quality fabrics'
    },
    {
      name: 'Training & Books',
      image: '📚',
      link: '/shop?category=books',
      description: 'Learn & master'
    },
    {
      name: 'Gift Cards',
      image: '🎁',
      link: '/gift-cards',
      description: 'Perfect for any occasion'
    }
  ];

  return (
    <div className="min-h-screen bg-[#EAEDED]">
      <ModernHeader />

      {/* Hero Carousel */}
      <div className="relative bg-gradient-to-b from-gray-200 to-[#EAEDED]">
        <div className="max-w-[1920px] mx-auto">
          <div className="relative h-[400px] bg-gradient-to-r from-blue-600 to-blue-800">
            <div className="absolute inset-0 flex items-center justify-between px-4">
              <button className="bg-white/20 hover:bg-white/30 p-2 rounded-full">
                <ChevronLeft className="h-8 w-8 text-white" />
              </button>
              <button className="bg-white/20 hover:bg-white/30 p-2 rounded-full">
                <ChevronRight className="h-8 w-8 text-white" />
              </button>
            </div>
            <div className="h-full flex items-center justify-center text-white">
              <div className="text-center max-w-2xl px-4">
                <h1 className="text-5xl font-bold mb-4">
                  LEO 7G Sewing Machine Sale
                </h1>
                <p className="text-xl mb-6">
                  Up to 50% off on top brands - Brother, Singer, Usha & more
                </p>
                <Link href="/shop">
                  <Button className="bg-[#FFD814] hover:bg-[#F7CA00] text-gray-900 font-semibold px-8 py-6 text-lg">
                    Shop Now
                  </Button>
                </Link>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Main Content */}
      <div className="max-w-[1920px] mx-auto px-4 -mt-64 relative z-10">
        {/* Categories Grid */}
        <div className="grid grid-cols-2 md:grid-cols-4 gap-4 mb-4">
          {categories.map((category, index) => (
            <Link key={index} href={category.link}>
              <Card className="hover:shadow-lg transition-shadow cursor-pointer h-full">
                <CardContent className="p-4">
                  <h3 className="text-lg font-bold mb-2 text-gray-900">
                    {category.name}
                  </h3>
                  <div className="text-6xl mb-2">{category.image}</div>
                  <p className="text-sm text-gray-600 mb-2">
                    {category.description}
                  </p>
                  <span className="text-sm text-[#007185] hover:text-[#C45500] hover:underline">
                    Shop now
                  </span>
                </CardContent>
              </Card>
            </Link>
          ))}
        </div>

        {/* Best Sellers Section */}
        <Card className="mb-4">
          <CardContent className="p-6">
            <div className="flex items-center justify-between mb-4">
              <h2 className="text-2xl font-bold text-gray-900 flex items-center">
                <TrendingUp className="mr-2 h-6 w-6 text-[#FF9900]" />
                Best Sellers in Sewing Machines
              </h2>
              <Link
                href="/shop?filter=bestsellers"
                className="text-[#007185] hover:text-[#C45500] hover:underline"
              >
                See more
              </Link>
            </div>
            <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
              {bestSellers.map((product) => (
                <ModernProductCard key={product.id} {...product} />
              ))}
            </div>
          </CardContent>
        </Card>

        {/* Deal of the Day */}
        <Card className="mb-4 bg-gradient-to-r from-red-50 to-orange-50">
          <CardContent className="p-6">
            <div className="flex items-center justify-between mb-4">
              <div>
                <Badge className="bg-[#CC0C39] text-white mb-2">
                  Limited Time Deal
                </Badge>
                <h2 className="text-2xl font-bold text-gray-900 flex items-center">
                  <Clock className="mr-2 h-6 w-6 text-red-600" />
                  Deal of the Day
                </h2>
                <p className="text-gray-600">Ends in 10:23:45</p>
              </div>
              <Link
                href="/deals"
                className="text-[#007185] hover:text-[#C45500] hover:underline"
              >
                See all deals
              </Link>
            </div>
            <div className="grid grid-cols-1 md:grid-cols-3 gap-6 items-center">
              <div className="md:col-span-1">
                <div className="relative aspect-square bg-white rounded-lg p-4">
                  <div className="text-6xl">🧵</div>
                </div>
              </div>
              <div className="md:col-span-2">
                <h3 className="text-xl font-bold mb-2">
                  LEO 7G Professional Embroidery Machine
                </h3>
                <div className="flex items-baseline gap-2 mb-2">
                  <span className="text-3xl font-bold text-[#CC0C39]">
                    ₹3,99,000
                  </span>
                  <span className="text-lg text-gray-500 line-through">
                    ₹4,30,000
                  </span>
                  <Badge className="bg-[#CC0C39] text-white">Save 7%</Badge>
                </div>
                <div className="flex items-center gap-2 mb-4">
                  {[1, 2, 3, 4, 5].map((i) => (
                    <Star key={i} className="h-5 w-5 fill-[#FF9900] text-[#FF9900]" />
                  ))}
                  <span className="text-sm text-gray-600">(125 reviews)</span>
                </div>
                <Link href="/products/5">
                  <Button className="bg-[#FFD814] hover:bg-[#F7CA00] text-gray-900 px-8">
                    Shop Now
                  </Button>
                </Link>
              </div>
            </div>
          </CardContent>
        </Card>

        {/* Features Grid */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-4 mb-4">
          <Card>
            <CardContent className="p-6 text-center">
              <Truck className="h-12 w-12 mx-auto mb-4 text-[#007185]" />
              <h3 className="font-bold text-lg mb-2">FREE Shipping</h3>
              <p className="text-sm text-gray-600">
                On orders over ₹500. Get it by tomorrow!
              </p>
            </CardContent>
          </Card>
          <Card>
            <CardContent className="p-6 text-center">
              <Shield className="h-12 w-12 mx-auto mb-4 text-[#007185]" />
              <h3 className="font-bold text-lg mb-2">2 Year Warranty</h3>
              <p className="text-sm text-gray-600">
                Extended warranty on all machines
              </p>
            </CardContent>
          </Card>
          <Card>
            <CardContent className="p-6 text-center">
              <Clock className="h-12 w-12 mx-auto mb-4 text-[#007185]" />
              <h3 className="font-bold text-lg mb-2">Easy Returns</h3>
              <p className="text-sm text-gray-600">
                7-day return policy, no questions asked
              </p>
            </CardContent>
          </Card>
        </div>

        {/* New Arrivals */}
        <Card className="mb-4">
          <CardContent className="p-6">
            <div className="flex items-center justify-between mb-4">
              <h2 className="text-2xl font-bold text-gray-900">
                New Arrivals
              </h2>
              <Link
                href="/shop?filter=new"
                className="text-[#007185] hover:text-[#C45500] hover:underline"
              >
                See more
              </Link>
            </div>
            <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
              {bestSellers.slice(0, 4).map((product) => (
                <ModernProductCard
                  key={product.id}
                  {...product}
                  badge="New Arrival"
                />
              ))}
            </div>
          </CardContent>
        </Card>

        {/* Bottom CTA */}
        <Card className="mb-8 bg-gradient-to-r from-blue-600 to-blue-800 text-white">
          <CardContent className="p-8 text-center">
            <h2 className="text-3xl font-bold mb-4">
              See personalized recommendations
            </h2>
            <p className="text-lg mb-6">
              Sign in to get product recommendations based on your browsing history
            </p>
            <Link href="/auth/login">
              <Button className="bg-[#FFD814] hover:bg-[#F7CA00] text-gray-900 px-8 py-6 text-lg font-semibold">
                Sign In
              </Button>
            </Link>
            <p className="mt-4 text-sm">
              New customer?{' '}
              <Link href="/auth/register" className="underline hover:text-[#FFD814]">
                Start here
              </Link>
            </p>
          </CardContent>
        </Card>
      </div>

      {/* Footer */}
      <footer className="bg-[#232F3E] text-white">
        <div className="bg-[#37475A] hover:bg-[#485769] transition-colors">
          <button
            onClick={() => window.scrollTo({ top: 0, behavior: 'smooth' })}
            className="w-full py-4 text-sm"
          >
            Back to top
          </button>
        </div>
        <div className="max-w-[1920px] mx-auto px-4 py-12">
          <div className="grid grid-cols-1 md:grid-cols-4 gap-8">
            <div>
              <h3 className="font-bold mb-4">Get to Know Us</h3>
              <ul className="space-y-2 text-sm">
                <li><Link href="/about" className="hover:underline">About Us</Link></li>
                <li><Link href="/careers" className="hover:underline">Careers</Link></li>
                <li><Link href="/press" className="hover:underline">Press Releases</Link></li>
                <li><Link href="/blog" className="hover:underline">LEO 7G Blog</Link></li>
              </ul>
            </div>
            <div>
              <h3 className="font-bold mb-4">Make Money with Us</h3>
              <ul className="space-y-2 text-sm">
                <li><Link href="/sell" className="hover:underline">Sell on LEO 7G</Link></li>
                <li><Link href="/affiliate" className="hover:underline">Become an Affiliate</Link></li>
                <li><Link href="/advertise" className="hover:underline">Advertise Your Products</Link></li>
                <li><Link href="/partner" className="hover:underline">Become a Partner</Link></li>
              </ul>
            </div>
            <div>
              <h3 className="font-bold mb-4">Let Us Help You</h3>
              <ul className="space-y-2 text-sm">
                <li><Link href="/dashboard" className="hover:underline">Your Account</Link></li>
                <li><Link href="/orders" className="hover:underline">Your Orders</Link></li>
                <li><Link href="/returns" className="hover:underline">Returns Centre</Link></li>
                <li><Link href="/support" className="hover:underline">Help</Link></li>
              </ul>
            </div>
            <div>
              <h3 className="font-bold mb-4">Connect with Us</h3>
              <ul className="space-y-2 text-sm">
                <li><Link href="#" className="hover:underline">Facebook</Link></li>
                <li><Link href="#" className="hover:underline">Twitter</Link></li>
                <li><Link href="#" className="hover:underline">Instagram</Link></li>
                <li><Link href="#" className="hover:underline">YouTube</Link></li>
              </ul>
            </div>
          </div>
          <div className="border-t border-gray-600 mt-8 pt-8 text-center text-sm text-gray-400">
            <p>© 2025 LEO 7G Enterprise. All rights reserved.</p>
          </div>
        </div>
      </footer>
    </div>
  );
}
