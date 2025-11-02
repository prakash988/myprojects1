'use client';

import React, { useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import { Badge } from '@/components/ui/badge';
import { Alert, AlertDescription } from '@/components/ui/alert';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import {
  Search,
  Package,
  Truck,
  MapPin,
  Clock,
  CheckCircle,
  AlertTriangle,
  Phone,
  Mail,
  ExternalLink,
  RefreshCw
} from 'lucide-react';
import { format } from 'date-fns';
import { toast } from 'sonner';

interface TrackingEvent {
  timestamp: string;
  status: string;
  description: string;
  location?: string;
  code?: string;
}

interface DeliveryStatus {
  orderId: string;
  trackingNumber: string;
  provider: string;
  currentStatus: 'pending' | 'picked_up' | 'in_transit' | 'out_for_delivery' | 'delivered' | 'failed' | 'returned';
  estimatedDelivery?: string;
  actualDelivery?: string;
  events: TrackingEvent[];
  lastUpdated: string;
  recipientName?: string;
  recipientAddress?: string;
  recipientPhone?: string;
}

export default function TrackingPage() {
  const [trackingNumber, setTrackingNumber] = useState('');
  const [trackingData, setTrackingData] = useState<DeliveryStatus | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const handleTrackShipment = async () => {
    if (!trackingNumber.trim()) {
      toast.error('Please enter a tracking number');
      return;
    }

    setLoading(true);
    setError(null);

    try {
      const response = await fetch(`/api/delivery/track?trackingNumber=${trackingNumber}`);
      const result = await response.json();

      if (!response.ok) {
        throw new Error(result.error || 'Failed to track shipment');
      }

      setTrackingData(result.data);
      toast.success('Tracking information loaded successfully');
    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to track shipment';
      setError(errorMessage);
      toast.error(errorMessage);
    } finally {
      setLoading(false);
    }
  };

  const getStatusIcon = (status: string) => {
    switch (status.toLowerCase()) {
      case 'pending': return <Clock className="h-4 w-4" />;
      case 'picked_up': return <Package className="h-4 w-4" />;
      case 'in_transit': return <Truck className="h-4 w-4" />;
      case 'out_for_delivery': return <MapPin className="h-4 w-4" />;
      case 'delivered': return <CheckCircle className="h-4 w-4" />;
      case 'failed': case 'returned': return <AlertTriangle className="h-4 w-4" />;
      default: return <Package className="h-4 w-4" />;
    }
  };

  const getStatusColor = (status: string) => {
    switch (status.toLowerCase()) {
      case 'pending': return 'bg-yellow-100 text-yellow-800';
      case 'picked_up': return 'bg-blue-100 text-blue-800';
      case 'in_transit': return 'bg-purple-100 text-purple-800';
      case 'out_for_delivery': return 'bg-orange-100 text-orange-800';
      case 'delivered': return 'bg-green-100 text-green-800';
      case 'failed': case 'returned': return 'bg-red-100 text-red-800';
      default: return 'bg-gray-100 text-gray-800';
    }
  };

  const getStatusProgress = (status: string) => {
    const statusMap: Record<string, number> = {
      'pending': 0,
      'picked_up': 25,
      'in_transit': 50,
      'out_for_delivery': 75,
      'delivered': 100,
      'failed': 0,
      'returned': 0
    };
    return statusMap[status.toLowerCase()] || 0;
  };

  return (
    <div className="min-h-screen bg-gray-50">
      <div className="container mx-auto px-4 py-8">
        {/* Header */}
        <div className="text-center mb-8">
          <h1 className="text-3xl font-bold text-gray-900 mb-2">Track Your Order</h1>
          <p className="text-gray-600">Enter your tracking number to get real-time delivery updates</p>
        </div>

        {/* Search Section */}
        <Card className="mb-8">
          <CardContent className="p-6">
            <div className="flex flex-col md:flex-row gap-4">
              <div className="flex-1">
                <Input
                  placeholder="Enter tracking number (e.g., BD12345678ABCD)"
                  value={trackingNumber}
                  onChange={(e) => setTrackingNumber(e.target.value)}
                  onKeyPress={(e) => e.key === 'Enter' && handleTrackShipment()}
                  className="text-lg h-12"
                />
              </div>
              <Button
                onClick={handleTrackShipment}
                disabled={loading}
                className="h-12 px-8"
              >
                {loading && <RefreshCw className="mr-2 h-4 w-4 animate-spin" />}
                <Search className="mr-2 h-4 w-4" />
                Track Shipment
              </Button>
            </div>
          </CardContent>
        </Card>

        {/* Error Alert */}
        {error && (
          <Alert variant="destructive" className="mb-6">
            <AlertTriangle className="h-4 w-4" />
            <AlertDescription>{error}</AlertDescription>
          </Alert>
        )}

        {/* Tracking Results */}
        {trackingData && (
          <div className="space-y-6">
            {/* Status Overview */}
            <Card>
              <CardHeader>
                <div className="flex items-center justify-between">
                  <CardTitle className="text-xl">Shipment Status</CardTitle>
                  <Badge className={getStatusColor(trackingData.currentStatus)}>
                    {trackingData.currentStatus.replace('_', ' ').toUpperCase()}
                  </Badge>
                </div>
              </CardHeader>
              <CardContent>
                <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-6">
                  <div>
                    <p className="text-sm text-gray-600">Tracking Number</p>
                    <p className="font-semibold">{trackingData.trackingNumber}</p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-600">Carrier</p>
                    <p className="font-semibold">{trackingData.provider}</p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-600">
                      {trackingData.currentStatus === 'delivered' ? 'Delivered On' : 'Estimated Delivery'}
                    </p>
                    <p className="font-semibold">
                      {trackingData.actualDelivery
                        ? format(new Date(trackingData.actualDelivery), 'MMM dd, yyyy')
                        : trackingData.estimatedDelivery
                          ? format(new Date(trackingData.estimatedDelivery), 'MMM dd, yyyy')
                          : 'TBD'
                      }
                    </p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-600">Last Updated</p>
                    <p className="font-semibold">
                      {format(new Date(trackingData.lastUpdated), 'MMM dd, HH:mm')}
                    </p>
                  </div>
                </div>

                {/* Progress Bar */}
                <div className="mb-6">
                  <div className="flex justify-between text-sm text-gray-600 mb-2">
                    <span>Order Confirmed</span>
                    <span>Delivered</span>
                  </div>
                  <div className="w-full bg-gray-200 rounded-full h-2">
                    <div
                      className="bg-blue-600 h-2 rounded-full transition-all duration-300"
                      style={{ width: `${getStatusProgress(trackingData.currentStatus)}%` }}
                    ></div>
                  </div>
                </div>

                {/* Recipient Information */}
                {trackingData.recipientName && (
                  <div className="bg-gray-50 p-4 rounded-lg">
                    <h4 className="font-semibold mb-2">Delivery Information</h4>
                    <div className="grid grid-cols-1 md:grid-cols-2 gap-4 text-sm">
                      <div>
                        <p className="text-gray-600">Recipient</p>
                        <p>{trackingData.recipientName}</p>
                      </div>
                      <div>
                        <p className="text-gray-600">Address</p>
                        <p>{trackingData.recipientAddress}</p>
                      </div>
                      {trackingData.recipientPhone && (
                        <div>
                          <p className="text-gray-600">Phone</p>
                          <p>{trackingData.recipientPhone}</p>
                        </div>
                      )}
                    </div>
                  </div>
                )}
              </CardContent>
            </Card>

            {/* Tracking Timeline */}
            <Card>
              <CardHeader>
                <CardTitle className="text-xl">Tracking Timeline</CardTitle>
              </CardHeader>
              <CardContent>
                <div className="space-y-4">
                  {trackingData.events.map((event, index) => (
                    <div key={index} className="flex items-start space-x-4">
                      <div className="flex-shrink-0 w-8 h-8 rounded-full flex items-center justify-center">
                        {getStatusIcon(event.status)}
                      </div>
                      <div className="flex-1 min-w-0">
                        <div className="flex items-center justify-between mb-1">
                          <h4 className="font-semibold text-gray-900">
                            {event.status.replace('_', ' ').toUpperCase()}
                          </h4>
                          <span className="text-sm text-gray-500">
                            {format(new Date(event.timestamp), 'MMM dd, yyyy HH:mm')}
                          </span>
                        </div>
                        <p className="text-gray-600 text-sm">{event.description}</p>
                        {event.location && (
                          <p className="text-gray-500 text-xs mt-1">
                            <MapPin className="inline h-3 w-3 mr-1" />
                            {event.location}
                          </p>
                        )}
                      </div>
                    </div>
                  ))}
                </div>
              </CardContent>
            </Card>

            {/* Additional Information */}
            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
              <Card>
                <CardHeader>
                  <CardTitle>Need Help?</CardTitle>
                </CardHeader>
                <CardContent className="space-y-4">
                  <div className="flex items-center space-x-3">
                    <Phone className="h-5 w-5 text-blue-600" />
                    <div>
                      <p className="font-semibold">Customer Support</p>
                      <p className="text-sm text-gray-600">+91 12345 67890</p>
                    </div>
                  </div>
                  <div className="flex items-center space-x-3">
                    <Mail className="h-5 w-5 text-blue-600" />
                    <div>
                      <p className="font-semibold">Email Support</p>
                      <p className="text-sm text-gray-600">support@leo7g.com</p>
                    </div>
                  </div>
                  <Button variant="outline" className="w-full">
                    Contact Support
                  </Button>
                </CardContent>
              </Card>

              <Card>
                <CardHeader>
                  <CardTitle>Carrier Information</CardTitle>
                </CardHeader>
                <CardContent className="space-y-4">
                  <div>
                    <p className="font-semibold">{trackingData.provider}</p>
                    <p className="text-sm text-gray-600">Logistics Partner</p>
                  </div>
                  <Button
                    variant="outline"
                    className="w-full"
                    onClick={() => {
                      // This would open the carrier's tracking page
                      const url = https://.com/track/;
                      window.open(url, '_blank');
                    }}
                  >
                    <ExternalLink className="mr-2 h-4 w-4" />
                    Track on Carrier Website
                  </Button>
                </CardContent>
              </Card>
            </div>
          </div>
        )}

        {/* Sample Tracking Numbers for Demo */}
        {!trackingData && (
          <Card>
            <CardHeader>
              <CardTitle>Try These Sample Tracking Numbers</CardTitle>
            </CardHeader>
            <CardContent>
              <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
                {[
                  { number: 'BD12345678ABCD', provider: 'Blue Dart' },
                  { number: 'DT87654321EFGH', provider: 'DTDC' },
                  { number: 'EC11223344IJKL', provider: 'Ecom Express' }
                ].map((sample) => (
                  <div
                    key={sample.number}
                    className="p-3 border rounded-lg cursor-pointer hover:bg-gray-50"
                    onClick={() => setTrackingNumber(sample.number)}
                  >
                    <p className="font-mono font-semibold">{sample.number}</p>
                    <p className="text-sm text-gray-600">{sample.provider}</p>
                  </div>
                ))}
              </div>
            </CardContent>
          </Card>
        )}
      </div>
    </div>
  );
}

