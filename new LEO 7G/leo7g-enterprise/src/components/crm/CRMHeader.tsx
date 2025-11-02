'use client';

import React from 'react';
import { Search, Bell, Sun, Moon, Settings, HelpCircle, User } from 'lucide-react';
import { useTheme } from 'next-themes';
import { Button } from '@/components/ui/button';
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuLabel,
  DropdownMenuSeparator,
  DropdownMenuTrigger,
} from '@/components/ui/dropdown-menu';
import { Badge } from '@/components/ui/badge';

export default function CRMHeader() {
  const { theme, setTheme } = useTheme();
  const [notifications, setNotifications] = React.useState(3);

  return (
    <header className="h-16 bg-white dark:bg-[#2A2F38] border-b border-[#E0E6ED] dark:border-[#404754] px-6 flex items-center justify-between">
      {/* Left Section - Search */}
      <div className="flex-1 max-w-2xl">
        <div className="relative">
          <Search
            size={18}
            className="absolute left-3 top-1/2 -translate-y-1/2 text-[#7F8C9A] dark:text-[#A8ADB7]"
          />
          <input
            type="text"
            placeholder="Search leads, contacts, deals..."
            className="w-full pl-10 pr-4 py-2 text-sm bg-[#F8F9FB] dark:bg-[#363C47] border border-[#E0E6ED] dark:border-[#404754] rounded-lg focus:outline-none focus:border-[#5B89F5] focus:ring-2 focus:ring-[#5B89F5]/20 text-[#2C3E50] dark:text-[#E8EAED]"
          />
        </div>
      </div>

      {/* Right Section - Actions */}
      <div className="flex items-center gap-2 ml-4">
        {/* Theme Toggle */}
        <DropdownMenu>
          <DropdownMenuTrigger asChild>
            <Button
              variant="ghost"
              size="icon"
              className="h-9 w-9 hover:bg-[#F8F9FB] dark:hover:bg-[#363C47]"
            >
              {theme === 'dark' ? (
                <Moon size={18} className="text-[#7F8C9A] dark:text-[#A8ADB7]" />
              ) : (
                <Sun size={18} className="text-[#7F8C9A]" />
              )}
            </Button>
          </DropdownMenuTrigger>
          <DropdownMenuContent align="end">
            <DropdownMenuItem onClick={() => setTheme('light')}>
              <Sun size={16} className="mr-2" />
              Day Mode
            </DropdownMenuItem>
            <DropdownMenuItem onClick={() => setTheme('dark')}>
              <Moon size={16} className="mr-2" />
              Night Mode
            </DropdownMenuItem>
            <DropdownMenuItem onClick={() => setTheme('system')}>
              <Settings size={16} className="mr-2" />
              Auto Mode
            </DropdownMenuItem>
          </DropdownMenuContent>
        </DropdownMenu>

        {/* Notifications */}
        <DropdownMenu>
          <DropdownMenuTrigger asChild>
            <Button
              variant="ghost"
              size="icon"
              className="h-9 w-9 hover:bg-[#F8F9FB] dark:hover:bg-[#363C47] relative"
            >
              <Bell size={18} className="text-[#7F8C9A] dark:text-[#A8ADB7]" />
              {notifications > 0 && (
                <Badge
                  className="absolute -top-1 -right-1 h-5 w-5 p-0 flex items-center justify-center bg-[#E74C3C] text-white text-xs"
                >
                  {notifications}
                </Badge>
              )}
            </Button>
          </DropdownMenuTrigger>
          <DropdownMenuContent align="end" className="w-80">
            <DropdownMenuLabel>Notifications</DropdownMenuLabel>
            <DropdownMenuSeparator />
            <div className="max-h-96 overflow-y-auto">
              <DropdownMenuItem className="flex-col items-start py-3">
                <div className="font-medium text-sm">New lead assigned</div>
                <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
                  John Smith - Acme Corp. has been assigned to you
                </div>
                <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
                  2 hours ago
                </div>
              </DropdownMenuItem>
              <DropdownMenuItem className="flex-col items-start py-3">
                <div className="font-medium text-sm">Deal closed</div>
                <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
                  Enterprise Software deal won - $50,000
                </div>
                <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
                  5 hours ago
                </div>
              </DropdownMenuItem>
              <DropdownMenuItem className="flex-col items-start py-3">
                <div className="font-medium text-sm">Task due soon</div>
                <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
                  Follow up call with Tech Solutions due tomorrow
                </div>
                <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-1">
                  1 day ago
                </div>
              </DropdownMenuItem>
            </div>
            <DropdownMenuSeparator />
            <DropdownMenuItem className="justify-center text-[#5B89F5]">
              View all notifications
            </DropdownMenuItem>
          </DropdownMenuContent>
        </DropdownMenu>

        {/* Help */}
        <Button
          variant="ghost"
          size="icon"
          className="h-9 w-9 hover:bg-[#F8F9FB] dark:hover:bg-[#363C47]"
        >
          <HelpCircle size={18} className="text-[#7F8C9A] dark:text-[#A8ADB7]" />
        </Button>

        {/* User Menu */}
        <DropdownMenu>
          <DropdownMenuTrigger asChild>
            <Button
              variant="ghost"
              size="icon"
              className="h-9 w-9 rounded-full hover:bg-[#F8F9FB] dark:hover:bg-[#363C47]"
            >
              <div className="h-8 w-8 rounded-full bg-[#5B89F5] flex items-center justify-center text-white text-sm font-medium">
                JD
              </div>
            </Button>
          </DropdownMenuTrigger>
          <DropdownMenuContent align="end" className="w-56">
            <DropdownMenuLabel>
              <div className="flex flex-col">
                <span className="font-medium">John Doe</span>
                <span className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] font-normal">
                  john.doe@company.com
                </span>
              </div>
            </DropdownMenuLabel>
            <DropdownMenuSeparator />
            <DropdownMenuItem>
              <User size={16} className="mr-2" />
              Profile
            </DropdownMenuItem>
            <DropdownMenuItem>
              <Settings size={16} className="mr-2" />
              Settings
            </DropdownMenuItem>
            <DropdownMenuSeparator />
            <DropdownMenuItem className="text-red-500">
              Sign out
            </DropdownMenuItem>
          </DropdownMenuContent>
        </DropdownMenu>
      </div>
    </header>
  );
}
