# WebSocket & Real-Time Features - Quick Start

## ✅ What's Implemented

### Complete Real-Time System
- ✅ Server-Sent Events (SSE) for server → client updates
- ✅ WebSocket for bi-directional chat
- ✅ Web hooks for React
- ✅ Mobile services for React Native
- ✅ Full TypeScript support
- ✅ Auto-reconnection logic
- ✅ Typing indicators
- ✅ Room-based messaging
- ✅ User presence tracking

## 🚀 Quick Start

### 1. Start the Server with WebSocket

```bash
cd "D:\DiskV\LEO 7G\new LEO 7G\leo7g-enterprise"

# Run with WebSocket support
npm run dev:ws
```

Server will be available at:
- **HTTP**: http://localhost:3000
- **WebSocket**: ws://localhost:3000/ws

### 2. Test SSE (Server-Sent Events)

Open your browser and visit:
```
http://localhost:3000/api/notifications/stream
```

You should see a continuous connection with heartbeat messages.

### 3. Test WebSocket Chat

#### Web Example:

```tsx
// In any page or component
'use client';

import { useSupportChat } from '@/hooks/useWebSocket';
import { useSession } from 'next-auth/react';

export default function TestChat() {
  const { data: session } = useSession();
  
  const {
    messages,
    isConnected,
    sendMessage,
  } = useSupportChat(
    'ticket-123',
    session?.user?.email || 'test@example.com',
    session?.user?.email || 'test@example.com'
  );

  return (
    <div>
      <p>Status: {isConnected ? '🟢 Connected' : '🔴 Disconnected'}</p>
      
      <button onClick={() => sendMessage('Hello!')}>
        Send Test Message
      </button>
      
      {messages.map((msg, i) => (
        <div key={i}>{msg.content}</div>
      ))}
    </div>
  );
}
```

### 4. Test Order Tracking

```tsx
'use client';

import { useOrderTracking } from '@/hooks/useSSE';

export default function TrackOrder() {
  const { orderStatus, statusHistory, isConnected } = useOrderTracking('order-123');

  return (
    <div>
      <p>Connection: {isConnected ? '🟢' : '🔴'}</p>
      <p>Status: {orderStatus?.status}</p>
      <ul>
        {statusHistory.map((update, i) => (
          <li key={i}>{update.status} at {update.timestamp}</li>
        ))}
      </ul>
    </div>
  );
}
```

### 5. Test Notifications

```tsx
'use client';

import { useNotifications } from '@/hooks/useSSE';

export default function Notifications() {
  const { notifications, unreadCount, markAsRead } = useNotifications();

  return (
    <div>
      <h3>Notifications ({unreadCount} unread)</h3>
      {notifications.map((notif) => (
        <div key={notif.id} onClick={() => markAsRead(notif.id)}>
          {notif.message}
        </div>
      ))}
    </div>
  );
}
```

## 🧪 Testing Broadcasting

### From API Route or Server

```typescript
// In any API route (e.g., /api/admin/broadcast/route.ts)
import { wsManager } from '@/lib/websocket-manager';
import { sendNotificationToUser } from '@/app/api/notifications/stream/route';

// Send via WebSocket to a room
wsManager.broadcastToRoom('support_ticket-123', {
  type: 'chat_message',
  content: 'Message from server!',
  timestamp: new Date().toISOString(),
});

// Send notification via SSE
sendNotificationToUser('user@example.com', {
  type: 'order',
  title: 'Order Update',
  message: 'Your order has been shipped!',
});
```

## 📱 Mobile Testing

### iOS Simulator
```typescript
// URL will be: ws://localhost:3000/ws
const { sendMessage } = useSupportChat('ticket-123', userId, email);
```

### Android Emulator
```typescript
// URL will be: ws://10.0.2.2:3000/ws
const { sendMessage } = useSupportChat('ticket-123', userId, email);
```

## 🔍 Monitoring

### Check Active Connections

```typescript
// In any API route
import { wsManager } from '@/lib/websocket-manager';

export async function GET() {
  return Response.json({
    connections: wsManager.getConnectedClients(),
    rooms: wsManager.getRoomCount(),
  });
}
```

### View Room Members

```typescript
const clients = wsManager.getClientsByRoom('support_ticket-123');
console.log('Clients in room:', clients);
```

## 🐛 Debugging

### Enable WebSocket Logs
WebSocket manager already has console.log statements for:
- Client connections/disconnections
- Room joins/leaves
- Message routing
- Errors

### Check Browser Console
```javascript
// Open browser console and check for:
// "WebSocket connected: ws://localhost:3000/ws"
// "SSE Connected: /api/notifications/stream"
```

### Test WebSocket Connection Manually

```javascript
// In browser console:
const ws = new WebSocket('ws://localhost:3000/ws?userId=test&email=test@example.com');

ws.onopen = () => console.log('Connected!');
ws.onmessage = (e) => console.log('Message:', JSON.parse(e.data));

// Join a room
ws.send(JSON.stringify({
  type: 'join_room',
  roomId: 'test-room',
  timestamp: new Date().toISOString()
}));

// Send a message
ws.send(JSON.stringify({
  type: 'chat_message',
  roomId: 'test-room',
  content: 'Hello from console!',
  timestamp: new Date().toISOString()
}));
```

## 📋 Common Issues

### "Cannot GET /ws"
- Make sure you're running `npm run dev:ws` (not `npm run dev`)
- The WebSocket endpoint is `/ws`, not a regular HTTP endpoint

### Mobile Not Connecting (Android)
- Use `10.0.2.2` instead of `localhost`
- Check network permissions in app.json

### SSE Connection Closes Immediately
- Check authentication (NextAuth session)
- Look for CORS issues
- Ensure no proxy is interfering

### Messages Not Received
- Verify client joined the correct room
- Check WebSocket connection state
- Ensure JSON is properly formatted

## 🎯 Example: Complete Chat Flow

### 1. User Opens Support Page
```typescript
// Page loads, WebSocket connects automatically
const chat = useSupportChat('ticket-123', userId, email);
```

### 2. User Types Message
```typescript
// User starts typing
chat.setTyping(true);

// After 3 seconds, auto-stops
// Or stops when user sends message
```

### 3. User Sends Message
```typescript
chat.sendMessage('I need help with my order');
// Message is sent via WebSocket
// Server broadcasts to all clients in room
```

### 4. Support Agent Joins
```typescript
// Agent opens same ticket
const agentChat = useSupportChat('ticket-123', agentId, agentEmail);
// Sees all previous messages
// User gets "Agent joined" notification
```

### 5. Real-Time Updates
```typescript
// Agent types - user sees typing indicator
// Agent sends message - user receives instantly
// Both sides see each other's messages in real-time
```

## 🔐 Security Notes

- Always validate user permissions before joining rooms
- Sanitize all incoming messages
- Implement rate limiting in production
- Use `wss://` (secure WebSocket) in production
- Add JWT validation in `verifyClient` callback

## 📚 Next Steps

1. ✅ Test all features locally
2. ✅ Add more room types as needed
3. ✅ Implement message persistence (database)
4. ✅ Add file upload support
5. ✅ Create admin monitoring dashboard
6. ✅ Deploy to production with SSL

## 🎉 You're Ready!

All real-time features are implemented and ready to use. Start the server with `npm run dev:ws` and begin testing!

**Documentation:**
- Full WebSocket guide: `WEBSOCKET_IMPLEMENTATION.md`
- Complete summary: `REALTIME_FEATURES_SUMMARY.md`
