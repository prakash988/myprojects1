# LEO7G Enterprise - Quick Start Guide

## 🚀 Quick Start

### For Web Development
```typescript
import { getApiClient } from '@/lib/api-client';

const api = getApiClient();

// Login
const { user, tokens } = await api.login('user@example.com', 'password');

// Get products
const products = await api.getProducts({ page: 1, pageSize: 20 });

// Add to cart
await api.addToCart('product-id', 2);
```

### For Mobile Development
```typescript
import mobileApiClient from '@/services/api-client';

// Login
await mobileApiClient.login(email, password);

// Sync offline data
await mobileApiClient.syncData({
  cart: offlineCart,
  wishlist: wishlistIds
});
```

## 📝 Common Tasks

### 1. Running the Development Server
```bash
cd "v:\LEO 7G\new LEO 7G\leo7g-enterprise"
npm run dev
```
Server runs at: http://localhost:3000

### 2. Running the Mobile App
```bash
cd mobile-app/LEO7GMobile
npm start
```

### 3. Regenerating Prisma Client
```bash
# Stop dev server first!
npx prisma generate
```

### 4. Updating Database Schema
```bash
# Edit prisma/schema.prisma
npx prisma generate
npx prisma db push
```

## 🔧 Common API Operations

### Authentication
```typescript
// Login
const result = await api.login('email@example.com', 'password');

// Register
const result = await api.register({
  name: 'John Doe',
  email: 'john@example.com',
  password: 'securePassword123',
  phone: '+1234567890'
});

// Logout
await api.logout();

// Get current user
const user = await api.getCurrentUser();
```

### Products
```typescript
// Get all products
const products = await api.getProducts({
  page: 1,
  pageSize: 20,
  category: 'embroidery',
  minPrice: 100,
  maxPrice: 1000
});

// Get single product
const product = await api.getProduct('product-id');

// Search products
const results = await api.searchProducts('badges');
```

### Cart Operations
```typescript
// Get cart
const cart = await api.getCart();

// Add to cart
await api.addToCart('product-id', 2);

// Update quantity
await api.updateCartItem('item-id', 3);

// Remove item
await api.removeFromCart('item-id');

// Sync cart (mobile)
await api.syncCart(offlineCartItems);
```

### Orders
```typescript
// Create order
const order = await api.createOrder({
  items: cartItems,
  shippingAddress: {
    street: '123 Main St',
    city: 'Mumbai',
    state: 'Maharashtra',
    zipCode: '400001',
    country: 'India'
  },
  paymentMethod: 'card'
});

// Get orders
const orders = await api.getOrders({ page: 1, pageSize: 10 });

// Track order
const tracking = await api.trackOrder('order-id');

// Cancel order
await api.cancelOrder('order-id');
```

### Data Sync (Mobile)
```typescript
// Sync all offline data
const result = await api.syncData({
  cart: [
    { productId: 'prod-1', quantity: 2, price: 1500 }
  ],
  wishlist: ['prod-2', 'prod-3'],
  recentlyViewed: ['prod-4', 'prod-5'],
  searchHistory: ['embroidery', 'badges']
});

// Get last sync
const lastSync = await api.getLastSync();
```

### Push Notifications (Mobile)
```typescript
import { getDeviceInfo } from '@/services/api-client';

// Register push token
const deviceInfo = await getDeviceInfo();
await api.registerPushToken(expoPushToken, deviceInfo);

// Unregister
await api.unregisterPushToken(expoPushToken);

// Get notifications
const notifications = await api.getNotifications({
  page: 1,
  pageSize: 20,
  unreadOnly: true
});

// Mark as read
await api.markNotificationRead('notification-id');
```

## 🐛 Troubleshooting

### TypeScript Errors After Schema Changes
```bash
# Stop dev server
# Run: npx prisma generate
# Restart dev server
```

### Module Not Found Errors
```bash
npm install
```

### Port Already in Use
```bash
# Kill Node processes
taskkill /F /IM node.exe /T

# Or use different port
npm run dev -- -p 3001
```

### Prisma Generate Permission Error
```bash
# Stop all Node processes first
taskkill /F /IM node.exe /T
npx prisma generate
```

## 📚 Documentation Files

- `UNIFIED_API_IMPLEMENTATION.md` - Complete API documentation
- `API_COMPLETION_SUMMARY.md` - Implementation summary
- `SYSTEM_ARCHITECTURE.md` - System architecture overview
- `MOBILE_SERVICES_IMPLEMENTATION.md` - Mobile features guide
- `SECURITY-AUDIT.md` - Security guidelines

## 🔗 Important URLs

- **Web App**: http://localhost:3000
- **Admin Dashboard**: http://localhost:3000/admin
- **Shop**: http://localhost:3000/shop
- **Support**: http://localhost:3000/support

## ⚡ Quick Commands

```bash
# Start web dev server
npm run dev

# Start mobile app
cd mobile-app/LEO7GMobile && npm start

# TypeScript check
npx tsc --noEmit

# Prisma commands
npx prisma generate          # Generate client
npx prisma studio            # Open Prisma Studio
npx prisma db push          # Push schema changes

# Build for production
npm run build

# Run production build
npm start
```

## 🎯 Next Steps

1. **Explore the API**: Test endpoints using the web interface
2. **Mobile Testing**: Run mobile app on simulator/device
3. **Add Real-Time**: Implement WebSocket for live updates
4. **Deploy**: Set up Vercel for web, EAS for mobile
5. **Monitor**: Add error tracking and analytics

## 💡 Tips

- Always stop the dev server before running `prisma generate`
- Use TypeScript autocomplete for API methods
- Check browser console for detailed error messages
- Mobile app uses different localhost for Android emulator
- Sync data regularly to prevent data loss

## 🆘 Getting Help

1. Check TypeScript errors in VS Code
2. Review console logs in browser/mobile
3. Verify API endpoints are running
4. Check database connection
5. Review documentation files

---

**Happy Coding!** 🎉