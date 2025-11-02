import { useState, useEffect, useCallback } from 'react';
import { toast } from 'sonner';

export interface SupportTicket {
  id: string;
  ticketNumber: string;
  title: string;
  description: string;
  status: 'OPEN' | 'IN_PROGRESS' | 'PENDING_CUSTOMER' | 'RESOLVED' | 'CLOSED';
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  category: 'TECHNICAL' | 'BILLING' | 'PRODUCT' | 'SHIPPING' | 'GENERAL';
  assignedAgentId?: string;
  customerId: string;
  customer?: {
    id: string;
    name: string;
    email: string;
    image?: string;
  };
  assignedAgent?: {
    id: string;
    name: string;
    email: string;
  };
  createdAt: string;
  updatedAt: string;
  closedAt?: string;
  tags: string[];
  estimatedResolutionTime?: number;
  actualResolutionTime?: number;
  satisfactionRating?: number;
  satisfactionFeedback?: string;
}

export interface TicketMessage {
  id: string;
  ticketId: string;
  senderId: string;
  senderType: 'CUSTOMER' | 'SUPPORT' | 'SYSTEM';
  message: string;
  attachments: string[];
  isInternal: boolean;
  createdAt: string;
  sender: {
    id: string;
    name: string;
    email: string;
    image?: string;
  };
}

export interface SupportStats {
  total: number;
  open: number;
  inProgress: number;
  resolved: number;
  closed: number;
  avgResponseTime: number;
  avgResolutionTime: number;
  satisfactionScore: number;
  ticketsToday: number;
  ticketsThisWeek: number;
  ticketsThisMonth: number;
}

interface CreateTicketData {
  title: string;
  description: string;
  category: string;
  priority: string;
}

export const useSupport = () => {
  const [tickets, setTickets] = useState<SupportTicket[]>([]);
  const [selectedTicket, setSelectedTicket] = useState<SupportTicket | null>(null);
  const [messages, setMessages] = useState<TicketMessage[]>([]);
  const [stats, setStats] = useState<SupportStats | null>(null);
  const [loading, setLoading] = useState(false);
  const [creating, setCreating] = useState(false);
  const [updating, setUpdating] = useState(false);
  const [sending, setSending] = useState(false);
  const [error, setError] = useState<string | null>(null);

  // Fetch all tickets using API service layer
  const fetchTickets = useCallback(async () => {
    try {
      setLoading(true);
      setError(null);
      
      // Import API functions dynamically to avoid circular dependencies
      const { fetchSupportTickets, fetchSupportStats } = await import('@/lib/api/support');
      
      const [ticketsData, statsData] = await Promise.all([
        fetchSupportTickets(),
        fetchSupportStats()
      ]);
      
      setTickets(ticketsData);
      setStats(statsData);
    } catch (err) {
      console.error('Error fetching tickets:', err);
      setError(err instanceof Error ? err.message : 'Failed to fetch tickets');
      toast.error('Failed to load support tickets');
      
      // Fallback mock data
      setTickets([
        {
          id: '1',
          ticketNumber: 'TKT-2025-001',
          title: 'Machine not starting',
          description: 'My sewing machine is not starting up properly',
          status: 'OPEN',
          priority: 'HIGH',
          category: 'TECHNICAL',
          customerId: '1',
          customer: { id: '1', name: 'John Doe', email: 'john@example.com' },
          createdAt: new Date().toISOString(),
          updatedAt: new Date().toISOString(),
          tags: ['machine', 'startup']
        }
      ]);
      
      setStats({
        total: 25,
        open: 8,
        inProgress: 12,
        resolved: 4,
        closed: 1,
        avgResponseTime: 120,
        avgResolutionTime: 480,
        satisfactionScore: 4.2,
        ticketsToday: 3,
        ticketsThisWeek: 15,
        ticketsThisMonth: 25
      });
    } finally {
      setLoading(false);
    }
  }, []);

  // Fetch messages for a ticket
  const fetchMessages = useCallback(async (ticketId: string) => {
    try {
      const response = await fetch(`/api/support/tickets/${ticketId}/messages`);
      if (!response.ok) {
        throw new Error('Failed to fetch messages');
      }
      const data = await response.json();
      setMessages(data.messages || []);
    } catch (err) {
      console.error('Error fetching messages:', err);
      toast.error('Failed to load ticket messages');
    }
  }, []);

  // Create a new ticket using API service layer
  const createTicket = useCallback(async (ticketData: CreateTicketData): Promise<SupportTicket | null> => {
    try {
      setCreating(true);
      setError(null);
      
      const { createSupportTicket } = await import('@/lib/api/support');
      const newTicket = await createSupportTicket({
        title: ticketData.title,
        description: ticketData.description,
        category: ticketData.category as any,
        priority: ticketData.priority as any
      });
      
      setTickets(prev => [newTicket, ...prev]);
      toast.success('Support ticket created successfully');
      
      return newTicket;
    } catch (err) {
      console.error('Error creating ticket:', err);
      const errorMessage = err instanceof Error ? err.message : 'Failed to create ticket';
      setError(errorMessage);
      toast.error(errorMessage);
      return null;
    } finally {
      setCreating(false);
    }
  }, []);

  // Update a ticket
  const updateTicket = useCallback(async (ticketId: string, updates: Partial<SupportTicket>) => {
    try {
      setUpdating(true);
      setError(null);
      const response = await fetch(`/api/support/tickets/${ticketId}`, {
        method: 'PATCH',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(updates),
      });

      if (!response.ok) {
        throw new Error('Failed to update ticket');
      }

      const data = await response.json();
      const updatedTicket = data.ticket;

      setTickets(prev => 
        prev.map(ticket => 
          ticket.id === ticketId ? updatedTicket : ticket
        )
      );

      if (selectedTicket && selectedTicket.id === ticketId) {
        setSelectedTicket(updatedTicket);
      }

      toast.success('Ticket updated successfully');
    } catch (err) {
      console.error('Error updating ticket:', err);
      const errorMessage = err instanceof Error ? err.message : 'Failed to update ticket';
      setError(errorMessage);
      toast.error(errorMessage);
    } finally {
      setUpdating(false);
    }
  }, [selectedTicket]);

  // Send a message
  const sendMessage = useCallback(async (
    ticketId: string, 
    message: string, 
    attachments: string[] = [], 
    isInternal: boolean = false
  ) => {
    try {
      setSending(true);
      setError(null);
      const response = await fetch('/api/support/messages', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          ticketId,
          message,
          attachments,
          isInternal,
        }),
      });

      if (!response.ok) {
        throw new Error('Failed to send message');
      }

      const data = await response.json();
      const newMessage = data.message;

      setMessages(prev => [...prev, newMessage]);
      toast.success('Message sent successfully');
    } catch (err) {
      console.error('Error sending message:', err);
      const errorMessage = err instanceof Error ? err.message : 'Failed to send message';
      setError(errorMessage);
      toast.error(errorMessage);
    } finally {
      setSending(false);
    }
  }, []);

  // Select a ticket (also fetches its messages)
  const selectTicket = useCallback(async (ticketId: string) => {
    const ticket = tickets.find(t => t.id === ticketId);
    if (ticket) {
      setSelectedTicket(ticket);
      await fetchMessages(ticketId);
    }
  }, [tickets, fetchMessages]);

  // Refresh all data
  const refreshData = useCallback(async () => {
    await fetchTickets();
    if (selectedTicket) {
      await fetchMessages(selectedTicket.id);
    }
  }, [fetchTickets, selectedTicket, fetchMessages]);

  // Load initial data
  useEffect(() => {
    fetchTickets();
  }, [fetchTickets]);

  return {
    tickets,
    selectedTicket,
    messages,
    stats,
    loading,
    creating,
    updating,
    sending,
    error,
    fetchTickets,
    createTicket,
    updateTicket,
    selectTicket,
    sendMessage,
    refreshData,
  };
};
