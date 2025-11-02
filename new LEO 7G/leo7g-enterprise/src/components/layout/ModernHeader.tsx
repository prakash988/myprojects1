'use client';

import React, { useState, useEffect } from 'react';
import Link from 'next/link';
import { useSession, signOut } from 'next-auth/react';
import { useRouter } from 'next/navigation';
import {
  Search,
  ShoppingCart,
  User,
  MapPin,
  Menu,
  Heart,
  Package,
  Settings,
  LogOut,
  ChevronDown,
  Bell
} from 'lucide-react';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuLabel,
  DropdownMenuSeparator,
  DropdownMenuTrigger,
} from '@/components/ui/dropdown-menu';
import { getCartCount } from '@/lib/api/cart';

export default function ModernHeader() {
  const { data: session, status } = useSession();
  const router = useRouter();
  const [searchQuery, setSearchQuery] = useState('');
  const [cartCount, setCartCount] = useState(0);

  useEffect(() => {
    if (status === 'authenticated') {
      loadCartCount();
    } else {
      setCartCount(0);
    }
  }, [status]);

  const loadCartCount = async () => {
    try {
      const count = await getCartCount();
      setCartCount(count);
    } catch (error) {
      // Silently fail - cart count will remain 0
      setCartCount(0);
    }
  };

  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault();
    if (searchQuery.trim()) {
      router.push(`/shop?search=${encodeURIComponent(searchQuery)}`);
    }
  };

  const categories = [
    'All Categories',
    'Sewing Machines',
    'Embroidery Machines',
    'Threads & Accessories',
    'Spare Parts',
    'Industrial Machines',
    'Needles & Bobbins'
  ];

  return (
    <header className="w-full">
      {/* Top Header - Dark Navy */}
      <div className="bg-[#232F3E] text-white">
        <div className="max-w-[1920px] mx-auto px-4">
          <div className="flex items-center justify-between h-14">
            {/* Logo */}
            <Link href="/" className="flex items-center space-x-2 hover:border border-white px-2 py-1">
              <div className="text-white font-bold text-2xl">
                LEO<span className="text-[#FF9900]">7</span>G
              </div>
            </Link>

            {/* Deliver To */}
            <button className="hidden md:flex items-center space-x-1 hover:border border-white px-2 py-1">
              <MapPin className="h-5 w-5" />
              <div className="text-left">
                <div className="text-xs text-gray-300">Deliver to</div>
                <div className="text-sm font-bold">India 560001</div>
              </div>
            </button>

            {/* Search Bar */}
            <form onSubmit={handleSearch} className="flex-1 max-w-3xl mx-4">
              <div className="flex">
                <select className="bg-[#F3F3F3] text-gray-900 px-3 py-2 rounded-l-md border-none text-sm hidden md:block">
                  {categories.map((cat, index) => (
                    <option key={index} value={cat}>{cat}</option>
                  ))}
                </select>
                <div className="relative flex-1">
                  <Input
                    type="text"
                    placeholder="Search LEO 7G"
                    value={searchQuery}
                    onChange={(e) => setSearchQuery(e.target.value)}
                    className="w-full border-none rounded-none focus-visible:ring-0 focus-visible:ring-offset-0"
                  />
                </div>
                <Button
                  type="submit"
                  className="bg-[#FF9900] hover:bg-[#FA8900] text-gray-900 rounded-l-none rounded-r-md px-4"
                >
                  <Search className="h-5 w-5" />
                </Button>
              </div>
            </form>

            {/* Right Side Menu */}
            <div className="flex items-center space-x-4">
              {/* Language Selector */}
              <button className="hidden lg:flex items-center space-x-1 hover:border border-white px-2 py-1">
                <span className="text-sm">🇮🇳 EN</span>
                <ChevronDown className="h-4 w-4" />
              </button>

              {/* Account & Lists */}
              <DropdownMenu>
                <DropdownMenuTrigger asChild>
                  <button className="flex items-center space-x-1 hover:border border-white px-2 py-1">
                    <User className="h-5 w-5" />
                    <div className="hidden md:block text-left">
                      <div className="text-xs">Hello, {session?.user?.name?.split(' ')[0] || 'Sign in'}</div>
                      <div className="text-sm font-bold flex items-center">
                        Account & Lists
                        <ChevronDown className="h-3 w-3 ml-1" />
                      </div>
                    </div>
                  </button>
                </DropdownMenuTrigger>
                <DropdownMenuContent align="end" className="w-56">
                  {!session ? (
                    <>
                      <DropdownMenuLabel>
                        <Link href="/auth/login">
                          <Button className="w-full bg-[#FF9900] hover:bg-[#FA8900] text-gray-900">
                            Sign In
                          </Button>
                        </Link>
                      </DropdownMenuLabel>
                      <DropdownMenuSeparator />
                      <DropdownMenuItem asChild>
                        <Link href="/auth/register" className="cursor-pointer">
                          New customer? Start here
                        </Link>
                      </DropdownMenuItem>
                    </>
                  ) : (
                    <>
                      <DropdownMenuLabel>My Account</DropdownMenuLabel>
                      <DropdownMenuSeparator />
                      <DropdownMenuItem asChild>
                        <Link href="/dashboard" className="cursor-pointer">
                          <User className="mr-2 h-4 w-4" />
                          Your Account
                        </Link>
                      </DropdownMenuItem>
                      <DropdownMenuItem asChild>
                        <Link href="/orders" className="cursor-pointer">
                          <Package className="mr-2 h-4 w-4" />
                          Your Orders
                        </Link>
                      </DropdownMenuItem>
                      <DropdownMenuItem asChild>
                        <Link href="/wishlist" className="cursor-pointer">
                          <Heart className="mr-2 h-4 w-4" />
                          Your Wishlist
                        </Link>
                      </DropdownMenuItem>
                      <DropdownMenuItem asChild>
                        <Link href="/dashboard/settings" className="cursor-pointer">
                          <Settings className="mr-2 h-4 w-4" />
                          Settings
                        </Link>
                      </DropdownMenuItem>
                      <DropdownMenuSeparator />
                      <DropdownMenuItem onClick={() => signOut()} className="cursor-pointer text-red-600">
                        <LogOut className="mr-2 h-4 w-4" />
                        Sign Out
                      </DropdownMenuItem>
                    </>
                  )}
                </DropdownMenuContent>
              </DropdownMenu>

              {/* Returns & Orders */}
              <Link
                href="/orders"
                className="hidden lg:flex flex-col hover:border border-white px-2 py-1"
              >
                <div className="text-xs">Returns</div>
                <div className="text-sm font-bold">& Orders</div>
              </Link>

              {/* Notifications */}
              <button className="hidden md:block relative hover:border border-white p-2">
                <Bell className="h-5 w-5" />
                <span className="absolute top-1 right-1 bg-[#FF9900] text-xs font-bold px-1 rounded-full">
                  3
                </span>
              </button>

              {/* Cart */}
              <Link
                href="/cart"
                className="flex items-center hover:border border-white px-2 py-1"
              >
                <div className="relative">
                  <ShoppingCart className="h-8 w-8" />
                  {cartCount > 0 && (
                    <span className="absolute -top-1 -right-1 bg-[#FF9900] text-gray-900 text-xs font-bold px-1.5 rounded-full">
                      {cartCount}
                    </span>
                  )}
                </div>
                <span className="hidden md:block ml-2 text-sm font-bold">Cart</span>
              </Link>
            </div>
          </div>
        </div>
      </div>

      {/* Bottom Header - Category Navigation */}
      <div className="bg-[#37475A] text-white">
        <div className="max-w-[1920px] mx-auto px-4">
          <div className="flex items-center space-x-4 h-10 overflow-x-auto no-scrollbar">
            {/* All Menu */}
            <button className="flex items-center space-x-1 hover:bg-[#485769] px-3 py-1 whitespace-nowrap">
              <Menu className="h-5 w-5" />
              <span className="text-sm font-bold">All</span>
            </button>

            {/* Category Links */}
            <Link href="/shop?category=sewing" className="text-sm hover:bg-[#485769] px-3 py-1 whitespace-nowrap">
              Sewing Machines
            </Link>
            <Link href="/shop?category=embroidery" className="text-sm hover:bg-[#485769] px-3 py-1 whitespace-nowrap">
              Embroidery Machines
            </Link>
            <Link href="/shop?category=threads" className="text-sm hover:bg-[#485769] px-3 py-1 whitespace-nowrap">
              Threads & Accessories
            </Link>
            <Link href="/shop?category=parts" className="text-sm hover:bg-[#485769] px-3 py-1 whitespace-nowrap">
              Spare Parts
            </Link>
            <Link href="/deals" className="text-sm hover:bg-[#485769] px-3 py-1 whitespace-nowrap">
              Today's Deals
            </Link>
            <Link href="/shop?filter=new" className="text-sm hover:bg-[#485769] px-3 py-1 whitespace-nowrap">
              New Arrivals
            </Link>
            <Link href="/shop?filter=bestsellers" className="text-sm hover:bg-[#485769] px-3 py-1 whitespace-nowrap">
              Best Sellers
            </Link>
            <Link href="/support" className="text-sm hover:bg-[#485769] px-3 py-1 whitespace-nowrap">
              Customer Service
            </Link>
          </div>
        </div>
      </div>

      <style jsx global>{`
        .no-scrollbar::-webkit-scrollbar {
          display: none;
        }
        .no-scrollbar {
          -ms-overflow-style: none;
          scrollbar-width: none;
        }
      `}</style>
    </header>
  );
}
