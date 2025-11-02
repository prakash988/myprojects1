import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';
import SupportService from '@/lib/support';
import { prisma } from '@/lib/prisma';

export async function GET(
  request: NextRequest,
  { params }: { params: { ticketId: string } }
) {
  try {
    const session = await getServerSession(authOptions);
    
    if (!session) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const ticketId = params.ticketId;

    // Get ticket with messages
    const ticket = await prisma.supportTicket.findUnique({
      where: { id: ticketId },
      include: {
        customer: {
          select: {
            id: true,
            name: true,
            email: true,
            image: true
          }
        },
        assignedTo: {
          select: {
            id: true,
            name: true,
            email: true,
            image: true
          }
        },
        messages: {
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
          }
        }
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

    // Filter internal messages for customers
    if (session.user.role === 'CUSTOMER') {
      ticket.messages = ticket.messages.filter((msg: any) => !msg.isInternal);
    }

    return NextResponse.json({
      success: true,
      data: { ticket }
    });

  } catch (error) {
    console.error('Get ticket API error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to fetch ticket' 
      },
      { status: 500 }
    );
  }
}

export async function PATCH(
  request: NextRequest,
  { params }: { params: { ticketId: string } }
) {
  try {
    const session = await getServerSession(authOptions);
    
    if (!session || !['ADMIN', 'CEO', 'SUPPORT'].includes(session.user.role)) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const ticketId = params.ticketId;
    const body = await request.json();
    const { status, priority, assignedToId, tags } = body;

    // Validate ticket exists
    const existingTicket = await prisma.supportTicket.findUnique({
      where: { id: ticketId }
    });

    if (!existingTicket) {
      return NextResponse.json(
        { success: false, error: 'Ticket not found' },
        { status: 404 }
      );
    }

    // Prepare update data
    const updateData: any = {
      updatedAt: new Date()
    };

    if (status) updateData.status = status;
    if (priority) updateData.priority = priority;
    if (assignedToId) updateData.assignedToId = assignedToId;
    if (tags) updateData.tags = tags;

    // Set resolved time if status is being changed to resolved/closed
    if (status === 'RESOLVED' || status === 'CLOSED') {
      updateData.resolvedAt = new Date();
    }

    // Update ticket
    const updatedTicket = await prisma.supportTicket.update({
      where: { id: ticketId },
      data: updateData,
      include: {
        customer: {
          select: {
            name: true,
            email: true,
            image: true
          }
        },
        assignedTo: {
          select: {
            name: true,
            email: true,
            image: true
          }
        }
      }
    });

    // Create system message for status change
    if (status && status !== existingTicket.status) {
      await prisma.ticketMessage.create({
        data: {
          ticketId,
          senderId: session.user.id,
          senderType: 'SYSTEM',
          message: `Status changed from ${existingTicket.status} to ${status}`,
          isInternal: true
        }
      });
    }

    // Create system message for assignment change
    if (assignedToId && assignedToId !== existingTicket.assignedToId) {
      const assignedUser = await prisma.user.findUnique({
        where: { id: assignedToId },
        select: { name: true }
      });
      
      await prisma.ticketMessage.create({
        data: {
          ticketId,
          senderId: session.user.id,
          senderType: 'SYSTEM',
          message: `Ticket assigned to ${assignedUser?.name || 'Unknown User'}`,
          isInternal: true
        }
      });
    }

    return NextResponse.json({
      success: true,
      message: 'Ticket updated successfully',
      data: { ticket: updatedTicket }
    });

  } catch (error) {
    console.error('Update ticket API error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to update ticket' 
      },
      { status: 500 }
    );
  }
}

export async function DELETE(
  request: NextRequest,
  { params }: { params: { ticketId: string } }
) {
  try {
    const session = await getServerSession(authOptions);
    
    if (!session || !['ADMIN', 'CEO'].includes(session.user.role)) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized - Admin access required' },
        { status: 401 }
      );
    }

    const ticketId = params.ticketId;

    // Delete ticket and related messages (cascade)
    await prisma.supportTicket.delete({
      where: { id: ticketId }
    });

    return NextResponse.json({
      success: true,
      message: 'Ticket deleted successfully'
    });

  } catch (error) {
    console.error('Delete ticket API error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to delete ticket' 
      },
      { status: 500 }
    );
  }
}