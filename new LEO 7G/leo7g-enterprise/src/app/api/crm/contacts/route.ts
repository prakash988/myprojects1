import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { prisma } from '@/lib/prisma';

/**
 * GET /api/crm/contacts
 * Fetch all contacts with optional filters
 */
export async function GET(request: NextRequest) {
  try {
    const session = await getServerSession();
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const { searchParams } = new URL(request.url);
    const type = searchParams.get('type');
    const company = searchParams.get('company');
    const search = searchParams.get('search');
    const page = parseInt(searchParams.get('page') || '1');
    const limit = parseInt(searchParams.get('limit') || '20');
    const skip = (page - 1) * limit;

    // Build filter object
    const where: any = {};

    if (type) {
      where.type = type;
    }

    if (company) {
      where.company = { contains: company, mode: 'insensitive' };
    }

    if (search) {
      where.OR = [
        { name: { contains: search, mode: 'insensitive' } },
        { company: { contains: search, mode: 'insensitive' } },
        { email: { contains: search, mode: 'insensitive' } },
        { phone: { contains: search, mode: 'insensitive' } },
        { location: { contains: search, mode: 'insensitive' } },
      ];
    }

    // Fetch contacts with pagination
    const [contacts, total] = await Promise.all([
      prisma.contact.findMany({
        where,
        skip,
        take: limit,
        orderBy: { createdAt: 'desc' },
        include: {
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
              deals: true,
              interactions: true,
            },
          },
        },
      }),
      prisma.contact.count({ where }),
    ]);

    // Calculate stats by type
    const stats = await prisma.contact.groupBy({
      by: ['type'],
      _count: { id: true },
      _sum: { totalValue: true },
    });

    return NextResponse.json({
      success: true,
      contacts,
      pagination: {
        page,
        limit,
        total,
        totalPages: Math.ceil(total / limit),
      },
      stats: stats.reduce((acc, stat) => {
        acc[stat.type] = {
          count: stat._count.id,
          value: stat._sum.totalValue || 0,
        };
        return acc;
      }, {} as Record<string, any>),
    });
  } catch (error) {
    console.error('Error fetching contacts:', error);
    return NextResponse.json(
      { error: 'Failed to fetch contacts' },
      { status: 500 }
    );
  }
}

/**
 * POST /api/crm/contacts
 * Create a new contact
 */
export async function POST(request: NextRequest) {
  try {
    const session = await getServerSession();
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const body = await request.json();
    const {
      name,
      title,
      company,
      email,
      phone,
      alternatePhone,
      location,
      address,
      city,
      state,
      country,
      type,
      lastContactDate,
      totalValue,
      activeDealsCount,
      assignedToId,
      notes,
      tags,
    } = body;

    // Validate required fields
    if (!name || !company || !email) {
      return NextResponse.json(
        { error: 'Missing required fields: name, company, email' },
        { status: 400 }
      );
    }

    // Create contact
    const contact = await prisma.contact.create({
      data: {
        name,
        title,
        company,
        email,
        phone,
        alternatePhone,
        location,
        address,
        city,
        state,
        country,
        type: type || 'PROSPECT',
        lastContactDate: lastContactDate ? new Date(lastContactDate) : null,
        totalValue: totalValue || 0,
        activeDealsCount: activeDealsCount || 0,
        assignedToId,
        notes,
        tags: tags || [],
      },
      include: {
        assignedTo: {
          select: {
            id: true,
            name: true,
            email: true,
          },
        },
      },
    });

    return NextResponse.json({
      success: true,
      contact,
      message: 'Contact created successfully',
    }, { status: 201 });
  } catch (error) {
    console.error('Error creating contact:', error);
    return NextResponse.json(
      { error: 'Failed to create contact' },
      { status: 500 }
    );
  }
}
