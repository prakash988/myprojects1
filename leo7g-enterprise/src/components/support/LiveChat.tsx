'use client';

import React, { useState, useEffect, useRef, useCallback } from 'react';
import { useSession } from 'next-auth/react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import { Badge } from '@/components/ui/badge';
import { Avatar, AvatarFallback, AvatarImage } from '@/components/ui/avatar';
import { ScrollArea } from '@/components/ui/scroll-area';
import { Dialog, DialogContent, DialogDescription, DialogHeader, DialogTitle } from '@/components/ui/dialog';
import {
  MessageCircle,
  Send,
  Users,
  Phone,
  Video,
  MoreVertical,
  Minimize2,
  Maximize2,
  X,
  Paperclip,
  Smile,
  Clock,
  CheckCheck,
  Check,
  User,
  Settings,
  Volume2,
  VolumeX
} from 'lucide-react';
import { format } from 'date-fns';
import { toast } from 'sonner';

interface ChatMessage {
  id: string;
  roomId: string;
  senderId: string;
  senderName: string;
  senderImage?: string;
  senderRole: 'CUSTOMER' | 'SUPPORT' | 'ADMIN' | 'CEO';
  message: string;
  timestamp: string;
  status: 'sending' | 'sent' | 'delivered' | 'read';
  type: 'text' | 'image' | 'file';
  attachments?: string[];
}

interface ChatRoom {
  id: string;
  customerId: string;
  customerName: string;
  customerImage?: string;
  agentId?: string;
  agentName?: string;
  agentImage?: string;
  status: 'waiting' | 'active' | 'ended';
  createdAt: string;
  lastMessage?: ChatMessage;
  unreadCount: number;
}

interface TypingUser {
  userId: string;
  userRole: string;
  userName: string;
  roomId: string;
}

interface LiveChatProps {
  mode: 'customer' | 'agent';
  userId: string;
  userRole: 'CUSTOMER' | 'SUPPORT' | 'ADMIN' | 'CEO';
  compact?: boolean;
}

export default function LiveChat({ mode, userId, userRole, compact = false }: LiveChatProps) {
  const { data: session } = useSession();
  const [isConnected, setIsConnected] = useState(false);
  const [chatRooms, setChatRooms] = useState<ChatRoom[]>([]);
  const [activeRoom, setActiveRoom] = useState<ChatRoom | null>(null);
  const [messages, setMessages] = useState<ChatMessage[]>([]);
  const [newMessage, setNewMessage] = useState('');
  const [isTyping, setIsTyping] = useState(false);
  const [typingUsers, setTypingUsers] = useState<TypingUser[]>([]);
  const [isChatMinimized, setIsChatMinimized] = useState(false);
  const [isChatOpen, setIsChatOpen] = useState(!compact);
  const [notifications, setNotifications] = useState(true);
  const [soundEnabled, setSoundEnabled] = useState(true);
  
  const messagesEndRef = useRef<HTMLDivElement>(null);
  const typingTimeoutRef = useRef<NodeJS.Timeout>();
  const socketRef = useRef<any>(null);

  // Initialize WebSocket connection
  useEffect(() => {
    if (!session) return;

    // In a real implementation, you would initialize socket.io here
    // For now, we'll simulate the connection
    setIsConnected(true);
    
    // Simulate loading chat rooms
    if (mode === 'agent') {
      setChatRooms([
        {
          id: 'room-1',
          customerId: 'cust-1',
          customerName: 'Rajesh Kumar',
          customerImage: undefined,
          agentId: userId,
          agentName: session.user.name,
          status: 'active',
          createdAt: new Date().toISOString(),
          unreadCount: 2,
          lastMessage: {
            id: 'msg-1',
            roomId: 'room-1',
            senderId: 'cust-1',
            senderName: 'Rajesh Kumar',
            senderRole: 'CUSTOMER',
            message: 'I need help with my sewing machine setup',
            timestamp: new Date().toISOString(),
            status: 'sent',
            type: 'text'
          }
        },
        {
          id: 'room-2',
          customerId: 'cust-2',
          customerName: 'Sneha Patel',
          customerImage: undefined,
          status: 'waiting',
          createdAt: new Date(Date.now() - 300000).toISOString(),
          unreadCount: 1,
          lastMessage: {
            id: 'msg-2',
            roomId: 'room-2',
            senderId: 'cust-2',
            senderName: 'Sneha Patel',
            senderRole: 'CUSTOMER',
            message: 'Is anyone available to help?',
            timestamp: new Date(Date.now() - 300000).toISOString(),
            status: 'sent',
            type: 'text'
          }
        }
      ]);
    }

    return () => {
      if (socketRef.current) {
        socketRef.current.disconnect();
      }
    };
  }, [session, mode, userId]);

  // Auto-scroll to bottom when new messages arrive
  useEffect(() => {
    messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' });
  }, [messages]);

  // Handle typing indicator
  const handleTyping = useCallback(() => {
    if (!activeRoom || !socketRef.current) return;

    if (!isTyping) {
      setIsTyping(true);
      // socketRef.current.emit('typing', { roomId: activeRoom.id, userId, userRole });
    }

    if (typingTimeoutRef.current) {
      clearTimeout(typingTimeoutRef.current);
    }

    typingTimeoutRef.current = setTimeout(() => {
      setIsTyping(false);
      // socketRef.current.emit('stop-typing', { roomId: activeRoom.id, userId, userRole });
    }, 1000);
  }, [activeRoom, userId, userRole, isTyping]);

  // Send message
  const sendMessage = useCallback(async () => {
    if (!newMessage.trim() || !activeRoom) return;

    const messageData: ChatMessage = {
      id: `msg-${Date.now()}`,  
      roomId: activeRoom.id,
      senderId: userId,
      senderName: session?.user.name || 'User',
      senderImage: session?.user.image,
      senderRole: userRole,
      message: newMessage.trim(),
      timestamp: new Date().toISOString(),
      status: 'sending',
      type: 'text'
    };

    // Add message to UI immediately
    setMessages(prev => [...prev, messageData]);
    setNewMessage('');

    try {
      // In a real implementation, send via socket
      // socketRef.current.emit('send-message', messageData);
      
      // Simulate API call
      setTimeout(() => {
        setMessages(prev => 
          prev.map(msg => 
            msg.id === messageData.id 
              ? { ...msg, status: 'sent' }
              : msg
          )
        );
      }, 500);

      // Play notification sound
      if (soundEnabled) {
        // new Audio('/sounds/message-sent.mp3').play().catch(console.error);
      }
    } catch (error) {
      console.error('Failed to send message:', error);
      toast.error('Failed to send message');
      
      // Update message status to failed
      setMessages(prev => 
        prev.map(msg => 
          msg.id === messageData.id 
            ? { ...msg, status: 'sent' } // In real app, would be 'failed'
            : msg
        )
      );
    }
  }, [newMessage, activeRoom, userId, session, userRole, soundEnabled]);

  // Join a chat room
  const joinRoom = useCallback(async (room: ChatRoom) => {
    setActiveRoom(room);
    
    // Load messages for the room
    setMessages([
      {
        id: 'msg-1',
        roomId: room.id,
        senderId: room.customerId,
        senderName: room.customerName,
        senderImage: room.customerImage,
        senderRole: 'CUSTOMER',
        message: 'Hello, I need help with my sewing machine',
        timestamp: new Date(Date.now() - 600000).toISOString(),
        status: 'read',
        type: 'text'
      },
      {
        id: 'msg-2',
        roomId: room.id,
        senderId: userId,
        senderName: session?.user.name || 'Support Agent',
        senderImage: session?.user.image,
        senderRole: userRole,
        message: 'Hi! I\'d be happy to help you with your sewing machine. What specific issue are you experiencing?',
        timestamp: new Date(Date.now() - 580000).toISOString(),
        status: 'read',
        type: 'text'
      },
      {
        id: 'msg-3',
        roomId: room.id,
        senderId: room.customerId,
        senderName: room.customerName,
        senderImage: room.customerImage,
        senderRole: 'CUSTOMER',
        message: 'The thread keeps breaking when I try to sew thick fabrics. I\'ve tried different threads but the problem persists.',
        timestamp: new Date(Date.now() - 560000).toISOString(),
        status: 'read',
        type: 'text'
      }
    ]);

    // Mark room as read
    setChatRooms(prev => 
      prev.map(r => 
        r.id === room.id 
          ? { ...r, unreadCount: 0 }
          : r
      )
    );

    // Join room via socket
    // socketRef.current?.emit('join-room', { roomId: room.id, userId, userRole });
  }, [userId, session, userRole]);

  // Start new chat (for customers)
  const startNewChat = useCallback(async () => {
    if (mode !== 'customer') return;

    const newRoom: ChatRoom = {
      id: `room-${Date.now()}-${Math.random().toString(36).substr(2, 9)}`,
      customerId: userId,
      customerName: session?.user.name || 'Customer',
      customerImage: session?.user.image,
      status: 'waiting',
      createdAt: new Date().toISOString(),
      unreadCount: 0
    };

    setChatRooms([newRoom]);
    setActiveRoom(newRoom);
    setMessages([]);
    setIsChatOpen(true);

    // Emit to server
    // socketRef.current?.emit('start-chat', newRoom);
    
    toast.success('Connected to support. An agent will be with you shortly.');
  }, [mode, userId, session]);

  // Compact widget for customers
  if (compact && mode === 'customer') {
    return (
      <>
        {/* Chat Widget Button */}
        <div className="fixed bottom-4 right-4 z-50">
          <Button
            onClick={() => setIsChatOpen(true)}
            className="rounded-full w-14 h-14 shadow-lg bg-blue-600 hover:bg-blue-700"
          >
            <MessageCircle className="h-6 w-6" />
          </Button>
        </div>

        {/* Chat Widget */}
        {isChatOpen && (
          <Card className="fixed bottom-20 right-4 w-80 h-96 z-50 shadow-xl">
            <CardHeader className="flex flex-row items-center justify-between p-3 bg-blue-600 text-white rounded-t-lg">
              <div className="flex items-center space-x-2">
                <MessageCircle className="h-4 w-4" />
                <CardTitle className="text-sm">Live Support</CardTitle>
              </div>
              <div className="flex items-center space-x-1">
                <Button
                  variant="ghost"
                  size="sm"
                  onClick={() => setIsChatMinimized(!isChatMinimized)}
                  className="h-6 w-6 p-0 text-white hover:bg-blue-700"
                >
                  {isChatMinimized ? <Maximize2 className="h-3 w-3" /> : <Minimize2 className="h-3 w-3" />}
                </Button>
                <Button
                  variant="ghost"
                  size="sm"
                  onClick={() => setIsChatOpen(false)}
                  className="h-6 w-6 p-0 text-white hover:bg-blue-700"
                >
                  <X className="h-3 w-3" />
                </Button>
              </div>
            </CardHeader>

            {!isChatMinimized && (
              <CardContent className="p-0 flex flex-col h-80">
                {activeRoom ? (
                  <>
                    {/* Messages */}
                    <ScrollArea className="flex-1 p-3">
                      <div className="space-y-3">
                        {messages.map(message => (
                          <div
                            key={message.id}
                            className="flex"
                          >
                            <div className="max-w-[80%] rounded-lg p-2 text-sm">
                              <p>{message.message}</p>
                              <div className="flex items-center justify-between mt-1">
                                <span className="text-xs opacity-70">
                                  {format(new Date(message.timestamp), 'HH:mm')}
                                </span>
                                {message.senderId === userId && (
                                  <div className="flex items-center">
                                    {message.status === 'sending' && <Clock className="h-3 w-3" />}
                                    {message.status === 'sent' && <Check className="h-3 w-3" />}
                                    {message.status === 'delivered' && <CheckCheck className="h-3 w-3" />}
                                    {message.status === 'read' && <CheckCheck className="h-3 w-3 text-blue-300" />}
                                  </div>
                                )}
                              </div>
                            </div>
                          </div>
                        ))}
                        
                        {/* Typing indicator */}
                        {typingUsers.length > 0 && (
                          <div className="flex justify-start">
                            <div className="bg-gray-100 rounded-lg p-2 text-sm text-gray-600">
                              <div className="flex items-center space-x-1">
                                <div className="flex space-x-1">
                                  <div className="w-2 h-2 bg-gray-400 rounded-full animate-bounce"></div>
                                  <div className="w-2 h-2 bg-gray-400 rounded-full animate-bounce" style={{animationDelay: '0.1s'}}></div>
                                  <div className="w-2 h-2 bg-gray-400 rounded-full animate-bounce" style={{animationDelay: '0.2s'}}></div>
                                </div>
                                <span className="text-xs">Agent is typing...</span>
                              </div>
                            </div>
                          </div>
                        )}
                        <div ref={messagesEndRef} />
                      </div>
                    </ScrollArea>

                    {/* Message Input */}
                    <div className="border-t p-2 bg-gray-50">
                      <div className="flex items-center space-x-2">
                        <Input
                          placeholder="Type your message..."
                          value={newMessage}
                          onChange={(e) => {
                            setNewMessage(e.target.value);
                            handleTyping();
                          }}
                          onKeyPress={(e) => e.key === 'Enter' && sendMessage()}
                          className="flex-1 h-8 text-sm"
                        />
                        <Button
                          onClick={sendMessage}
                          disabled={!newMessage.trim()}
                          size="sm"
                          className="h-8 w-8 p-0"
                        >
                          <Send className="h-3 w-3" />
                        </Button>
                      </div>
                    </div>
                  </>
                ) : (
                  <div className="flex-1 flex flex-col items-center justify-center p-4 text-center">
                    <MessageCircle className="h-12 w-12 text-gray-400 mb-3" />
                    <h3 className="font-medium text-gray-900 mb-2">Need Help?</h3>
                    <p className="text-sm text-gray-600 mb-4">
                      Start a conversation with our support team
                    </p>
                    <Button onClick={startNewChat} size="sm">
                      Start Chat
                    </Button>
                  </div>
                )}
              </CardContent>
            )}
          </Card>
        )}
      </>
    );
  }

  // Full agent dashboard
  return (
    <div className="space-y-6">
      {/* Header */}
      <div className="flex items-center justify-between">
        <div>
          <h2 className="text-2xl font-bold text-gray-900">Live Chat</h2>
          <p className="text-gray-600">Real-time customer support</p>
        </div>

        <div className="flex items-center space-x-2">
          <Badge variant={isConnected ? 'default' : 'destructive'}>
            {isConnected ? 'Connected' : 'Disconnected'}
          </Badge>
          
          <Button
            variant="outline"
            size="sm"
            onClick={() => setSoundEnabled(!soundEnabled)}
          >
            {soundEnabled ? <Volume2 className="h-4 w-4" /> : <VolumeX className="h-4 w-4" />}
          </Button>
        </div>
      </div>

      {/* Chat Interface */}
      <div className="grid grid-cols-1 lg:grid-cols-4 gap-6">
        {/* Chat Rooms List */}
        <div className="lg:col-span-1">
          <Card>
            <CardHeader>
              <CardTitle className="text-lg">Active Chats</CardTitle>
            </CardHeader>
            <CardContent className="p-0">
              <div className="space-y-1">
                {chatRooms.map(room => (
                  <div
                    key={room.id}
                    onClick={() => joinRoom(room)}
                    className="p-3 cursor-pointer hover:bg-gray-50 border-b"
                  >
                    <div className="flex items-center space-x-3">
                      <div className="relative">
                        <Avatar className="h-8 w-8">
                          <AvatarImage src={room.customerImage} />
                          <AvatarFallback>
                            {room.customerName.charAt(0)}
                          </AvatarFallback>
                        </Avatar>
                        <div className="absolute -bottom-1 -right-1 w-3 h-3 rounded-full border-2 border-white" />
                      </div>

                      <div className="flex-1 min-w-0">
                        <div className="flex items-center justify-between">
                          <p className="font-medium text-sm truncate">
                            {room.customerName}
                          </p>
                          {room.unreadCount > 0 && (
                            <Badge className="bg-red-500 text-white text-xs">
                              {room.unreadCount}
                            </Badge>
                          )}
                        </div>
                        
                        {room.lastMessage && (
                          <p className="text-xs text-gray-600 truncate">
                            {room.lastMessage.message}
                          </p>
                        )}
                        
                        <p className="text-xs text-gray-500">
                          {format(new Date(room.createdAt), 'HH:mm')}
                        </p>
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            </CardContent>
          </Card>
        </div>

        {/* Chat Window */}
        <div className="lg:col-span-3">
          <Card>
            {activeRoom ? (
              <>
                <CardHeader className="border-b">
                  <div className="flex items-center justify-between">
                    <div className="flex items-center space-x-3">
                      <Avatar>
                        <AvatarImage src={activeRoom.customerImage} />
                        <AvatarFallback>
                          {activeRoom.customerName.charAt(0)}
                        </AvatarFallback>
                      </Avatar>
                      <div>
                        <CardTitle className="text-lg">
                          {activeRoom.customerName}
                        </CardTitle>
                        <div className="flex items-center space-x-2">
                          <Badge className={
                            activeRoom.status === 'active' ? 'bg-green-100 text-green-800' :
                            activeRoom.status === 'waiting' ? 'bg-yellow-100 text-yellow-800' :
                            'bg-gray-100 text-gray-800'
                          }>
                            {activeRoom.status}
                          </Badge>
                          <span className="text-sm text-gray-600">
                            Started {format(new Date(activeRoom.createdAt), 'HH:mm')}
                          </span>
                        </div>
                      </div>
                    </div>

                    <div className="flex items-center space-x-2">
                      <Button variant="outline" size="sm">
                        <Phone className="h-4 w-4" />
                      </Button>
                      <Button variant="outline" size="sm">
                        <Video className="h-4 w-4" />
                      </Button>
                      <Button variant="outline" size="sm">
                        <MoreVertical className="h-4 w-4" />
                      </Button>
                    </div>
                  </div>
                </CardHeader>

                <CardContent className="p-0">
                  {/* Messages */}
                  <ScrollArea className="h-96 p-4">
                    <div className="space-y-4">
                      {messages.map(message => (
                        <div
                          key={message.id}
                          className="flex"
                        >
                          <div className="max-w-[70%]">
                            {message.senderId !== userId && (
                              <Avatar className="h-6 w-6">
                                <AvatarImage src={message.senderImage} />
                                <AvatarFallback>
                                  {message.senderName.charAt(0)}
                                </AvatarFallback>
                              </Avatar>
                            )}
                            

                            <div className="rounded-lg p-3">
                              {message.senderId !== userId && (
                                <p className="text-xs font-medium mb-1 text-gray-600">
                                  {message.senderName}
                                </p>
                              )}
                              <p className="text-sm">{message.message}</p>
                              <div className="flex items-center justify-between mt-1">
                                <span className={	ext-xs }>
                                  {format(new Date(message.timestamp), 'HH:mm')}
                                </span>
                                {message.senderId === userId && (
                                  <div className="flex items-center ml-2">
                                    {message.status === 'sending' && <Clock className="h-3 w-3 text-blue-200" />}
                                    {message.status === 'sent' && <Check className="h-3 w-3 text-blue-200" />}
                                    {message.status === 'delivered' && <CheckCheck className="h-3 w-3 text-blue-200" />}
                                    {message.status === 'read' && <CheckCheck className="h-3 w-3 text-blue-300" />}
                                  </div>
                                )}
                              </div>
                            </div>
                          </div>
                        </div>
                      ))}
                      
                      {/* Typing indicator */}
                      {typingUsers.filter(user => user.roomId === activeRoom.id).length > 0 && (
                        <div className="flex justify-start">
                          <div className="flex items-start space-x-2">
                            <Avatar className="h-6 w-6">
                              <AvatarFallback>
                                {typingUsers[0].userName.charAt(0)}
                              </AvatarFallback>
                            </Avatar>
                            <div className="bg-gray-100 rounded-lg p-3">
                              <div className="flex items-center space-x-2">
                                <div className="flex space-x-1">
                                  <div className="w-2 h-2 bg-gray-400 rounded-full animate-bounce"></div>
                                  <div className="w-2 h-2 bg-gray-400 rounded-full animate-bounce" style={{animationDelay: '0.1s'}}></div>
                                  <div className="w-2 h-2 bg-gray-400 rounded-full animate-bounce" style={{animationDelay: '0.2s'}}></div>
                                </div>
                                <span className="text-xs text-gray-600">
                                  {typingUsers[0].userName} is typing...
                                </span>
                              </div>
                            </div>
                          </div>
                        </div>
                      )}
                      <div ref={messagesEndRef} />
                    </div>
                  </ScrollArea>

                  {/* Message Input */}
                  <div className="border-t p-4 bg-gray-50">
                    <div className="flex items-center space-x-2">
                      <Button variant="outline" size="sm">
                        <Paperclip className="h-4 w-4" />
                      </Button>
                      <Button variant="outline" size="sm">
                        <Smile className="h-4 w-4" />
                      </Button>
                      <Input
                        placeholder="Type your message..."
                        value={newMessage}
                        onChange={(e) => {
                          setNewMessage(e.target.value);
                          handleTyping();
                        }}
                        onKeyPress={(e) => e.key === 'Enter' && sendMessage()}
                        className="flex-1"
                      />
                      <Button
                        onClick={sendMessage}
                        disabled={!newMessage.trim()}
                      >
                        <Send className="h-4 w-4" />
                      </Button>
                    </div>
                  </div>
                </CardContent>
              </>
            ) : (
              <CardContent className="p-8 text-center">
                <Users className="mx-auto h-12 w-12 text-gray-400 mb-4" />
                <h3 className="text-lg font-medium text-gray-900 mb-2">
                  Select a Chat
                </h3>
                <p className="text-gray-600">
                  Choose a chat from the list to start messaging
                </p>
              </CardContent>
            )}
          </Card>
        </div>
      </div>
    </div>
  );
}





