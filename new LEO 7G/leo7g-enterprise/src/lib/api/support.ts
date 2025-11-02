/**
 * Support API Service Layer
 * All support and live chat related API calls
 */

export interface SupportTicket {
  id: string;
  subject: string;
  description: string;
  status: 'OPEN' | 'IN_PROGRESS' | 'RESOLVED' | 'CLOSED';
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  category: string;
  userId: string;
  assignedTo?: string;
  createdAt: string;
  updatedAt: string;
  messages: SupportMessage[];
}

export interface SupportMessage {
  id: string;
  ticketId: string;
  message: string;
  isStaff: boolean;
  userId?: string;
  staffId?: string;
  attachments?: string[];
  createdAt: string;
}

export interface CreateTicketData {
  subject: string;
  description: string;
  category: string;
  priority?: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
}

export interface UpdateTicketData {
  subject?: string;
  description?: string;
  status?: 'OPEN' | 'IN_PROGRESS' | 'RESOLVED' | 'CLOSED';
  priority?: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  category?: string;
}

export interface TicketFilters {
  status?: string;
  priority?: string;
  category?: string;
  assignedTo?: string;
  page?: number;
  limit?: number;
}

export interface TicketsResponse {
  tickets: SupportTicket[];
  pagination: {
    page: number;
    limit: number;
    total: number;
    totalPages: number;
  };
}

export interface SupportStats {
  totalTickets: number;
  openTickets: number;
  inProgressTickets: number;
  resolvedTickets: number;
  avgResponseTime: number;
  customerSatisfaction: number;
}

/**
 * Fetch support tickets with filters
 */
export async function fetchSupportTickets(filters: TicketFilters = {}): Promise<TicketsResponse> {
  const params = new URLSearchParams();
  
  Object.entries(filters).forEach(([key, value]) => {
    if (value !== undefined && value !== null) {
      params.append(key, value.toString());
    }
  });

  const response = await fetch(`/api/support/tickets?${params.toString()}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch support tickets');
  }

  return response.json();
}

/**
 * Fetch single support ticket
 */
export async function fetchSupportTicket(ticketId: string): Promise<SupportTicket> {
  const response = await fetch(`/api/support/tickets/${ticketId}`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch support ticket');
  }

  return response.json();
}

/**
 * Create a new support ticket
 */
export async function createSupportTicket(ticketData: CreateTicketData): Promise<SupportTicket> {
  const response = await fetch('/api/support/tickets', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(ticketData),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to create support ticket');
  }

  return response.json();
}

/**
 * Update support ticket
 */
export async function updateSupportTicket(
  ticketId: string, 
  updateData: UpdateTicketData
): Promise<SupportTicket> {
  const response = await fetch(`/api/support/tickets/${ticketId}`, {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(updateData),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to update support ticket');
  }

  return response.json();
}

/**
 * Delete support ticket
 */
export async function deleteSupportTicket(ticketId: string): Promise<{ message: string }> {
  const response = await fetch(`/api/support/tickets/${ticketId}`, {
    method: 'DELETE',
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to delete support ticket');
  }

  return response.json();
}

/**
 * Fetch messages for a ticket
 */
export async function fetchTicketMessages(ticketId: string): Promise<SupportMessage[]> {
  const response = await fetch(`/api/support/tickets/${ticketId}/messages`);
  
  if (!response.ok) {
    throw new Error('Failed to fetch ticket messages');
  }

  const data = await response.json();
  return data.messages || [];
}

/**
 * Send message to support ticket
 */
export async function sendTicketMessage(
  ticketId: string, 
  message: string,
  attachments?: string[]
): Promise<SupportMessage> {
  const response = await fetch(`/api/support/tickets/${ticketId}/messages`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ message, attachments }),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to send message');
  }

  return response.json();
}

/**
 * Get support statistics
 */
export async function fetchSupportStats(): Promise<SupportStats> {
  const response = await fetch('/api/support/stats');
  
  if (!response.ok) {
    throw new Error('Failed to fetch support statistics');
  }

  return response.json();
}

/**
 * Start live chat session
 */
export async function startLiveChat(): Promise<{ sessionId: string; messages: SupportMessage[] }> {
  const response = await fetch('/api/support/live-chat', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to start live chat');
  }

  return response.json();
}

/**
 * Send live chat message
 */
export async function sendLiveChatMessage(
  sessionId: string, 
  message: string
): Promise<SupportMessage> {
  const response = await fetch(`/api/support/live-chat/${sessionId}`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ message }),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to send chat message');
  }

  return response.json();
}

/**
 * End live chat session
 */
export async function endLiveChat(sessionId: string): Promise<{ message: string }> {
  const response = await fetch(`/api/support/live-chat/${sessionId}`, {
    method: 'DELETE',
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to end chat session');
  }

  return response.json();
}

/**
 * Get support categories
 */
export async function fetchSupportCategories(): Promise<string[]> {
  try {
    const response = await fetch('/api/support/categories');
    
    if (!response.ok) {
      throw new Error('Failed to fetch categories');
    }

    const data = await response.json();
    return data.categories || [];
  } catch (error) {
    // Fallback categories
    return [
      'Technical Support',
      'Product Inquiry',
      'Order Issue',
      'Billing',
      'Warranty Claim',
      'Installation Help',
      'Parts & Accessories',
      'Training & Education',
      'Other'
    ];
  }
}

/**
 * Get ticket priority options
 */
export function getTicketPriorities(): Array<{ value: string; label: string; color: string }> {
  return [
    { value: 'LOW', label: 'Low', color: 'bg-gray-100 text-gray-800' },
    { value: 'MEDIUM', label: 'Medium', color: 'bg-blue-100 text-blue-800' },
    { value: 'HIGH', label: 'High', color: 'bg-yellow-100 text-yellow-800' },
    { value: 'URGENT', label: 'Urgent', color: 'bg-red-100 text-red-800' },
  ];
}

/**
 * Get ticket status options
 */
export function getTicketStatuses(): Array<{ value: string; label: string; color: string }> {
  return [
    { value: 'OPEN', label: 'Open', color: 'bg-blue-100 text-blue-800' },
    { value: 'IN_PROGRESS', label: 'In Progress', color: 'bg-yellow-100 text-yellow-800' },
    { value: 'RESOLVED', label: 'Resolved', color: 'bg-green-100 text-green-800' },
    { value: 'CLOSED', label: 'Closed', color: 'bg-gray-100 text-gray-800' },
  ];
}