import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/lib/auth';
import IndiaMartService from '@/lib/indiamart';
import { prisma } from '@/lib/prisma';

export async function GET(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    
    if (!session || !['ADMIN', 'CEO', 'EMPLOYEE'].includes(session.user.role)) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const { searchParams } = new URL(request.url);
    const startTime = searchParams.get('startTime');
    const endTime = searchParams.get('endTime');
    const limit = parseInt(searchParams.get('limit') || '100');

    const indiaMartService = new IndiaMartService();
    
    const result = await indiaMartService.fetchLeads({
      startTime: startTime || undefined,
      endTime: endTime || undefined,
      limit
    });

    if (!result.success) {
      return NextResponse.json(
        { success: false, error: result.error },
        { status: 400 }
      );
    }

    // Process and save leads to database
    const leads = result.data?.Response || [];
    const processedLeads = [];

    for (const leadData of leads) {
      try {
        const processedLead = indiaMartService.processLeadData(leadData);
        
        // Check if lead already exists
        const existingLead = await prisma.lead.findUnique({
          where: { indiaMartId: processedLead.id }
        });

        if (!existingLead) {
          // Create new lead
          const newLead = await prisma.lead.create({
            data: {
              indiaMartId: processedLead.id,
              name: processedLead.name,
              contact: processedLead.contact,
              email: processedLead.email,
              phone: processedLead.phone,
              alternatePhone: processedLead.alternatePhone,
              company: processedLead.company,
              address: processedLead.address,
              city: processedLead.city,
              state: processedLead.state,
              pincode: processedLead.pincode,
              country: processedLead.country,
              productInquiry: processedLead.productInquiry,
              message: processedLead.message,
              queryType: processedLead.queryType,
              queryTime: processedLead.queryTime,
              source: processedLead.source,
              status: processedLead.status,
              priority: processedLead.priority,
              estimatedValue: processedLead.estimatedValue,
              assignedToId: session.user.id // Assign to current user
            }
          });

          // Create follow-up tasks
          await indiaMartService.createFollowUpTasks(
            newLead.id, 
            processedLead.priority as 'HIGH' | 'MEDIUM' | 'LOW'
          );

          processedLeads.push(newLead);
        } else {
          // Update existing lead if needed
          const updatedLead = await prisma.lead.update({
            where: { id: existingLead.id },
            data: {
              status: processedLead.status,
              priority: processedLead.priority,
              estimatedValue: processedLead.estimatedValue,
              updatedAt: new Date()
            }
          });
          processedLeads.push(updatedLead);
        }

      } catch (error) {
        console.error('Error processing lead:', error);
      }
    }

    return NextResponse.json({
      success: true,
      message: `Processed ${processedLeads.length} leads`,
      data: {
        totalFetched: leads.length,
        processed: processedLeads.length,
        leads: processedLeads
      }
    });

  } catch (error) {
    console.error('IndiaMART API error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to fetch leads' 
      },
      { status: 500 }
    );
  }
}

export async function POST(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    
    if (!session || !['ADMIN', 'CEO'].includes(session.user.role)) {
      return NextResponse.json(
        { success: false, error: 'Unauthorized' },
        { status: 401 }
      );
    }

    const body = await request.json();
    const { action, leadId, data } = body;

    const indiaMartService = new IndiaMartService();

    switch (action) {
      case 'sync':
        // Manual sync trigger
        const syncResult = await indiaMartService.fetchLeads({
          limit: data?.limit || 100
        });
        
        if (!syncResult.success) {
          return NextResponse.json(
            { success: false, error: syncResult.error },
            { status: 400 }
          );
        }

        const syncStats = await indiaMartService.syncLeadsToDatabase(
          syncResult.data?.Response || []
        );

        return NextResponse.json({
          success: true,
          message: 'Sync completed',
          data: syncStats
        });

      case 'update_lead_status':
        // Update lead status
        if (!leadId || !data?.status) {
          return NextResponse.json(
            { success: false, error: 'Lead ID and status required' },
            { status: 400 }
          );
        }

        const updatedLead = await prisma.lead.update({
          where: { id: leadId },
          data: {
            status: data.status,
            updatedAt: new Date(),
            ...(data.notes && { notes: data.notes })
          }
        });

        return NextResponse.json({
          success: true,
          message: 'Lead status updated',
          data: updatedLead
        });

      case 'assign_lead':
        // Assign lead to employee
        if (!leadId || !data?.employeeId) {
          return NextResponse.json(
            { success: false, error: 'Lead ID and employee ID required' },
            { status: 400 }
          );
        }

        const assignedLead = await prisma.lead.update({
          where: { id: leadId },
          data: {
            assignedToId: data.employeeId,
            status: 'ASSIGNED',
            updatedAt: new Date()
          }
        });

        return NextResponse.json({
          success: true,
          message: 'Lead assigned successfully',
          data: assignedLead
        });

      default:
        return NextResponse.json(
          { success: false, error: 'Invalid action' },
          { status: 400 }
        );
    }

  } catch (error) {
    console.error('IndiaMART API POST error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to process request' 
      },
      { status: 500 }
    );
  }
}