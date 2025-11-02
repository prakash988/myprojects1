/**
 * Push Notification Registration API
 * Handles registration and management of push notification tokens for mobile devices
 */

import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';
import { prisma } from '@/lib/prisma';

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
    const { token, platform, deviceId, appVersion, deviceName } = body;

    if (!token || !platform || !deviceId) {
      return NextResponse.json(
        { success: false, error: 'Missing required fields' },
        { status: 400 }
      );
    }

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
    const metadata = (user.metadata as any) || {};
    const pushTokens = metadata.pushTokens || [];

    // Check if token already exists
    const existingTokenIndex = pushTokens.findIndex(
      (t: any) => t.token === token || t.deviceId === deviceId
    );

    const tokenData = {
      token,
      platform,
      deviceId,
      appVersion,
      deviceName,
      registeredAt: new Date().toISOString(),
      lastUsed: new Date().toISOString(),
    };

    if (existingTokenIndex >= 0) {
      // Update existing token
      pushTokens[existingTokenIndex] = tokenData;
    } else {
      // Add new token
      pushTokens.push(tokenData);
    }

    // Update user metadata
    await prisma.user.update({
      where: { id: user.id },
      data: {
        metadata: {
          ...metadata,
          pushTokens,
        },
      },
    });

    return NextResponse.json({
      success: true,
      message: 'Push token registered successfully',
    });
  } catch (error) {
    console.error('Push token registration error:', error);
    return NextResponse.json(
      {
        success: false,
        error: 'Failed to register push token',
        details: error instanceof Error ? error.message : 'Unknown error',
      },
      { status: 500 }
    );
  }
}

// Unregister push token
export async function DELETE(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    if (!session?.user?.email) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const body = await request.json();
    const { token } = body;

    if (!token) {
      return NextResponse.json(
        { success: false, error: 'Token is required' },
        { status: 400 }
      );
    }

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
    const metadata = (user.metadata as any) || {};
    const pushTokens = metadata.pushTokens || [];

    // Remove token
    const updatedTokens = pushTokens.filter((t: any) => t.token !== token);

    // Update user metadata
    await prisma.user.update({
      where: { id: user.id },
      data: {
        metadata: {
          ...metadata,
          pushTokens: updatedTokens,
        },
      },
    });

    return NextResponse.json({
      success: true,
      message: 'Push token unregistered successfully',
    });
  } catch (error) {
    console.error('Push token unregistration error:', error);
    return NextResponse.json(
      {
        success: false,
        error: 'Failed to unregister push token',
        details: error instanceof Error ? error.message : 'Unknown error',
      },
      { status: 500 }
    );
  }
}
