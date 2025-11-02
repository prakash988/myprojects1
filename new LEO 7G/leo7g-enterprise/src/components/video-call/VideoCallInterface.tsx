'use client';

import React, { useState, useEffect } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Avatar, AvatarFallback, AvatarImage } from '@/components/ui/avatar';
import { useVideoCall } from '@/hooks/useVideoCall';
import { AgoraConfig } from '@/lib/agora';
import { 
  Video, 
  VideoOff, 
  Mic, 
  MicOff, 
  Phone, 
  PhoneOff, 
  Monitor, 
  Users,
  Clock,
  Settings
} from 'lucide-react';
import { toast } from 'sonner';

interface VideoCallInterfaceProps {
  sessionId: string;
  channelName: string;
  userRole: 'host' | 'participant';
  callType: 'demo' | 'support' | 'consultation';
  onCallEnd?: () => void;
}

export const VideoCallInterface: React.FC<VideoCallInterfaceProps> = ({
  sessionId,
  channelName,
  userRole,
  callType,
  onCallEnd,
}) => {
  const {
    isCallActive,
    isConnecting,
    isVideoEnabled,
    isAudioEnabled,
    participants,
    startCall,
    endCall,
    toggleVideo,
    toggleAudio,
    localVideoRef,
    remoteVideoRefs,
    error,
  } = useVideoCall();

  const [callDuration, setCallDuration] = useState(0);
  const [callStartTime, setCallStartTime] = useState<Date | null>(null);

  // Timer for call duration
  useEffect(() => {
    let interval: NodeJS.Timeout;
    
    if (isCallActive && callStartTime) {
      interval = setInterval(() => {
        const now = new Date();
        const duration = Math.floor((now.getTime() - callStartTime.getTime()) / 1000);
        setCallDuration(duration);
      }, 1000);
    }

    return () => {
      if (interval) clearInterval(interval);
    };
  }, [isCallActive, callStartTime]);

  const handleStartCall = async () => {
    const appId = process.env.NEXT_PUBLIC_AGORA_APP_ID;
    if (!appId) {
      toast.error('Video calling is not properly configured');
      return;
    }

    const config: AgoraConfig = {
      appId,
      channel: channelName,
      token: undefined, // For demo purposes, using no token
    };

    const success = await startCall(config);
    if (success) {
      setCallStartTime(new Date());
      
      // Update session status via API
      try {
        await fetch(`/api/video-call/session/${sessionId}`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ action: 'join' }),
        });
      } catch (error) {
        console.error('Failed to update session status:', error);
      }
    }
  };

  const handleEndCall = async () => {
    await endCall();
    setCallStartTime(null);
    setCallDuration(0);
    
    // Update session status via API
    try {
      await fetch(`/api/video-call/session/${sessionId}`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ action: 'end' }),
      });
    } catch (error) {
      console.error('Failed to update session status:', error);
    }

    onCallEnd?.();
  };

  const formatDuration = (seconds: number): string => {
    const mins = Math.floor(seconds / 60);
    const secs = seconds % 60;
    return `${mins.toString().padStart(2, '0')}:${secs.toString().padStart(2, '0')}`;
  };

  const getCallTypeColor = (type: string) => {
    switch (type) {
      case 'demo':
        return 'bg-blue-100 text-blue-800';
      case 'support':
        return 'bg-green-100 text-green-800';
      case 'consultation':
        return 'bg-purple-100 text-purple-800';
      default:
        return 'bg-gray-100 text-gray-800';
    }
  };

  if (error) {
    return (
      <Card className="w-full max-w-4xl mx-auto">
        <CardContent className="p-6">
          <div className="text-center space-y-4">
            <div className="text-red-600 text-lg font-medium">Video Call Error</div>
            <p className="text-gray-600">{error}</p>
            <Button onClick={() => window.location.reload()}>
              Reload Page
            </Button>
          </div>
        </CardContent>
      </Card>
    );
  }

  return (
    <div className="w-full max-w-6xl mx-auto space-y-4">
      {/* Call Header */}
      <Card>
        <CardHeader className="pb-3">
          <div className="flex items-center justify-between">
            <div className="flex items-center space-x-4">
              <CardTitle className="text-xl">
                LEO7G Video Call
              </CardTitle>
              <Badge className={getCallTypeColor(callType)}>
                {callType.toUpperCase()}
              </Badge>
              {userRole === 'host' && (
                <Badge variant="outline">Host</Badge>
              )}
            </div>
            
            <div className="flex items-center space-x-4">
              {isCallActive && (
                <div className="flex items-center space-x-2 text-sm text-gray-600">
                  <Clock className="h-4 w-4" />
                  <span>{formatDuration(callDuration)}</span>
                </div>
              )}
              
              <div className="flex items-center space-x-2 text-sm text-gray-600">
                <Users className="h-4 w-4" />
                <span>{participants.length + 1} participant{participants.length !== 0 ? 's' : ''}</span>
              </div>
            </div>
          </div>
        </CardHeader>
      </Card>

      {/* Video Grid */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-4">
        {/* Local Video */}
        <Card>
          <CardContent className="p-2">
            <div className="relative aspect-video bg-gray-900 rounded-lg overflow-hidden">
              <div 
                ref={localVideoRef}
                className="w-full h-full"
              />
              {!isVideoEnabled && (
                <div className="absolute inset-0 flex items-center justify-center bg-gray-800">
                  <div className="text-center text-white">
                    <VideoOff className="h-12 w-12 mx-auto mb-2" />
                    <p>Camera Off</p>
                  </div>
                </div>
              )}
              
              {/* Local user indicator */}
              <div className="absolute bottom-2 left-2 bg-black bg-opacity-50 text-white px-2 py-1 rounded text-sm">
                You {!isAudioEnabled && <MicOff className="inline h-3 w-3 ml-1" />}
              </div>
            </div>
          </CardContent>
        </Card>

        {/* Remote Video or Waiting State */}
        <Card>
          <CardContent className="p-2">
            {participants.length > 0 ? (
              <div className="space-y-2">
                {participants.map((uid) => {
                  const remoteRef = remoteVideoRefs.get(uid);
                  return (
                    <div key={uid} className="relative aspect-video bg-gray-900 rounded-lg overflow-hidden">
                      <div 
                        ref={remoteRef}
                        className="w-full h-full"
                      />
                      <div className="absolute bottom-2 left-2 bg-black bg-opacity-50 text-white px-2 py-1 rounded text-sm">
                        Participant {uid}
                      </div>
                    </div>
                  );
                })}
              </div>
            ) : (
              <div className="aspect-video bg-gray-100 rounded-lg flex items-center justify-center">
                <div className="text-center text-gray-500">
                  <Users className="h-12 w-12 mx-auto mb-2" />
                  <p>Waiting for participants...</p>
                  <p className="text-sm">Share this link to invite others</p>
                </div>
              </div>
            )}
          </CardContent>
        </Card>
      </div>

      {/* Call Controls */}
      <Card>
        <CardContent className="p-4">
          <div className="flex items-center justify-center space-x-4">
            {!isCallActive ? (
              <Button
                onClick={handleStartCall}
                disabled={isConnecting}
                size="lg"
                className="bg-green-600 hover:bg-green-700"
              >
                {isConnecting ? (
                  <>
                    <div className="animate-spin rounded-full h-4 w-4 border-b-2 border-white mr-2" />
                    Connecting...
                  </>
                ) : (
                  <>
                    <Phone className="mr-2 h-4 w-4" />
                    Start Call
                  </>
                )}
              </Button>
            ) : (
              <>
                {/* Video Toggle */}
                <Button
                  onClick={toggleVideo}
                  variant={isVideoEnabled ? "default" : "secondary"}
                  size="lg"
                >
                  {isVideoEnabled ? (
                    <Video className="h-4 w-4" />
                  ) : (
                    <VideoOff className="h-4 w-4" />
                  )}
                </Button>

                {/* Audio Toggle */}
                <Button
                  onClick={toggleAudio}
                  variant={isAudioEnabled ? "default" : "secondary"}
                  size="lg"
                >
                  {isAudioEnabled ? (
                    <Mic className="h-4 w-4" />
                  ) : (
                    <MicOff className="h-4 w-4" />
                  )}
                </Button>

                {/* Screen Share (placeholder) */}
                <Button
                  variant="outline"
                  size="lg"
                  disabled
                >
                  <Monitor className="h-4 w-4" />
                </Button>

                {/* Settings (placeholder) */}
                <Button
                  variant="outline"
                  size="lg"
                  disabled
                >
                  <Settings className="h-4 w-4" />
                </Button>

                {/* End Call */}
                <Button
                  onClick={handleEndCall}
                  variant="destructive"
                  size="lg"
                >
                  <PhoneOff className="mr-2 h-4 w-4" />
                  End Call
                </Button>
              </>
            )}
          </div>
        </CardContent>
      </Card>

      {/* Call Info */}
      <Card>
        <CardContent className="p-4">
          <div className="text-center space-y-2">
            <p className="text-sm text-gray-600">
              Session ID: <code className="bg-gray-100 px-2 py-1 rounded text-xs">{sessionId}</code>
            </p>
            <p className="text-sm text-gray-600">
              Channel: <code className="bg-gray-100 px-2 py-1 rounded text-xs">{channelName}</code>
            </p>
            {callType === 'demo' && (
              <p className="text-sm text-blue-600">
                🎥 Product demo session - Showcase features and answer questions
              </p>
            )}
            {callType === 'support' && (
              <p className="text-sm text-green-600">
                🛠️ Support session - Technical assistance and troubleshooting
              </p>
            )}
            {callType === 'consultation' && (
              <p className="text-sm text-purple-600">
                💡 Consultation session - Business advice and recommendations
              </p>
            )}
          </div>
        </CardContent>
      </Card>
    </div>
  );
};