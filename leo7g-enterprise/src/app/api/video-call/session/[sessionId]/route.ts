import { NextRequest, NextResponse } from 'next/server';
import { prisma } from '@/lib/prisma';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';

export async function POST(
  request: NextRequest,
  { params }: { params: { sessionId: string } }
) {
  try {
    const session = await getServerSession(authOptions);
    if (!session?.user) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const { sessionId } = params;
    const body = await request.json();
    const { action } = body; // 'join', 'leave', 'end'

    // Find the call session
    const callSession = await prisma.videoCall.findUnique({
      where: { id: sessionId },
      include: {
        host: true,
        customer: true,
      },
    });

    if (!callSession) {
      return NextResponse.json(
        { error: 'Call session not found' },
        { status: 404 }
      );
    }

    // Check permissions
    const isHost = callSession.hostId === session.user.id;
    const isCustomer = callSession.customerId === session.user.id;

    if (!isHost && !isCustomer) {
      return NextResponse.json(
        { error: 'Not authorized to access this call' },
        { status: 403 }
      );
    }

    let updatedSession;

    switch (action) {
      case 'join':
        updatedSession = await prisma.videoCall.update({
          where: { id: sessionId },
          data: {
            status: 'active',
            startTime: callSession.startTime || new Date(),
          },
        });
        break;

      case 'leave':
        // Don't end the call, just record the leave time
        updatedSession = callSession;
        break;

      case 'end':
        // Only host can end the call
        if (!isHost && session.user.role !== 'ADMIN') {
          return NextResponse.json(
            { error: 'Only the host can end the call' },
            { status: 403 }
          );
        }

        updatedSession = await prisma.videoCall.update({
          where: { id: sessionId },
          data: {
            status: 'ended',
            endTime: new Date(),
            duration: callSession.startTime
              ? Math.floor((Date.now() - callSession.startTime.getTime()) / 1000)
              : 0,
          },
        });
        break;

      default:
        return NextResponse.json(
          { error: 'Invalid action' },
          { status: 400 }
        );
    }

    return NextResponse.json({
      success: true,
      session: updatedSession,
      message: `Call ${action} successful`,
    });

  } catch (error) {
    console.error('Error updating video call session:', error);
    return NextResponse.json(
      { error: 'Internal server error' },
      { status: 500 }
    );
  }
}