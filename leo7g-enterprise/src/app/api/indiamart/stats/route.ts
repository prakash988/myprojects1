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
    const startDate = searchParams.get('startDate');
    const endDate = searchParams.get('endDate');
    const period = searchParams.get('period') || '30'; // days

    // Calculate date range
    const end = endDate ? new Date(endDate) : new Date();
    const start = startDate ? new Date(startDate) : new Date(Date.now() - parseInt(period) * 24 * 60 * 60 * 1000);

    // Get lead statistics from database
    const [
      totalLeads,
      newLeads,
      convertedLeads,
      leadsBySource,
      leadsByPriority,
      leadsByStatus,
      recentLeads
    ] = await Promise.all([
      // Total leads in period
      prisma.lead.count({
        where: {
          createdAt: {
            gte: start,
            lte: end
          }
        }
      }),

      // New leads (status = NEW)
      prisma.lead.count({
        where: {
          status: 'NEW',
          createdAt: {
            gte: start,
            lte: end
          }
        }
      }),

      // Converted leads (status = CONVERTED or WON)
      prisma.lead.count({
        where: {
          status: {
            in: ['CONVERTED', 'WON']
          },
          createdAt: {
            gte: start,
            lte: end
          }
        }
      }),

      // Leads by source
      prisma.lead.groupBy({
        by: ['source'],
        _count: {
          source: true
        },
        where: {
          createdAt: {
            gte: start,
            lte: end
          }
        }
      }),

      // Leads by priority
      prisma.lead.groupBy({
        by: ['priority'],
        _count: {
          priority: true
        },
        where: {
          createdAt: {
            gte: start,
            lte: end
          }
        }
      }),

      // Leads by status
      prisma.lead.groupBy({
        by: ['status'],
        _count: {
          status: true
        },
        where: {
          createdAt: {
            gte: start,
            lte: end
          }
        }
      }),

      // Recent leads (last 10)
      prisma.lead.findMany({
        take: 10,
        orderBy: {
          createdAt: 'desc'
        },
        where: {
          createdAt: {
            gte: start,
            lte: end
          }
        },
        include: {
          assignedTo: {
            select: {
              name: true,
              email: true
            }
          }
        }
      })
    ]);

    // Calculate average lead value
    const avgValueResult = await prisma.lead.aggregate({
      _avg: {
        estimatedValue: true
      },
      where: {
        createdAt: {
          gte: start,
          lte: end
        }
      }
    });

    // Calculate conversion rate
    const conversionRate = totalLeads > 0 ? (convertedLeads / totalLeads) * 100 : 0;

    // Get daily lead count for chart
    const dailyLeads = await prisma.$queryRaw`
      SELECT 
        DATE(createdAt) as date,
        COUNT(*) as count
      FROM Lead 
      WHERE createdAt >= ${start} AND createdAt <= ${end}
      GROUP BY DATE(createdAt)
      ORDER BY date
    ` as Array<{ date: Date; count: bigint }>;

    // Format response
    const statistics = {
      summary: {
        totalLeads,
        newLeads,
        convertedLeads,
        conversionRate: Math.round(conversionRate * 100) / 100,
        averageValue: Math.round(avgValueResult._avg.estimatedValue || 0),
        period: {
          startDate: start.toISOString(),
          endDate: end.toISOString(),
          days: Math.ceil((end.getTime() - start.getTime()) / (1000 * 60 * 60 * 24))
        }
      },
      
      distribution: {
        bySource: leadsBySource.map((item: any) => ({
          source: item.source,
          count: item._count.source,
          percentage: Math.round((item._count.source / totalLeads) * 100)
        })),
        
        byPriority: leadsByPriority.map((item: any) => ({
          priority: item.priority,
          count: item._count.priority,
          percentage: Math.round((item._count.priority / totalLeads) * 100)
        })),
        
        byStatus: leadsByStatus.map((item: any) => ({
          status: item.status,
          count: item._count.status,
          percentage: Math.round((item._count.status / totalLeads) * 100)
        }))
      },

      trends: {
        daily: dailyLeads.map(item => ({
          date: item.date.toISOString().split('T')[0],
          count: Number(item.count)
        }))
      },

      recentLeads: recentLeads.map((lead: any) => ({
        id: lead.id,
        name: lead.name,
        company: lead.company,
        source: lead.source,
        priority: lead.priority,
        status: lead.status,
        estimatedValue: lead.estimatedValue,
        createdAt: lead.createdAt,
        assignedTo: lead.assignedTo?.name
      }))
    };

    return NextResponse.json({
      success: true,
      message: 'Statistics retrieved successfully',
      data: statistics
    });

  } catch (error) {
    console.error('IndiaMART statistics error:', error);
    return NextResponse.json(
      { 
        success: false, 
        error: error instanceof Error ? error.message : 'Failed to get statistics' 
      },
      { status: 500 }
    );
  }
}