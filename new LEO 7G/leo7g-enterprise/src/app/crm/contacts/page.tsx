'use client';

import React, { useState } from 'react';
import useSWR from 'swr';
import { fetchContacts, deleteContact, type Contact } from '@/lib/api/crm';
import { toast } from 'sonner';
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
  MapPin,
  Building2,
  Calendar,
  MoreVertical,
  Edit,
  Trash2,
  Eye,
  MessageSquare,
  Loader2,
} from 'lucide-react';
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuTrigger,
} from '@/components/ui/dropdown-menu';

export default function ContactsPage() {
  const [currentView, setCurrentView] = useState<ViewType>('list');
  const [searchQuery, setSearchQuery] = useState('');
  const [typeFilter, setTypeFilter] = useState<string>('');

  // Fetch contacts from API
  const { data, error, isLoading, mutate } = useSWR(
    `/api/crm/contacts?search=${searchQuery}&type=${typeFilter}`,
    () => fetchContacts({ search: searchQuery, type: typeFilter })
  );

  const contacts = data?.contacts || [];
  const stats = data?.stats || [];

  // Delete handler
  const handleDelete = async (id: string) => {
    if (!confirm('Are you sure you want to delete this contact? This cannot be undone.')) {
      return;
    }

    try {
      await deleteContact(id);
      toast.success('Contact deleted successfully');
      mutate(); // Revalidate data
    } catch (error: any) {
      toast.error(error.message || 'Failed to delete contact');
    }
  };

  const getTypeColor = (type: string) => {
    switch (type) {
      case 'CUSTOMER':
        return 'bg-green-500';
      case 'PROSPECT':
        return 'bg-blue-500';
      case 'PARTNER':
        return 'bg-purple-500';
      case 'VENDOR':
        return 'bg-orange-500';
      default:
        return 'bg-gray-500';
    }
  };

  const getTypeLabel = (type: string) => {
    return type.charAt(0) + type.slice(1).toLowerCase();
  };

  // Calculate stats
  const totalContacts = contacts.length;
  const customerCount = contacts.filter((c: Contact) => c.type === 'CUSTOMER').length;
  const prospectCount = contacts.filter((c: Contact) => c.type === 'PROSPECT').length;
  const partnerCount = contacts.filter((c: Contact) => c.type === 'PARTNER').length;

  return (
    <CRMLayout>
      <div className="p-6 space-y-6">
        {/* Page Header */}
        <div className="flex items-center justify-between">
          <div>
            <h1 className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED]">
              Contacts
            </h1>
            <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
              Manage your business contacts and relationships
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
              New Contact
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
                placeholder="Search contacts by name, company, or email..."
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
                    Total Contacts
                  </div>
                  <div className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED] mt-1">
                    {totalContacts}
                  </div>
                </CardContent>
              </Card>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                    Customers
                  </div>
                  <div className="text-2xl font-bold text-green-500 mt-1">
                    {customerCount}
                  </div>
                </CardContent>
              </Card>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                    Prospects
                  </div>
                  <div className="text-2xl font-bold text-blue-500 mt-1">
                    {prospectCount}
                  </div>
                </CardContent>
              </Card>
              <Card className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-4">
                  <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                    Partners
                  </div>
                  <div className="text-2xl font-bold text-purple-500 mt-1">
                    {partnerCount}
                  </div>
                </CardContent>
              </Card>
            </>
          )}
        </div>

        {/* Contacts Grid */}
        {isLoading ? (
          <div className="flex items-center justify-center py-12">
            <Loader2 className="h-8 w-8 animate-spin text-[#5B89F5]" />
          </div>
        ) : error ? (
          <Card className="border-[#E0E6ED] dark:border-[#404754]">
            <CardContent className="p-8 text-center">
              <p className="text-red-500 mb-4">{error.message || 'Failed to load contacts'}</p>
              <Button onClick={() => mutate()} className="bg-[#5B89F5] hover:bg-[#4A75D9]">
                Try Again
              </Button>
            </CardContent>
          </Card>
        ) : contacts.length === 0 ? (
          <Card className="border-[#E0E6ED] dark:border-[#404754]">
            <CardContent className="p-8 text-center">
              <p className="text-[#7F8C9A] dark:text-[#A8ADB7] mb-4">
                No contacts found. Create your first contact to get started.
              </p>
              <Button className="bg-[#5B89F5] hover:bg-[#4A75D9]">
                <Plus size={16} className="mr-2" />
                Create Contact
              </Button>
            </CardContent>
          </Card>
        ) : (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {contacts.map((contact: Contact) => (
            <Card
              key={contact.id}
              className="border-[#E0E6ED] dark:border-[#404754] hover:shadow-lg transition-shadow"
            >
              <CardContent className="p-6">
                {/* Header */}
                <div className="flex items-start justify-between mb-4">
                  <div className="flex items-center gap-3">
                    <div className="w-12 h-12 rounded-full bg-[#5B89F5] flex items-center justify-center text-white font-semibold text-lg">
                      {contact.name
                        .split(' ')
                        .map((n) => n[0])
                        .join('')}
                    </div>
                    <div>
                      <h3 className="font-semibold text-[#2C3E50] dark:text-[#E8EAED]">
                        {contact.name}
                      </h3>
                      <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                        {contact.title || '-'}
                      </p>
                    </div>
                  </div>
                  <DropdownMenu>
                    <DropdownMenuTrigger asChild>
                      <Button variant="ghost" size="icon" className="h-8 w-8">
                        <MoreVertical size={16} />
                      </Button>
                    </DropdownMenuTrigger>
                    <DropdownMenuContent align="end">
                      <DropdownMenuItem>
                        <Eye size={14} className="mr-2" />
                        View Profile
                      </DropdownMenuItem>
                      <DropdownMenuItem>
                        <Edit size={14} className="mr-2" />
                        Edit Contact
                      </DropdownMenuItem>
                      <DropdownMenuItem 
                        className="text-red-500"
                        onClick={() => handleDelete(contact.id)}
                      >
                        <Trash2 size={14} className="mr-2" />
                        Delete Contact
                      </DropdownMenuItem>
                    </DropdownMenuContent>
                  </DropdownMenu>
                </div>

                {/* Company */}
                <div className="flex items-center gap-2 mb-3">
                  <Building2 size={14} className="text-[#7F8C9A] dark:text-[#A8ADB7]" />
                  <span className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                    {contact.company}
                  </span>
                </div>

                {/* Location */}
                {contact.location && (
                  <div className="flex items-center gap-2 mb-3">
                    <MapPin size={14} className="text-[#7F8C9A] dark:text-[#A8ADB7]" />
                    <span className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                      {contact.location}
                    </span>
                  </div>
                )}

                {/* Type Badge */}
                <div className="mb-4">
                  <Badge className={`${getTypeColor(contact.type)} text-white`}>
                    {getTypeLabel(contact.type)}
                  </Badge>
                </div>

                {/* Stats */}
                <div className="grid grid-cols-2 gap-4 mb-4 py-3 border-t border-b border-[#E0E6ED] dark:border-[#404754]">
                  <div>
                    <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7]">
                      Active Deals
                    </div>
                    <div className="text-lg font-semibold text-[#2C3E50] dark:text-[#E8EAED]">
                      {contact.activeDealsCount || 0}
                    </div>
                  </div>
                  <div>
                    <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7]">
                      Total Value
                    </div>
                    <div className="text-lg font-semibold text-[#2C3E50] dark:text-[#E8EAED]">
                      ${((contact.totalValue || 0) / 1000).toFixed(0)}K
                    </div>
                  </div>
                </div>

                {/* Actions */}
                <div className="flex gap-2">
                  <Button
                    size="sm"
                    variant="outline"
                    className="flex-1 border-[#E0E6ED] dark:border-[#404754]"
                    onClick={() => window.location.href = `mailto:${contact.email}`}
                  >
                    <Mail size={14} className="mr-2" />
                    Email
                  </Button>
                  <Button
                    size="sm"
                    variant="outline"
                    className="flex-1 border-[#E0E6ED] dark:border-[#404754]"
                    onClick={() => window.location.href = `tel:${contact.phone}`}
                  >
                    <Phone size={14} className="mr-2" />
                    Call
                  </Button>
                  <Button
                    size="sm"
                    variant="outline"
                    className="border-[#E0E6ED] dark:border-[#404754]"
                  >
                    <MessageSquare size={14} />
                  </Button>
                </div>

                {/* Last Contact */}
                {contact.lastContactDate && (
                  <div className="flex items-center gap-2 mt-3 pt-3 border-t border-[#E0E6ED] dark:border-[#404754]">
                    <Calendar size={12} className="text-[#7F8C9A] dark:text-[#A8ADB7]" />
                    <span className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7]">
                      Last contact: {new Date(contact.lastContactDate).toLocaleDateString()}
                    </span>
                  </div>
                )}
              </CardContent>
            </Card>
          ))}
        </div>
        )}
      </div>
    </CRMLayout>
  );
}
