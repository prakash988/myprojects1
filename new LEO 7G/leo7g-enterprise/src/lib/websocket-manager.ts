/**
 * WebSocket Manager for Real-Time Communication
 * Handles WebSocket connections, rooms, and message broadcasting
 */

import { Server as HTTPServer } from 'http';
import { WebSocketServer, WebSocket } from 'ws';

export interface WSClient {
  id: string;
  userId: string;
  email: string;
  ws: WebSocket;
  rooms: Set<string>;
  lastPing: number;
  metadata?: Record<string, any>;
}

export interface WSMessage {
  type: string;
  timestamp: string;
  [key: string]: any;
}

class WebSocketManager {
  private wss: WebSocketServer | null = null;
  private clients: Map<string, WSClient> = new Map();
  private rooms: Map<string, Set<string>> = new Map(); // roomId -> Set of clientIds
  private pingInterval: ReturnType<typeof setInterval> | null = null;

  initialize(server: HTTPServer) {
    this.wss = new WebSocketServer({ 
      server,
      path: '/ws',
      verifyClient: (info, callback) => {
        // TODO: Add authentication verification here
        // For now, accept all connections
        callback(true);
      }
    });

    this.wss.on('connection', (ws: WebSocket, req) => {
      this.handleConnection(ws, req);
    });

    // Start ping/pong mechanism to detect dead connections
    this.pingInterval = setInterval(() => {
      this.pingClients();
    }, 30000); // 30 seconds

    console.log('✅ WebSocket server initialized on /ws');
  }

  private handleConnection(ws: WebSocket, req: any) {
    const clientId = this.generateId();
    
    // Extract userId from query params or headers
    const url = new URL(req.url || '', `http://${req.headers.host}`);
    const userId = url.searchParams.get('userId') || 'anonymous';
    const email = url.searchParams.get('email') || '';

    const client: WSClient = {
      id: clientId,
      userId,
      email,
      ws,
      rooms: new Set(),
      lastPing: Date.now(),
    };

    this.clients.set(clientId, client);

    console.log(`🔌 Client connected: ${clientId} (User: ${userId})`);

    // Send connection confirmation
    this.sendToClient(clientId, {
      type: 'connected',
      clientId,
      timestamp: new Date().toISOString(),
    });

    // Handle incoming messages
    ws.on('message', (data: Buffer) => {
      this.handleMessage(clientId, data);
    });

    // Handle pong responses
    ws.on('pong', () => {
      const client = this.clients.get(clientId);
      if (client) {
        client.lastPing = Date.now();
      }
    });

    // Handle disconnection
    ws.on('close', () => {
      this.handleDisconnection(clientId);
    });

    // Handle errors
    ws.on('error', (error) => {
      console.error(`WebSocket error for client ${clientId}:`, error);
      this.handleDisconnection(clientId);
    });
  }

  private handleMessage(clientId: string, data: Buffer) {
    try {
      const message = JSON.parse(data.toString()) as WSMessage;
      const client = this.clients.get(clientId);

      if (!client) return;

      console.log(`📨 Message from ${clientId}:`, message.type);

      switch (message.type) {
        case 'join_room':
          this.joinRoom(clientId, message.roomId);
          break;

        case 'leave_room':
          this.leaveRoom(clientId, message.roomId);
          break;

        case 'chat_message':
          this.handleChatMessage(clientId, message);
          break;

        case 'typing':
          this.handleTyping(clientId, message);
          break;

        case 'ping':
          this.sendToClient(clientId, { type: 'pong', timestamp: new Date().toISOString() });
          break;

        default:
          console.warn(`Unknown message type: ${message.type}`);
      }
    } catch (error) {
      console.error('Failed to parse WebSocket message:', error);
    }
  }

  private handleChatMessage(clientId: string, message: WSMessage) {
    const client = this.clients.get(clientId);
    if (!client || !message.roomId) return;

    const broadcastMessage: WSMessage = {
      type: 'chat_message',
      roomId: message.roomId,
      messageId: this.generateId(),
      userId: client.userId,
      email: client.email,
      content: message.content,
      timestamp: new Date().toISOString(),
    };

    // Broadcast to all clients in the room
    this.broadcastToRoom(message.roomId, broadcastMessage, clientId);
  }

  private handleTyping(clientId: string, message: WSMessage) {
    const client = this.clients.get(clientId);
    if (!client || !message.roomId) return;

    const typingMessage: WSMessage = {
      type: 'typing',
      roomId: message.roomId,
      userId: client.userId,
      email: client.email,
      isTyping: message.isTyping,
      timestamp: new Date().toISOString(),
    };

    // Broadcast to all clients in the room except sender
    this.broadcastToRoom(message.roomId, typingMessage, clientId);
  }

  private handleDisconnection(clientId: string) {
    const client = this.clients.get(clientId);
    if (!client) return;

    console.log(`🔌 Client disconnected: ${clientId}`);

    // Remove from all rooms
    client.rooms.forEach((roomId) => {
      this.leaveRoom(clientId, roomId, true);
    });

    // Remove client
    this.clients.delete(clientId);
  }

  private pingClients() {
    const now = Date.now();
    const timeout = 60000; // 60 seconds

    this.clients.forEach((client, clientId) => {
      if (now - client.lastPing > timeout) {
        console.log(`⏱️ Client ${clientId} timed out, closing connection`);
        client.ws.terminate();
        this.handleDisconnection(clientId);
      } else {
        try {
          client.ws.ping();
        } catch (error) {
          console.error(`Failed to ping client ${clientId}:`, error);
        }
      }
    });
  }

  // Room management
  joinRoom(clientId: string, roomId: string) {
    const client = this.clients.get(clientId);
    if (!client) return;

    client.rooms.add(roomId);

    if (!this.rooms.has(roomId)) {
      this.rooms.set(roomId, new Set());
    }
    this.rooms.get(roomId)?.add(clientId);

    console.log(`👥 Client ${clientId} joined room ${roomId}`);

    // Notify client
    this.sendToClient(clientId, {
      type: 'room_joined',
      roomId,
      timestamp: new Date().toISOString(),
    });

    // Notify other room members
    this.broadcastToRoom(roomId, {
      type: 'user_joined',
      roomId,
      userId: client.userId,
      email: client.email,
      timestamp: new Date().toISOString(),
    }, clientId);
  }

  leaveRoom(clientId: string, roomId: string, silent = false) {
    const client = this.clients.get(clientId);
    if (!client) return;

    client.rooms.delete(roomId);
    this.rooms.get(roomId)?.delete(clientId);

    if (this.rooms.get(roomId)?.size === 0) {
      this.rooms.delete(roomId);
    }

    console.log(`👥 Client ${clientId} left room ${roomId}`);

    if (!silent) {
      // Notify client
      this.sendToClient(clientId, {
        type: 'room_left',
        roomId,
        timestamp: new Date().toISOString(),
      });

      // Notify other room members
      this.broadcastToRoom(roomId, {
        type: 'user_left',
        roomId,
        userId: client.userId,
        email: client.email,
        timestamp: new Date().toISOString(),
      });
    }
  }

  // Messaging
  sendToClient(clientId: string, message: WSMessage) {
    const client = this.clients.get(clientId);
    if (!client || client.ws.readyState !== WebSocket.OPEN) return;

    try {
      client.ws.send(JSON.stringify(message));
    } catch (error) {
      console.error(`Failed to send message to client ${clientId}:`, error);
    }
  }

  sendToUser(userId: string, message: WSMessage) {
    this.clients.forEach((client) => {
      if (client.userId === userId) {
        this.sendToClient(client.id, message);
      }
    });
  }

  broadcastToRoom(roomId: string, message: WSMessage, excludeClientId?: string) {
    const roomClients = this.rooms.get(roomId);
    if (!roomClients) return;

    roomClients.forEach((clientId) => {
      if (clientId !== excludeClientId) {
        this.sendToClient(clientId, message);
      }
    });
  }

  broadcast(message: WSMessage, excludeClientId?: string) {
    this.clients.forEach((client, clientId) => {
      if (clientId !== excludeClientId) {
        this.sendToClient(clientId, message);
      }
    });
  }

  // Utility methods
  private generateId(): string {
    return `${Date.now()}-${Math.random().toString(36).substr(2, 9)}`;
  }

  getConnectedClients(): number {
    return this.clients.size;
  }

  getRoomCount(): number {
    return this.rooms.size;
  }

  getClientsByRoom(roomId: string): WSClient[] {
    const roomClients = this.rooms.get(roomId);
    if (!roomClients) return [];

    return Array.from(roomClients)
      .map((clientId) => this.clients.get(clientId))
      .filter((client): client is WSClient => client !== undefined);
  }

  shutdown() {
    if (this.pingInterval) {
      clearInterval(this.pingInterval);
    }

    this.clients.forEach((client) => {
      client.ws.close();
    });

    this.clients.clear();
    this.rooms.clear();

    if (this.wss) {
      this.wss.close();
    }

    console.log('🛑 WebSocket server shut down');
  }
}

// Singleton instance
export const wsManager = new WebSocketManager();
