# MongoDB Atlas Setup Guide

## 🔑 Your API Keys
- **Public Key**: `sppilfki`
- **Private Key**: `d4472a76-713f-4ffe-bcba-c5f1d2a9ff3b`

## 📝 Steps to Get Your Connection String

### Step 1: Login to MongoDB Atlas
1. Go to https://cloud.mongodb.com/
2. Login with your account credentials

### Step 2: Find Your Cluster
1. You should see your cluster(s) listed
2. Click on the **"Connect"** button for your cluster

### Step 3: Get Connection String
1. Select **"Connect your application"**
2. Choose **"Node.js"** as the driver
3. Copy the connection string that looks like:
   ```
   mongodb+srv://<username>:<password>@cluster0.xxxxx.mongodb.net/
   ```
4. The `xxxxx` part will be your actual cluster identifier

### Step 4: Create Database User (If Not Already Done)
1. In MongoDB Atlas, go to **Database Access** (left sidebar)
2. Click **"Add New Database User"**
3. Create a user with:
   - **Username**: `leo7g` (or any name you prefer)
   - **Password**: `leo7g2024` (or any strong password)
4. Select **"Read and write to any database"** for access
5. Click **"Add User"**

### Step 5: Whitelist Your IP Address
1. Go to **Network Access** (left sidebar)
2. Click **"Add IP Address"**
3. Click **"Allow Access from Anywhere"** (for development)
   - Or add your specific IP address for security
4. Click **"Confirm"**

### Step 6: Update Connection String

Your connection string should look like one of these formats:

**Format 1: Database User Credentials**
```
mongodb+srv://<username>:<password>@cluster0.xxxxx.mongodb.net/leo7g-enterprise?retryWrites=true&w=majority
```

**Format 2: If using API keys for authentication**
```
mongodb+srv://sppilfki:d4472a76-713f-4ffe-bcba-c5f1d2a9ff3b@cluster0.xxxxx.mongodb.net/leo7g-enterprise?retryWrites=true&w=majority&authSource=admin
```

Replace:
- `<username>` with your database username
- `<password>` with your database password
- `xxxxx` with your actual cluster identifier
- `leo7g-enterprise` is your database name

### Step 7: Test Connection

Once you have the correct connection string, update your `.env` file:

```env
DATABASE_URL="mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@YOUR_CLUSTER.mongodb.net/leo7g-enterprise?retryWrites=true&w=majority"
```

Then test:
```powershell
npx prisma db push
```

## 🔍 Finding Your Cluster Information

### From MongoDB Atlas Dashboard:
1. Click on your cluster name
2. Look at the URL in your browser
3. The cluster ID will be visible in the connection string

### Example:
If your cluster is named "Cluster0" and hosted in AWS US-EAST-1:
- Connection might be: `cluster0.ab1cd.mongodb.net`
- Full string: `mongodb+srv://leo7g:password@cluster0.ab1cd.mongodb.net/leo7g-enterprise`

## ⚠️ Common Issues

### Issue 1: "No record found for Query"
- **Cause**: Invalid cluster hostname
- **Solution**: Get the exact connection string from MongoDB Atlas dashboard

### Issue 2: "Authentication failed"
- **Cause**: Wrong username/password or API keys
- **Solution**: Verify credentials in Database Access section

### Issue 3: "Connection timeout"
- **Cause**: IP not whitelisted
- **Solution**: Add your IP in Network Access section

## 🚀 Quick Test

After getting the correct connection string:

1. **Test Database Connection**:
   ```powershell
   npx prisma db push
   ```

2. **Seed Products**:
   ```powershell
   node scripts/seed-products.js
   ```

3. **Verify Data**:
   ```powershell
   npx prisma studio
   ```

## 📞 Need Help?

If you're having trouble:
1. Share the exact error message
2. Verify you can login to https://cloud.mongodb.com/
3. Check if your cluster is active (green status)
4. Make sure Network Access allows your IP

---

**Note**: The API keys `sppilfki` and `d4472a76-713f-4ffe-bcba-c5f1d2a9ff3b` are for programmatic API access to MongoDB Atlas (for managing clusters, backups, etc.), but are **NOT** typically used as database credentials in the connection string. You need the actual cluster hostname from your MongoDB Atlas dashboard.
