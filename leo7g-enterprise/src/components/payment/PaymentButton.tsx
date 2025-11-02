'use client';

import React from 'react';
import { Button } from '@/components/ui/button';
import { useRazorpay } from '@/hooks/useRazorpay';
import { PaymentDetails } from '@/types/razorpay';
import { Loader2, CreditCard } from 'lucide-react';

interface PaymentButtonProps {
  paymentDetails: PaymentDetails;
  className?: string;
  children?: React.ReactNode;
  disabled?: boolean;
  variant?: 'default' | 'destructive' | 'outline' | 'secondary' | 'ghost' | 'link';
  size?: 'default' | 'sm' | 'lg' | 'icon';
}

export const PaymentButton: React.FC<PaymentButtonProps> = ({
  paymentDetails,
  className,
  children,
  disabled = false,
  variant = 'default',
  size = 'default',
}) => {
  const { processing, error, initiatePayment } = useRazorpay();

  const handlePayment = async () => {
    await initiatePayment(paymentDetails);
  };

  return (
    <div className="space-y-2">
      <Button
        onClick={handlePayment}
        disabled={disabled || processing}
        className={className}
        variant={variant}
        size={size}
      >
        {processing ? (
          <>
            <Loader2 className="mr-2 h-4 w-4 animate-spin" />
            Processing...
          </>
        ) : (
          <>
            <CreditCard className="mr-2 h-4 w-4" />
            {children || `Pay ₹${paymentDetails.amount.toLocaleString()}`}
          </>
        )}
      </Button>
      
      {error && (
        <p className="text-sm text-red-600 mt-2">
          Error: {error}
        </p>
      )}
    </div>
  );
};