'use client';

import React, { useState } from 'react';
import useSWR from 'swr';
import { fetchInteractions, deleteInteraction, type Interaction } from '@/lib/api/crm';
import { toast } from 'sonner';
import CRMLayout from '@/components/crm/CRMLayout';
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
  Calendar,
  FileText,
  MessageSquare,
  Video,
  CheckCircle,
  Clock,
  Loader2,
  Trash2,
  Edit,
  Eye,
  MoreVertical,
} from 'lucide-react';
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuTrigger,
} from '@/components/ui/dropdown-menu';

export default function InteractionsPage() {
  const [searchQuery, setSearchQuery] = useState('');
  const [selectedType, setSelectedType] = useState<string>('all');

  // Fetch interactions from API
  const { data, error, isLoading, mutate } = useSWR(
    `/api/crm/interactions?search=${searchQuery}&type=${selectedType !== 'all' ? selectedType.toUpperCase() : ''}`,
    () => fetchInteractions({ 
      search: searchQuery, 
      type: selectedType !== 'all' ? selectedType.toUpperCase() : undefined 
    })
  );

  const interactions = data?.interactions || [];

  // Delete handler
  const handleDelete = async (id: string) => {
    if (!confirm('Are you sure you want to delete this interaction? This cannot be undone.')) {
      return;
    }

    try {
      await deleteInteraction(id);
      toast.success('Interaction deleted successfully');
      mutate(); // Revalidate data
    } catch (error: any) {
      toast.error(error.message || 'Failed to delete interaction');
    }
  };

  const getIcon = (type: string) => {
    switch (type) {
      case 'EMAIL':
        return <Mail size={16} className="text-blue-500" />;
      case 'CALL':
        return <Phone size={16} className="text-green-500" />;
      case 'MEETING':
        return <Calendar size={16} className="text-purple-500" />;
      case 'NOTE':
        return <FileText size={16} className="text-orange-500" />;
      case 'TASK':
        return <CheckCircle size={16} className="text-red-500" />;
      case 'VIDEO':
        return <Video size={16} className="text-indigo-500" />;
      default:
        return <MessageSquare size={16} className="text-gray-500" />;
    }
  };

  const getStatusBadge = (status?: string) => {
    if (!status) return null;

    const config = {
      COMPLETED: { color: 'bg-green-500', label: 'Completed' },
      SCHEDULED: { color: 'bg-blue-500', label: 'Scheduled' },
      PENDING: { color: 'bg-orange-500', label: 'Pending' },
      CANCELLED: { color: 'bg-red-500', label: 'Cancelled' },
    };

    const statusConfig = config[status as keyof typeof config];
    if (!statusConfig) return null;

    const { color, label } = statusConfig;
    return <Badge className={`${color} text-white text-xs`}>{label}</Badge>;
  };

  const getTypeLabel = (type: string) => {
    return type.charAt(0) + type.slice(1).toLowerCase();
  };

  const types = ['all', 'email', 'call', 'meeting', 'note', 'task', 'video'];

  return (
    <CRMLayout>
      <div className="p-6 space-y-6">
        {/* Page Header */}
        <div className="flex items-center justify-between">
          <div>
            <h1 className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED]">
              Interactions
            </h1>
            <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
              Track all customer interactions across channels
            </p>
          </div>

          <div className="flex items-center gap-3">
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
              Log Interaction
            </Button>
          </div>
        </div>

        {/* Search and Filter Bar */}
        <Card className="border-[#E0E6ED] dark:border-[#404754]">
          <CardContent className="p-4">
            <div className="flex flex-col sm:flex-row gap-4">
              {/* Search */}
              <div className="relative flex-1">
                <Search
                  size={18}
                  className="absolute left-3 top-1/2 -translate-y-1/2 text-[#7F8C9A] dark:text-[#A8ADB7]"
                />
                <input
                  type="text"
                  placeholder="Search interactions..."
                  value={searchQuery}
                  onChange={(e) => setSearchQuery(e.target.value)}
                  className="w-full pl-10 pr-4 py-2 text-sm bg-transparent border border-[#E0E6ED] dark:border-[#404754] rounded-lg focus:outline-none focus:border-[#5B89F5] focus:ring-2 focus:ring-[#5B89F5]/20 text-[#2C3E50] dark:text-[#E8EAED]"
                />
              </div>

              {/* Type Filter */}
              <div className="flex gap-2">
                {types.map((type) => (
                  <Button
                    key={type}
                    variant={selectedType === type ? 'default' : 'outline'}
                    size="sm"
                    onClick={() => setSelectedType(type)}
                    className={
                      selectedType === type
                        ? 'bg-[#5B89F5] hover:bg-[#4A75D9]'
                        : 'border-[#E0E6ED] dark:border-[#404754]'
                    }
                  >
                    {type.charAt(0).toUpperCase() + type.slice(1)}
                  </Button>
                ))}
              </div>
            </div>
          </CardContent>
        </Card>

        {/* Interactions Timeline */}
        {isLoading ? (
          <div className="flex items-center justify-center py-12">
            <Loader2 className="h-8 w-8 animate-spin text-[#5B89F5]" />
          </div>
        ) : error ? (
          <Card className="border-[#E0E6ED] dark:border-[#404754]">
            <CardContent className="p-8 text-center">
              <p className="text-red-500 mb-4">{error.message || 'Failed to load interactions'}</p>
              <Button onClick={() => mutate()} className="bg-[#5B89F5] hover:bg-[#4A75D9]">
                Try Again
              </Button>
            </CardContent>
          </Card>
        ) : interactions.length === 0 ? (
          <Card className="border-[#E0E6ED] dark:border-[#404754]">
            <CardContent className="p-12 text-center">
              <MessageSquare size={48} className="mx-auto text-[#7F8C9A] dark:text-[#A8ADB7] mb-4" />
              <h3 className="text-lg font-semibold text-[#2C3E50] dark:text-[#E8EAED] mb-2">
                No interactions found
              </h3>
              <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] mb-4">
                Log your first interaction to track customer communications
              </p>
              <Button className="bg-[#5B89F5] hover:bg-[#4A75D9]">
                <Plus size={16} className="mr-2" />
                Log Interaction
              </Button>
            </CardContent>
          </Card>
        ) : (
          <div className="space-y-4">
            {interactions.map((interaction: Interaction, index: number) => {
            const isToday =
              new Date(interaction.timestamp).toDateString() ===
              new Date().toDateString();
            const isFuture = new Date(interaction.timestamp) > new Date();

            return (
              <Card
                key={interaction.id}
                className="border-[#E0E6ED] dark:border-[#404754] hover:shadow-md transition-shadow"
              >
                <CardContent className="p-6">
                  <div className="flex gap-4">
                    {/* Icon and Line */}
                    <div className="flex flex-col items-center">
                      <div className="w-10 h-10 rounded-full bg-[#F8F9FB] dark:bg-[#363C47] flex items-center justify-center flex-shrink-0">
                        {getIcon(interaction.type)}
                      </div>
                      {index < interactions.length - 1 && (
                        <div className="w-0.5 h-full bg-[#E0E6ED] dark:bg-[#404754] mt-2" />
                      )}
                    </div>

                    {/* Content */}
                    <div className="flex-1 min-w-0">
                      {/* Header */}
                      <div className="flex items-start justify-between mb-2">
                        <div>
                          <h3 className="font-semibold text-[#2C3E50] dark:text-[#E8EAED] mb-1">
                            {interaction.title}
                          </h3>
                          <div className="flex items-center gap-2 flex-wrap">
                            <span className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                              {interaction.contact?.name || '-'}
                            </span>
                            <span className="text-[#7F8C9A] dark:text-[#A8ADB7]">•</span>
                            <span className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                              {interaction.company || '-'}
                            </span>
                          </div>
                        </div>
                        <div className="flex items-center gap-2">
                          {getStatusBadge(interaction.status)}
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
                                Edit Interaction
                              </DropdownMenuItem>
                              <DropdownMenuItem 
                                className="text-red-500"
                                onClick={() => handleDelete(interaction.id)}
                              >
                                <Trash2 size={14} className="mr-2" />
                                Delete
                              </DropdownMenuItem>
                            </DropdownMenuContent>
                          </DropdownMenu>
                        </div>
                      </div>

                      {/* Description */}
                      <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] mb-3">
                        {interaction.description || '-'}
                      </p>

                      {/* Footer */}
                      <div className="flex items-center gap-4 text-xs text-[#7F8C9A] dark:text-[#A8ADB7]">
                        <div className="flex items-center gap-1">
                          <Clock size={12} />
                          <span>
                            {isToday
                              ? 'Today'
                              : isFuture
                              ? 'Upcoming'
                              : new Date(interaction.timestamp).toLocaleDateString()}
                            {' at '}
                            {new Date(interaction.timestamp).toLocaleTimeString('en-US', {
                              hour: 'numeric',
                              minute: '2-digit',
                            })}
                          </span>
                        </div>
                        <span>•</span>
                        <span>By {interaction.user?.name || '-'}</span>
                      </div>
                    </div>
                  </div>
                </CardContent>
              </Card>
            );
          })}
          </div>
        )}
      </div>
    </CRMLayout>
  );
}
