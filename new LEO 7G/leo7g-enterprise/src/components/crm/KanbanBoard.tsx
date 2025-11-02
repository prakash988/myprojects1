'use client';

import React, { useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import { Button } from '@/components/ui/button';
import {
  Building2,
  User,
  Calendar,
  DollarSign,
  MoreVertical,
  TrendingUp,
} from 'lucide-react';
import { type Deal } from '@/lib/api/crm';

interface KanbanBoardProps {
  deals: Deal[];
  onStageUpdate: (dealId: string, newStage: string) => Promise<void>;
  onDelete: (dealId: string) => Promise<void>;
}

const stages = [
  'QUALIFICATION',
  'PROPOSAL', 
  'NEGOTIATION',
  'CLOSED_WON',
  'CLOSED_LOST',
];

const stageColors: Record<string, string> = {
  QUALIFICATION: 'bg-blue-500',
  PROPOSAL: 'bg-purple-500',
  NEGOTIATION: 'bg-orange-500',
  CLOSED_WON: 'bg-green-500',
  CLOSED_LOST: 'bg-red-500',
};

const stageLabels: Record<string, string> = {
  QUALIFICATION: 'Qualification',
  PROPOSAL: 'Proposal',
  NEGOTIATION: 'Negotiation',
  CLOSED_WON: 'Closed Won',
  CLOSED_LOST: 'Closed Lost',
};

export default function KanbanBoard({ deals, onStageUpdate, onDelete }: KanbanBoardProps) {
  const [draggedDeal, setDraggedDeal] = useState<Deal | null>(null);

  const handleDragStart = (deal: Deal) => {
    setDraggedDeal(deal);
  };

  const handleDragOver = (e: React.DragEvent) => {
    e.preventDefault();
  };

  const handleDrop = async (targetStage: string) => {
    if (!draggedDeal || draggedDeal.stage === targetStage) {
      setDraggedDeal(null);
      return;
    }

    // Call the API to update stage
    await onStageUpdate(draggedDeal.id, targetStage);
    setDraggedDeal(null);
  };

  const getDealsByStage = (stage: string) => {
    return deals.filter((deal) => deal.stage === stage);
  };

  const getStageValue = (stage: string) => {
    return getDealsByStage(stage).reduce((sum, deal) => sum + (deal.value || 0), 0);
  };

  return (
    <div className="flex gap-4 overflow-x-auto pb-4">
      {stages.map((stage) => {
        const stageDeals = getDealsByStage(stage);
        const stageValue = getStageValue(stage);

        return (
          <div
            key={stage}
            className="flex-shrink-0 w-80"
            onDragOver={handleDragOver}
            onDrop={() => handleDrop(stage)}
          >
            <Card className="border-[#E0E6ED] dark:border-[#404754] h-full">
              <CardHeader className="pb-3">
                <div className="flex items-center justify-between">
                  <div className="flex items-center gap-2">
                    <div
                      className={`w-3 h-3 rounded-full ${stageColors[stage]}`}
                    />
                    <CardTitle className="text-sm font-semibold text-[#2C3E50] dark:text-[#E8EAED]">
                      {stageLabels[stage]}
                    </CardTitle>
                    <Badge
                      variant="secondary"
                      className="bg-[#F8F9FB] dark:bg-[#363C47] text-[#7F8C9A] dark:text-[#A8ADB7]"
                    >
                      {stageDeals.length}
                    </Badge>
                  </div>
                </div>
                <div className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7] mt-2">
                  ${(stageValue / 1000).toFixed(0)}K total value
                </div>
              </CardHeader>

              <CardContent className="space-y-3 min-h-[500px]">
                {stageDeals.map((deal) => (
                  <Card
                    key={deal.id}
                    draggable
                    onDragStart={() => handleDragStart(deal)}
                    className="border-[#E0E6ED] dark:border-[#404754] cursor-grab active:cursor-grabbing hover:shadow-md transition-shadow bg-white dark:bg-[#2A2F38]"
                  >
                    <CardContent className="p-4">
                      {/* Header */}
                      <div className="flex items-start justify-between mb-3">
                        <h4 className="font-medium text-sm text-[#2C3E50] dark:text-[#E8EAED] line-clamp-2">
                          {deal.title}
                        </h4>
                        <Button
                          variant="ghost"
                          size="icon"
                          className="h-6 w-6 -mt-1 -mr-1 flex-shrink-0"
                        >
                          <MoreVertical size={14} />
                        </Button>
                      </div>

                      {/* Company */}
                      <div className="flex items-center gap-2 mb-2">
                        <Building2 size={12} className="text-[#7F8C9A] dark:text-[#A8ADB7]" />
                        <span className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7]">
                          {deal.company}
                        </span>
                      </div>

                      {/* Value */}
                      <div className="flex items-center gap-2 mb-3">
                        <DollarSign size={12} className="text-[#2ECC71]" />
                        <span className="text-sm font-semibold text-[#2C3E50] dark:text-[#E8EAED]">
                          ${(deal.value || 0).toLocaleString()}
                        </span>
                      </div>

                      {/* Probability Bar */}
                      <div className="mb-3">
                        <div className="flex items-center justify-between mb-1">
                          <span className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7]">
                            Probability
                          </span>
                          <span className="text-xs font-medium text-[#2C3E50] dark:text-[#E8EAED]">
                            {deal.probability || 0}%
                          </span>
                        </div>
                        <div className="w-full h-1.5 bg-[#E0E6ED] dark:bg-[#404754] rounded-full overflow-hidden">
                          <div
                            className="h-full bg-[#5B89F5] transition-all"
                            style={{ width: `${deal.probability || 0}%` }}
                          />
                        </div>
                      </div>

                      {/* Footer */}
                      <div className="flex items-center justify-between pt-3 border-t border-[#E0E6ED] dark:border-[#404754]">
                        <div className="flex items-center gap-1">
                          <User size={12} className="text-[#7F8C9A] dark:text-[#A8ADB7]" />
                          <span className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7]">
                            {deal.assignedTo?.name ? deal.assignedTo.name.split(' ')[0] : '-'}
                          </span>
                        </div>
                        <div className="flex items-center gap-1">
                          <Calendar size={12} className="text-[#7F8C9A] dark:text-[#A8ADB7]" />
                          <span className="text-xs text-[#7F8C9A] dark:text-[#A8ADB7]">
                            {deal.expectedCloseDate 
                              ? new Date(deal.expectedCloseDate).toLocaleDateString('en-US', {
                                  month: 'short',
                                  day: 'numeric',
                                })
                              : '-'
                            }
                          </span>
                        </div>
                      </div>
                    </CardContent>
                  </Card>
                ))}

                {/* Empty State */}
                {stageDeals.length === 0 && (
                  <div className="text-center py-8 text-sm text-[#7F8C9A] dark:text-[#A8ADB7]">
                    No deals in this stage
                  </div>
                )}
              </CardContent>
            </Card>
          </div>
        );
      })}
    </div>
  );
}
