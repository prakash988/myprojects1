# 🚀 QUICK START GUIDE
## LEO 7G Enterprise - Morning Testing

---

## ⚡ FASTEST START (30 seconds)

### 1. Server Already Running ✅
```
http://localhost:3000
```
**Just open this in your browser!**

### 2. Test Login
- Click "Sign In"
- Register or login
- Should redirect to dashboard

### 3. Test Shop
- Go to `/shop`
- Click product
- Add to cart
- Go to `/cart`
- Checkout

**Done! If these work, 80% is working.**

---

## 📱 START MOBILE APP (2 minutes)

```powershell
cd "V:\LEO 7G\new LEO 7G\leo7g-enterprise\mobile-app\LEO7GMobile"
npx expo start
```

- Scan QR with Expo Go app
- Test login
- Test products
- Test cart

---

## 🔍 TEST APIs (5 minutes)

Open these in browser:

```
✓ http://localhost:3000/api/products
✓ http://localhost:3000/api/cart
✓ http://localhost:3000/api/orders
✓ http://localhost:3000/api/sync/status
✓ http://localhost:3000/api/notifications
```

**Expected:** JSON response or 401 (both OK)

---

## 🛠️ IF SOMETHING BREAKS

### Restart Server:
```powershell
cd 'V:\LEO 7G\new LEO 7G\leo7g-enterprise'
npm run dev
```

### Fix Dependencies:
```powershell
npm install --legacy-peer-deps
npx prisma generate
npm run dev
```

---

## ✅ SUCCESS CHECK

- [ ] Homepage loads
- [ ] Can login
- [ ] Products show
- [ ] Cart works
- [ ] Mobile starts

**All checked? You're ready! 🎉**

---

## 📚 DETAILED DOCS

1. **MORNING_CHECKLIST.md** - Full testing guide
2. **SYSTEM_STATUS.md** - What's been built
3. **API_COMPLETION_SUMMARY.md** - All API endpoints

---

**Current Status:** 🟢 Server Running on http://localhost:3000  
**Your Task:** Test the features above  
**Time Needed:** ~2 hours for complete testing

**Let's go!** 🚀
