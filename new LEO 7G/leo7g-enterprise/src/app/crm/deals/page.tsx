'use client';

import React, { useState } from 'react';
import useSWR from 'swr';
import { fetchDeals, deleteDeal, updateDealStage, type Deal } from '@/lib/api/crm';
import { toast } from 'sonner';
import CRMLayout from '@/components/crm/CRMLayout';
import ViewSwitcher, { ViewType } from '@/components/crm/ViewSwitcher';
import KanbanBoard from '@/components/crm/KanbanBoard';
import { Button } from '@/components/ui/button';
import { Card, CardContent } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import {
  Plus,
  Download,
  Filter,
  Search,
  MoreVertical,
  Edit,
  Trash2,
  Eye,
  TrendingUp,
  Loader2,
} from 'lucide-react';
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuTrigger,
} from '@/components/ui/dropdown-menu';

export default function DealsPage() {
  const [currentView, setCurrentView] = useState<ViewType>('grid');
  const [searchQuery, setSearchQuery] = useState('');
  const [stageFilter, setStageFilter] = useState<string>('');

  // Fetch deals from API
  const { data, error, isLoading, mutate } = useSWR(
    `/api/crm/deals?search=${searchQuery}&stage=${stageFilter}`,
    () => fetchDeals({ search: searchQuery, stage: stageFilter })
  );

  const deals = data?.deals || [];
  const stats = data?.stats || [];

  // Handle stage update for drag-and-drop
  const handleStageUpdate = async (dealId: string, newStage: string) => {
    try {
      await updateDealStage(dealId, newStage as Deal['stage']);
      toast.success('Deal stage updated successfully');
      mutate(); // Revalidate data
    } catch (error: any) {
      toast.error(error.message || 'Failed to update deal stage');
    }
  };

  // Delete handler
  const handleDelete = async (id: string) => {
    if (!confirm('Are you sure you want to delete this deal? This cannot be undone.')) {
      return;
    }

    try {
      await deleteDeal(id);
      toast.success('Deal deleted successfully');
      mutate(); // Revalidate data
    } catch (error: any) {
      toast.error(error.message || 'Failed to delete deal');
    }
  };

  const getStageColor = (stage: string) => {
    switch (stage) {
      case 'QUALIFICATION':
        return 'bg-blue-500';
      case 'PROPOSAL':
        return 'bg-purple-500';
      case 'NEGOTIATION':
        return 'bg-orange-500';
      case 'CLOSED_WON':
        return 'bg-green-500';
      case 'CLOSED_LOST':
        return 'bg-red-500';
      default:
        return 'bg-gray-500';
    }
  };

  const getStageLabel = (stage: string) => {
    return stage.replace('_', ' ').split(' ').map(word => 
      word.charAt(0) + word.slice(1).toLowerCase()
    ).join(' ');
  };

  // Calculate stats from API data or use API stats
  const totalValue = deals.reduce((sum: number, deal: Deal) => sum + (deal.value || 0), 0);
  const avgProbability = deals.length > 0 
    ? deals.reduce((sum: number, deal: Deal) => sum + (deal.probability || 0), 0) / deals.length
    : 0;
  const wonDeals = deals.filter((d: Deal) => d.stage === 'CLOSED_WON');
  const wonValue = wonDeals.reduce((sum: number, deal: Deal) => sum + (deal.value || 0), 0);
  const avgDealSize = deals.length > 0 ? totalValue / deals.length : 0;

  return (
    <CRMLayout>
      <div className="p-6 space-y-6">
        {/* Page Header */}
        <div className="flex items-center justify-between">
          <div>
            <h1 className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED]">
              Deals
            </h1>
            <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
              Track your sales pipeline and opportunities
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
              New Deal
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
                placeholder="Search deals by title, company, or contact..."
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
                className="w-full pl-10 pr-4 py-2 text-sm bg-transparent border border-[#E0E6ED] dark:border-[#404754] rounded-lg focus:outline-none focus:border-[#5B89F5] focus:ring-2 focus:ring-[#5B89F5]/20 text-[#2C3E50] dark:text-[#E8EAED]"
              />
            </div>
          </CardContent>
        </Card>

        {/* Stats Summary */}
        <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
          {isLoading ? (
            <>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="h-16 bg-gray-200 dark:bg-gray-700 animate-pulse rounded"></div>
                </CardContent>
              </Card>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="h-16 bg-gray-200 dark:bg-gray-700 animate-pulse rounded"></div>
                </CardContent>
              </Card>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="h-16 bg-gray-200 dark:bg-gray-700 animate-pulse rounded"></div>
                </CardContent>
              </Card>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="h-16 bg-gray-200 dark:bg-gray-700 animate-pulse rounded"></div>
                </CardContent>
              </Card>
            </>
          ) : (
            <>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                    Total Pipeline
                  </div>
                  <div className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED] mt-1">
                    ${(totalValue / 1000).toFixed(0)}K
                  </div>
                  <div className="flex items-center gap-1 mt-2">
                    <TrendingUp size={14} className="text-green-500" />
                    <span className="text-xs text-green-500">+12.5%</span>
                  </div>
                </CardContent>
              </Card>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                    Closed Won
                  </div>
                  <div className="text-2xl font-bold text-green-500 mt-1">
                    ${(wonValue / 1000).toFixed(0)}K
                  </div>
                  <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-2">
                    {wonDeals.length} deals
                  </div>
                </CardContent>
              </Card>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                    Avg. Deal Size
                  </div>
                  <div className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED] mt-1">
                    ${(avgDealSize / 1000).toFixed(0)}K
                  </div>
                </CardContent>
              </Card>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                    Avg. Probability
                  </div>
                  <div className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED] mt-1">
                    {avgProbability.toFixed(0)}%
                  </div>
                </CardContent>
              </Card>
            </>
          )}
        </div>

        {/* View Content */}
        {isLoading ? (
          <div className="flex items-center justify-center py-12">
            <Loader2 className="h-8 w-8 animate-spin text-[#5B89F5]" />
          </div>
        ) : error ? (
          <Card className="border-[#E0E6ED] dark:border-[#404754]">
            <CardContent className="p-8 text-center">
              <p className="text-red-500 mb-4">{error.message || 'Failed to load deals'}</p>
              <Button onClick={() => mutate()} className="bg-[#5B89F5] hover:bg-[#4A75D9]">
                Try Again
              </Button>
            </CardContent>
          </Card>
        ) : deals.length === 0 ? (
          <Card className="border-[#E0E6ED] dark:border-[#404754]">
            <CardContent className="p-8 text-center">
              <p className="text-[#7F8C9A] dark:text-[#A8ADB7] mb-4">
                No deals found. Create your first deal to get started.
              </p>
              <Button className="bg-[#5B89F5] hover:bg-[#4A75D9]">
                <Plus size={16} className="mr-2" />
                Create Deal
              </Button>
            </CardContent>
          </Card>
        ) : currentView === 'grid' ? (
          <KanbanBoard deals={deals} onStageUpdate={handleStageUpdate} onDelete={handleDelete} />
        ) : (
          /* List View */
          <Card className="border-[#E0E6ED] dark:border-[#404754]">
            <CardContent className="p-0">
              <div className="overflow-x-auto">
                <table className="w-full">
                  <thead className="bg-[#F8F9FB] dark:bg-[#363C47]">
                    <tr>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Deal
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Company
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Value
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Stage
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Probability
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Close Date
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Owner
                      </th>
                      <th className="px-6 py-3 text-right text-xs font-medium text-[#7F8C9A] dark:text-[#A8ADB7] uppercase tracking-wider">
                        Actions
                      </th>
                    </tr>
                  </thead>
                  <tbody className="divide-y divide-[#E0E6ED] dark:divide-[#404754]">
                    {deals.map((deal: Deal) => (
                      <tr
                        key={deal.id}
                        className="hover:bg-[#F8F9FB] dark:hover:bg-[#363C47] transition-colors"
                      >
                        <td className="px-6 py-4">
                          <div className="font-medium text-[#2C3E50] dark:text-[#E8EAED]">
                            {deal.title}
                          </div>
                          <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                            {deal.contact?.name || '-'}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                            {deal.company}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="font-semibold text-[#2C3E50] dark:text-[#E8EAED]">
                            ${(deal.value || 0).toLocaleString()}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <Badge className={`${getStageColor(deal.stage)} text-white`}>
                            {getStageLabel(deal.stage)}
                          </Badge>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="flex items-center gap-2">
                            <div className="w-16 h-2 bg-[#E0E6ED] dark:bg-[#404754] rounded-full overflow-hidden">
                              <div
                                className="h-full bg-[#5B89F5]"
                                style={{ width: `${deal.probability || 0}%` }}
                              />
                            </div>
                            <span className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                              {deal.probability || 0}%
                            </span>
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                            {deal.expectedCloseDate ? new Date(deal.expectedCloseDate).toLocaleDateString() : '-'}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                            {deal.assignedTo?.name || '-'}
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-right">
                          <DropdownMenu>
                            <DropdownMenuTrigger asChild>
                              <Button variant="ghost" size="icon" className="h-8 w-8">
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
                                Edit Deal
                              </DropdownMenuItem>
                              <DropdownMenuItem 
                                className="text-red-500"
                                onClick={() => handleDelete(deal.id)}
                              >
                                <Trash2 size={14} className="mr-2" />
                                Delete Deal
                              </DropdownMenuItem>
                            </DropdownMenuContent>
                          </DropdownMenu>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            </CardContent>
          </Card>
        )}
      </div>
    </CRMLayout>
  );
}
