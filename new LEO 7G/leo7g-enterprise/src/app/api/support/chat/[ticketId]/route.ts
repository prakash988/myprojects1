/**
 * Support Chat API
 * Handles support ticket messages and integrates with WebSocket
 */

import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';
import { prisma } from '@/lib/prisma';
import { wsManager } from '@/lib/websocket-manager';

export async function GET(
  request: NextRequest,
  { params }: { params: { ticketId: string } }
) {
  try {
    const session = await getServerSession(authOptions);
    if (!session?.user?.email) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const { ticketId } = params;

    // Get messages for this ticket
    // Note: You'll need to create a Message model in Prisma schema
    // For now, returning mock data
    const messages = [
      {
        id: '1',
        ticketId,
        userId: session.user.email,
        content: 'Hello, I need help with my order',
        timestamp: new Date().toISOString(),
      },
    ];

    return NextResponse.json({ messages });
  } catch (error) {
    console.error('Support chat error:', error);
    return NextResponse.json(
      { error: 'Internal Server Error' },
      { status: 500 }
    );
  }
}

export async function POST(
  request: NextRequest,
  { params }: { params: { ticketId: string } }
) {
  try {
    const session = await getServerSession(authOptions);
    if (!session?.user?.email) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const { ticketId } = params;
    const body = await request.json();
    const { content, type = 'text' } = body;

    if (!content) {
      return NextResponse.json(
        { error: 'Message content is required' },
        { status: 400 }
      );
    }

    // Save message to database
    // Note: You'll need to create a Message model in Prisma schema
    const message = {
      id: `msg_${Date.now()}`,
      ticketId,
      userId: session.user.email,
      email: session.user.email,
      content,
      type,
      timestamp: new Date().toISOString(),
    };

    // Broadcast message to all clients in the support room
    const roomId = `support_${ticketId}`;
    wsManager.broadcastToRoom(roomId, {
      type: 'chat_message',
      roomId,
      messageId: message.id,
      userId: message.userId,
      email: message.email,
      content: message.content,
      timestamp: message.timestamp,
    });

    return NextResponse.json({ message });
  } catch (error) {
    console.error('Support chat error:', error);
    return NextResponse.json(
      { error: 'Internal Server Error' },
      { status: 500 }
    );
  }
}
