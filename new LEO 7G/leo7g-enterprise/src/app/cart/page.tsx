'use client';

import React, { useState, useEffect } from 'react';
import { useSession } from 'next-auth/react';
import { useRouter } from 'next/navigation';
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Separator } from '@/components/ui/separator';
import { Input } from '@/components/ui/input';
import { 
  ShoppingCart, 
  Trash2, 
  Plus, 
  Minus, 
  CreditCard,
  ArrowLeft,
  Tag,
  Loader2,
  Heart,
  Shield,
  Truck,
  Gift,
  Star,
  CheckCircle
} from 'lucide-react';
import Link from 'next/link';
import { toast } from 'sonner';
import { 
  fetchCart, 
  updateCartItem, 
  removeFromCart, 
  calculateCartTotals,
  CartItem 
} from '@/lib/api/cart';

export default function CartPage() {
  const { data: session, status } = useSession();
  const router = useRouter();
  const [cartItems, setCartItems] = useState<CartItem[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [isUpdating, setIsUpdating] = useState(false);
  const [promoCode, setPromoCode] = useState('');
  const [discount, setDiscount] = useState(0);
  
  useEffect(() => {
    if (status === 'unauthenticated') {
      router.push('/auth/login?callbackUrl=/cart');
    } else if (status === 'authenticated') {
      loadCart();
    }
  }, [status, router]);

  const loadCart = async () => {
    try {
      setIsLoading(true);
      const cartData = await fetchCart();
      setCartItems(cartData.items);
    } catch (error: any) {
      console.error('Failed to load cart:', error);
      toast.error('Failed to load cart');
      setCartItems([]);
    } finally {
      setIsLoading(false);
    }
  };

  const updateQuantity = async (id: string, newQuantity: number) => {
    if (newQuantity < 1) return;
    
    try {
      setIsUpdating(true);
      await updateCartItem({ itemId: id, quantity: newQuantity });
      setCartItems(items =>
        items.map(item =>
          item.id === id ? { ...item, quantity: newQuantity } : item
        )
      );
      toast.success('Cart updated');
    } catch (error: any) {
      toast.error(error.message || 'Failed to update cart');
    } finally {
      setIsUpdating(false);
    }
  };

  const removeItem = async (id: string) => {
    try {
      setIsUpdating(true);
      await removeFromCart(id);
      setCartItems(items => items.filter(item => item.id !== id));
      toast.success('Item removed from cart');
    } catch (error: any) {
      toast.error(error.message || 'Failed to remove item');
    } finally {
      setIsUpdating(false);
    }
  };

  const applyPromoCode = () => {
    if (promoCode.toLowerCase() === 'save10') {
      setDiscount(0.1);
    } else if (promoCode.toLowerCase() === 'welcome20') {
      setDiscount(0.2);
    } else {
      alert('Invalid promo code');
    }
  };

  const cartTotals = calculateCartTotals(cartItems);
  const discountAmount = cartTotals.subtotal * discount;
  const finalTotal = cartTotals.subtotal - discountAmount + cartTotals.tax + cartTotals.shipping;

  if (status === 'loading' || isLoading) {
    return (
      <div className="min-h-screen bg-gradient-to-br from-gray-50 via-white to-blue-50">
        <div className="container mx-auto px-4 py-8">
          <div className="text-center py-20">
            <div className="relative">
              <div className="w-20 h-20 mx-auto mb-6 bg-gradient-to-r from-blue-500 to-purple-600 rounded-full flex items-center justify-center animate-pulse">
                <ShoppingCart className="h-10 w-10 text-white" />
              </div>
              <Loader2 className="h-8 w-8 animate-spin text-blue-600 mx-auto mb-4" />
            </div>
            <h3 className="text-xl font-semibold text-gray-900 mb-2">Loading your cart...</h3>
            <p className="text-gray-600">Please wait while we fetch your items</p>
          </div>
        </div>
      </div>
    );
  }

  if (cartItems.length === 0) {
    return (
      <div className="min-h-screen bg-gradient-to-br from-gray-50 via-white to-blue-50">
        <div className="container mx-auto px-4 py-8">
          <div className="text-center py-20">
            <div className="relative mb-8">
              <div className="w-32 h-32 mx-auto bg-gradient-to-r from-gray-200 to-gray-300 rounded-full flex items-center justify-center mb-6">
                <ShoppingCart className="h-16 w-16 text-gray-400" />
              </div>
              <div className="absolute -top-2 -right-4 w-8 h-8 bg-red-500 rounded-full flex items-center justify-center text-white text-sm font-bold">
                0
              </div>
            </div>
            <h2 className="text-3xl font-bold text-gray-900 mb-3">Your cart is empty</h2>
            <p className="text-lg text-gray-600 mb-8 max-w-md mx-auto">
              Looks like you haven't added any items yet. Start shopping to fill up your cart!
            </p>
            <div className="space-y-4">
              <Link href="/shop">
                <Button className="bg-gradient-to-r from-blue-600 to-purple-600 hover:from-blue-700 hover:to-purple-700 text-white px-8 py-3 text-lg font-semibold rounded-full shadow-lg hover:shadow-xl transition-all duration-300 transform hover:scale-105">
                  Start Shopping
                </Button>
              </Link>
              <div className="flex items-center justify-center gap-6 text-sm text-gray-500 mt-8">
                <div className="flex items-center gap-1">
                  <Truck className="h-4 w-4" />
                  Free Shipping
                </div>
                <div className="flex items-center gap-1">
                  <Shield className="h-4 w-4" />
                  Secure Payment
                </div>
                <div className="flex items-center gap-1">
                  <Gift className="h-4 w-4" />
                  Easy Returns
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gradient-to-br from-gray-50 via-white to-blue-50">
      <div className="container mx-auto px-4 py-8">
        {/* Header */}
        <div className="mb-8">
          <Link href="/shop" className="inline-flex items-center gap-2 text-blue-600 hover:text-blue-700 mb-6 group transition-all duration-200">
            <ArrowLeft className="h-4 w-4 group-hover:-translate-x-1 transition-transform" />
            Continue Shopping
          </Link>
          <div className="flex items-center justify-between">
            <div>
              <h1 className="text-4xl font-bold text-gray-900 mb-2">Shopping Cart</h1>
              <div className="flex items-center gap-4">
                <p className="text-lg text-gray-600">
                  {cartItems.length} item{cartItems.length !== 1 ? 's' : ''} in your cart
                </p>
                <Badge variant="secondary" className="px-3 py-1">
                  <CheckCircle className="h-3 w-3 mr-1" />
                  All items available
                </Badge>
              </div>
            </div>
            <div className="hidden md:flex items-center gap-6 text-sm text-gray-500">
              <div className="flex items-center gap-1">
                <Shield className="h-4 w-4 text-green-500" />
                Secure Checkout
              </div>
              <div className="flex items-center gap-1">
                <Truck className="h-4 w-4 text-blue-500" />
                Free Shipping ₹1000+
              </div>
            </div>
          </div>
        </div>

      <div className="grid lg:grid-cols-3 gap-8">
        {/* Cart Items */}
        <div className="lg:col-span-2 space-y-6">
          {cartItems.map((item) => (
            <Card key={item.id} className="group hover:shadow-lg transition-all duration-300 border-0 shadow-md bg-white/80 backdrop-blur-sm">
              <CardContent className="p-6">
                <div className="flex gap-6">
                  {/* Product Image */}
                  <div className="relative">
                    <div className="w-24 h-24 bg-gradient-to-br from-gray-100 to-gray-200 rounded-xl flex items-center justify-center overflow-hidden shadow-sm group-hover:shadow-md transition-shadow">
                      {item.product.images && item.product.images.length > 0 ? (
                        <img 
                          src={item.product.images[0]} 
                          alt={item.product.name}
                          className="w-full h-full object-cover rounded-xl group-hover:scale-105 transition-transform duration-300"
                        />
                      ) : (
                        <ShoppingCart className="h-10 w-10 text-gray-400" />
                      )}
                    </div>
                    <Button
                      variant="ghost"
                      size="sm"
                      className="absolute -top-2 -right-2 w-6 h-6 rounded-full bg-white shadow-md hover:shadow-lg hover:bg-red-50 p-0 opacity-0 group-hover:opacity-100 transition-all duration-200"
                      onClick={() => removeItem(item.id)}
                      disabled={isUpdating}
                    >
                      {isUpdating ? 
                        <Loader2 className="h-3 w-3 animate-spin text-gray-600" /> : 
                        <Trash2 className="h-3 w-3 text-red-500" />
                      }
                    </Button>
                  </div>
                  
                  {/* Product Details */}
                  <div className="flex-1 min-w-0">
                    <div className="flex items-start justify-between">
                      <div>
                        <h3 className="text-lg font-semibold text-gray-900 mb-1 group-hover:text-blue-600 transition-colors">
                          {item.product.name}
                        </h3>
                        <p className="text-sm text-gray-600 mb-3">{item.product.category}</p>
                        
                        <div className="flex items-center gap-3">
                          <Badge 
                            variant={item.product.inStock ? "secondary" : "destructive"}
                            className={`${item.product.inStock ? 'bg-green-100 text-green-800 border-green-200' : ''}`}
                          >
                            <CheckCircle className="h-3 w-3 mr-1" />
                            {item.product.inStock ? 'In Stock' : 'Out of Stock'}
                          </Badge>
                          
                          <div className="flex items-center gap-1 text-yellow-500">
                            {[...Array(5)].map((_, i) => (
                              <Star key={i} className="h-3 w-3 fill-current" />
                            ))}
                            <span className="text-xs text-gray-600 ml-1">(4.8)</span>
                          </div>
                        </div>
                      </div>

                      {/* Price and Actions */}
                      <div className="text-right">
                        <div className="space-y-3">
                          <div>
                            <p className="text-2xl font-bold text-gray-900">₹{item.product.price.toFixed(2)}</p>
                            <p className="text-sm text-gray-500">per item</p>
                          </div>
                          
                          {/* Quantity Controls */}
                          <div className="flex items-center justify-end gap-2">
                            <Button
                              variant="outline"
                              size="sm"
                              onClick={() => updateQuantity(item.id, item.quantity - 1)}
                              disabled={item.quantity <= 1 || isUpdating}
                              className="w-8 h-8 p-0 rounded-full hover:bg-blue-50 hover:border-blue-300 transition-all"
                            >
                              <Minus className="h-3 w-3" />
                            </Button>
                            <div className="w-12 h-8 flex items-center justify-center bg-gray-50 rounded-lg font-semibold">
                              {item.quantity}
                            </div>
                            <Button
                              variant="outline"
                              size="sm"
                              onClick={() => updateQuantity(item.id, item.quantity + 1)}
                              disabled={isUpdating}
                              className="w-8 h-8 p-0 rounded-full hover:bg-blue-50 hover:border-blue-300 transition-all"
                            >
                              <Plus className="h-3 w-3" />
                            </Button>
                          </div>
                          
                          <div className="pt-2 border-t border-gray-100">
                            <p className="text-sm text-gray-600">Subtotal</p>
                            <p className="text-xl font-bold text-blue-600">
                              ₹{(item.product.price * item.quantity).toFixed(2)}
                            </p>
                          </div>
                        </div>
                      </div>
                    </div>

                    {/* Additional Actions */}
                    <div className="flex items-center gap-4 mt-4 pt-4 border-t border-gray-100">
                      <Button variant="ghost" size="sm" className="text-gray-600 hover:text-red-600 transition-colors">
                        <Heart className="h-4 w-4 mr-2" />
                        Save for Later
                      </Button>
                      <div className="text-xs text-gray-500">
                        <Truck className="h-3 w-3 inline mr-1" />
                        Free delivery in 2-3 days
                      </div>
                    </div>
                  </div>
                </div>
              </CardContent>
            </Card>
          ))}
        </div>

        {/* Order Summary */}
        <div className="space-y-6">
          <Card className="sticky top-4 border-0 shadow-lg bg-white/90 backdrop-blur-sm">
            <CardHeader className="bg-gradient-to-r from-blue-600 to-purple-600 text-white rounded-t-lg">
              <CardTitle className="flex items-center gap-2">
                <ShoppingCart className="h-5 w-5" />
                Order Summary
              </CardTitle>
              <CardDescription className="text-blue-100">
                {cartItems.length} item{cartItems.length !== 1 ? 's' : ''} in your order
              </CardDescription>
            </CardHeader>
            <CardContent className="space-y-4 p-6">
              <div className="space-y-3">
                <div className="flex justify-between text-sm">
                  <span className="text-gray-600">Subtotal</span>
                  <span className="font-medium">₹{cartTotals.subtotal.toFixed(2)}</span>
                </div>

                {discount > 0 && (
                  <div className="flex justify-between text-sm text-green-600 bg-green-50 px-3 py-2 rounded-lg">
                    <span className="flex items-center gap-1">
                      <Gift className="h-4 w-4" />
                      Discount ({(discount * 100).toFixed(0)}%)
                    </span>
                    <span className="font-semibold">-₹{discountAmount.toFixed(2)}</span>
                  </div>
                )}

                <div className="flex justify-between text-sm">
                  <span className="flex items-center gap-1 text-gray-600">
                    <Truck className="h-4 w-4" />
                    Shipping
                  </span>
                  <span className={`font-medium ${cartTotals.shipping === 0 ? 'text-green-600' : ''}`}>
                    {cartTotals.shipping === 0 ? (
                      <span className="flex items-center gap-1">
                        <CheckCircle className="h-3 w-3" />
                        Free
                      </span>
                    ) : (
                      `₹${cartTotals.shipping.toFixed(2)}`
                    )}
                  </span>
                </div>

                <div className="flex justify-between text-sm">
                  <span className="text-gray-600">Tax (GST)</span>
                  <span className="font-medium">₹{cartTotals.tax.toFixed(2)}</span>
                </div>

                <Separator className="my-4" />

                <div className="flex justify-between items-center bg-gradient-to-r from-blue-50 to-purple-50 px-4 py-3 rounded-lg">
                  <span className="font-semibold text-lg">Total</span>
                  <span className="font-bold text-2xl text-blue-600">₹{finalTotal.toFixed(2)}</span>
                </div>
              </div>

              {/* Promo Code */}
              <div className="space-y-3 pt-4 border-t border-gray-100">
                <div className="flex gap-2">
                  <Input
                    placeholder="Enter promo code"
                    value={promoCode}
                    onChange={(e) => setPromoCode(e.target.value)}
                    className="flex-1"
                  />
                  <Button 
                    onClick={applyPromoCode} 
                    variant="outline"
                    className="shrink-0 hover:bg-blue-50 hover:border-blue-300"
                  >
                    <Tag className="h-4 w-4" />
                  </Button>
                </div>
                <p className="text-xs text-gray-600 bg-gray-50 px-3 py-2 rounded-md">
                  💡 Try: <code className="bg-yellow-100 px-1 rounded">SAVE10</code> or <code className="bg-yellow-100 px-1 rounded">WELCOME20</code>
                </p>
              </div>

              <Link href="/checkout">
                <Button className="w-full bg-gradient-to-r from-blue-600 to-purple-600 hover:from-blue-700 hover:to-purple-700 text-white py-6 text-lg font-semibold rounded-xl shadow-lg hover:shadow-xl transition-all duration-300 transform hover:scale-[1.02]">
                  <CreditCard className="h-5 w-5 mr-3" />
                  Proceed to Checkout
                </Button>
              </Link>

              {/* Trust Badges */}
              <div className="space-y-3 pt-4 border-t border-gray-100">
                <div className="grid grid-cols-2 gap-3 text-xs">
                  <div className="flex items-center gap-2 text-gray-600">
                    <Shield className="h-4 w-4 text-green-500" />
                    Secure Payment
                  </div>
                  <div className="flex items-center gap-2 text-gray-600">
                    <Truck className="h-4 w-4 text-blue-500" />
                    Fast Delivery
                  </div>
                  <div className="flex items-center gap-2 text-gray-600">
                    <CheckCircle className="h-4 w-4 text-purple-500" />
                    Quality Assured
                  </div>
                  <div className="flex items-center gap-2 text-gray-600">
                    <Heart className="h-4 w-4 text-red-500" />
                    24/7 Support
                  </div>
                </div>
                
                {cartTotals.subtotal >= 1000 && (
                  <div className="bg-gradient-to-r from-green-50 to-emerald-50 px-4 py-3 rounded-lg text-center">
                    <p className="text-sm font-medium text-green-800 flex items-center justify-center gap-2">
                      <CheckCircle className="h-4 w-4" />
                      🎉 You qualify for FREE shipping!
                    </p>
                  </div>
                )}
                
                {cartTotals.subtotal < 1000 && (
                  <div className="bg-gradient-to-r from-orange-50 to-yellow-50 px-4 py-3 rounded-lg text-center">
                    <p className="text-sm text-orange-800">
                      Add ₹{(1000 - cartTotals.subtotal).toFixed(2)} more for FREE shipping 🚚
                    </p>
                  </div>
                )}
              </div>
            </CardContent>
          </Card>
        </div>
      </div>
    </div>
    </div>
  );
}