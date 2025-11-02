import { NextRequest, NextResponse } from 'next/server';
import { getServerSession } from 'next-auth';
import { authOptions } from '@/app/api/auth/[...nextauth]/route';
import NotificationService, { NotificationData } from '@/lib/notifications';

export async function POST(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    // Only allow admin and support roles to send notifications
    if (!['ADMIN', 'CEO', 'SUPPORT'].includes(session.user.role)) {
      return NextResponse.json({ error: 'Forbidden' }, { status: 403 });
    }

    const body = await request.json();
    const { templateId, recipientId, variables, priority = 'MEDIUM', scheduledAt } = body;

    if (!templateId || !recipientId || !variables) {
      return NextResponse.json(
        { error: 'Missing required fields: templateId, recipientId, variables' },
        { status: 400 }
      );
    }

    // Get template
    const template = NotificationService.getTemplate(templateId);
    if (!template) {
      return NextResponse.json({ error: 'Template not found' }, { status: 404 });
    }

    // In a real implementation, you would fetch recipient from database
    // For now, we'll create a mock recipient
    const recipient = {
      id: recipientId,
      name: variables.customerName || 'Customer',
      email: variables.email || 'customer@example.com',
      phone: variables.phone || '+911234567890',
      role: 'CUSTOMER' as const,
      preferences: {
        email: true,
        sms: true,
        push: false
      }
    };

    const notificationData: NotificationData = {
      template,
      recipient,
      variables,
      priority,
      scheduledAt: scheduledAt ? new Date(scheduledAt) : undefined
    };

    // Send notification
    const result = await NotificationService.sendNotification(notificationData);

    return NextResponse.json({
      success: true,
      templateId,
      recipientId,
      results: result,
      message: 'Notification sent successfully'
    });

  } catch (error) {
    console.error('Notification API error:', error);
    return NextResponse.json(
      { error: 'Internal server error' },
      { status: 500 }
    );
  }
}

// Get available notification templates
export async function GET(request: NextRequest) {
  try {
    const session = await getServerSession(authOptions);
    
    if (!session) {
      return NextResponse.json({ error: 'Unauthorized' }, { status: 401 });
    }

    const templates = NotificationService.getAllTemplates();

    return NextResponse.json({
      templates: templates.map(template => ({
        id: template.id,
        name: template.name,
        subject: template.subject,
        variables: template.variables
      }))
    });

  } catch (error) {
    console.error('Templates API error:', error);
    return NextResponse.json(
      { error: 'Internal server error' },
      { status: 500 }
    );
  }
}
