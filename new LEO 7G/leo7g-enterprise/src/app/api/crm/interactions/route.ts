import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { prisma } from '@/lib/prisma';

/**
 * GET /api/crm/interactions
 * Fetch all interactions with optional filters
 */
export async function GET(request: NextRequest) {
  try {
    const session = await getServerSession();
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const { searchParams } = new URL(request.url);
    const type = searchParams.get('type');
    const contactId = searchParams.get('contactId');
    const dealId = searchParams.get('dealId');
    const status = searchParams.get('status');
    const startDate = searchParams.get('startDate');
    const endDate = searchParams.get('endDate');
    const search = searchParams.get('search');
    const page = parseInt(searchParams.get('page') || '1');
    const limit = parseInt(searchParams.get('limit') || '50');
    const skip = (page - 1) * limit;

    // Build filter object
    const where: any = {};

    if (type) {
      // Support multiple types separated by comma
      const types = type.split(',').map(t => t.trim().toUpperCase());
      where.type = { in: types };
    }

    if (contactId) {
      where.contactId = contactId;
    }

    if (dealId) {
      where.dealId = dealId;
    }

    if (status) {
      where.status = status;
    }

    if (startDate || endDate) {
      where.timestamp = {};
      if (startDate) where.timestamp.gte = new Date(startDate);
      if (endDate) where.timestamp.lte = new Date(endDate);
    }

    if (search) {
      where.OR = [
        { title: { contains: search, mode: 'insensitive' } },
        { description: { contains: search, mode: 'insensitive' } },
        { company: { contains: search, mode: 'insensitive' } },
        { outcome: { contains: search, mode: 'insensitive' } },
      ];
    }

    // Fetch interactions with pagination
    const [interactions, total] = await Promise.all([
      prisma.interaction.findMany({
        where,
        skip,
        take: limit,
        orderBy: { timestamp: 'desc' },
        include: {
          contact: {
            select: {
              id: true,
              name: true,
              company: true,
              email: true,
              phone: true,
            },
          },
          deal: {
            select: {
              id: true,
              title: true,
              value: true,
              stage: true,
            },
          },
          user: {
            select: {
              id: true,
              name: true,
              email: true,
              image: true,
            },
          },
        },
      }),
      prisma.interaction.count({ where }),
    ]);

    // Calculate stats by type
    const stats = await prisma.interaction.groupBy({
      by: ['type', 'status'],
      _count: { id: true },
    });

    return NextResponse.json({
      success: true,
      interactions,
      pagination: {
        page,
        limit,
        total,
        totalPages: Math.ceil(total / limit),
      },
      stats: stats.reduce((acc, stat) => {
        if (!acc[stat.type]) acc[stat.type] = {};
        acc[stat.type][stat.status] = stat._count.id;
        return acc;
      }, {} as Record<string, any>),
    });
  } catch (error) {
    console.error('Error fetching interactions:', error);
    return NextResponse.json(
      { error: 'Failed to fetch interactions' },
      { status: 500 }
    );
  }
}

/**
 * POST /api/crm/interactions
 * Create a new interaction
 */
export async function POST(request: NextRequest) {
  try {
    const session = await getServerSession();
    if (!session || !session.user) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const body = await request.json();
    const {
      type,
      title,
      description,
      contactId,
      dealId,
      company,
      timestamp,
      status,
      duration,
      outcome,
      nextSteps,
      attachments,
      tags,
    } = body;

    // Validate required fields
    if (!type || !title || !contactId) {
      return NextResponse.json(
        { error: 'Missing required fields: type, title, contactId' },
        { status: 400 }
      );
    }

    // Verify contact exists
    const contact = await prisma.contact.findUnique({
      where: { id: contactId },
    });

    if (!contact) {
      return NextResponse.json(
        { error: 'Contact not found' },
        { status: 404 }
      );
    }

    // Verify deal exists if provided
    if (dealId) {
      const deal = await prisma.deal.findUnique({
        where: { id: dealId },
      });

      if (!deal) {
        return NextResponse.json(
          { error: 'Deal not found' },
          { status: 404 }
        );
      }
    }

    // Get user ID from session - need to fetch full user
    const user = await prisma.user.findUnique({
      where: { email: session.user.email! },
    });

    if (!user) {
      return NextResponse.json({ error: 'User not found' }, { status: 404 });
    }

    // Create interaction
    const interaction = await prisma.interaction.create({
      data: {
        type,
        title,
        description,
        contactId,
        dealId,
        company: company || contact.company,
        userId: user.id,
        timestamp: timestamp ? new Date(timestamp) : new Date(),
        status: status || 'COMPLETED',
        duration,
        outcome,
        nextSteps,
        attachments: attachments || [],
        tags: tags || [],
      },
      include: {
        contact: {
          select: {
            id: true,
            name: true,
            company: true,
            email: true,
          },
        },
        deal: {
          select: {
            id: true,
            title: true,
            value: true,
          },
        },
        user: {
          select: {
            id: true,
            name: true,
            email: true,
          },
        },
      },
    });

    // Update contact's last contact date
    await prisma.contact.update({
      where: { id: contactId },
      data: {
        lastContactDate: new Date(),
      },
    });

    return NextResponse.json({
      success: true,
      interaction,
      message: 'Interaction logged successfully',
    }, { status: 201 });
  } catch (error) {
    console.error('Error creating interaction:', error);
    return NextResponse.json(
      { error: 'Failed to create interaction' },
      { status: 500 }
    );
  }
}
