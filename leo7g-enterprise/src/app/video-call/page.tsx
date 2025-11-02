'use client';

import React, { useState, useEffect } from 'react';
import { useSession } from 'next-auth/react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Avatar, AvatarFallback, AvatarImage } from '@/components/ui/avatar';
import { 
  Video, 
  Calendar, 
  Clock, 
  User, 
  Package, 
  Phone,
  MessageCircle,
  Plus
} from 'lucide-react';
import Link from 'next/link';

interface CallSession {
  id: string;
  channelName: string;
  type: 'demo' | 'support' | 'consultation';
  status: 'scheduled' | 'active' | 'ended';
  hostId: string;
  customerId: string;
  scheduledTime: string;
  startedAt?: string;
  endedAt?: string;
  host: {
    name: string;
    email: string;
    image?: string;
  };
  customer: {
    name: string;
    email: string;
    image?: string;
  };
  product?: {
    id: string;
    name: string;
    image?: string;
  };
}

export default function VideoCallsPage() {
  const { data: session } = useSession();
  const [calls, setCalls] = useState<CallSession[]>([]);
  const [loading, setLoading] = useState(true);
  const [filter, setFilter] = useState<'all' | 'scheduled' | 'active' | 'ended'>('all');

  useEffect(() => {
    const loadCalls = async () => {
      try {
        const response = await fetch('/api/video-call/session');
        if (response.ok) {
          const data = await response.json();
          if (data.success) {
            setCalls(data.sessions);
          }
        }
      } catch (error) {
        console.error('Failed to load calls:', error);
      } finally {
        setLoading(false);
      }
    };

    if (session) {
      loadCalls();
    }
  }, [session]);

  const filteredCalls = calls.filter(call => {
    if (filter === 'all') return true;
    return call.status === filter;
  });

  const getStatusColor = (status: string) => {
    switch (status) {
      case 'scheduled': return 'bg-blue-100 text-blue-800';
      case 'active': return 'bg-green-100 text-green-800';
      case 'ended': return 'bg-gray-100 text-gray-800';
      default: return 'bg-gray-100 text-gray-800';
    }
  };

  const getTypeIcon = (type: string) => {
    switch (type) {
      case 'demo': return <Package className="h-4 w-4" />;
      case 'support': return <MessageCircle className="h-4 w-4" />;
      case 'consultation': return <Phone className="h-4 w-4" />;
      default: return <Video className="h-4 w-4" />;
    }
  };

  const canJoinCall = (call: CallSession) => {
    const isHost = call.hostId === session?.user?.id;
    const isCustomer = call.customerId === session?.user?.id;
    const isScheduledOrActive = call.status === 'scheduled' || call.status === 'active';
    
    return (isHost || isCustomer) && isScheduledOrActive;
  };

  if (loading) {
    return (
      <div className="container mx-auto px-4 py-8">
        <div className="space-y-4">
          {[1, 2, 3].map((i) => (
            <Card key={i} className="animate-pulse">
              <CardContent className="p-6">
                <div className="flex items-center space-x-4">
                  <div className="w-12 h-12 bg-gray-200 rounded-full"></div>
                  <div className="flex-1 space-y-2">
                    <div className="h-4 bg-gray-200 rounded w-1/3"></div>
                    <div className="h-3 bg-gray-200 rounded w-1/2"></div>
                  </div>
                </div>
              </CardContent>
            </Card>
          ))}
        </div>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      {/* Header */}
      <div className="flex items-center justify-between mb-8">
        <div>
          <h1 className="text-3xl font-bold text-gray-900">Video Calls</h1>
          <p className="text-gray-600 mt-1">
            Manage your video call sessions
          </p>
        </div>
        
        {(session?.user?.role === 'EMPLOYEE' || session?.user?.role === 'SUPPORT') && (
          <Button asChild>
            <Link href="/video-call/schedule">
              <Plus className="mr-2 h-4 w-4" />
              Schedule Call
            </Link>
          </Button>
        )}
      </div>

      {/* Filters */}
      <div className="flex space-x-2 mb-6">
        {['all', 'scheduled', 'active', 'ended'].map((filterOption) => (
          <Button
            key={filterOption}
            variant={filter === filterOption ? 'default' : 'outline'}
            size="sm"
            onClick={() => setFilter(filterOption as any)}
          >
            {filterOption.charAt(0).toUpperCase() + filterOption.slice(1)}
          </Button>
        ))}
      </div>

      {/* Call List */}
      {filteredCalls.length === 0 ? (
        <Card>
          <CardContent className="py-8 text-center">
            <Video className="mx-auto h-12 w-12 text-gray-400 mb-4" />
            <h3 className="text-lg font-medium text-gray-900 mb-2">
              No video calls found
            </h3>
            <p className="text-gray-600">
              {filter === 'all' 
                ? 'You don\'t have any video calls scheduled.'
                : `No ${filter} video calls found.`
              }
            </p>
          </CardContent>
        </Card>
      ) : (
        <div className="space-y-4">
          {filteredCalls.map((call) => (
            <Card key={call.id} className="overflow-hidden">
              <CardContent className="p-6">
                <div className="flex items-center justify-between">
                  <div className="flex items-center space-x-4">
                    {/* Call Type Icon */}
                    <div className="flex-shrink-0">
                      <div className="w-12 h-12 bg-blue-100 rounded-full flex items-center justify-center">
                        {getTypeIcon(call.type)}
                      </div>
                    </div>

                    {/* Call Details */}
                    <div className="flex-1 min-w-0">
                      <div className="flex items-center space-x-2 mb-1">
                        <h3 className="text-lg font-medium text-gray-900">
                          {call.type === 'demo' && 'Product Demo'}
                          {call.type === 'support' && 'Technical Support'}
                          {call.type === 'consultation' && 'Business Consultation'}
                        </h3>
                        <Badge className={getStatusColor(call.status)}>
                          {call.status}
                        </Badge>
                      </div>

                      <div className="flex items-center space-x-4 text-sm text-gray-600">
                        <div className="flex items-center space-x-1">
                          <Calendar className="h-4 w-4" />
                          <span>
                            {new Date(call.scheduledTime).toLocaleDateString()}
                          </span>
                        </div>
                        <div className="flex items-center space-x-1">
                          <Clock className="h-4 w-4" />
                          <span>
                            {new Date(call.scheduledTime).toLocaleTimeString()}
                          </span>
                        </div>
                      </div>

                      {/* Participants */}
                      <div className="flex items-center space-x-4 mt-3">
                        <div className="flex items-center space-x-2">
                          <Avatar className="h-6 w-6">
                            <AvatarImage src={call.host.image} />
                            <AvatarFallback>
                              {call.host.name.charAt(0)}
                            </AvatarFallback>
                          </Avatar>
                          <span className="text-sm text-gray-600">
                            {call.host.name} (Host)
                          </span>
                        </div>
                        
                        <div className="flex items-center space-x-2">
                          <Avatar className="h-6 w-6">
                            <AvatarImage src={call.customer.image} />
                            <AvatarFallback>
                              {call.customer.name.charAt(0)}
                            </AvatarFallback>
                          </Avatar>
                          <span className="text-sm text-gray-600">
                            {call.customer.name}
                          </span>
                        </div>
                      </div>

                      {/* Product Info */}
                      {call.product && (
                        <div className="mt-2">
                          <div className="flex items-center space-x-2 text-sm text-gray-600">
                            <Package className="h-4 w-4" />
                            <span>{call.product.name}</span>
                          </div>
                        </div>
                      )}
                    </div>
                  </div>

                  {/* Actions */}
                  <div className="flex-shrink-0">
                    {canJoinCall(call) && (
                      <Button asChild>
                        <Link href={`/video-call/${call.id}`}>
                          <Video className="mr-2 h-4 w-4" />
                          {call.status === 'active' ? 'Join Call' : 'Start Call'}
                        </Link>
                      </Button>
                    )}
                  </div>
                </div>
              </CardContent>
            </Card>
          ))}
        </div>
      )}
    </div>
  );
}