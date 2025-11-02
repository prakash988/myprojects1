'use client';

import { useState, useEffect, useCallback } from 'react';
import { toast } from 'sonner';

interface IndiaMartLead {
  id: string;
  name: string;
  company?: string;
  contact: string;
  email: string;
  phone: string;
  alternatePhone?: string;
  address?: string;
  city?: string;
  state?: string;
  pincode?: string;
  country?: string;
  productInquiry?: string;
  message?: string;
  source: string;
  status: string;
  priority: 'HIGH' | 'MEDIUM' | 'LOW';
  estimatedValue: number;
  queryTime: Date;
  createdAt: Date;
  assignedTo?: string;
}

interface IndiaMartStats {
  summary: {
    totalLeads: number;
    newLeads: number;
    convertedLeads: number;
    conversionRate: number;
    averageValue: number;
    period: {
      startDate: string;
      endDate: string;
      days: number;
    };
  };
  distribution: {
    bySource: Array<{ source: string; count: number; percentage: number }>;
    byPriority: Array<{ priority: string; count: number; percentage: number }>;
    byStatus: Array<{ status: string; count: number; percentage: number }>;
  };
  trends: {
    daily: Array<{ date: string; count: number }>;
  };
  recentLeads: Array<{
    id: string;
    name: string;
    company?: string;
    source: string;
    priority: string;
    status: string;
    estimatedValue: number;
    createdAt: string;
    assignedTo?: string;
  }>;
}

interface UseIndiaMartReturn {
  // Data
  leads: IndiaMartLead[];
  stats: IndiaMartStats | null;
  
  // Loading states
  loading: boolean;
  syncing: boolean;
  updating: boolean;
  
  // Error state
  error: string | null;
  
  // Actions
  fetchLeads: (params?: {
    startTime?: string;
    endTime?: string;
    limit?: number;
  }) => Promise<void>;
  syncLeads: () => Promise<void>;
  updateLeadStatus: (leadId: string, status: string, notes?: string) => Promise<void>;
  assignLead: (leadId: string, employeeId: string) => Promise<void>;
  fetchStats: (params?: {
    startDate?: string;
    endDate?: string;
    period?: string;
  }) => Promise<void>;
  refreshData: () => Promise<void>;
}

export function useIndiamart(): UseIndiaMartReturn {
  const [leads, setLeads] = useState<IndiaMartLead[]>([]);
  const [stats, setStats] = useState<IndiaMartStats | null>(null);
  const [loading, setLoading] = useState(false);
  const [syncing, setSyncing] = useState(false);
  const [updating, setUpdating] = useState(false);
  const [error, setError] = useState<string | null>(null);

  // Fetch leads from IndiaMART API
  const fetchLeads = useCallback(async (params?: {
    startTime?: string;
    endTime?: string;
    limit?: number;
  }) => {
    setLoading(true);
    setError(null);

    try {
      const queryParams = new URLSearchParams();
      if (params?.startTime) queryParams.set('startTime', params.startTime);
      if (params?.endTime) queryParams.set('endTime', params.endTime);
      if (params?.limit) queryParams.set('limit', params.limit.toString());

      const response = await fetch(`/api/indiamart/leads?${queryParams}`);
      const data = await response.json();

      if (!data.success) {
        throw new Error(data.error || 'Failed to fetch leads');
      }

      setLeads(data.data.leads || []);
      toast.success(`Fetched ${data.data.processed} leads from IndiaMART`);

    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to fetch leads';
      setError(errorMessage);
      toast.error(errorMessage);
    } finally {
      setLoading(false);
    }
  }, []);

  // Manual sync with IndiaMART
  const syncLeads = useCallback(async () => {
    setSyncing(true);
    setError(null);

    try {
      const response = await fetch('/api/indiamart/leads', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          action: 'sync',
          data: { limit: 100 }
        }),
      });

      const data = await response.json();

      if (!data.success) {
        throw new Error(data.error || 'Failed to sync leads');
      }

      toast.success(`Sync completed: ${data.data.created} new, ${data.data.updated} updated`);
      
      // Refresh leads after sync
      await fetchLeads();

    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to sync leads';
      setError(errorMessage);
      toast.error(errorMessage);
    } finally {
      setSyncing(false);
    }
  }, [fetchLeads]);

  // Update lead status
  const updateLeadStatus = useCallback(async (
    leadId: string, 
    status: string, 
    notes?: string
  ) => {
    setUpdating(true);
    setError(null);

    try {
      const response = await fetch('/api/indiamart/leads', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          action: 'update_lead_status',
          leadId,
          data: { status, notes }
        }),
      });

      const data = await response.json();

      if (!data.success) {
        throw new Error(data.error || 'Failed to update lead status');
      }

      // Update local state
      setLeads(prev => prev.map(lead => 
        lead.id === leadId 
          ? { ...lead, status: status }
          : lead
      ));

      toast.success('Lead status updated successfully');

    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to update lead status';
      setError(errorMessage);
      toast.error(errorMessage);
    } finally {
      setUpdating(false);
    }
  }, []);

  // Assign lead to employee
  const assignLead = useCallback(async (leadId: string, employeeId: string) => {
    setUpdating(true);
    setError(null);

    try {
      const response = await fetch('/api/indiamart/leads', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          action: 'assign_lead',
          leadId,
          data: { employeeId }
        }),
      });

      const data = await response.json();

      if (!data.success) {
        throw new Error(data.error || 'Failed to assign lead');
      }

      // Update local state
      setLeads(prev => prev.map(lead => 
        lead.id === leadId 
          ? { ...lead, status: 'ASSIGNED' }
          : lead
      ));

      toast.success('Lead assigned successfully');

    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to assign lead';
      setError(errorMessage);
      toast.error(errorMessage);
    } finally {
      setUpdating(false);
    }
  }, []);

  // Fetch statistics
  const fetchStats = useCallback(async (params?: {
    startDate?: string;
    endDate?: string;
    period?: string;
  }) => {
    setLoading(true);
    setError(null);

    try {
      const queryParams = new URLSearchParams();
      if (params?.startDate) queryParams.set('startDate', params.startDate);
      if (params?.endDate) queryParams.set('endDate', params.endDate);
      if (params?.period) queryParams.set('period', params.period);

      const response = await fetch(`/api/indiamart/stats?${queryParams}`);
      const data = await response.json();

      if (!data.success) {
        throw new Error(data.error || 'Failed to fetch statistics');
      }

      setStats(data.data);

    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to fetch statistics';
      setError(errorMessage);
      toast.error(errorMessage);
    } finally {
      setLoading(false);
    }
  }, []);

  // Refresh all data
  const refreshData = useCallback(async () => {
    await Promise.all([
      fetchLeads(),
      fetchStats()
    ]);
  }, [fetchLeads, fetchStats]);

  // Auto-fetch data on mount
  useEffect(() => {
    refreshData();
  }, [refreshData]);

  return {
    // Data
    leads,
    stats,
    
    // Loading states
    loading,
    syncing,
    updating,
    
    // Error state
    error,
    
    // Actions
    fetchLeads,
    syncLeads,
    updateLeadStatus,
    assignLead,
    fetchStats,
    refreshData
  };
}

export type { IndiaMartLead, IndiaMartStats };