'use client';

import React, { useState } from 'react';
import useSWR from 'swr';
import CRMLayout from '@/components/crm/CRMLayout';
import ViewSwitcher, { ViewType } from '@/components/crm/ViewSwitcher';
import { Button } from '@/components/ui/button';
import { Card, CardContent } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import {
  Plus,
  Download,
  Filter,
  Search,
  Mail,
  Phone,
  MoreVertical,
  Edit,
  Trash2,
  Eye,
  Loader2,
} from 'lucide-react';
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuTrigger,
} from '@/components/ui/dropdown-menu';
import { fetchLeads, deleteLead, type Lead } from '@/lib/api/crm';
import { toast } from 'sonner';

export default function LeadsPage() {
  const [currentView, setCurrentView] = useState<ViewType>('list');
  const [searchQuery, setSearchQuery] = useState('');
  const [statusFilter, setStatusFilter] = useState<string>('');

  // Fetch leads with SWR
  const { data, error, isLoading, mutate } = useSWR(
    `/api/crm/leads?search=${searchQuery}&status=${statusFilter}`,
    () => fetchLeads({ search: searchQuery || undefined, status: statusFilter || undefined })
  );

  const leads = data?.leads || [];
  const stats = data?.stats || {};

  // Handle delete
  const handleDelete = async (id: string) => {
    if (!confirm('Are you sure you want to delete this lead?')) return;
    
    try {
      await deleteLead(id);
      toast.success('Lead deleted successfully');
      mutate(); // Revalidate data
    } catch (error) {
      toast.error('Failed to delete lead');
      console.error(error);
    }
  };

  const getStatusColor = (status: string) => {
    switch (status?.toUpperCase()) {
      case 'HOT':
      case 'URGENT':
        return 'bg-red-500';
      case 'WARM':
      case 'HIGH':
        return 'bg-orange-500';
      case 'COLD':
      case 'LOW':
        return 'bg-blue-500';
      case 'NEW':
        return 'bg-green-500';
      default:
        return 'bg-gray-500';
    }
  };

  // Calculate stats
  const totalLeads = leads.length;
  const hotLeads = leads.filter((l: Lead) => l.status === 'HOT' || l.priority === 'HIGH').length;
  const totalValue = leads.reduce((sum: number, l: Lead) => sum + l.estimatedValue, 0);
  const avgValue = totalLeads > 0 ? totalValue / totalLeads : 0;

  return (
    <CRMLayout>
      <div className="p-6 space-y-6">
        {/* Page Header */}
        <div className="flex items-center justify-between">
          <div>
            <h1 className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED]">
              Leads
            </h1>
            <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
              Manage and track your sales leads
            </p>
          </div>

          <div className="flex items-center gap-3">
            <ViewSwitcher
              currentView={currentView}
              onViewChange={setCurrentView}
              availableViews={['list', 'grid']}
            />

            <Button
              variant="outline"
              className="border-[#E0E6ED] dark:border-[#404754]"
            >
              <Filter size={16} className="mr-2" />
              Filters
            </Button>

            <Button
              variant="outline"
              className="border-[#E0E6ED] dark:border-[#404754]"
            >
              <Download size={16} className="mr-2" />
              Export
            </Button>

            <Button className="bg-[#5B89F5] hover:bg-[#4A75D9]">
              <Plus size={16} className="mr-2" />
              New Lead
            </Button>
          </div>
        </div>

        {/* Search Bar */}
        <Card className="border-[#E0E6ED] dark:border-[#404754]">
          <CardContent className="p-4">
            <div className="relative">
              <Search
                size={18}
                className="absolute left-3 top-1/2 -translate-y-1/2 text-[#7F8C9A] dark:text-[#A8ADB7]"
              />
              <input
                type="text"
                placeholder="Search leads by name, company, or email..."
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
                className="w-full pl-10 pr-4 py-2 text-sm bg-transparent border border-[#E0E6ED] dark:border-[#404754] rounded-lg focus:outline-none focus:border-[#5B89F5] focus:ring-2 focus:ring-[#5B89F5]/20 text-[#2C3E50] dark:text-[#E8EAED]"
              />
            </div>
          </CardContent>
        </Card>

        {/* Stats Summary */}
        {isLoading ? (
          <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
            {[1, 2, 3, 4].map((i) => (
              <Card key={i} className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="h-16 bg-gray-200 dark:bg-gray-700 animate-pulse rounded"></div>
                </CardContent>
              </Card>
            ))}
          </div>
        ) : (
          <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
            <Card className="border-[#E0E6ED] dark:border-[#404754]">
              <CardContent className="p-4">
                <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                  Total Leads
                </div>
                <div className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED] mt-1">
                  {totalLeads}
                </div>
              </CardContent>
            </Card>
            <Card className="border-[#E0E6ED] dark:border-[#404754]">
              <CardContent className="p-4">
                <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                  Hot Leads
                </div>
                <div className="text-2xl font-bold text-red-500 mt-1">
                  {hotLeads}
                </div>
              </CardContent>
            </Card>
            <Card className="border-[#E0E6ED] dark:border-[#404754]">
              <CardContent className="p-4">
                <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                  Total Value
                </div>
                <div className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED] mt-1">
                  ${(totalValue / 1000).toFixed(0)}K
                </div>
              </CardContent>
            </Card>
            <Card className="border-[#E0E6ED] dark:border-[#404754]">
              <CardContent className="p-4">
                <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                  Avg. Deal Size
                </div>
                <div className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED] mt-1">
                  ${(avgValue / 1000).toFixed(0)}K
                </div>
              </CardContent>
            </Card>
          </div>
        )}

        {/* Leads Table */}
        <Card className="border-[#E0E6ED] dark:border-[#404754]">
          <CardContent className="p-0">
            {isLoading ? (
              <div className="flex items-center justify-center h-64">
                <Loader2 className="h-8 w-8 animate-spin text-[#5B89F5]" />
              </div>
            ) : error ? (
              <div className="flex flex-col items-center justify-center h-64 text-center p-6">
                <p className="text-red-500 font-medium mb-2">Failed to load leads</p>
                <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] mb-4">
                  {error.message || 'An error occurred'}
                </p>
                <Button onClick={() => mutate()} variant="outline">
                  Try Again
                </Button>
              </div>
            ) : leads.length === 0 ? (
              <div className="flex flex-col items-center justify-center h-64 text-center p-6">
                <p className="text-[#7F8C9A] dark:text-[#A8ADB7]">
                  No leads found. Create your first lead to get started.
                </p>
                <Button className="mt-4 bg-[#5B89F5] hover:bg-[#4A75D9]">
                  <Plus size={16} className="mr-2" />
                  Create Lead
                </Button>
              </div>
            ) : (
              <div className="overflow-x-auto">
                <table className="w-full">
                  <thead className="bg-[#F8F9FB] dark:bg-[#363C47]">
                    <tr>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Lead Name
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Company
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Contact
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Value
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Status
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Source
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Assigned To
                      </th>
                      <th className="px-6 py-3 text-right text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Actions
                      </th>
                    </tr>
                  </thead>
                  <tbody className="divide-y divide-[#E0E6ED] dark:divide-[#404754]">
                    {leads.map((lead: Lead) => (
                      <tr
                        key={lead.id}
                        className="hover:bg-[#F8F9FB] dark:hover:bg-[#363C47] transition-colors"
                      >
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="font-medium text-[#2C3E50] dark:text-[#E8EAED]">
                            {lead.name}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                            {lead.company || '-'}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="flex items-center gap-2">
                            <Button
                              variant="ghost"
                              size="icon"
                              className="h-8 w-8"
                              title={lead.email}
                              onClick={() => window.location.href = `mailto:${lead.email}`}
                            >
                              <Mail size={14} />
                            </Button>
                            <Button
                              variant="ghost"
                              size="icon"
                              className="h-8 w-8"
                              title={lead.phone}
                              onClick={() => window.location.href = `tel:${lead.phone}`}
                            >
                              <Phone size={14} />
                            </Button>
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="font-medium text-[#2C3E50] dark:text-[#E8EAED]">
                            ${(lead.estimatedValue || 0).toLocaleString()}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <Badge className={`${getStatusColor(lead.status)} text-white border-0`}>
                            {lead.status}
                          </Badge>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                            {lead.source}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                            {lead.assignedTo?.name || 'Unassigned'}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-right">
                          <DropdownMenu>
                            <DropdownMenuTrigger asChild>
                              <Button
                                variant="ghost"
                                size="icon"
                                className="h-8 w-8"
                              >
                                <MoreVertical size={16} />
                              </Button>
                            </DropdownMenuTrigger>
                            <DropdownMenuContent align="end">
                              <DropdownMenuItem>
                                <Eye size={14} className="mr-2" />
                                View Details
                              </DropdownMenuItem>
                              <DropdownMenuItem>
                                <Edit size={14} className="mr-2" />
                                Edit
                              </DropdownMenuItem>
                              <DropdownMenuItem 
                                className="text-red-500"
                                onClick={() => handleDelete(lead.id)}
                              >
                                <Trash2 size={14} className="mr-2" />
                                Delete
                              </DropdownMenuItem>
                            </DropdownMenuContent>
                          </DropdownMenu>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            )}
          </CardContent>
        </Card>
      </div>
    </CRMLayout>
  );
}
