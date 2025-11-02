import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { prisma } from '@/lib/prisma';

/**
 * GET /api/crm/deals/[id]
 * Fetch a single deal by ID
 */
export async function GET(
  request: NextRequest,
  { params }: { params: { id: string } }
) {
  try {
    const session = await getServerSession();
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const deal = await prisma.deal.findUnique({
      where: { id: params.id },
      include: {
        contact: {
          select: {
            id: true,
            name: true,
            title: true,
            company: true,
            email: true,
            phone: true,
            location: true,
          },
        },
        assignedTo: {
          select: {
            id: true,
            name: true,
            email: true,
            image: true,
            phone: true,
          },
        },
        interactions: {
          orderBy: { timestamp: 'desc' },
          take: 10,
          include: {
            user: {
              select: {
                id: true,
                name: true,
                email: true,
              },
            },
          },
        },
        _count: {
          select: {
            interactions: true,
          },
        },
      },
    });

    if (!deal) {
      return NextResponse.json({ error: 'Deal not found' }, { status: 404 });
    }

    return NextResponse.json({
      success: true,
      deal,
    });
  } catch (error) {
    console.error('Error fetching deal:', error);
    return NextResponse.json(
      { error: 'Failed to fetch deal' },
      { status: 500 }
    );
  }
}

/**
 * PUT /api/crm/deals/[id]
 * Update a deal
 */
export async function PUT(
  request: NextRequest,
  { params }: { params: { id: string } }
) {
  try {
    const session = await getServerSession();
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const body = await request.json();

    // Check if deal exists
    const existingDeal = await prisma.deal.findUnique({
      where: { id: params.id },
    });

    if (!existingDeal) {
      return NextResponse.json({ error: 'Deal not found' }, { status: 404 });
    }

    // Prepare update data
    const updateData: any = {};
    const allowedFields = [
      'title', 'company', 'contactId', 'value', 'stage', 'probability',
      'expectedCloseDate', 'actualCloseDate', 'assignedToId', 'source',
      'priority', 'notes', 'lostReason', 'tags'
    ];

    let oldValue = existingDeal.value;
    let newValue = oldValue;
    let oldContactId = existingDeal.contactId;
    let newContactId = oldContactId;

    for (const field of allowedFields) {
      if (body[field] !== undefined) {
        if ((field === 'expectedCloseDate' || field === 'actualCloseDate') && body[field]) {
          updateData[field] = new Date(body[field]);
        } else {
          updateData[field] = body[field];
        }

        // Track value and contact changes for updating contact stats
        if (field === 'value') newValue = body[field];
        if (field === 'contactId') newContactId = body[field];
      }
    }

    // Handle deal stage changes
    if (body.stage) {
      if (body.stage === 'CLOSED_WON' && !body.actualCloseDate) {
        updateData.actualCloseDate = new Date();
      }
      if (body.stage === 'CLOSED_LOST' && !body.actualCloseDate) {
        updateData.actualCloseDate = new Date();
      }
    }

    // Update deal
    const deal = await prisma.deal.update({
      where: { id: params.id },
      data: updateData,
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

    // Update contact stats if value or contact changed
    if (oldValue !== newValue || oldContactId !== newContactId) {
      // Decrease old contact's values
      if (oldContactId) {
        await prisma.contact.update({
          where: { id: oldContactId },
          data: {
            activeDealsCount: { decrement: 1 },
            totalValue: { decrement: oldValue },
          },
        });
      }

      // Increase new contact's values
      if (newContactId) {
        await prisma.contact.update({
          where: { id: newContactId },
          data: {
            activeDealsCount: { increment: 1 },
            totalValue: { increment: newValue },
          },
        });
      }
    }

    return NextResponse.json({
      success: true,
      deal,
      message: 'Deal updated successfully',
    });
  } catch (error) {
    console.error('Error updating deal:', error);
    return NextResponse.json(
      { error: 'Failed to update deal' },
      { status: 500 }
    );
  }
}

/**
 * DELETE /api/crm/deals/[id]
 * Delete a deal
 */
export async function DELETE(
  request: NextRequest,
  { params }: { params: { id: string } }
) {
  try {
    const session = await getServerSession();
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    // Check if deal exists
    const existingDeal = await prisma.deal.findUnique({
      where: { id: params.id },
    });

    if (!existingDeal) {
      return NextResponse.json({ error: 'Deal not found' }, { status: 404 });
    }

    // Delete deal
    await prisma.deal.delete({
      where: { id: params.id },
    });

    // Update contact's active deals count and total value
    await prisma.contact.update({
      where: { id: existingDeal.contactId },
      data: {
        activeDealsCount: { decrement: 1 },
        totalValue: { decrement: existingDeal.value },
      },
    });

    return NextResponse.json({
      success: true,
      message: 'Deal deleted successfully',
    });
  } catch (error) {
    console.error('Error deleting deal:', error);
    return NextResponse.json(
      { error: 'Failed to delete deal' },
      { status: 500 }
    );
  }
}
