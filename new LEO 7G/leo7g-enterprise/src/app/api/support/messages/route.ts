import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';
import SupportService from '@/lib/support';
import { prisma } from '@/lib/prisma';

export async function POST(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    
    if (!session) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const body = await request.json();
    const { ticketId, message, attachments, isInternal } = body;

    if (!ticketId || !message) {
      return NextResponse.json(
        { success: false, error: 'Ticket ID and message are required' },
        { status: 400 }
      );
    }

    // Verify ticket exists and user has access
    const ticket = await prisma.supportTicket.findUnique({
      where: { id: ticketId },
      select: {
        id: true,
        customerId: true,
        assignedToId: true,
        status: true,
        firstResponseAt: true
      }
    });

    if (!ticket) {
      return NextResponse.json(
        { success: false, error: 'Ticket not found' },
        { status: 404 }
      );
    }

    // Check access permissions
    const hasAccess = 
      session.user.role === 'ADMIN' ||
      session.user.role === 'CEO' ||
      session.user.role === 'SUPPORT' ||
      ticket.customerId === session.user.id ||
      ticket.assignedToId === session.user.id;

    if (!hasAccess) {
      return NextResponse.json(
        { success: false, error: 'Access denied' },
        { status: 403 }
      );
    }

    // Determine sender type
    let senderType: 'CUSTOMER' | 'SUPPORT' | 'SYSTEM' = 'CUSTOMER';
    if (['SUPPORT', 'ADMIN', 'CEO'].includes(session.user.role)) {
      senderType = 'SUPPORT';
    }

    // Only support agents can send internal messages
    const messageIsInternal = isInternal && senderType === 'SUPPORT';

    // Create the message
    const ticketMessage = await prisma.ticketMessage.create({
      data: {
        ticketId,
        senderId: session.user.id,
        senderType,
        message,
        attachments: attachments || [],
        isInternal: messageIsInternal
      },
      include: {
        sender: {
          select: {
            name: true,
            email: true,
            image: true,
            role: true
          }
        }
      }
    });

    // Update ticket status and first response time
    const updateData: any = {
      updatedAt: new Date()
    };

    // If this is the first support response, record the time
    if (senderType === 'SUPPORT' && !ticket.firstResponseAt) {
      updateData.firstResponseAt = new Date();
    }

    // Auto-update ticket status based on sender
    if (senderType === 'CUSTOMER' && ticket.status === 'PENDING_CUSTOMER') {
      updateData.status = 'IN_PROGRESS';
    } else if (senderType === 'SUPPORT' && ticket.status === 'OPEN') {
      updateData.status = 'IN_PROGRESS';
    }

    // Update the ticket
    await prisma.supportTicket.update({
      where: { id: ticketId },
      data: updateData
    });

    return NextResponse.json({
      success: true,
      message: 'Message sent successfully',
      data: { message: ticketMessage }
    });

  } catch (error) {
    console.error('Send message API error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to send message' 
      },
      { status: 500 }
    );
  }
}

export async function GET(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    
    if (!session) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const { searchParams } = new URL(request.url);
    const ticketId = searchParams.get('ticketId');
    const limit = parseInt(searchParams.get('limit') || '50');
    const offset = parseInt(searchParams.get('offset') || '0');

    if (!ticketId) {
      return NextResponse.json(
        { success: false, error: 'Ticket ID is required' },
        { status: 400 }
      );
    }

    // Verify ticket access
    const ticket = await prisma.supportTicket.findUnique({
      where: { id: ticketId },
      select: {
        customerId: true,
        assignedToId: true
      }
    });

    if (!ticket) {
      return NextResponse.json(
        { success: false, error: 'Ticket not found' },
        { status: 404 }
      );
    }

    // Check access permissions
    const hasAccess = 
      session.user.role === 'ADMIN' ||
      session.user.role === 'CEO' ||
      session.user.role === 'SUPPORT' ||
      ticket.customerId === session.user.id ||
      ticket.assignedToId === session.user.id;

    if (!hasAccess) {
      return NextResponse.json(
        { success: false, error: 'Access denied' },
        { status: 403 }
      );
    }

    // Build where clause
    const whereClause: any = {
      ticketId
    };

    // Filter internal messages for customers
    if (session.user.role === 'CUSTOMER') {
      whereClause.isInternal = false;
    }

    const [messages, total] = await Promise.all([
      prisma.ticketMessage.findMany({
        where: whereClause,
        include: {
          sender: {
            select: {
              name: true,
              email: true,
              image: true,
              role: true
            }
          }
        },
        orderBy: {
          createdAt: 'asc'
        },
        take: limit,
        skip: offset
      }),
      prisma.ticketMessage.count({ where: whereClause })
    ]);

    return NextResponse.json({
      success: true,
      data: {
        messages,
        total,
        hasMore: offset + limit < total
      }
    });

  } catch (error) {
    console.error('Get messages API error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to fetch messages' 
      },
      { status: 500 }
    );
  }
}