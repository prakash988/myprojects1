import NotificationService, { NotificationData, NotificationRecipient } from './notifications';

// Helper functions for common notification scenarios

export class NotificationHelper {
  // Send ticket created notification
  static async sendTicketCreatedNotification(ticket: any, customer: any) {
    const template = NotificationService.getTemplate('ticket-created');
    if (!template) return false;

    const recipient: NotificationRecipient = {
      id: customer.id,
      name: customer.name,
      email: customer.email,
      phone: customer.phone,
      role: 'CUSTOMER',
      preferences: {
        email: customer.emailNotifications ?? true,
        sms: customer.smsNotifications ?? true,
        push: false
      }
    };

    const variables = {
      customerName: customer.name,
      ticketNumber: ticket.ticketNumber,
      ticketTitle: ticket.title,
      priority: ticket.priority,
      priorityColor: this.getPriorityColor(ticket.priority),
      category: ticket.category,
      description: ticket.description,
      createdAt: new Date(ticket.createdAt).toLocaleString(),
      ticketUrl: ${process.env.NEXTAUTH_URL}/support?ticket=,
      shortUrl: ${process.env.NEXTAUTH_URL}/t/
    };

    const notificationData: NotificationData = {
      template,
      recipient,
      variables,
      priority: 'MEDIUM'
    };

    return await NotificationService.sendNotification(notificationData);
  }

  // Send ticket updated notification
  static async sendTicketUpdatedNotification(ticket: any, customer: any, updateDetails: any) {
    const template = NotificationService.getTemplate('ticket-updated');
    if (!template) return false;

    const recipient: NotificationRecipient = {
      id: customer.id,
      name: customer.name,
      email: customer.email,
      phone: customer.phone,
      role: 'CUSTOMER',
      preferences: {
        email: customer.emailNotifications ?? true,
        sms: customer.smsNotifications ?? true,
        push: false
      }
    };

    const variables = {
      customerName: customer.name,
      ticketNumber: ticket.ticketNumber,
      status: ticket.status.replace('_', ' '),
      statusColor: this.getStatusColor(ticket.status),
      updatedBy: updateDetails.updatedBy || 'Support Team',
      updatedAt: new Date().toLocaleString(),
      hasMessage: updateDetails.message ? 'true' : 'false',
      message: updateDetails.message || '',
      ticketUrl: ${process.env.NEXTAUTH_URL}/support?ticket=,
      shortUrl: ${process.env.NEXTAUTH_URL}/t/
    };

    const notificationData: NotificationData = {
      template,
      recipient,
      variables,
      priority: 'MEDIUM'
    };

    return await NotificationService.sendNotification(notificationData);
  }

  // Send ticket resolved notification
  static async sendTicketResolvedNotification(ticket: any, customer: any, resolution: any) {
    const template = NotificationService.getTemplate('ticket-resolved');
    if (!template) return false;

    const recipient: NotificationRecipient = {
      id: customer.id,
      name: customer.name,
      email: customer.email,
      phone: customer.phone,
      role: 'CUSTOMER',
      preferences: {
        email: customer.emailNotifications ?? true,
        sms: customer.smsNotifications ?? true,
        push: false
      }
    };

    const resolutionTime = this.calculateResolutionTime(ticket.createdAt, ticket.updatedAt);

    const variables = {
      customerName: customer.name,
      ticketNumber: ticket.ticketNumber,
      resolvedBy: resolution.resolvedBy || 'Support Team',
      resolutionTime,
      resolvedAt: new Date().toLocaleString(),
      hasResolutionNote: resolution.note ? 'true' : 'false',
      resolutionNote: resolution.note || '',
      feedbackUrl: ${process.env.NEXTAUTH_URL}/feedback?ticket=,
      ticketUrl: ${process.env.NEXTAUTH_URL}/support?ticket=
    };

    const notificationData: NotificationData = {
      template,
      recipient,
      variables,
      priority: 'MEDIUM'
    };

    return await NotificationService.sendNotification(notificationData);
  }

  // Send order confirmation notification
  static async sendOrderConfirmationNotification(order: any, customer: any) {
    const template = NotificationService.getTemplate('order-confirmed');
    if (!template) return false;

    const recipient: NotificationRecipient = {
      id: customer.id,
      name: customer.name,
      email: customer.email,
      phone: customer.phone,
      role: 'CUSTOMER',
      preferences: {
        email: customer.emailNotifications ?? true,
        sms: customer.smsNotifications ?? true,
        push: false
      }
    };

    const estimatedDelivery = new Date();
    estimatedDelivery.setDate(estimatedDelivery.getDate() + 7); // 7 days from now

    const variables = {
      customerName: customer.name,
      orderNumber: order.orderNumber,
      orderDate: new Date(order.createdAt).toLocaleDateString(),
      totalAmount: order.totalAmount.toLocaleString(),
      paymentStatus: order.paymentStatus,
      estimatedDelivery: estimatedDelivery.toLocaleDateString(),
      orderUrl: ${process.env.NEXTAUTH_URL}/orders/,
      shortUrl: ${process.env.NEXTAUTH_URL}/o/
    };

    const notificationData: NotificationData = {
      template,
      recipient,
      variables,
      priority: 'HIGH'
    };

    return await NotificationService.sendNotification(notificationData);
  }

  // Send welcome email
  static async sendWelcomeEmail(customer: any) {
    const template = NotificationService.getTemplate('welcome-email');
    if (!template) return false;

    const recipient: NotificationRecipient = {
      id: customer.id,
      name: customer.name,
      email: customer.email,
      phone: customer.phone,
      role: 'CUSTOMER',
      preferences: {
        email: true, // Always send welcome email
        sms: customer.smsNotifications ?? false,
        push: false
      }
    };

    const variables = {
      customerName: customer.name,
      shopUrl: ${process.env.NEXTAUTH_URL}/shop,
      supportUrl: ${process.env.NEXTAUTH_URL}/support,
      websiteUrl: process.env.NEXTAUTH_URL || 'https://leo7g.com',
      shortUrl: ${process.env.NEXTAUTH_URL}/shop
    };

    const notificationData: NotificationData = {
      template,
      recipient,
      variables,
      priority: 'LOW'
    };

    return await NotificationService.sendNotification(notificationData);
  }

  // Utility functions
  private static getPriorityColor(priority: string): string {
    switch (priority.toLowerCase()) {
      case 'urgent': return '#dc3545';
      case 'high': return '#fd7e14';
      case 'medium': return '#ffc107';
      case 'low': return '#28a745';
      default: return '#6c757d';
    }
  }

  private static getStatusColor(status: string): string {
    switch (status.toLowerCase()) {
      case 'open': return '#007bff';
      case 'in_progress': return '#ffc107';
      case 'pending_customer': return '#6f42c1';
      case 'resolved': return '#28a745';
      case 'closed': return '#6c757d';
      default: return '#6c757d';
    }
  }

  private static calculateResolutionTime(createdAt: string, resolvedAt: string): string {
    const created = new Date(createdAt);
    const resolved = new Date(resolvedAt);
    const diffMs = resolved.getTime() - created.getTime();
    
    const diffHours = Math.floor(diffMs / (1000 * 60 * 60));
    const diffDays = Math.floor(diffHours / 24);
    
    if (diffDays > 0) {
      return ${diffDays} days,  hours;
    } else {
      return ${diffHours} hours;
    }
  }

  // Send notification to multiple recipients
  static async sendBulkNotifications(templateId: string, recipients: any[], variables: Record<string, string>) {
    const template = NotificationService.getTemplate(templateId);
    if (!template) return [];

    const notifications: NotificationData[] = recipients.map(recipient => ({
      template,
      recipient: {
        id: recipient.id,
        name: recipient.name,
        email: recipient.email,
        phone: recipient.phone,
        role: recipient.role || 'CUSTOMER',
        preferences: {
          email: recipient.emailNotifications ?? true,
          sms: recipient.smsNotifications ?? true,
          push: false
        }
      },
      variables: {
        ...variables,
        customerName: recipient.name,
        email: recipient.email,
        phone: recipient.phone
      },
      priority: 'MEDIUM'
    }));

    return await NotificationService.sendBulkNotifications(notifications);
  }

  // Send test notification
  static async sendTestNotification(templateId: string, email: string, phone?: string) {
    const template = NotificationService.getTemplate(templateId);
    if (!template) return false;

    const testRecipient: NotificationRecipient = {
      id: 'test-user',
      name: 'Test User',
      email,
      phone,
      role: 'CUSTOMER',
      preferences: {
        email: true,
        sms: !!phone,
        push: false
      }
    };

    const testVariables: Record<string, string> = {
      customerName: 'Test User',
      ticketNumber: 'TEST-001',
      ticketTitle: 'Test Support Ticket',
      priority: 'MEDIUM',
      priorityColor: '#ffc107',
      category: 'TECHNICAL',
      description: 'This is a test notification to verify email and SMS delivery.',
      createdAt: new Date().toLocaleString(),
      ticketUrl: ${process.env.NEXTAUTH_URL}/support,
      shortUrl: ${process.env.NEXTAUTH_URL}/support,
      orderNumber: 'TEST-ORDER-001',
      orderDate: new Date().toLocaleDateString(),
      totalAmount: '25,000',
      paymentStatus: 'Completed',
      estimatedDelivery: new Date(Date.now() + 7 * 24 * 60 * 60 * 1000).toLocaleDateString(),
      orderUrl: ${process.env.NEXTAUTH_URL}/orders,
      shopUrl: ${process.env.NEXTAUTH_URL}/shop,
      supportUrl: ${process.env.NEXTAUTH_URL}/support,
      websiteUrl: process.env.NEXTAUTH_URL || 'https://leo7g.com'
    };

    const notificationData: NotificationData = {
      template,
      recipient: testRecipient,
      variables: testVariables,
      priority: 'MEDIUM'
    };

    return await NotificationService.sendNotification(notificationData);
  }
}

export default NotificationHelper;
