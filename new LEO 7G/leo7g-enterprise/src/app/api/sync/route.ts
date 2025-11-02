/**
 * Mobile Sync API Endpoint
 * Handles synchronization of offline data from mobile devices
 * Stores sync data in user metadata field
 */

import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';
import { prisma } from '@/lib/prisma';

interface SyncData {
  cart?: Array<{
    productId: string;
    quantity: number;
    price?: number;
  }>;
  wishlist?: string[];
  recentlyViewed?: string[];
  searchHistory?: string[];
}

export async function POST(request: NextRequest) {
  try {
    // Authenticate user
    const session = await getServerSession(authOptions);
    if (!session?.user?.email) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const body = await request.json();
    const { cart, wishlist, recentlyViewed, searchHistory }: SyncData = body;

    const user = await prisma.user.findUnique({
      where: { email: session.user.email },
    });

    if (!user) {
      return NextResponse.json(
        { success: false, error: 'User not found' },
        { status: 404 }
      );
    }

    // Get existing metadata
    const existingMetadata = (user.metadata as any) || {};

    // Prepare updated metadata
    const updatedMetadata = {
      ...existingMetadata,
      lastSync: new Date().toISOString(),
    };

    // Merge cart data
    if (cart && Array.isArray(cart)) {
      updatedMetadata.cart = cart;
    }

    // Merge wishlist
    if (wishlist && Array.isArray(wishlist)) {
      const existingWishlist = existingMetadata.wishlist || [];
      updatedMetadata.wishlist = Array.from(
        new Set([...existingWishlist, ...wishlist])
      );
    }

    // Update recently viewed
    if (recentlyViewed && Array.isArray(recentlyViewed)) {
      updatedMetadata.recentlyViewed = recentlyViewed.slice(0, 50);
    }

    // Update search history
    if (searchHistory && Array.isArray(searchHistory)) {
      updatedMetadata.searchHistory = searchHistory.slice(0, 20);
    }

    // Save to database
    await prisma.user.update({
      where: { id: user.id },
      data: { metadata: updatedMetadata },
    });

    return NextResponse.json({
      success: true,
      data: {
        cart: updatedMetadata.cart || [],
        wishlist: updatedMetadata.wishlist || [],
        recentlyViewed: updatedMetadata.recentlyViewed || [],
        searchHistory: updatedMetadata.searchHistory || [],
        timestamp: updatedMetadata.lastSync,
      },
      message: 'Data synchronized successfully',
    });
  } catch (error) {
    console.error('Sync error:', error);
    return NextResponse.json(
      {
        success: false,
        error: 'Failed to sync data',
        details: error instanceof Error ? error.message : 'Unknown error',
      },
      { status: 500 }
    );
  }
}

export async function GET(request: NextRequest) {
  try {
    // Authenticate user
    const session = await getServerSession(authOptions);
    if (!session?.user?.email) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const user = await prisma.user.findUnique({
      where: { email: session.user.email },
      select: { id: true, metadata: true },
    });

    if (!user) {
      return NextResponse.json(
        { success: false, error: 'User not found' },
        { status: 404 }
      );
    }

    const metadata = (user.metadata as any) || {};

    return NextResponse.json({
      success: true,
      data: {
        cart: metadata.cart || [],
        wishlist: metadata.wishlist || [],
        recentlyViewed: metadata.recentlyViewed || [],
        searchHistory: metadata.searchHistory || [],
        timestamp: metadata.lastSync || new Date().toISOString(),
      },
    });
  } catch (error) {
    console.error('Get sync data error:', error);
    return NextResponse.json(
      {
        success: false,
        error: 'Failed to fetch sync data',
        details: error instanceof Error ? error.message : 'Unknown error',
      },
      { status: 500 }
    );
  }
}
