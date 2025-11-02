'use client';

import React, { useState } from 'react';
import CRMLayout from '@/components/crm/CRMLayout';
import ViewSwitcher, { ViewType } from '@/components/crm/ViewSwitcher';
import { Button } from '@/components/ui/button';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import {
  Plus,
  Download,
  Filter,
  TrendingUp,
  TrendingDown,
  DollarSign,
  Users,
  Target,
  Activity,
} from 'lucide-react';

export default function CRMDashboardPage() {
  const [currentView, setCurrentView] = useState<ViewType>('list');

  const stats = [
    {
      title: 'Total Leads',
      value: '2,543',
      change: '+12.5%',
      trend: 'up',
      icon: Users,
      color: 'bg-blue-500',
    },
    {
      title: 'Active Deals',
      value: '$1.2M',
      change: '+8.2%',
      trend: 'up',
      icon: DollarSign,
      color: 'bg-green-500',
    },
    {
      title: 'Conversion Rate',
      value: '24.8%',
      change: '-2.4%',
      trend: 'down',
      icon: Target,
      color: 'bg-purple-500',
    },
    {
      title: 'Activities',
      value: '1,234',
      change: '+18.7%',
      trend: 'up',
      icon: Activity,
      color: 'bg-orange-500',
    },
  ];

  return (
    <CRMLayout>
      <div className="p-6 space-y-6">
        {/* Page Header */}
        <div className="flex items-center justify-between">
          <div>
            <h1 className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED]">
              CRM Dashboard
            </h1>
            <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
              Overview of your sales pipeline and activities
            </p>
          </div>

          <div className="flex items-center gap-3">
            <ViewSwitcher
              currentView={currentView}
              onViewChange={setCurrentView}
              availableViews={['list', 'grid', 'chart']}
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

        {/* Stats Grid */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
          {stats.map((stat, index) => {
            const Icon = stat.icon;
            return (
              <Card key={index} className="border-[#E0E6ED] dark:border-[#404754]">
                <CardContent className="p-6">
                  <div className="flex items-start justify-between">
                    <div>
                      <p className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] font-medium">
                        {stat.title}
                      </p>
                      <p className="text-2xl font-bold text-[#2C3E50] dark:text-[#E8EAED] mt-2">
                        {stat.value}
                      </p>
                      <div className="flex items-center gap-1 mt-2">
                        {stat.trend === 'up' ? (
                          <TrendingUp size={14} className="text-[#2ECC71]" />
                        ) : (
                          <TrendingDown size={14} className="text-[#E74C3C]" />
                        )}
                        <span
                          className={`text-sm font-medium ${
                            stat.trend === 'up' ? 'text-[#2ECC71]' : 'text-[#E74C3C]'
                          }`}
                        >
                          {stat.change}
                        </span>
                        <span className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7]">
                          vs last month
                        </span>
                      </div>
                    </div>
                    <div className={`${stat.color} p-3 rounded-lg`}>
                      <Icon size={24} className="text-white" />
                    </div>
                  </div>
                </CardContent>
              </Card>
            );
          })}
        </div>

        {/* Content Area - Changes based on view type */}
        <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
          {/* Recent Leads */}
          <Card className="lg:col-span-2 border-[#E0E6ED] dark:border-[#404754]">
            <CardHeader>
              <CardTitle className="text-lg">Recent Leads</CardTitle>
            </CardHeader>
            <CardContent>
              <div className="space-y-4">
                {[
                  {
                    name: 'Acme Corporation',
                    contact: 'John Smith',
                    value: '$45,000',
                    status: 'Hot',
                    statusColor: 'bg-red-500',
                  },
                  {
                    name: 'Tech Solutions Inc',
                    contact: 'Sarah Johnson',
                    value: '$32,000',
                    status: 'Warm',
                    statusColor: 'bg-orange-500',
                  },
                  {
                    name: 'Global Industries',
                    contact: 'Mike Davis',
                    value: '$78,000',
                    status: 'Hot',
                    statusColor: 'bg-red-500',
                  },
                  {
                    name: 'Startup Labs',
                    contact: 'Emily Brown',
                    value: '$12,000',
                    status: 'Cold',
                    statusColor: 'bg-blue-500',
                  },
                ].map((lead, index) => (
                  <div
                    key={index}
                    className="flex items-center justify-between p-4 bg-[#F8F9FB] dark:bg-[#363C47] rounded-lg hover:bg-[#ECEFF4] dark:hover:bg-[#404754] transition-colors cursor-pointer"
                  >
                    <div className="flex-1">
                      <div className="font-medium text-[#2C3E50] dark:text-[#E8EAED]">
                        {lead.name}
                      </div>
                      <div className="text-sm text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
                        {lead.contact}
                      </div>
                    </div>
                    <div className="flex items-center gap-4">
                      <div className="text-right">
                        <div className="font-semibold text-[#2C3E50] dark:text-[#E8EAED]">
                          {lead.value}
                        </div>
                        <div
                          className={`${lead.statusColor} text-white text-xs px-2 py-1 rounded mt-1 inline-block`}
                        >
                          {lead.status}
                        </div>
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            </CardContent>
          </Card>

          {/* Upcoming Activities */}
          <Card className="border-[#E0E6ED] dark:border-[#404754]">
            <CardHeader>
              <CardTitle className="text-lg">Upcoming Activities</CardTitle>
            </CardHeader>
            <CardContent>
              <div className="space-y-4">
                {[
                  {
                    title: 'Follow-up Call',
                    company: 'Acme Corp',
                    time: 'Today, 2:00 PM',
                    type: 'call',
                  },
                  {
                    title: 'Demo Meeting',
                    company: 'Tech Solutions',
                    time: 'Tomorrow, 10:00 AM',
                    type: 'meeting',
                  },
                  {
                    title: 'Send Proposal',
                    company: 'Global Industries',
                    time: 'Tomorrow, 3:00 PM',
                    type: 'task',
                  },
                ].map((activity, index) => (
                  <div key={index} className="flex items-start gap-3">
                    <div
                      className={`w-2 h-2 rounded-full mt-2 ${
                        activity.type === 'call'
                          ? 'bg-blue-500'
                          : activity.type === 'meeting'
                          ? 'bg-green-500'
                          : 'bg-orange-500'
                      }`}
                    />
                    <div className="flex-1">
                      <div className="font-medium text-sm text-[#2C3E50] dark:text-[#E8EAED]">
                        {activity.title}
                      </div>
                      <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
                        {activity.company}
                      </div>
                      <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
                        {activity.time}
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            </CardContent>
          </Card>
        </div>
      </div>
    </CRMLayout>
  );
}
