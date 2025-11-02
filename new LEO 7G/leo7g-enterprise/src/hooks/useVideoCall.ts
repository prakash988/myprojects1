'use client';

import React, { useState, useEffect, useCallback, useRef } from 'react';
import { AgoraService, AgoraConfig, CallSession } from '@/lib/agora';
import { UID } from 'agora-rtc-sdk-ng';
import { toast } from 'sonner';

interface UseVideoCallReturn {
  // Call state
  isCallActive: boolean;
  isConnecting: boolean;
  isVideoEnabled: boolean;
  isAudioEnabled: boolean;
  participants: UID[];
  callSession: CallSession | null;
  
  // Actions
  startCall: (config: AgoraConfig) => Promise<boolean>;
  endCall: () => Promise<void>;
  toggleVideo: () => Promise<void>;
  toggleAudio: () => Promise<void>;
  
  // Refs for video containers
  localVideoRef: React.RefObject<HTMLDivElement | null>;
  remoteVideoRefs: Map<UID, React.RefObject<HTMLDivElement | null>>;
  
  // Error state
  error: string | null;
}

export const useVideoCall = (): UseVideoCallReturn => {
  const [isCallActive, setIsCallActive] = useState(false);
  const [isConnecting, setIsConnecting] = useState(false);
  const [isVideoEnabled, setIsVideoEnabled] = useState(true);
  const [isAudioEnabled, setIsAudioEnabled] = useState(true);
  const [participants, setParticipants] = useState<UID[]>([]);
  const [callSession, setCallSession] = useState<CallSession | null>(null);
  const [error, setError] = useState<string | null>(null);

  const agoraServiceRef = useRef<AgoraService | null>(null);
  const localVideoRef = useRef<HTMLDivElement>(null);
  const remoteVideoRefs = useRef<Map<UID, React.RefObject<HTMLDivElement | null>>>(new Map());

  // Initialize Agora service
  useEffect(() => {
    const appId = process.env.NEXT_PUBLIC_AGORA_APP_ID;
    if (appId) {
      agoraServiceRef.current = new AgoraService(appId);
    } else {
      setError('Agora App ID not configured');
    }

    return () => {
      // Cleanup on unmount
      if (agoraServiceRef.current) {
        agoraServiceRef.current.leaveCall();
      }
    };
  }, []);

  // Start video call
  const startCall = useCallback(async (config: AgoraConfig): Promise<boolean> => {
    try {
      setIsConnecting(true);
      setError(null);

      if (!agoraServiceRef.current) {
        throw new Error('Agora service not initialized');
      }

      // Check system requirements
      if (!AgoraService.checkSystemRequirements()) {
        throw new Error('Your browser does not support video calling');
      }

      // Initialize the call
      const success = await agoraServiceRef.current.initializeCall(config);
      if (!success) {
        throw new Error('Failed to initialize video call');
      }

      // Enable camera and microphone
      const cameraEnabled = await agoraServiceRef.current.enableCamera();
      if (!cameraEnabled) {
        toast.error('Failed to enable camera');
      }

      // Render local video
      if (localVideoRef.current && agoraServiceRef.current.getLocalVideoTrack()) {
        agoraServiceRef.current.getLocalVideoTrack()?.play(localVideoRef.current);
      }

      setIsCallActive(true);
      setIsConnecting(false);
      
      toast.success('Video call started successfully');
      return true;

    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to start video call';
      setError(errorMessage);
      setIsConnecting(false);
      toast.error(errorMessage);
      return false;
    }
  }, []);

  // End video call
  const endCall = useCallback(async (): Promise<void> => {
    try {
      if (agoraServiceRef.current) {
        await agoraServiceRef.current.leaveCall();
      }

      setIsCallActive(false);
      setParticipants([]);
      setCallSession(null);
      remoteVideoRefs.current.clear();
      
      toast.success('Video call ended');
    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to end video call';
      setError(errorMessage);
      toast.error(errorMessage);
    }
  }, []);

  // Toggle video
  const toggleVideo = useCallback(async (): Promise<void> => {
    try {
      if (!agoraServiceRef.current) return;

      const newVideoState = !isVideoEnabled;
      const success = await agoraServiceRef.current.toggleCamera(newVideoState);
      
      if (success) {
        setIsVideoEnabled(newVideoState);
        toast.success(newVideoState ? 'Camera enabled' : 'Camera disabled');
      }
    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to toggle camera';
      setError(errorMessage);
      toast.error(errorMessage);
    }
  }, [isVideoEnabled]);

  // Toggle audio
  const toggleAudio = useCallback(async (): Promise<void> => {
    try {
      if (!agoraServiceRef.current) return;

      const newAudioState = !isAudioEnabled;
      const success = await agoraServiceRef.current.toggleMicrophone(newAudioState);
      
      if (success) {
        setIsAudioEnabled(newAudioState);
        toast.success(newAudioState ? 'Microphone enabled' : 'Microphone disabled');
      }
    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Failed to toggle microphone';
      setError(errorMessage);
      toast.error(errorMessage);
    }
  }, [isAudioEnabled]);

  // Update participants when users join/leave
  useEffect(() => {
    if (!agoraServiceRef.current) return;

    const updateParticipants = () => {
      const remoteUsers = agoraServiceRef.current?.getRemoteUsers() || [];
      setParticipants(remoteUsers);

      // Create refs for new remote users
      remoteUsers.forEach(uid => {
        if (!remoteVideoRefs.current.has(uid)) {
          remoteVideoRefs.current.set(uid, React.createRef<HTMLDivElement>());
        }
      });

      // Remove refs for users who left
      const currentRefs = Array.from(remoteVideoRefs.current.keys());
      currentRefs.forEach(uid => {
        if (!remoteUsers.includes(uid)) {
          remoteVideoRefs.current.delete(uid);
        }
      });

      // Render remote videos
      remoteUsers.forEach(uid => {
        const videoTrack = agoraServiceRef.current?.getRemoteVideoTrack(uid);
        const videoRef = remoteVideoRefs.current.get(uid);
        
        if (videoTrack && videoRef?.current) {
          videoTrack.play(videoRef.current);
        }
      });
    };

    // Poll for participant updates (in a real implementation, you'd use Agora events)
    const interval = setInterval(updateParticipants, 1000);
    
    return () => clearInterval(interval);
  }, [isCallActive]);

  return {
    isCallActive,
    isConnecting,
    isVideoEnabled,
    isAudioEnabled,
    participants,
    callSession,
    startCall,
    endCall,
    toggleVideo,
    toggleAudio,
    localVideoRef,
    remoteVideoRefs: remoteVideoRefs.current,
    error,
  };
};