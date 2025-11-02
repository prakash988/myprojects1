import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/app/api/auth/[...nextauth]/route';
import DeliveryService, { ShippingRequest } from '@/lib/delivery';

export async function POST(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const body = await request.json();
    const shippingRequest: ShippingRequest = body;

    // Validate request
    if (!shippingRequest.fromAddress || !shippingRequest.toAddress || !shippingRequest.package) {
      return NextResponse.json(
        { error: 'Invalid shipping request: missing required fields' },
        { status: 400 }
      );
    }

    const rates = await DeliveryService.getShippingRates(shippingRequest);

    return NextResponse.json({
      success: true,
      rates,
      count: rates.length
    });

  } catch (error) {
    console.error('Shipping rates API error:', error);
    return NextResponse.json(
      { error: 'Internal server error' },
      { status: 500 }
    );
  }
}

// Get available providers
export async function GET(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const providers = DeliveryService.getAvailableProviders();

    return NextResponse.json({
      success: true,
      providers
    });

  } catch (error) {
    console.error('Providers API error:', error);
    return NextResponse.json(
      { error: 'Internal server error' },
      { status: 500 }
    );
  }
}
