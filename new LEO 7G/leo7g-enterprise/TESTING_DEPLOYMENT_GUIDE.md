# Testing & Deployment Guide - LEO 7G Enterprise

## ✅ Testing Checklist

### 1. Server Status
- ✅ **HTTP Server Running**: http://localhost:3000
- ⚠️ **WebSocket**: Requires TypeScript compilation for production
- ✅ **SSE Endpoints**: Ready to test

### 2. Core Features Testing

#### A. Authentication & User Management
```bash
# Test user registration
POST http://localhost:3000/api/auth/register
{
  "name": "Test User",
  "email": "test@example.com",
  "password": "password123"
}

# Test login
POST http://localhost:3000/api/auth/signin
{
  "email": "test@example.com",
  "password": "password123"
}
```

#### B. Data Synchronization
```bash
# Test sync endpoint (requires authentication)
POST http://localhost:3000/api/sync
Authorization: Bearer <token>
{
  "cart": [{"productId": "123", "quantity": 2}],
  "wishlist": ["prod1", "prod2"],
  "recentlyViewed": ["prod3"],
  "searchHistory": ["embroidery machine"],
  "lastSynced": "2025-10-14T12:00:00Z"
}

# Get sync data
GET http://localhost:3000/api/sync
Authorization: Bearer <token>
```

#### C. Server-Sent Events (SSE)
```bash
# Test notifications stream (open in browser)
http://localhost:3000/api/notifications/stream

# Test order tracking
http://localhost:3000/api/orders/order-123/track-live
```

**Expected Response**:
- Initial connection message
- Heartbeat every 30 seconds
- Real-time updates when triggered

#### D. Push Notifications
```bash
# Register push token
POST http://localhost:3000/api/notifications/register
Authorization: Bearer <token>
{
  "token": "ExponentPushToken[xxxxxxxxxxxxxxxxxxxxxx]",
  "platform": "ios"
}

# Unregister token
DELETE http://localhost:3000/api/notifications/register
Authorization: Bearer <token>
{
  "token": "ExponentPushToken[xxxxxxxxxxxxxxxxxxxxxx]"
}
```

### 3. Mobile App Testing

#### iOS Testing (Simulator)
```bash
cd mobile-app/LEO7GMobile
npx expo start --ios
```

**Test Checklist**:
- [ ] App launches successfully
- [ ] Mobile services initialize
- [ ] Push notifications permissions request
- [ ] Camera access works
- [ ] Biometric authentication (if device supports)
- [ ] Offline storage saves data
- [ ] SSE connects to localhost:3000
- [ ] Data syncs correctly

#### Android Testing (Emulator)
```bash
cd mobile-app/LEO7GMobile
npx expo start --android
```

**Test Checklist**:
- [ ] App launches successfully
- [ ] Services initialize
- [ ] Push notifications work
- [ ] Camera functionality
- [ ] Fingerprint/face unlock
- [ ] Offline mode
- [ ] SSE connects to 10.0.2.2:3000
- [ ] Sync functionality

### 4. API Endpoints Testing

#### Products API
```bash
# Get all products
GET http://localhost:3000/api/products

# Search products
GET http://localhost:3000/api/products/search?q=embroidery

# Get single product
GET http://localhost:3000/api/products/[productId]
```

#### Cart API
```bash
# Get cart
GET http://localhost:3000/api/cart

# Add to cart
POST http://localhost:3000/api/cart
{
  "productId": "123",
  "quantity": 2
}

# Sync cart
POST http://localhost:3000/api/cart/sync
{
  "items": [{"productId": "123", "quantity": 2}]
}
```

#### Orders API
```bash
# Create order
POST http://localhost:3000/api/orders
{
  "items": [...],
  "shippingAddress": {...},
  "paymentMethod": "razorpay"
}

# Track order
GET http://localhost:3000/api/orders/[orderId]

# Live tracking (SSE)
GET http://localhost:3000/api/orders/[orderId]/track-live
```

### 5. Real-Time Features Testing

#### SSE Testing (Browser)
1. Open browser console
2. Navigate to `http://localhost:3000/api/notifications/stream`
3. Keep connection open
4. Trigger notifications from another API call
5. Verify real-time updates

#### WebSocket Testing (When Compiled)
```javascript
// In browser console
const ws = new WebSocket('ws://localhost:3000/ws?userId=test&email=test@example.com');

ws.onopen = () => console.log('Connected!');
ws.onmessage = (e) => console.log('Message:', JSON.parse(e.data));

// Join room
ws.send(JSON.stringify({
  type: 'join_room',
  roomId: 'support_ticket-123',
  timestamp: new Date().toISOString()
}));

// Send message
ws.send(JSON.stringify({
  type: 'chat_message',
  roomId: 'support_ticket-123',
  content: 'Hello!',
  timestamp: new Date().toISOString()
}));
```

## 🚀 Deployment Guide

### Pre-Deployment Checklist

#### 1. Environment Variables
Create `.env.production`:
```env
# Database
DATABASE_URL="mongodb+srv://user:pass@cluster.mongodb.net/leo7g"

# NextAuth
NEXTAUTH_SECRET="your-super-secret-key-here"
NEXTAUTH_URL="https://yourdomain.com"

# Razorpay
RAZORPAY_KEY_ID="rzp_live_xxxxx"
RAZORPAY_SECRET="your_secret"

# Agora (Video Calls)
AGORA_APP_ID="your_app_id"
AGORA_APP_CERTIFICATE="your_certificate"

# IndiaMart
INDIAMART_CRM_KEY="your_crm_key"

# Email (Optional)
SMTP_HOST="smtp.gmail.com"
SMTP_PORT="587"
SMTP_USER="your@email.com"
SMTP_PASSWORD="your_password"
```

#### 2. Build the Application
```bash
# Install dependencies
npm install

# Build Next.js app
npm run build

# Test production build locally
npm start
```

#### 3. Database Migration
```bash
# Push Prisma schema to production database
npx prisma db push

# Seed production data (optional)
npm run seed
```

#### 4. Compile TypeScript for WebSocket
```bash
# Install TypeScript compiler
npm install -g typescript

# Compile WebSocket manager
npx tsc src/lib/websocket-manager.ts --outDir dist --module esnext --target es2020

# Update server.js to import from dist
```

### Deployment Platforms

#### Option 1: Vercel (Recommended for Next.js)
```bash
# Install Vercel CLI
npm install -g vercel

# Deploy
vercel --prod
```

**Note**: WebSocket requires a custom server, which Vercel doesn't support. Use SSE for real-time features on Vercel, or deploy WebSocket separately.

#### Option 2: Railway.app
```bash
# Install Railway CLI
npm install -g @railway/cli

# Login
railway login

# Initialize
railway init

# Deploy
railway up
```

**Configuration**:
- Build Command: `npm run build`
- Start Command: `npm start` or `node server.js`
- Environment Variables: Add all from `.env.production`

#### Option 3: DigitalOcean App Platform
1. Connect GitHub repository
2. Set build command: `npm run build`
3. Set run command: `npm start`
4. Add environment variables
5. Deploy

#### Option 4: AWS (EC2 + Load Balancer)
```bash
# SSH into EC2 instance
ssh -i your-key.pem ubuntu@your-ip

# Install Node.js
curl -fsSL https://deb.nodesource.com/setup_20.x | sudo -E bash -
sudo apt-get install -y nodejs

# Install PM2
sudo npm install -g pm2

# Clone repository
git clone your-repo.git
cd your-repo

# Install dependencies
npm install

# Build
npm run build

# Start with PM2
pm2 start server.js --name leo7g-enterprise
pm2 save
pm2 startup
```

### Mobile App Deployment

#### iOS App Store
```bash
cd mobile-app/LEO7GMobile

# Build for iOS
eas build --platform ios

# Submit to App Store
eas submit --platform ios
```

**Requirements**:
- Apple Developer Account ($99/year)
- Expo Application Services (EAS) account
- App Store Connect setup
- App icons and screenshots

#### Google Play Store
```bash
cd mobile-app/LEO7GMobile

# Build for Android
eas build --platform android

# Submit to Play Store
eas submit --platform android
```

**Requirements**:
- Google Play Developer Account ($25 one-time)
- Expo Application Services (EAS) account
- Play Store listing setup
- App icons and screenshots

### Post-Deployment

#### 1. Monitoring Setup
```bash
# Install monitoring tools
npm install @sentry/nextjs
npm install @vercel/analytics
```

#### 2. Performance Optimization
- Enable CDN for static assets
- Configure image optimization
- Enable compression (gzip/brotli)
- Set up caching headers
- Use Redis for session storage

#### 3. Security Hardening
- Enable HTTPS (SSL/TLS)
- Set up CORS properly
- Add rate limiting
- Enable security headers
- Set up WAF (Web Application Firewall)

#### 4. Backup Strategy
- Automated database backups (daily)
- Code repository backups
- Environment variables backup
- Asset storage backup

## 📊 Performance Testing

### Load Testing
```bash
# Install Apache Bench
# Windows: Download from Apache website
# Linux: sudo apt-get install apache2-utils

# Test homepage
ab -n 1000 -c 10 http://localhost:3000/

# Test API endpoint
ab -n 1000 -c 10 http://localhost:3000/api/products
```

### Stress Testing
```bash
# Install k6
# Windows: choco install k6
# Linux: sudo apt-get install k6

# Create test script (test.js)
# Run stress test
k6 run test.js
```

## 🐛 Known Issues & Solutions

### Issue 1: WebSocket Not Working in Development
**Solution**: WebSocket requires compiled TypeScript. Use SSE for development, compile for production.

### Issue 2: Mobile App Can't Connect (Android)
**Solution**: Use `10.0.2.2:3000` instead of `localhost:3000` in Android emulator.

### Issue 3: Push Notifications Not Received
**Solution**: 
- Ensure Expo push token is registered
- Check notification permissions
- Verify APNs/FCM configuration

### Issue 4: Prisma Client Errors
**Solution**:
```bash
npx prisma generate
npm run dev
```

### Issue 5: CORS Errors
**Solution**: Configure CORS in `middleware.ts` or Next.js config.

## ✅ Final Deployment Checklist

- [ ] All environment variables configured
- [ ] Database migrated and seeded
- [ ] SSL certificate installed
- [ ] Domain configured with DNS
- [ ] CDN enabled
- [ ] Monitoring setup (Sentry, Analytics)
- [ ] Backup strategy implemented
- [ ] Security headers configured
- [ ] Rate limiting enabled
- [ ] Error tracking configured
- [ ] Mobile apps submitted to stores
- [ ] Documentation updated
- [ ] Team trained on deployment process

## 📞 Support

For deployment issues:
1. Check logs: `pm2 logs` or platform-specific logs
2. Review error monitoring (Sentry)
3. Check database connectivity
4. Verify environment variables
5. Review API endpoint responses

## 🎉 Success Metrics

After deployment, monitor:
- Response times < 200ms
- API error rate < 0.1%
- Mobile app crash rate < 1%
- User session duration
- Real-time connection stability
- Database query performance

---

**Current Status**: Development server running at http://localhost:3000
**Next Step**: Run comprehensive tests using the checklist above
