'use client';

import React, { useState, useEffect } from 'react';
import { useParams, useRouter } from 'next/navigation';
import { useSession } from 'next-auth/react';
import { VideoCallInterface } from '@/components/video-call/VideoCallInterface';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Alert, AlertDescription } from '@/components/ui/alert';
import { Loader2, AlertCircle, ArrowLeft } from 'lucide-react';
import Link from 'next/link';
import { formatDate } from '@/lib/format-utils';

interface CallSessionData {
  id: string;
  channelName: string;
  type: 'demo' | 'support' | 'consultation';
  status: string;
  hostId: string;
  customerId: string;
  scheduledTime: string;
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

export default function VideoCallPage() {
  const params = useParams();
  const router = useRouter();
  const { data: session, status } = useSession();
  const sessionId = params.sessionId as string;

  const [callSession, setCallSession] = useState<CallSessionData | null>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [userRole, setUserRole] = useState<'host' | 'participant'>('participant');

  // Load call session data
  useEffect(() => {
    const loadCallSession = async () => {
      try {
        const response = await fetch(`/api/video-call/session?sessionId=${sessionId}`);
        if (!response.ok) {
          throw new Error('Failed to load call session');
        }

        const data = await response.json();
        if (!data.success || !data.sessions || data.sessions.length === 0) {
          throw new Error('Call session not found');
        }

        const session = data.sessions.find((s: CallSessionData) => s.id === sessionId);
        if (!session) {
          throw new Error('Call session not found');
        }

        setCallSession(session);

        // Determine user role
        if (session.hostId === session?.user?.id) {
          setUserRole('host');
        } else {
          setUserRole('participant');
        }

      } catch (err) {
        setError(err instanceof Error ? err.message : 'Failed to load call session');
      } finally {
        setLoading(false);
      }
    };

    if (sessionId && status === 'authenticated') {
      loadCallSession();
    } else if (status === 'unauthenticated') {
      router.push(`/auth/signin?callbackUrl=/video-call/${sessionId}`);
    }
  }, [sessionId, session, status, router]);

  const handleCallEnd = () => {
    // Redirect based on user role
    if (userRole === 'host') {
      if (session?.user?.role === 'EMPLOYEE') {
        router.push('/employee');
      } else if (session?.user?.role === 'SUPPORT') {
        router.push('/support');
      } else {
        router.push('/');
      }
    } else {
      router.push('/shop');
    }
  };

  if (status === 'loading' || loading) {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <Card className="w-full max-w-md">
          <CardContent className="p-6">
            <div className="flex items-center justify-center space-x-2">
              <Loader2 className="h-6 w-6 animate-spin" />
              <span>Loading video call...</span>
            </div>
          </CardContent>
        </Card>
      </div>
    );
  }

  if (error || !callSession) {
    return (
      <div className="min-h-screen bg-gray-50 py-12">
        <div className="max-w-2xl mx-auto px-4">
          <Card>
            <CardHeader>
              <CardTitle className="flex items-center space-x-2 text-red-600">
                <AlertCircle className="h-5 w-5" />
                <span>Video Call Error</span>
              </CardTitle>
            </CardHeader>
            <CardContent className="space-y-4">
              <Alert variant="destructive">
                <AlertCircle className="h-4 w-4" />
                <AlertDescription>
                  {error || 'Video call session not found or has expired.'}
                </AlertDescription>
              </Alert>

              <div className="flex space-x-2">
                <Link href="/">
                  <Button variant="outline">
                    <ArrowLeft className="mr-2 h-4 w-4" />
                    Go Home
                  </Button>
                </Link>
                <Button onClick={() => window.location.reload()}>
                  Try Again
                </Button>
              </div>
            </CardContent>
          </Card>
        </div>
      </div>
    );
  }

  // Check if call is still valid
  if (callSession.status === 'ended') {
    return (
      <div className="min-h-screen bg-gray-50 py-12">
        <div className="max-w-2xl mx-auto px-4">
          <Card>
            <CardHeader>
              <CardTitle>Call Ended</CardTitle>
            </CardHeader>
            <CardContent className="space-y-4">
              <p className="text-gray-600">
                This video call session has ended.
              </p>
              <Link href="/">
                <Button>
                  <ArrowLeft className="mr-2 h-4 w-4" />
                  Go Home
                </Button>
              </Link>
            </CardContent>
          </Card>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50 py-6">
      <div className="container mx-auto px-4">
        {/* Header */}
        <div className="mb-6">
          <div className="flex items-center justify-between">
            <div>
              <h1 className="text-2xl font-bold text-gray-900">
                LEO7G Video Call
              </h1>
              <p className="text-gray-600">
                {callSession.type === 'demo' && 'Product demonstration session'}
                {callSession.type === 'support' && 'Technical support session'}
                {callSession.type === 'consultation' && 'Business consultation session'}
              </p>
            </div>
            
            <Link href={userRole === 'host' ? '/employee' : '/shop'}>
              <Button variant="outline">
                <ArrowLeft className="mr-2 h-4 w-4" />
                Back to Dashboard
              </Button>
            </Link>
          </div>
        </div>

        {/* Call Interface */}
        <VideoCallInterface
          sessionId={callSession.id}
          channelName={callSession.channelName}
          userRole={userRole}
          callType={callSession.type}
          onCallEnd={handleCallEnd}
        />

        {/* Session Info */}
        <Card className="mt-6">
          <CardHeader>
            <CardTitle className="text-lg">Session Information</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4 text-sm">
              <div>
                <p className="font-medium text-gray-900">Host</p>
                <p className="text-gray-600">{callSession.host.name}</p>
                <p className="text-gray-500">{callSession.host.email}</p>
              </div>
              
              <div>
                <p className="font-medium text-gray-900">Customer</p>
                <p className="text-gray-600">{callSession.customer.name}</p>
                <p className="text-gray-500">{callSession.customer.email}</p>
              </div>
              
              {callSession.product && (
                <div className="md:col-span-2">
                  <p className="font-medium text-gray-900">Product</p>
                  <p className="text-gray-600">{callSession.product.name}</p>
                </div>
              )}
              
              <div className="md:col-span-2">
                <p className="font-medium text-gray-900">Scheduled Time</p>
                <p className="text-gray-600">
                  {formatDate(new Date(callSession.scheduledTime))}
                </p>
              </div>
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  );
}