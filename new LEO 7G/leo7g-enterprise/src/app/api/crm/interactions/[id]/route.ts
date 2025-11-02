import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { prisma } from '@/lib/prisma';

/**
 * GET /api/crm/interactions/[id]
 * Fetch a single interaction by ID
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

    const interaction = await prisma.interaction.findUnique({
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
        deal: {
          select: {
            id: true,
            title: true,
            company: true,
            value: true,
            stage: true,
            probability: true,
          },
        },
        user: {
          select: {
            id: true,
            name: true,
            email: true,
            image: true,
            phone: true,
          },
        },
      },
    });

    if (!interaction) {
      return NextResponse.json({ error: 'Interaction not found' }, { status: 404 });
    }

    return NextResponse.json({
      success: true,
      interaction,
    });
  } catch (error) {
    console.error('Error fetching interaction:', error);
    return NextResponse.json(
      { error: 'Failed to fetch interaction' },
      { status: 500 }
    );
  }
}

/**
 * PUT /api/crm/interactions/[id]
 * Update an interaction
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

    // Check if interaction exists
    const existingInteraction = await prisma.interaction.findUnique({
      where: { id: params.id },
    });

    if (!existingInteraction) {
      return NextResponse.json({ error: 'Interaction not found' }, { status: 404 });
    }

    // Prepare update data
    const updateData: any = {};
    const allowedFields = [
      'type', 'title', 'description', 'contactId', 'dealId', 'company',
      'timestamp', 'status', 'duration', 'outcome', 'nextSteps',
      'attachments', 'tags'
    ];

    for (const field of allowedFields) {
      if (body[field] !== undefined) {
        if (field === 'timestamp' && body[field]) {
          updateData[field] = new Date(body[field]);
        } else {
          updateData[field] = body[field];
        }
      }
    }

    // Update interaction
    const interaction = await prisma.interaction.update({
      where: { id: params.id },
      data: updateData,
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

    return NextResponse.json({
      success: true,
      interaction,
      message: 'Interaction updated successfully',
    });
  } catch (error) {
    console.error('Error updating interaction:', error);
    return NextResponse.json(
      { error: 'Failed to update interaction' },
      { status: 500 }
    );
  }
}

/**
 * DELETE /api/crm/interactions/[id]
 * Delete an interaction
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

    // Check if interaction exists
    const existingInteraction = await prisma.interaction.findUnique({
      where: { id: params.id },
    });

    if (!existingInteraction) {
      return NextResponse.json({ error: 'Interaction not found' }, { status: 404 });
    }

    // Delete interaction
    await prisma.interaction.delete({
      where: { id: params.id },
    });

    return NextResponse.json({
      success: true,
      message: 'Interaction deleted successfully',
    });
  } catch (error) {
    console.error('Error deleting interaction:', error);
    return NextResponse.json(
      { error: 'Failed to delete interaction' },
      { status: 500 }
    );
  }
}
