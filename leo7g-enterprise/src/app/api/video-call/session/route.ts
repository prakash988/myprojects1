import { NextRequest, NextResponse } from 'next/server';
import { prisma } from '@/lib/prisma';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';
import { v4 as uuidv4 } from 'uuid';

export async function POST(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    if (!session?.user) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const body = await request.json();
    const { type, productId, customerId, scheduledTime } = body;

    // Validate input
    if (!type || !['demo', 'support', 'consultation'].includes(type)) {
      return NextResponse.json(
        { error: 'Invalid call type' },
        { status: 400 }
      );
    }

    // Generate unique call session
    const sessionId = uuidv4();
    const channelName = `leo7g_${type}_${sessionId}`;

    // Create call session in database
    const callSession = await prisma.videoCall.create({
      data: {
        id: sessionId,
        channelName,
        type,
        status: 'scheduled',
        hostId: session.user.id,
        customerId: customerId || session.user.id,
        productId,
        scheduledTime: scheduledTime ? new Date(scheduledTime) : new Date(),
        createdAt: new Date(),
      },
    });

    // Generate Agora token if needed (in production, use Agora token server)
    const agoraToken = null; // For development, we'll use null (no token)

    return NextResponse.json({
      success: true,
      session: {
        id: callSession.id,
        channelName: callSession.channelName,
        type: callSession.type,
        status: callSession.status,
        scheduledTime: callSession.scheduledTime,
        agoraConfig: {
          appId: process.env.AGORA_APP_ID,
          token: agoraToken,
          channel: callSession.channelName,
        },
      },
    });

  } catch (error) {
    console.error('Error creating video call session:', error);
    return NextResponse.json(
      { error: 'Internal server error' },
      { status: 500 }
    );
  }
}

export async function GET(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    if (!session?.user) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const { searchParams } = new URL(request.url);
    const status = searchParams.get('status') || 'active';
    const userId = session.user.id;

    // Get user's video call sessions
    const callSessions = await prisma.videoCall.findMany({
      where: {
        OR: [
          { hostId: userId },
          { customerId: userId },
        ],
        status: status === 'all' ? undefined : status,
      },
      include: {
        host: {
          select: {
            id: true,
            name: true,
            email: true,
            image: true,
            role: true,
          },
        },
        customer: {
          select: {
            id: true,
            name: true,
            email: true,
            image: true,
          },
        },
        product: {
          select: {
            id: true,
            name: true,
            image: true,
            price: true,
          },
        },
      },
      orderBy: {
        scheduledTime: 'desc',
      },
    });

    return NextResponse.json({
      success: true,
      sessions: callSessions,
    });

  } catch (error) {
    console.error('Error fetching video call sessions:', error);
    return NextResponse.json(
      { error: 'Internal server error' },
      { status: 500 }
    );
  }
}