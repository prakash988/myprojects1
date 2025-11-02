# WebSocket Implementation Guide

## Overview
This document covers the complete WebSocket implementation for real-time bi-directional communication in the LEO 7G platform.

## Architecture

### Server-Side Components

#### 1. WebSocket Manager (`src/lib/websocket-manager.ts`)
- **Purpose**: Core WebSocket server management
- **Features**:
  - Connection lifecycle management
  - Room-based messaging
  - Ping/pong heartbeat mechanism
  - User authentication integration
  - Message broadcasting

#### 2. Custom Server (`server.js`)
- **Purpose**: Integrates WebSocket with Next.js
- **Usage**: Run `node server.js` instead of `npm run dev`
- **Ports**: 
  - HTTP: `localhost:3000`
  - WebSocket: `ws://localhost:3000/ws`

### Client-Side Components

#### 1. Web Hooks (`src/hooks/useWebSocket.ts`)
- **Hooks**:
  - `useWebSocket()` - Generic WebSocket connection
  - `useChatRoom()` - Chat room functionality
  - `useSupportChat()` - Support ticket chat
  - `useVideoCallChat()` - Video call chat

#### 2. Mobile Service (`mobile-app/.../WebSocketService.ts`)
- **Features**:
  - React Native WebSocket support
  - App state handling (background/foreground)
  - Platform-specific URLs (Android uses 10.0.2.2)
  - Same API as web hooks

## Message Types

### Client → Server

```typescript
// Join a room
{
  type: 'join_room',
  roomId: string,
  timestamp: string
}

// Leave a room
{
  type: 'leave_room',
  roomId: string,
  timestamp: string
}

// Send chat message
{
  type: 'chat_message',
  roomId: string,
  content: string,
  timestamp: string
}

// Typing indicator
{
  type: 'typing',
  roomId: string,
  isTyping: boolean,
  timestamp: string
}

// Ping
{
  type: 'ping',
  timestamp: string
}
```

### Server → Client

```typescript
// Connection confirmation
{
  type: 'connected',
  clientId: string,
  timestamp: string
}

// Room joined
{
  type: 'room_joined',
  roomId: string,
  timestamp: string
}

// User joined room
{
  type: 'user_joined',
  roomId: string,
  userId: string,
  email: string,
  timestamp: string
}

// User left room
{
  type: 'user_left',
  roomId: string,
  userId: string,
  email: string,
  timestamp: string
}

// Chat message
{
  type: 'chat_message',
  roomId: string,
  messageId: string,
  userId: string,
  email: string,
  content: string,
  timestamp: string
}

// Typing indicator
{
  type: 'typing',
  roomId: string,
  userId: string,
  email: string,
  isTyping: boolean,
  timestamp: string
}

// Pong response
{
  type: 'pong',
  timestamp: string
}
```

## Usage Examples

### Web Application

```tsx
import { useSupportChat } from '@/hooks/useWebSocket';
import { useSession } from 'next-auth/react';

function SupportPage() {
  const { data: session } = useSession();
  
  const {
    messages,
    typingUsers,
    isConnected,
    sendMessage,
    setTyping,
  } = useSupportChat(
    'ticket-123',
    session?.user?.email || '',
    session?.user?.email || ''
  );

  const handleSend = (content: string) => {
    sendMessage(content);
  };

  return (
    <div>
      {messages.map(msg => (
        <div key={msg.messageId}>{msg.content}</div>
      ))}
    </div>
  );
}
```

### Mobile Application

```tsx
import { useSupportChat } from '../services/WebSocketService';

function SupportScreen() {
  const userId = 'user@example.com';
  
  const {
    messages,
    isConnected,
    sendMessage,
  } = useSupportChat('ticket-123', userId, userId);

  return (
    <View>
      {messages.map(msg => (
        <Text key={msg.messageId}>{msg.content}</Text>
      ))}
    </View>
  );
}
```

### Server-Side Broadcasting

```typescript
import { wsManager } from '@/lib/websocket-manager';

// Broadcast to specific room
wsManager.broadcastToRoom('support_ticket-123', {
  type: 'chat_message',
  content: 'Agent has joined the chat',
  timestamp: new Date().toISOString(),
});

// Send to specific user
wsManager.sendToUser('user@example.com', {
  type: 'notification',
  message: 'Your ticket has been updated',
  timestamp: new Date().toISOString(),
});

// Broadcast to all connected clients
wsManager.broadcast({
  type: 'system_announcement',
  message: 'Maintenance in 10 minutes',
  timestamp: new Date().toISOString(),
});
```

## Room Naming Conventions

- **Support Chat**: `support_{ticketId}`
- **Video Call Chat**: `video_{sessionId}`
- **Order Updates**: `order_{orderId}`
- **Custom Rooms**: Any string identifier

## Features

### 1. Auto-Reconnection
- Exponential backoff strategy
- Maximum 10 reconnection attempts
- Preserves connection state

### 2. Typing Indicators
- Automatic timeout after 3 seconds
- Prevents spam with debouncing
- Shows multiple typing users

### 3. Presence Detection
- User join/leave notifications
- Room member tracking
- Online status indicators

### 4. Connection Health
- Ping/pong every 30 seconds
- Dead connection detection (60s timeout)
- Automatic cleanup

### 5. Mobile Optimization
- Disconnects on app background
- Reconnects on app foreground
- Battery-efficient connection management

## Running the WebSocket Server

### Development

```bash
# Instead of `npm run dev`, use:
node server.js
```

### Production

```bash
# Build the application
npm run build

# Start with WebSocket support
NODE_ENV=production node server.js
```

## API Endpoints

### Support Chat API
- **GET** `/api/support/chat/[ticketId]` - Fetch messages
- **POST** `/api/support/chat/[ticketId]` - Send message

## Security Considerations

1. **Authentication**: Implement JWT validation in `verifyClient`
2. **Rate Limiting**: Add message rate limits per client
3. **Input Validation**: Sanitize all incoming messages
4. **Room Access**: Verify user has permission to join rooms
5. **SSL/TLS**: Use `wss://` in production

## Monitoring

```typescript
// Get active connections
const connectedClients = wsManager.getConnectedClients();
console.log(`Active connections: ${connectedClients}`);

// Get room count
const rooms = wsManager.getRoomCount();
console.log(`Active rooms: ${rooms}`);

// Get clients in a room
const roomClients = wsManager.getClientsByRoom('support_ticket-123');
console.log(`Clients in room:`, roomClients);
```

## Troubleshooting

### Connection Issues
- Ensure server.js is running (not `npm run dev`)
- Check WebSocket URL (ws://localhost:3000/ws)
- Verify no firewall blocking WebSocket connections

### Mobile Connection Issues (Android)
- Use `10.0.2.2` instead of `localhost`
- Check network permissions in AndroidManifest.xml
- Test on physical device (emulator networking can be tricky)

### Message Not Received
- Verify client joined the correct room
- Check WebSocket connection is open
- Ensure messages are properly formatted JSON

## Next Steps

1. Add message persistence to database
2. Implement file upload support
3. Add message read receipts
4. Implement message reactions
5. Add user presence (online/away/offline)
6. Create admin dashboard for monitoring

## Dependencies

- `ws` - WebSocket library
- `@types/ws` - TypeScript types for ws

## Notes

- WebSocket connections are stateful and don't survive server restarts
- For production, consider using Redis for scaling across multiple servers
- Consider WebSocket load balancing for high-traffic scenarios
