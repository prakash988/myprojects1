import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { prisma } from '@/lib/prisma';

/**
 * PUT /api/crm/deals/[id]/stage
 * Update only the stage of a deal (for Kanban drag-drop)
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
    const { stage } = body;

    if (!stage) {
      return NextResponse.json(
        { error: 'Missing required field: stage' },
        { status: 400 }
      );
    }

    // Validate stage value
    const validStages = ['QUALIFICATION', 'PROPOSAL', 'NEGOTIATION', 'CLOSED_WON', 'CLOSED_LOST'];
    if (!validStages.includes(stage)) {
      return NextResponse.json(
        { error: `Invalid stage. Must be one of: ${validStages.join(', ')}` },
        { status: 400 }
      );
    }

    // Check if deal exists
    const existingDeal = await prisma.deal.findUnique({
      where: { id: params.id },
    });

    if (!existingDeal) {
      return NextResponse.json({ error: 'Deal not found' }, { status: 404 });
    }

    // Prepare update data
    const updateData: any = { stage };

    // Auto-set actualCloseDate when moving to closed stages
    if ((stage === 'CLOSED_WON' || stage === 'CLOSED_LOST') && !existingDeal.actualCloseDate) {
      updateData.actualCloseDate = new Date();
    }

    // Update probability based on stage
    if (stage === 'QUALIFICATION') updateData.probability = 25;
    else if (stage === 'PROPOSAL') updateData.probability = 50;
    else if (stage === 'NEGOTIATION') updateData.probability = 75;
    else if (stage === 'CLOSED_WON') updateData.probability = 100;
    else if (stage === 'CLOSED_LOST') updateData.probability = 0;

    // Update deal
    const deal = await prisma.deal.update({
      where: { id: params.id },
      data: updateData,
      include: {
        contact: {
          select: {
            id: true,
            name: true,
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

    return NextResponse.json({
      success: true,
      deal,
      message: `Deal moved to ${stage}`,
    });
  } catch (error) {
    console.error('Error updating deal stage:', error);
    return NextResponse.json(
      { error: 'Failed to update deal stage' },
      { status: 500 }
    );
  }
}
