import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { prisma } from '@/lib/prisma';

/**
 * GET /api/crm/deals
 * Fetch all deals with optional filters
 */
export async function GET(request: NextRequest) {
  try {
    const session = await getServerSession();
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const { searchParams } = new URL(request.url);
    const stage = searchParams.get('stage');
    const assignedTo = searchParams.get('assignedTo');
    const search = searchParams.get('search');
    const page = parseInt(searchParams.get('page') || '1');
    const limit = parseInt(searchParams.get('limit') || '20');
    const skip = (page - 1) * limit;

    // Build filter object
    const where: any = {};

    if (stage) {
      where.stage = stage;
    }

    if (assignedTo) {
      where.assignedToId = assignedTo;
    }

    if (search) {
      where.OR = [
        { title: { contains: search, mode: 'insensitive' } },
        { company: { contains: search, mode: 'insensitive' } },
      ];
    }

    // Fetch deals with pagination
    const [deals, total] = await Promise.all([
      prisma.deal.findMany({
        where,
        skip,
        take: limit,
        orderBy: { createdAt: 'desc' },
        include: {
          contact: {
            select: {
              id: true,
              name: true,
              email: true,
              company: true,
              phone: true,
            },
          },
          assignedTo: {
            select: {
              id: true,
              name: true,
              email: true,
              image: true,
            },
          },
          _count: {
            select: {
              interactions: true,
            },
          },
        },
      }),
      prisma.deal.count({ where }),
    ]);

    // Calculate pipeline stats
    const stats = await prisma.deal.groupBy({
      by: ['stage'],
      _count: { id: true },
      _sum: { value: true },
      _avg: { probability: true },
    });

    return NextResponse.json({
      success: true,
      deals,
      pagination: {
        page,
        limit,
        total,
        totalPages: Math.ceil(total / limit),
      },
      stats: stats.reduce((acc, stat) => {
        acc[stat.stage] = {
          count: stat._count.id,
          value: stat._sum.value || 0,
          avgProbability: stat._avg.probability || 0,
        };
        return acc;
      }, {} as Record<string, any>),
    });
  } catch (error) {
    console.error('Error fetching deals:', error);
    return NextResponse.json(
      { error: 'Failed to fetch deals' },
      { status: 500 }
    );
  }
}

/**
 * POST /api/crm/deals
 * Create a new deal
 */
export async function POST(request: NextRequest) {
  try {
    const session = await getServerSession();
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const body = await request.json();
    const {
      title,
      company,
      contactId,
      value,
      stage,
      probability,
      expectedCloseDate,
      assignedToId,
      source,
      priority,
      notes,
      tags,
    } = body;

    // Validate required fields
    if (!title || !company || !contactId || value === undefined) {
      return NextResponse.json(
        { error: 'Missing required fields: title, company, contactId, value' },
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

    // Create deal
    const deal = await prisma.deal.create({
      data: {
        title,
        company,
        contactId,
        value,
        stage: stage || 'QUALIFICATION',
        probability: probability || 0,
        expectedCloseDate: expectedCloseDate ? new Date(expectedCloseDate) : null,
        assignedToId,
        source,
        priority: priority || 'MEDIUM',
        notes,
        tags: tags || [],
      },
      include: {
        contact: {
          select: {
            id: true,
            name: true,
            email: true,
            company: true,
          },
        },
        assignedTo: {
          select: {
            id: true,
            name: true,
            email: true,
          },
        },
      },
    });

    // Update contact's active deals count and total value
    await prisma.contact.update({
      where: { id: contactId },
      data: {
        activeDealsCount: { increment: 1 },
        totalValue: { increment: value },
      },
    });

    return NextResponse.json({
      success: true,
      deal,
      message: 'Deal created successfully',
    }, { status: 201 });
  } catch (error) {
    console.error('Error creating deal:', error);
    return NextResponse.json(
      { error: 'Failed to create deal' },
      { status: 500 }
    );
  }
}
