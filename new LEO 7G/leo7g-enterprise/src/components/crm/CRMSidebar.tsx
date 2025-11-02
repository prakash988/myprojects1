'use client';

import React, { useState } from 'react';
import Link from 'next/link';
import { usePathname } from 'next/navigation';
import {
  LayoutDashboard,
  Users,
  UserPlus,
  Briefcase,
  CheckSquare,
  Calendar,
  BarChart3,
  Settings,
  ChevronDown,
  ChevronRight,
  Plus,
  MoreHorizontal,
  Folder,
  MessageSquare,
  Phone,
  Mail,
  FileText,
  Target,
  TrendingUp
} from 'lucide-react';
import { cn } from '@/lib/utils';
import { Button } from '@/components/ui/button';
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuSeparator,
  DropdownMenuTrigger,
} from '@/components/ui/dropdown-menu';

interface Module {
  id: string;
  name: string;
  icon: React.ReactNode;
  href: string;
  count?: number;
  subModules?: Module[];
}

interface ModuleGroup {
  name: string;
  modules: Module[];
  isCollapsed?: boolean;
}

export default function CRMSidebar() {
  const pathname = usePathname();
  const [collapsedGroups, setCollapsedGroups] = useState<Set<string>>(new Set());

  const moduleGroups: ModuleGroup[] = [
    {
      name: 'Core Modules',
      modules: [
        {
          id: 'dashboard',
          name: 'Dashboard',
          icon: <LayoutDashboard size={20} />,
          href: '/crm/dashboard',
        },
        {
          id: 'leads',
          name: 'Leads',
          icon: <UserPlus size={20} />,
          href: '/crm/leads',
          count: 24,
        },
        {
          id: 'contacts',
          name: 'Contacts',
          icon: <Users size={20} />,
          href: '/crm/contacts',
          count: 156,
        },
        {
          id: 'deals',
          name: 'Deals',
          icon: <Briefcase size={20} />,
          href: '/crm/deals',
          count: 42,
        },
        {
          id: 'tasks',
          name: 'Tasks',
          icon: <CheckSquare size={20} />,
          href: '/crm/tasks',
          count: 18,
        },
      ],
    },
    {
      name: 'Engagement',
      modules: [
        {
          id: 'calendar',
          name: 'Calendar',
          icon: <Calendar size={20} />,
          href: '/crm/calendar',
        },
        {
          id: 'interactions',
          name: 'Interactions',
          icon: <MessageSquare size={20} />,
          href: '/crm/interactions',
        },
        {
          id: 'calls',
          name: 'Calls',
          icon: <Phone size={20} />,
          href: '/crm/calls',
        },
        {
          id: 'emails',
          name: 'Emails',
          icon: <Mail size={20} />,
          href: '/crm/emails',
        },
      ],
    },
    {
      name: 'Analytics',
      modules: [
        {
          id: 'reports',
          name: 'Reports',
          icon: <BarChart3 size={20} />,
          href: '/crm/reports',
        },
        {
          id: 'forecasting',
          name: 'Forecasting',
          icon: <TrendingUp size={20} />,
          href: '/crm/forecasting',
        },
        {
          id: 'goals',
          name: 'Goals',
          icon: <Target size={20} />,
          href: '/crm/goals',
        },
      ],
    },
  ];

  const toggleGroup = (groupName: string) => {
    const newCollapsed = new Set(collapsedGroups);
    if (newCollapsed.has(groupName)) {
      newCollapsed.delete(groupName);
    } else {
      newCollapsed.add(groupName);
    }
    setCollapsedGroups(newCollapsed);
  };

  return (
    <div className="w-64 h-screen bg-[#2A2F38] text-[#E8EAED] flex flex-col border-r border-[#404754]">
      {/* Sidebar Header */}
      <div className="p-4 border-b border-[#404754]">
        <div className="flex items-center justify-between mb-3">
          <h2 className="text-lg font-semibold">CRM</h2>
          <Button
            size="sm"
            className="h-8 w-8 p-0 bg-[#5B89F5] hover:bg-[#4A75D9]"
          >
            <Plus size={16} />
          </Button>
        </div>
        
        {/* Search Bar */}
        <div className="relative">
          <input
            type="text"
            placeholder="Search modules..."
            className="w-full px-3 py-2 text-sm bg-[#363C47] border border-[#404754] rounded-md focus:outline-none focus:border-[#5B89F5] focus:ring-1 focus:ring-[#5B89F5]"
          />
        </div>
      </div>

      {/* Module Groups */}
      <div className="flex-1 overflow-y-auto py-2">
        {moduleGroups.map((group) => (
          <div key={group.name} className="mb-2">
            {/* Group Header */}
            <button
              onClick={() => toggleGroup(group.name)}
              className="w-full px-4 py-2 flex items-center justify-between text-xs font-semibold text-[#A8ADB7] hover:text-[#E8EAED] transition-colors"
            >
              <span>{group.name}</span>
              {collapsedGroups.has(group.name) ? (
                <ChevronRight size={14} />
              ) : (
                <ChevronDown size={14} />
              )}
            </button>

            {/* Modules in Group */}
            {!collapsedGroups.has(group.name) && (
              <div className="space-y-0.5 px-2">
                {group.modules.map((module) => (
                  <div key={module.id}>
                    <Link href={module.href}>
                      <div
                        className={cn(
                          'flex items-center justify-between px-3 py-2.5 rounded-md transition-all group cursor-pointer',
                          pathname === module.href
                            ? 'bg-[#5B89F5] text-white border-l-4 border-[#4A75D9]'
                            : 'hover:bg-[#363C47] text-[#E8EAED]'
                        )}
                      >
                        <div className="flex items-center gap-3 flex-1 min-w-0">
                          <div className={cn(
                            'flex-shrink-0',
                            pathname === module.href ? 'text-white' : 'text-[#A8ADB7] group-hover:text-[#5B89F5]'
                          )}>
                            {module.icon}
                          </div>
                          <span className="text-sm font-medium truncate">
                            {module.name}
                          </span>
                        </div>

                        <div className="flex items-center gap-2 flex-shrink-0">
                          {module.count !== undefined && (
                            <span className={cn(
                              'text-xs px-2 py-0.5 rounded-full',
                              pathname === module.href
                                ? 'bg-white/20 text-white'
                                : 'bg-[#363C47] text-[#A8ADB7]'
                            )}>
                              {module.count}
                            </span>
                          )}

                          <DropdownMenu>
                            <DropdownMenuTrigger asChild>
                              <button
                                className={cn(
                                  'p-1 rounded opacity-0 group-hover:opacity-100 transition-opacity',
                                  'hover:bg-[#404754]'
                                )}
                                onClick={(e) => e.preventDefault()}
                              >
                                <MoreHorizontal size={14} />
                              </button>
                            </DropdownMenuTrigger>
                            <DropdownMenuContent align="end" className="w-56">
                              <DropdownMenuItem>
                                <Settings size={14} className="mr-2" />
                                Configure Module
                              </DropdownMenuItem>
                              <DropdownMenuItem>
                                <FileText size={14} className="mr-2" />
                                Edit Layout
                              </DropdownMenuItem>
                              <DropdownMenuSeparator />
                              <DropdownMenuItem>
                                <Folder size={14} className="mr-2" />
                                Move to Folder
                              </DropdownMenuItem>
                              <DropdownMenuItem className="text-red-500">
                                Hide Module
                              </DropdownMenuItem>
                            </DropdownMenuContent>
                          </DropdownMenu>
                        </div>
                      </div>
                    </Link>
                  </div>
                ))}
              </div>
            )}
          </div>
        ))}
      </div>

      {/* Sidebar Footer */}
      <div className="p-4 border-t border-[#404754]">
        <Link href="/crm/settings">
          <div className="flex items-center gap-3 px-3 py-2.5 rounded-md hover:bg-[#363C47] transition-colors cursor-pointer">
            <Settings size={20} className="text-[#A8ADB7]" />
            <span className="text-sm font-medium">Settings</span>
          </div>
        </Link>
      </div>
    </div>
  );
}
