'use client';

import React, { useState, useEffect } from 'react';
import { useSession } from 'next-auth/react';
import { useRouter } from 'next/navigation';
import { CheckoutForm } from '@/components/payment/CheckoutForm';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { ArrowLeft, ShoppingBag, Loader2 } from 'lucide-react';
import Link from 'next/link';
import { toast } from 'sonner';
import { fetchCart, CartItem as ApiCartItem } from '@/lib/api/cart';
import { createOrder } from '@/lib/api/orders';

export default function CheckoutPage() {
  const { data: session, status } = useSession();
  const router = useRouter();
  const [cartItems, setCartItems] = useState<ApiCartItem[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    if (status === 'unauthenticated') {
      router.push('/auth/login?callbackUrl=/checkout');
    } else if (status === 'authenticated') {
      loadCartItems();
    }
  }, [status, router]);

  const loadCartItems = async () => {
    try {
      setLoading(true);
      setError('');
      const cartData = await fetchCart();
      setCartItems(cartData.items);
    } catch (error: any) {
      console.error('Error loading cart:', error);
      setError(error.message || 'Failed to load cart');
      toast.error('Failed to load cart items');
    } finally {
      setLoading(false);
    }
  };

  const totalAmount = cartItems.reduce((sum, item) => sum + (item.product.price * item.quantity), 0);

  const handleOrderComplete = async (razorpayOrderId: string, razorpayPaymentId: string) => {
    try {
      // Create order in database
      const orderData = {
        items: cartItems.map(item => ({
          productId: item.product.id,
          quantity: item.quantity,
          price: item.product.price,
        })),
        shippingAddress: 'Will be provided in form', // This should come from form
        paymentMethod: 'RAZORPAY',
        paymentId: razorpayPaymentId,
      };

      const result = await createOrder(orderData);
      
      toast.success('Order placed successfully!');
      
      // Redirect to success page
      router.push(`/order-success?orderId=${result.order.id}&paymentId=${razorpayPaymentId}`);
    } catch (error: any) {
      console.error('Order creation failed:', error);
      toast.error('Failed to create order');
    }
  };

  if (status === 'loading' || loading) {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <div className="text-center">
          <Loader2 className="h-12 w-12 animate-spin text-blue-600 mx-auto mb-4" />
          <p className="text-gray-600">Loading checkout...</p>
        </div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <Card className="max-w-md">
          <CardContent className="text-center py-8">
            <p className="text-red-600 mb-4">{error}</p>
            <Button onClick={loadCartItems}>Retry</Button>
          </CardContent>
        </Card>
      </div>
    );
  }

  if (cartItems.length === 0) {
    return (
      <div className="min-h-screen bg-gray-50 py-12">
        <div className="max-w-2xl mx-auto px-4 sm:px-6 lg:px-8">
          <Card>
            <CardHeader>
              <CardTitle className="text-center">Your Cart is Empty</CardTitle>
            </CardHeader>
            <CardContent className="text-center space-y-4">
              <ShoppingBag className="h-16 w-16 mx-auto text-gray-400" />
              <p className="text-gray-600">
                Add some products to your cart to proceed with checkout.
              </p>
              <Link href="/shop">
                <Button>
                  <ArrowLeft className="mr-2 h-4 w-4" />
                  Continue Shopping
                </Button>
              </Link>
            </CardContent>
          </Card>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50 py-12">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Header */}
        <div className="mb-8">
          <Link href="/shop">
            <Button variant="outline" className="mb-4">
              <ArrowLeft className="mr-2 h-4 w-4" />
              Back to Shop
            </Button>
          </Link>
          
          <div className="bg-white rounded-lg shadow-sm p-6">
            <h1 className="text-3xl font-bold text-gray-900 mb-2">Checkout</h1>
            <p className="text-gray-600">
              Complete your order by providing your details and payment information.
            </p>
          </div>
        </div>

        {/* Checkout Form */}
        <CheckoutForm
          cartItems={cartItems.map(item => ({
            id: item.id,
            name: item.product.name,
            price: item.product.price,
            quantity: item.quantity,
            image: item.product.images?.[0]
          }))}
          totalAmount={totalAmount}
          onOrderComplete={handleOrderComplete}
        />
      </div>
    </div>
  );
}