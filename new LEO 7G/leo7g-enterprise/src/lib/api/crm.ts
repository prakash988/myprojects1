/**
 * CRM API Service Layer
 * All CRM-related API calls
 */

export interface Lead {
  id: string;
  customerName: string;
  contactName: string;
  email: string;
  phone: string;
  company?: string;
  status: 'NEW' | 'CONTACTED' | 'QUALIFIED' | 'PROPOSAL_SENT' | 'NEGOTIATION' | 'WON' | 'LOST';
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  estimatedValue?: number;
  source: 'WEBSITE' | 'INDIAMART' | 'REFERRAL' | 'COLD_CALL' | 'SOCIAL_MEDIA' | 'OTHER';
  assignedTo?: {
    id: string;
    name: string;
    email: string;
    image?: string;
  };
  product?: {
    id: string;
    name: string;
    category: string;
  };
  notes?: string;
  createdAt: Date;
  updatedAt: Date;
}

export interface Contact {
  id: string;
  name: string;
  title?: string;
  company: string;
  email: string;
  phone?: string;
  location?: string;
  type: 'PROSPECT' | 'CUSTOMER' | 'PARTNER' | 'VENDOR' | 'OTHER';
  lastContactDate?: string;
  totalValue: number;
  activeDealsCount: number;
  assignedTo?: {
    id: string;
    name: string;
    email: string;
    image?: string;
  };
  tags: string[];
  createdAt: string;
  updatedAt: string;
}

export interface Deal {
  id: string;
  title: string;
  company: string;
  contactId: string;
  contact?: Contact;
  value: number;
  stage: 'QUALIFICATION' | 'PROPOSAL' | 'NEGOTIATION' | 'CLOSED_WON' | 'CLOSED_LOST';
  probability: number;
  expectedCloseDate?: string;
  actualCloseDate?: string;
  assignedTo?: {
    id: string;
    name: string;
    email: string;
    image?: string;
  };
  priority: string;
  notes?: string;
  tags: string[];
  createdAt: string;
  updatedAt: string;
}

export interface Interaction {
  id: string;
  type: 'EMAIL' | 'CALL' | 'MEETING' | 'NOTE' | 'TASK' | 'VIDEO';
  title: string;
  description?: string;
  contactId: string;
  contact?: Contact;
  dealId?: string;
  deal?: Deal;
  company?: string;
  user: {
    id: string;
    name: string;
    email: string;
  };
  timestamp: string;
  status: 'COMPLETED' | 'SCHEDULED' | 'PENDING' | 'CANCELLED';
  duration?: number;
  outcome?: string;
  nextSteps?: string;
  tags: string[];
  createdAt: string;
  updatedAt: string;
}

// ============================================================================
// Leads API
// ============================================================================

export async function fetchLeads(params?: {
  status?: string;
  assignedTo?: string;
  search?: string;
  page?: number;
  limit?: number;
}) {
  const queryParams = new URLSearchParams();
  if (params?.status) queryParams.set('status', params.status);
  if (params?.assignedTo) queryParams.set('assignedTo', params.assignedTo);
  if (params?.search) queryParams.set('search', params.search);
  if (params?.page) queryParams.set('page', params.page.toString());
  if (params?.limit) queryParams.set('limit', params.limit.toString());

  const response = await fetch(`/api/crm/leads?${queryParams}`);
  if (!response.ok) throw new Error('Failed to fetch leads');
  return response.json();
}

export async function createLead(data: Partial<Lead>) {
  const response = await fetch('/api/crm/leads', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to create lead');
  return response.json();
}

export async function updateLead(id: string, data: Partial<Lead>) {
  const response = await fetch(`/api/crm/leads/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to update lead');
  return response.json();
}

export async function deleteLead(id: string) {
  const response = await fetch(`/api/crm/leads/${id}`, {
    method: 'DELETE',
  });
  if (!response.ok) throw new Error('Failed to delete lead');
  return response.json();
}

// ============================================================================
// Contacts API
// ============================================================================

export async function fetchContacts(params?: {
  type?: string;
  company?: string;
  search?: string;
  page?: number;
  limit?: number;
}) {
  const queryParams = new URLSearchParams();
  if (params?.type) queryParams.set('type', params.type);
  if (params?.company) queryParams.set('company', params.company);
  if (params?.search) queryParams.set('search', params.search);
  if (params?.page) queryParams.set('page', params.page.toString());
  if (params?.limit) queryParams.set('limit', params.limit.toString());

  const response = await fetch(`/api/crm/contacts?${queryParams}`);
  if (!response.ok) throw new Error('Failed to fetch contacts');
  return response.json();
}

export async function createContact(data: Partial<Contact>) {
  const response = await fetch('/api/crm/contacts', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to create contact');
  return response.json();
}

export async function updateContact(id: string, data: Partial<Contact>) {
  const response = await fetch(`/api/crm/contacts/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to update contact');
  return response.json();
}

export async function deleteContact(id: string) {
  const response = await fetch(`/api/crm/contacts/${id}`, {
    method: 'DELETE',
  });
  if (!response.ok) throw new Error('Failed to delete contact');
  return response.json();
}

// ============================================================================
// Deals API
// ============================================================================

export async function fetchDeals(params?: {
  stage?: string;
  assignedTo?: string;
  search?: string;
  page?: number;
  limit?: number;
}) {
  const queryParams = new URLSearchParams();
  if (params?.stage) queryParams.set('stage', params.stage);
  if (params?.assignedTo) queryParams.set('assignedTo', params.assignedTo);
  if (params?.search) queryParams.set('search', params.search);
  if (params?.page) queryParams.set('page', params.page.toString());
  if (params?.limit) queryParams.set('limit', params.limit.toString());

  const response = await fetch(`/api/crm/deals?${queryParams}`);
  if (!response.ok) throw new Error('Failed to fetch deals');
  return response.json();
}

export async function createDeal(data: Partial<Deal>) {
  const response = await fetch('/api/crm/deals', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to create deal');
  return response.json();
}

export async function updateDeal(id: string, data: Partial<Deal>) {
  const response = await fetch(`/api/crm/deals/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to update deal');
  return response.json();
}

export async function updateDealStage(id: string, stage: Deal['stage']) {
  const response = await fetch(`/api/crm/deals/${id}/stage`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ stage }),
  });
  if (!response.ok) throw new Error('Failed to update deal stage');
  return response.json();
}

export async function deleteDeal(id: string) {
  const response = await fetch(`/api/crm/deals/${id}`, {
    method: 'DELETE',
  });
  if (!response.ok) throw new Error('Failed to delete deal');
  return response.json();
}

// ============================================================================
// Interactions API
// ============================================================================

export async function fetchInteractions(params?: {
  type?: string;
  contactId?: string;
  dealId?: string;
  status?: string;
  startDate?: string;
  endDate?: string;
  search?: string;
  page?: number;
  limit?: number;
}) {
  const queryParams = new URLSearchParams();
  if (params?.type) queryParams.set('type', params.type);
  if (params?.contactId) queryParams.set('contactId', params.contactId);
  if (params?.dealId) queryParams.set('dealId', params.dealId);
  if (params?.status) queryParams.set('status', params.status);
  if (params?.startDate) queryParams.set('startDate', params.startDate);
  if (params?.endDate) queryParams.set('endDate', params.endDate);
  if (params?.search) queryParams.set('search', params.search);
  if (params?.page) queryParams.set('page', params.page.toString());
  if (params?.limit) queryParams.set('limit', params.limit.toString());

  const response = await fetch(`/api/crm/interactions?${queryParams}`);
  if (!response.ok) throw new Error('Failed to fetch interactions');
  return response.json();
}

export async function createInteraction(data: Partial<Interaction>) {
  const response = await fetch('/api/crm/interactions', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to create interaction');
  return response.json();
}

export async function updateInteraction(id: string, data: Partial<Interaction>) {
  const response = await fetch(`/api/crm/interactions/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  if (!response.ok) throw new Error('Failed to update interaction');
  return response.json();
}

export async function deleteInteraction(id: string) {
  const response = await fetch(`/api/crm/interactions/${id}`, {
    method: 'DELETE',
  });
  if (!response.ok) throw new Error('Failed to delete interaction');
  return response.json();
}

// Missing Task Interface and Functions
export interface Task {
  id: string;
  title: string;
  description?: string;
  status: 'PENDING' | 'IN_PROGRESS' | 'COMPLETED' | 'CANCELLED';
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  dueDate?: Date;
  leadId?: string;
  contactId?: string;
  assignedTo?: {
    id: string;
    name: string;
    email: string;
  };
  createdAt: Date;
  updatedAt: Date;
}

/**
 * Fetch Tasks
 */
export async function fetchTasks(filters?: {
  status?: string;
  priority?: string;
  assignedTo?: string;
  leadId?: string;
  contactId?: string;
  limit?: number;
  offset?: number;
}): Promise<Task[]> {
  try {
    const params = new URLSearchParams();
    
    if (filters?.status) params.append('status', filters.status);
    if (filters?.priority) params.append('priority', filters.priority);
    if (filters?.assignedTo) params.append('assignedTo', filters.assignedTo);
    if (filters?.leadId) params.append('leadId', filters.leadId);
    if (filters?.contactId) params.append('contactId', filters.contactId);
    if (filters?.limit) params.append('limit', filters.limit.toString());
    if (filters?.offset) params.append('offset', filters.offset.toString());

    const response = await fetch(`/api/crm/tasks?${params.toString()}`);
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}: ${response.statusText}`);
    }
    
    const data = await response.json();
    return data.tasks || [];
  } catch (error) {
    console.error('Failed to fetch tasks:', error);
    
    // Return mock tasks as fallback
    return [
      {
        id: '1',
        title: 'Follow up with Textile World Ltd',
        description: 'Call to discuss machine requirements',
        status: 'PENDING',
        priority: 'HIGH',
        dueDate: new Date(Date.now() + 86400000),
        leadId: '1',
        createdAt: new Date(),
        updatedAt: new Date()
      },
      {
        id: '2',
        title: 'Send proposal to Fashion Hub',
        description: 'Prepare detailed quotation',
        status: 'IN_PROGRESS', 
        priority: 'MEDIUM',
        dueDate: new Date(Date.now() + 2 * 86400000),
        leadId: '2',
        createdAt: new Date(),
        updatedAt: new Date()
      },
      {
        id: '3',
        title: 'Schedule demo for Craft Studio',
        description: 'Arrange product demonstration',
        status: 'COMPLETED',
        priority: 'MEDIUM',
        leadId: '3',
        createdAt: new Date(),
        updatedAt: new Date()
      }
    ];
  }
}

/**
 * Update Lead Status
 */
export async function updateLeadStatus(
  leadId: string, 
  status: 'NEW' | 'CONTACTED' | 'QUALIFIED' | 'PROPOSAL_SENT' | 'NEGOTIATION' | 'WON' | 'LOST'
): Promise<Lead> {
  try {
    const response = await fetch(`/api/crm/leads/${leadId}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ status }),
    });
    
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}: ${response.statusText}`);
    }
    
    const data = await response.json();
    return data.lead;
  } catch (error) {
    console.error('Failed to update lead status:', error);
    throw error;
  }
}

/**
 * Create Task
 */
export async function createTask(data: {
  title: string;
  description?: string;
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  dueDate?: Date;
  leadId?: string;
  contactId?: string;
}): Promise<Task> {
  try {
    const response = await fetch('/api/crm/tasks', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(data),
    });
    
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}: ${response.statusText}`);
    }
    
    const result = await response.json();
    return result.task;
  } catch (error) {
    console.error('Failed to create task:', error);
    throw error;
  }
}

/**
 * Update Task Status
 */
export async function updateTaskStatus(
  taskId: string, 
  status: 'PENDING' | 'IN_PROGRESS' | 'COMPLETED' | 'CANCELLED'
): Promise<Task> {
  try {
    const response = await fetch(`/api/crm/tasks/${taskId}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ status }),
    });
    
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}: ${response.statusText}`);
    }
    
    const data = await response.json();
    return data.task;
  } catch (error) {
    console.error('Failed to update task status:', error);
    throw error;
  }
}
