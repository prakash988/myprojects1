// Support Ticket Management Service
// Handles ticket creation, assignment, status updates, and communication

export interface SupportTicket {
  id: string;
  ticketNumber: string;
  title: string;
  description: string;
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  status: 'OPEN' | 'IN_PROGRESS' | 'PENDING_CUSTOMER' | 'RESOLVED' | 'CLOSED';
  category: 'TECHNICAL' | 'BILLING' | 'PRODUCT' | 'SHIPPING' | 'GENERAL';
  customerId: string;
  assignedToId?: string;
  createdAt: Date;
  updatedAt: Date;
  resolvedAt?: Date;
  firstResponseAt?: Date;
  tags: string[];
  attachments: string[];
}

export interface TicketMessage {
  id: string;
  ticketId: string;
  senderId: string;
  senderType: 'CUSTOMER' | 'SUPPORT' | 'SYSTEM';
  message: string;
  attachments: string[];
  isInternal: boolean;
  createdAt: Date;
}

export interface SupportAgent {
  id: string;
  name: string;
  email: string;
  role: 'SUPPORT' | 'SENIOR_SUPPORT' | 'SUPPORT_MANAGER';
  isOnline: boolean;
  activeTickets: number;
  maxTickets: number;
  specialties: string[];
}

class SupportService {
  /**
   * Generate unique ticket number
   */
  generateTicketNumber(): string {
    const prefix = 'LEO';
    const timestamp = Date.now().toString().slice(-6);
    const random = Math.floor(Math.random() * 1000).toString().padStart(3, '0');
    return `${prefix}-${timestamp}-${random}`;
  }

  /**
   * Create new support ticket
   */
  async createTicket(data: {
    title: string;
    description: string;
    category: SupportTicket['category'];
    priority?: SupportTicket['priority'];
    customerId: string;
    attachments?: string[];
    tags?: string[];
  }): Promise<SupportTicket> {
    const ticket: SupportTicket = {
      id: crypto.randomUUID(),
      ticketNumber: this.generateTicketNumber(),
      title: data.title,
      description: data.description,
      priority: data.priority || this.calculatePriority(data.description, data.category),
      status: 'OPEN',
      category: data.category,
      customerId: data.customerId,
      createdAt: new Date(),
      updatedAt: new Date(),
      tags: data.tags || [],
      attachments: data.attachments || []
    };

    // Auto-assign to available agent
    const assignedAgent = await this.findBestAgent(ticket.category, ticket.priority);
    if (assignedAgent) {
      ticket.assignedToId = assignedAgent.id;
      ticket.status = 'IN_PROGRESS';
    }

    return ticket;
  }

  /**
   * Calculate ticket priority based on content analysis
   */
  private calculatePriority(description: string, category: SupportTicket['category']): SupportTicket['priority'] {
    const urgentKeywords = [
      'urgent', 'emergency', 'critical', 'broken', 'not working', 
      'failed', 'error', 'crashed', 'down', 'stuck'
    ];
    
    const highKeywords = [
      'important', 'asap', 'soon', 'quick', 'fast', 
      'problem', 'issue', 'trouble', 'help'
    ];

    const descLower = description.toLowerCase();
    
    // Check for urgent keywords
    if (urgentKeywords.some(keyword => descLower.includes(keyword))) {
      return 'URGENT';
    }
    
    // Check for high priority keywords
    if (highKeywords.some(keyword => descLower.includes(keyword))) {
      return 'HIGH';
    }
    
    // Category-based priority
    if (category === 'TECHNICAL' || category === 'BILLING') {
      return 'MEDIUM';
    }
    
    return 'LOW';
  }

  /**
   * Find best available agent for ticket assignment
   */
  private async findBestAgent(
    category: SupportTicket['category'], 
    priority: SupportTicket['priority']
  ): Promise<SupportAgent | null> {
    // This would typically query your database
    // Mock implementation for now
    const agents: SupportAgent[] = [
      {
        id: '1',
        name: 'Rahul Kumar',
        email: 'rahul@leo7g.com',
        role: 'SUPPORT',
        isOnline: true,
        activeTickets: 3,
        maxTickets: 8,
        specialties: ['TECHNICAL', 'PRODUCT']
      },
      {
        id: '2',
        name: 'Priya Sharma',
        email: 'priya@leo7g.com',
        role: 'SENIOR_SUPPORT',
        isOnline: true,
        activeTickets: 5,
        maxTickets: 10,
        specialties: ['BILLING', 'SHIPPING']
      }
    ];

    // Filter available agents
    const availableAgents = agents.filter(agent => 
      agent.isOnline && 
      agent.activeTickets < agent.maxTickets &&
      (agent.specialties.includes(category) || agent.role === 'SENIOR_SUPPORT')
    );

    if (availableAgents.length === 0) return null;

    // Sort by priority handling capability and current load
    return availableAgents.sort((a, b) => {
      // Prioritize senior support for urgent tickets
      if (priority === 'URGENT') {
        if (a.role === 'SENIOR_SUPPORT' && b.role !== 'SENIOR_SUPPORT') return -1;
        if (b.role === 'SENIOR_SUPPORT' && a.role !== 'SENIOR_SUPPORT') return 1;
      }
      
      // Then by current load (fewer active tickets first)
      return a.activeTickets - b.activeTickets;
    })[0];
  }

  /**
   * Update ticket status
   */
  async updateTicketStatus(
    ticketId: string, 
    status: SupportTicket['status'], 
    assignedToId?: string
  ): Promise<SupportTicket> {
    // This would update in database
    const updates: Partial<SupportTicket> = {
      status,
      updatedAt: new Date()
    };

    if (assignedToId) {
      updates.assignedToId = assignedToId;
    }

    if (status === 'RESOLVED' || status === 'CLOSED') {
      updates.resolvedAt = new Date();
    }

    // Mock return - in real implementation, would return updated ticket from DB
    return {} as SupportTicket;
  }

  /**
   * Add message to ticket
   */
  async addTicketMessage(data: {
    ticketId: string;
    senderId: string;
    senderType: TicketMessage['senderType'];
    message: string;
    attachments?: string[];
    isInternal?: boolean;
  }): Promise<TicketMessage> {
    const message: TicketMessage = {
      id: crypto.randomUUID(),
      ticketId: data.ticketId,
      senderId: data.senderId,
      senderType: data.senderType,
      message: data.message,
      attachments: data.attachments || [],
      isInternal: data.isInternal || false,
      createdAt: new Date()
    };

    // Update ticket's first response time if this is first support response
    if (data.senderType === 'SUPPORT') {
      // Check if this is first response and update firstResponseAt
    }

    return message;
  }

  /**
   * Get ticket statistics
   */
  async getTicketStats(agentId?: string): Promise<{
    total: number;
    open: number;
    inProgress: number;
    resolved: number;
    avgResponseTime: number;
    avgResolutionTime: number;
    satisfactionScore: number;
  }> {
    // Mock data - would calculate from database
    return {
      total: 156,
      open: 23,
      inProgress: 18,
      resolved: 115,
      avgResponseTime: 4.2, // hours
      avgResolutionTime: 24.5, // hours
      satisfactionScore: 4.6 // out of 5
    };
  }

  /**
   * Search tickets with filters
   */
  async searchTickets(filters: {
    status?: SupportTicket['status'][];
    priority?: SupportTicket['priority'][];
    category?: SupportTicket['category'][];
    assignedToId?: string;
    customerId?: string;
    dateRange?: { start: Date; end: Date };
    searchText?: string;
    limit?: number;
    offset?: number;
  }): Promise<{
    tickets: SupportTicket[];
    total: number;
  }> {
    // Mock implementation - would query database with filters
    return {
      tickets: [],
      total: 0
    };
  }

  /**
   * Auto-categorize ticket based on content
   */
  categorizeTicket(title: string, description: string): SupportTicket['category'] {
    const content = `${title} ${description}`.toLowerCase();
    
    const patterns = {
      TECHNICAL: ['error', 'bug', 'not working', 'crash', 'issue', 'problem', 'broken'],
      BILLING: ['payment', 'invoice', 'charge', 'refund', 'billing', 'amount', 'price'],
      PRODUCT: ['machine', 'specification', 'feature', 'quality', 'model', 'variant'],
      SHIPPING: ['delivery', 'shipping', 'order', 'tracking', 'dispatch', 'courier'],
    };

    for (const [category, keywords] of Object.entries(patterns)) {
      if (keywords.some(keyword => content.includes(keyword))) {
        return category as SupportTicket['category'];
      }
    }

    return 'GENERAL';
  }

  /**
   * Generate ticket escalation rules
   */
  shouldEscalateTicket(ticket: SupportTicket): {
    shouldEscalate: boolean;
    reason: string;
    suggestedAction: string;
  } {
    const now = new Date();
    const createdHoursAgo = (now.getTime() - ticket.createdAt.getTime()) / (1000 * 60 * 60);
    
    // Escalation rules
    if (ticket.priority === 'URGENT' && createdHoursAgo > 1 && ticket.status === 'OPEN') {
      return {
        shouldEscalate: true,
        reason: 'Urgent ticket not responded to within 1 hour',
        suggestedAction: 'Assign to senior support immediately'
      };
    }
    
    if (ticket.priority === 'HIGH' && createdHoursAgo > 4 && ticket.status === 'OPEN') {
      return {
        shouldEscalate: true,
        reason: 'High priority ticket not responded to within 4 hours',
        suggestedAction: 'Assign to available senior support'
      };
    }
    
    if (createdHoursAgo > 24 && ticket.status === 'IN_PROGRESS') {
      return {
        shouldEscalate: true,
        reason: 'Ticket in progress for more than 24 hours',
        suggestedAction: 'Review with support manager'
      };
    }
    
    return {
      shouldEscalate: false,
      reason: '',
      suggestedAction: ''
    };
  }
}

export default SupportService;