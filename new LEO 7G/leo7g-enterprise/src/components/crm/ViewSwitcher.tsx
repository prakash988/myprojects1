'use client';

import React from 'react';
import { List, LayoutGrid, Calendar, BarChart3 } from 'lucide-react';
import { cn } from '@/lib/utils';
import { Button } from '@/components/ui/button';

export type ViewType = 'list' | 'grid' | 'timeline' | 'chart';

interface ViewSwitcherProps {
  currentView: ViewType;
  onViewChange: (view: ViewType) => void;
  availableViews?: ViewType[];
}

const viewConfig = {
  list: {
    icon: List,
    label: 'List View',
    description: 'Traditional table layout',
  },
  grid: {
    icon: LayoutGrid,
    label: 'Grid View',
    description: 'Kanban board layout',
  },
  timeline: {
    icon: Calendar,
    label: 'Timeline View',
    description: 'Chronological timeline',
  },
  chart: {
    icon: BarChart3,
    label: 'Chart View',
    description: 'Data visualization',
  },
};

export default function ViewSwitcher({
  currentView,
  onViewChange,
  availableViews = ['list', 'grid', 'timeline', 'chart'],
}: ViewSwitcherProps) {
  return (
    <div className="flex items-center gap-1 bg-[#F8F9FB] dark:bg-[#2A2F38] rounded-lg p-1 border border-[#E0E6ED] dark:border-[#404754]">
      {availableViews.map((view) => {
        const config = viewConfig[view];
        const Icon = config.icon;
        const isActive = currentView === view;

        return (
          <button
            key={view}
            onClick={() => onViewChange(view)}
            className={cn(
              'flex items-center gap-2 px-3 py-2 rounded-md transition-all text-sm font-medium',
              isActive
                ? 'bg-white dark:bg-[#363C47] text-[#5B89F5] shadow-sm'
                : 'text-[#7F8C9A] dark:text-[#A8ADB7] hover:text-[#2C3E50] dark:hover:text-[#E8EAED] hover:bg-white/50 dark:hover:bg-[#363C47]/50'
            )}
            title={config.description}
          >
            <Icon size={16} />
            <span className="hidden sm:inline">{config.label}</span>
          </button>
        );
      })}
    </div>
  );
}
