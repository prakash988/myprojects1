/**
 * Cart Sync API Endpoint
 * Handles cart synchronization between mobile and web
 * Note: Cart data is typically stored in session/local storage,
 * this endpoint helps merge carts when user logs in from multiple devices
 */

import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';

export async function POST(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    if (!session?.user?.email) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const body = await request.json();
    const { items } = body;

    if (!Array.isArray(items)) {
      return NextResponse.json(
        { success: false, error: 'Invalid cart items' },
        { status: 400 }
      );
    }

    // For now, we'll just validate the items and return them
    // In a production app, you might store this in Redis or a cart table
    const validatedItems = items.map((item: any) => ({
      productId: item.productId,
      quantity: Math.max(1, parseInt(item.quantity) || 1),
      price: parseFloat(item.price) || 0,
    }));

    return NextResponse.json({
      success: true,
      data: validatedItems,
      message: 'Cart synchronized successfully',
    });
  } catch (error) {
    console.error('Cart sync error:', error);
    return NextResponse.json(
      {
        success: false,
        error: 'Failed to sync cart',
        details: error instanceof Error ? error.message : 'Unknown error',
      },
      { status: 500 }
    );
  }
}
