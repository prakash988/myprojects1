import { NextRequest, NextResponse } from 'next/server';
import { RazorpayService } from '@/lib/razorpay';
import { RazorpayOrderRequest } from '@/types/razorpay';

export async function POST(request: NextRequest) {
  try {
    const body: RazorpayOrderRequest = await request.json();

    // Validate required fields
    if (!body.amount || !body.receipt) {
      return NextResponse.json(
        { error: 'Amount and receipt are required' },
        { status: 400 }
      );
    }

    // Create order
    const result = await RazorpayService.createOrder(body);

    if (!result.success) {
      return NextResponse.json(
        { error: result.error },
        { status: 500 }
      );
    }

    return NextResponse.json({
      success: true,
      order: result.order,
      key: process.env.RAZORPAY_KEY_ID,
    });

  } catch (error) {
    console.error('Error in create-order API:', error);
    return NextResponse.json(
      { error: 'Internal server error' },
      { status: 500 }
    );
  }
}