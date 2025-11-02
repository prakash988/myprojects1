import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';
import SupportService from '@/lib/support';
import { prisma } from '@/lib/prisma';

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
    const status = searchParams.get('status');
    const priority = searchParams.get('priority');
    const category = searchParams.get('category');
    const assignedToId = searchParams.get('assignedToId');
    const limit = parseInt(searchParams.get('limit') || '20');
    const offset = parseInt(searchParams.get('offset') || '0');

    // Build where clause based on user role and filters
    const whereClause: any = {};

    // Role-based filtering
    if (session.user.role === 'CUSTOMER') {
      whereClause.customerId = session.user.id;
    } else if (session.user.role === 'SUPPORT' && !['ADMIN', 'CEO'].includes(session.user.role)) {
      whereClause.assignedToId = session.user.id;
    }

    // Apply filters
    if (status) whereClause.status = status;
    if (priority) whereClause.priority = priority;
    if (category) whereClause.category = category;
    if (assignedToId) whereClause.assignedToId = assignedToId;

    const [tickets, total] = await Promise.all([
      prisma.supportTicket.findMany({
        where: whereClause,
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
          },
          messages: {
            orderBy: {
              createdAt: 'desc'
            },
            take: 1,
            include: {
              sender: {
                select: {
                  name: true,
                  role: true
                }
              }
            }
          }
        },
        orderBy: [
          { priority: 'desc' },
          { createdAt: 'desc' }
        ],
        take: limit,
        skip: offset
      }),
      prisma.supportTicket.count({ where: whereClause })
    ]);

    return NextResponse.json({
      success: true,
      data: {
        tickets,
        total,
        hasMore: offset + limit < total
      }
    });

  } catch (error) {
    console.error('Support tickets API error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to fetch tickets' 
      },
      { status: 500 }
    );
  }
}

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
    const { title, description, category, priority, attachments, tags } = body;

    if (!title || !description || !category) {
      return NextResponse.json(
        { success: false, error: 'Title, description, and category are required' },
        { status: 400 }
      );
    }

    const supportService = new SupportService();
    
    // Create ticket
    const ticketData = await supportService.createTicket({
      title,
      description,
      category,
      priority,
      customerId: session.user.id,
      attachments: attachments || [],
      tags: tags || []
    });

    // Save to database
    const ticket = await prisma.supportTicket.create({
      data: {
        id: ticketData.id,
        ticketNumber: ticketData.ticketNumber,
        title: ticketData.title,
        description: ticketData.description,
        priority: ticketData.priority,
        status: ticketData.status,
        category: ticketData.category,
        customerId: ticketData.customerId,
        assignedToId: ticketData.assignedToId,
        tags: ticketData.tags,
        attachments: ticketData.attachments
      },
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

    // Create initial system message
    await prisma.ticketMessage.create({
      data: {
        ticketId: ticket.id,
        senderId: session.user.id,
        senderType: 'SYSTEM',
        message: `Ticket created: ${title}`,
        isInternal: false
      }
    });

    return NextResponse.json({
      success: true,
      message: 'Support ticket created successfully',
      data: { ticket }
    });

  } catch (error) {
    console.error('Create ticket API error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to create ticket' 
      },
      { status: 500 }
    );
  }
}