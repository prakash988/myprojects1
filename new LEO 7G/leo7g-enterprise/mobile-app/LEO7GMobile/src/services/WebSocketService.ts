/**
 * WebSocket Service for React Native
 * Provides real-time bi-directional messaging for mobile app
 */

import { useEffect, useState, useRef, useCallback } from 'react';
import { AppState, AppStateStatus } from 'react-native';

export interface WSMessage {
  type: string;
  timestamp: string;
  [key: string]: any;
}

export interface WSOptions {
  reconnect?: boolean;
  reconnectInterval?: number;
  onOpen?: () => void;
  onClose?: () => void;
  onError?: (error: any) => void;
}

/**
 * Generic WebSocket hook for React Native
 */
export function useWebSocket(url: string, options: WSOptions = {}) {
  const [isConnected, setIsConnected] = useState(false);
  const [lastMessage, setLastMessage] = useState<WSMessage | null>(null);
  const [error, setError] = useState<any>(null);
  const wsRef = useRef<WebSocket | null>(null);
  const reconnectTimeoutRef = useRef<number | null>(null);
  const reconnectAttemptsRef = useRef(0);
  const appStateRef = useRef<AppStateStatus>(AppState.currentState);

  const {
    reconnect = true,
    reconnectInterval = 3000,
    onOpen,
    onClose,
    onError,
  } = options;

  const connect = useCallback(() => {
    if (wsRef.current?.readyState === WebSocket.OPEN) {
      return; // Already connected
    }

    try {
      const ws = new WebSocket(url);
      wsRef.current = ws;

      ws.onopen = () => {
        console.log('WebSocket connected:', url);
        setIsConnected(true);
        setError(null);
        reconnectAttemptsRef.current = 0;
        onOpen?.();
      };

      ws.onmessage = (event) => {
        try {
          const data = JSON.parse(event.data) as WSMessage;
          setLastMessage(data);
        } catch (err) {
          console.error('Failed to parse WebSocket message:', err);
        }
      };

      ws.onerror = (err) => {
        console.error('WebSocket error:', err);
        setError(err);
        onError?.(err);
      };

      ws.onclose = () => {
        console.log('WebSocket disconnected');
        setIsConnected(false);
        onClose?.();

        // Attempt reconnection
        if (reconnect && reconnectAttemptsRef.current < 10) {
          const delay = reconnectInterval * Math.pow(1.5, reconnectAttemptsRef.current);
          console.log(`Reconnecting in ${delay}ms...`);
          
          reconnectTimeoutRef.current = setTimeout(() => {
            reconnectAttemptsRef.current += 1;
            connect();
          }, delay) as unknown as number;
        }
      };
    } catch (err) {
      console.error('Failed to create WebSocket:', err);
    }
  }, [url, reconnect, reconnectInterval, onOpen, onClose, onError]);

  const disconnect = useCallback(() => {
    if (reconnectTimeoutRef.current !== null) {
      clearTimeout(reconnectTimeoutRef.current);
      reconnectTimeoutRef.current = null;
    }

    if (wsRef.current) {
      wsRef.current.close();
      wsRef.current = null;
    }

    setIsConnected(false);
  }, []);

  const send = useCallback((message: WSMessage) => {
    if (wsRef.current?.readyState === WebSocket.OPEN) {
      wsRef.current.send(JSON.stringify(message));
    } else {
      console.warn('WebSocket is not connected. Message not sent:', message);
    }
  }, []);

  // Handle app state changes
  useEffect(() => {
    const subscription = AppState.addEventListener('change', (nextAppState) => {
      if (
        appStateRef.current.match(/inactive|background/) &&
        nextAppState === 'active'
      ) {
        // App came to foreground, reconnect if needed
        if (!isConnected && reconnect) {
          console.log('App foregrounded, reconnecting WebSocket...');
          connect();
        }
      } else if (nextAppState.match(/inactive|background/)) {
        // App went to background
        console.log('App backgrounded, WebSocket will auto-reconnect when needed');
      }
      
      appStateRef.current = nextAppState;
    });

    return () => {
      subscription.remove();
    };
  }, [isConnected, reconnect, connect]);

  useEffect(() => {
    connect();
    return () => {
      disconnect();
    };
  }, [connect, disconnect]);

  return {
    isConnected,
    lastMessage,
    error,
    send,
    reconnect: connect,
    disconnect,
  };
}

/**
 * Hook for chat room functionality (Mobile)
 */
export function useChatRoom(roomId: string | null, userId: string, email: string) {
  const [messages, setMessages] = useState<any[]>([]);
  const [typingUsers, setTypingUsers] = useState<string[]>([]);
  const [members, setMembers] = useState<any[]>([]);
  const typingTimeoutRef = useRef<number | null>(null);

  // Use appropriate URL for mobile (Android uses 10.0.2.2 for localhost)
  const getWebSocketUrl = () => {
    if (!roomId) return '';
    
    // In production, use your actual domain
    const host = __DEV__ 
      ? Platform.OS === 'android' ? '10.0.2.2:3000' : 'localhost:3000'
      : 'your-production-domain.com';
    
    const protocol = __DEV__ ? 'ws' : 'wss';
    
    return `${protocol}://${host}/ws?userId=${encodeURIComponent(userId)}&email=${encodeURIComponent(email)}`;
  };

  const url = getWebSocketUrl();

  const { isConnected, lastMessage, send, disconnect } = useWebSocket(url, {
    reconnect: !!roomId,
  });

  // Join room when connected
  useEffect(() => {
    if (isConnected && roomId) {
      send({
        type: 'join_room',
        roomId,
        timestamp: new Date().toISOString(),
      });
    }
  }, [isConnected, roomId, send]);

  // Handle incoming messages
  useEffect(() => {
    if (!lastMessage) return;

    switch (lastMessage.type) {
      case 'chat_message':
        setMessages((prev) => [...prev, lastMessage]);
        break;

      case 'typing':
        if (lastMessage.isTyping) {
          setTypingUsers((prev) => {
            if (!prev.includes(lastMessage.userId)) {
              return [...prev, lastMessage.userId];
            }
            return prev;
          });
        } else {
          setTypingUsers((prev) => prev.filter((id) => id !== lastMessage.userId));
        }
        break;

      case 'user_joined':
        setMembers((prev) => {
          if (!prev.find((m) => m.userId === lastMessage.userId)) {
            return [...prev, { userId: lastMessage.userId, email: lastMessage.email }];
          }
          return prev;
        });
        break;

      case 'user_left':
        setMembers((prev) => prev.filter((m) => m.userId !== lastMessage.userId));
        setTypingUsers((prev) => prev.filter((id) => id !== lastMessage.userId));
        break;

      case 'room_joined':
        console.log('Successfully joined room:', lastMessage.roomId);
        break;

      case 'connected':
        console.log('WebSocket connected with ID:', lastMessage.clientId);
        break;
    }
  }, [lastMessage]);

  const sendMessage = useCallback((content: string) => {
    if (!roomId) return;

    send({
      type: 'chat_message',
      roomId,
      content,
      timestamp: new Date().toISOString(),
    });
  }, [roomId, send]);

  const setTyping = useCallback((isTyping: boolean) => {
    if (!roomId) return;

    send({
      type: 'typing',
      roomId,
      isTyping,
      timestamp: new Date().toISOString(),
    });

    // Auto-stop typing after 3 seconds
    if (isTyping) {
      if (typingTimeoutRef.current !== null) {
        clearTimeout(typingTimeoutRef.current);
      }
      typingTimeoutRef.current = setTimeout(() => {
        setTyping(false);
      }, 3000) as unknown as number;
    }
  }, [roomId, send]);

  const leaveRoom = useCallback(() => {
    if (!roomId) return;

    send({
      type: 'leave_room',
      roomId,
      timestamp: new Date().toISOString(),
    });

    disconnect();
  }, [roomId, send, disconnect]);

  return {
    messages,
    typingUsers,
    members,
    isConnected,
    sendMessage,
    setTyping,
    leaveRoom,
  };
}

/**
 * Hook for support chat (Mobile)
 */
export function useSupportChat(ticketId: string | null, userId: string, email: string) {
  const roomId = ticketId ? `support_${ticketId}` : null;
  
  const chatRoom = useChatRoom(roomId, userId, email);

  return {
    ...chatRoom,
    ticketId,
  };
}

/**
 * Hook for video call chat (Mobile)
 */
export function useVideoCallChat(sessionId: string | null, userId: string, email: string) {
  const roomId = sessionId ? `video_${sessionId}` : null;
  
  const chatRoom = useChatRoom(roomId, userId, email);

  return {
    ...chatRoom,
    sessionId,
  };
}

// Import Platform for mobile detection
import { Platform } from 'react-native';
