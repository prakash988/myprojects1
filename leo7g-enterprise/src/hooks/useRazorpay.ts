'use client';

import { useState } from 'react';
import { PaymentDetails, RazorpayOptions, RazorpayPaymentResponse } from '@/types/razorpay';

interface UseRazorpayReturn {
  processing: boolean;
  error: string | null;
  initiatePayment: (paymentDetails: PaymentDetails) => Promise<void>;
  loadRazorpayScript: () => Promise<boolean>;
}

export const useRazorpay = (): UseRazorpayReturn => {
  const [processing, setProcessing] = useState(false);
  const [error, setError] = useState<string | null>(null);

  // Load Razorpay script dynamically
  const loadRazorpayScript = (): Promise<boolean> => {
    return new Promise((resolve) => {
      if (typeof window !== 'undefined' && window.Razorpay) {
        resolve(true);
        return;
      }

      const script = document.createElement('script');
      script.src = 'https://checkout.razorpay.com/v1/checkout.js';
      script.onload = () => resolve(true);
      script.onerror = () => resolve(false);
      document.body.appendChild(script);
    });
  };

  const initiatePayment = async (paymentDetails: PaymentDetails) => {
    try {
      setProcessing(true);
      setError(null);

      // Load Razorpay script
      const scriptLoaded = await loadRazorpayScript();
      if (!scriptLoaded) {
        throw new Error('Failed to load Razorpay script');
      }

      // Create order
      const orderResponse = await fetch('/api/razorpay/create-order', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          amount: paymentDetails.amount,
          currency: paymentDetails.currency,
          receipt: paymentDetails.orderId,
          notes: {
            orderId: paymentDetails.orderId,
            items: JSON.stringify(paymentDetails.items),
          },
        }),
      });

      const orderData = await orderResponse.json();

      if (!orderData.success) {
        throw new Error(orderData.error || 'Failed to create order');
      }

      // Configure Razorpay options
      const options: RazorpayOptions = {
        key: orderData.key,
        amount: orderData.order.amount,
        currency: orderData.order.currency,
        name: 'LEO7G Enterprise',
        description: `Order #${paymentDetails.orderId}`,
        order_id: orderData.order.id,
        handler: async (response: RazorpayPaymentResponse) => {
          try {
            // Verify payment
            const verifyResponse = await fetch('/api/razorpay/verify-payment', {
              method: 'POST',
              headers: {
                'Content-Type': 'application/json',
              },
              body: JSON.stringify({
                razorpay_payment_id: response.razorpay_payment_id,
                razorpay_order_id: response.razorpay_order_id,
                razorpay_signature: response.razorpay_signature,
              }),
            });

            const verifyData = await verifyResponse.json();

            if (verifyData.success) {
              // Payment successful
              window.location.href = `/order-success?orderId=${paymentDetails.orderId}&paymentId=${response.razorpay_payment_id}`;
            } else {
              throw new Error(verifyData.error || 'Payment verification failed');
            }
          } catch (verifyError) {
            console.error('Payment verification error:', verifyError);
            setError('Payment verification failed. Please contact support.');
          } finally {
            setProcessing(false);
          }
        },
        prefill: {
          name: paymentDetails.customerInfo.name,
          email: paymentDetails.customerInfo.email,
          contact: paymentDetails.customerInfo.phone,
        },
        notes: {
          orderId: paymentDetails.orderId,
        },
        theme: {
          color: '#2563eb', // LEO7G brand color
        },
        modal: {
          ondismiss: () => {
            setProcessing(false);
            setError('Payment cancelled by user');
          },
        },
      };

      // Open Razorpay checkout
      const razorpay = new window.Razorpay(options);
      razorpay.open();

    } catch (err) {
      console.error('Payment initiation error:', err);
      setError(err instanceof Error ? err.message : 'Payment failed');
      setProcessing(false);
    }
  };

  return {
    processing,
    error,
    initiatePayment,
    loadRazorpayScript,
  };
};