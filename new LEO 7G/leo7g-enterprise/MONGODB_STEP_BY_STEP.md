# MongoDB Atlas Setup - Complete Step-by-Step Guide

## 📋 Step 1: Create MongoDB Atlas Account

1. **Open your browser** and go to: https://www.mongodb.com/cloud/atlas/register
2. **Sign up** using one of these options:
   - Sign up with Google (fastest)
   - Sign up with email and password
3. **Fill in the registration form**:
   - First Name
   - Last Name
   - Email Address
   - Password (if not using Google)
4. **Agree** to Terms of Service
5. Click **"Create your Atlas account"** or **"Get started free"**

---

## 📋 Step 2: Create Your First Cluster (FREE Tier)

After logging in, you'll see the "Deploy a cloud database" page:

1. **Choose the FREE tier**:
   - Look for **"M0 FREE"** option
   - This gives you 512MB storage FREE forever
   - Perfect for development and small projects

2. **Select Cloud Provider & Region**:
   - **Provider**: Choose any (AWS, Google Cloud, or Azure)
   - **Region**: Choose closest to your location
     - For India: Select Mumbai (if available) or Singapore
     - For US: Select us-east-1 (N. Virginia)
   - Keep other settings as default

3. **Name your cluster**:
   - Cluster Name: `Cluster0` (default is fine)
   - Or name it: `LEO7GCluster`

4. **Click "Create"**
   - Wait 3-5 minutes for cluster creation
   - You'll see a progress indicator

---

## 📋 Step 3: Create Database User

Once your cluster is created:

1. **Security Quickstart** screen will appear (or go to **"Database Access"** in left sidebar)

2. **Add a Database User**:
   - Click **"Add a new database user"** or you'll see the form
   
3. **Fill in credentials**:
   ```
   Authentication Method: Password
   Username: leo7g
   Password: Leo7G2024!Strong
   ```
   
   **IMPORTANT**: Save these credentials! You'll need them.
   - Username: `leo7g`
   - Password: `Leo7G2024!Strong`

4. **Database User Privileges**:
   - Select: **"Read and write to any database"**
   - (This is under "Built-in Role")

5. **Click "Add User"**

---

## 📋 Step 4: Configure Network Access (Whitelist IP)

1. **Network Access** screen will appear (or go to **"Network Access"** in left sidebar)

2. **Add IP Address**:
   - Click **"Add IP Address"** button

3. **Choose one option**:
   
   **Option A: Allow from Anywhere** (Easiest for development)
   - Click **"Allow Access from Anywhere"**
   - IP Address will be: `0.0.0.0/0`
   - Click **"Confirm"**
   
   **Option B: Add Current IP** (More secure)
   - Click **"Add Current IP Address"**
   - Your IP will be auto-detected
   - Click **"Confirm"**

4. **Wait for status** to change to "Active" (green)

---

## 📋 Step 5: Get Your Connection String

1. **Go to Database** (click "Database" in left sidebar)

2. **Click "Connect"** button on your cluster

3. **Choose connection method**:
   - Select **"Connect your application"**

4. **Select driver**:
   - Driver: **Node.js**
   - Version: **6.4 or later** (or latest available)

5. **Copy the connection string**:
   You'll see something like:
   ```
   mongodb+srv://leo7g:<password>@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority
   ```

6. **Important Notes**:
   - Replace `<password>` with your actual password: `Leo7G2024!Strong`
   - The `xxxxx` part will be your actual cluster identifier
   - Add database name at the end: `/leo7g-enterprise`

---

## 📋 Step 6: Update Your .env File

**STOP! Before proceeding, share your connection string with me.**

Your connection string should look like:
```
mongodb+srv://leo7g:Leo7G2024!Strong@cluster0.xxxxx.mongodb.net/leo7g-enterprise?retryWrites=true&w=majority
```

**What to share with me:**
Just copy the entire connection string from MongoDB Atlas and share it.
I'll update your `.env` file securely.

---

## 📋 Step 7: Test Connection (I'll do this)

Once you share the connection string, I'll:
1. Update your `.env` file
2. Run: `npx prisma db push` to create database structure
3. Run: `node scripts/seed-products.js` to add 8 products
4. Verify everything works!

---

## 🎯 Quick Checklist

Before sharing the connection string, verify:
- [ ] MongoDB Atlas account created
- [ ] Free M0 cluster created (status: Active)
- [ ] Database user created (username: leo7g)
- [ ] Network access configured (0.0.0.0/0 or your IP)
- [ ] Connection string copied from "Connect" → "Connect your application"
- [ ] Password replaced in connection string (remove `<password>`)

---

## 📸 Visual Guide

### What You'll See:

**1. Cluster Dashboard:**
```
┌─────────────────────────────────────────────┐
│  Cluster0                            Active │
│  M0 Sandbox                                 │
│  [Connect] [Browse Collections] [Metrics]   │
└─────────────────────────────────────────────┘
```

**2. Connect Modal:**
```
┌─────────────────────────────────────────────┐
│  Connect to Cluster0                        │
│                                             │
│  • Drivers                                  │
│  • Shell                                    │
│  • Compass                                  │
│  • VS Code                                  │
└─────────────────────────────────────────────┘
```

**3. Connection String:**
```
mongodb+srv://leo7g:<password>@cluster0.abc123.mongodb.net/?retryWrites=true&w=majority
                       ↑                        ↑
                Replace this          Your cluster ID
```

---

## ❓ Common Issues & Solutions

### Issue 1: "Can't connect to cluster"
- **Solution**: Check Network Access, add 0.0.0.0/0

### Issue 2: "Authentication failed"
- **Solution**: Double-check username and password
- Make sure no special characters are URL-encoded

### Issue 3: "Cluster not ready"
- **Solution**: Wait 3-5 minutes after creation

### Issue 4: "DNS resolution error"
- **Solution**: Check the cluster hostname is correct

---

## 🔐 Security Notes

**Your API Keys** (from earlier):
- Public Key: `sppilfki`
- Private Key: `d4472a76-713f-4ffe-bcba-c5f1d2a9ff3b`

These are for **MongoDB Atlas API** (for managing clusters programmatically).
They are **NOT** the same as database user credentials.

**Database Credentials** (for connection string):
- Username: `leo7g` (or what you chose)
- Password: `Leo7G2024!Strong` (or what you chose)

---

## 📞 Next Steps

**Once you complete Steps 1-5 above:**

1. Copy your connection string from MongoDB Atlas
2. Paste it here (I'll update the .env file)
3. I'll test the connection
4. I'll seed the database with products
5. You'll be ready to test the full application!

---

## 🎉 After Setup

Once connected, you'll be able to:
- ✅ Register and login users
- ✅ Add products to cart (persisted)
- ✅ Place orders
- ✅ View order history
- ✅ Manage products (admin)
- ✅ Full e-commerce functionality!

**Currently working without database:**
- ✅ Browse products
- ✅ View product details
- ✅ Use filters and search
- ✅ Beautiful UI/UX

---

**Ready to start? Begin with Step 1 and let me know when you have your connection string!** 🚀
