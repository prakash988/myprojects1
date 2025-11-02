import nodemailer from 'nodemailer';
import twilio from 'twilio';

// Email Configuration
const emailTransporter = nodemailer.createTransporter({
  host: process.env.SMTP_HOST || 'smtp.gmail.com',
  port: parseInt(process.env.SMTP_PORT || '587'),
  secure: false,
  auth: {
    user: process.env.SMTP_USER,
    pass: process.env.SMTP_PASS,
  },
});

// SMS Configuration (Twilio)
const twilioClient = twilio(
  process.env.TWILIO_ACCOUNT_SID,
  process.env.TWILIO_AUTH_TOKEN
);

export interface NotificationTemplate {
  id: string;
  name: string;
  subject?: string;
  emailTemplate: string;
  smsTemplate: string;
  variables: string[];
}

export interface NotificationRecipient {
  id: string;
  name: string;
  email?: string;
  phone?: string;
  role: 'CUSTOMER' | 'SUPPORT' | 'ADMIN' | 'CEO' | 'EMPLOYEE';
  preferences: {
    email: boolean;
    sms: boolean;
    push: boolean;
  };
}

export interface NotificationData {
  template: NotificationTemplate;
  recipient: NotificationRecipient;
  variables: Record<string, string>;
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  scheduledAt?: Date;
}

class NotificationService {
  private static emailTemplates: Record<string, NotificationTemplate> = {
    'ticket-created': {
      id: 'ticket-created',
      name: 'Support Ticket Created',
      subject: 'Support Ticket Created - #{ticketNumber}',
      emailTemplate: '<div>Ticket {ticketNumber} created for {customerName}</div>',
      smsTemplate: 'LEO7G: Your support ticket #{ticketNumber} has been created.',
      variables: ['customerName', 'ticketNumber']
    }
  };

  static async sendEmail(data: NotificationData): Promise<boolean> {
    try {
      if (!data.recipient.email || !data.recipient.preferences.email) {
        return false;
      }

      const template = data.template;
      let subject = template.subject || '';
      let html = template.emailTemplate;

      for (const [key, value] of Object.entries(data.variables)) {
        const regex = new RegExp(`{${key}}`, 'g');
        subject = subject.replace(regex, String(value));
        html = html.replace(regex, String(value));
      }

      const mailOptions = {
        from: `"LEO7G Enterprise" <${process.env.SMTP_USER}>`,
        to: data.recipient.email,
        subject,
        html,
      };

      await emailTransporter.sendMail(mailOptions);
      return true;
    } catch (error) {
      console.error('Email sending failed:', error);
      return false;
    }
  }

  static async sendSMS(data: NotificationData): Promise<boolean> {
    try {
      if (!data.recipient.phone || !data.recipient.preferences.sms) {
        return false;
      }

      const template = data.template;
      let message = template.smsTemplate;

      for (const [key, value] of Object.entries(data.variables)) {
        const regex = new RegExp(`{${key}}`, 'g');
        message = message.replace(regex, String(value));
      }

      if (process.env.TWILIO_ACCOUNT_SID && process.env.TWILIO_AUTH_TOKEN) {
        await twilioClient.messages.create({
          body: message,
          from: process.env.TWILIO_PHONE_NUMBER,
          to: data.recipient.phone,
        });
        return true;
      }

      return false;
    } catch (error) {
      console.error('SMS sending failed:', error);
      return false;
    }
  }

  static async sendNotification(data: NotificationData): Promise<{ email: boolean; sms: boolean }> {
    const results = {
      email: false,
      sms: false
    };

    try {
      if (data.recipient.preferences.email) {
        results.email = await this.sendEmail(data);
      }

      if (data.recipient.preferences.sms) {
        results.sms = await this.sendSMS(data);
      }

      return results;
    } catch (error) {
      console.error('Notification sending failed:', error);
      return results;
    }
  }

  static getTemplate(templateId: string): NotificationTemplate | null {
    return this.emailTemplates[templateId] || null;
  }

  static getAllTemplates(): NotificationTemplate[] {
    return Object.values(this.emailTemplates);
  }
}

export default NotificationService;
