import { NextRequest, NextResponse } from 'next/server';
import { RazorpayService } from '@/lib/razorpay';
import { PaymentVerificationRequest } from '@/types/razorpay';

export async function POST(request: NextRequest) {
  try {
    const body: PaymentVerificationRequest = await request.json();

    // Validate required fields
    if (!body.razorpay_payment_id || !body.razorpay_order_id || !body.razorpay_signature) {
      return NextResponse.json(
        { error: 'Payment ID, Order ID, and Signature are required' },
        { status: 400 }
      );
    }

    // Verify payment signature
    const isValidSignature = RazorpayService.verifyPaymentSignature(body);

    if (!isValidSignature) {
      return NextResponse.json(
        { error: 'Invalid payment signature' },
        { status: 400 }
      );
    }

    // Get payment details for additional verification
    const paymentResult = await RazorpayService.getPaymentDetails(body.razorpay_payment_id);

    if (!paymentResult.success) {
      return NextResponse.json(
        { error: 'Failed to verify payment details' },
        { status: 500 }
      );
    }

    // Here you can update your database with payment success
    // For example:
    // await updateOrderStatus(body.razorpay_order_id, 'paid');
    // await createPaymentRecord(paymentResult.payment);

    return NextResponse.json({
      success: true,
      verified: true,
      payment: paymentResult.payment,
      message: 'Payment verified successfully',
    });

  } catch (error) {
    console.error('Error in verify-payment API:', error);
    return NextResponse.json(
      { error: 'Internal server error' },
      { status: 500 }
    );
  }
}