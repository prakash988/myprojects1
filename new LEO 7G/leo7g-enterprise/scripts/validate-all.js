/**
 * Comprehensive validation script for LEO 7G Enterprise
 * Tests all critical functionality before deployment
 */

const http = require('http');
const https = require('https');

const BASE_URL = 'http://localhost:3000';
let totalTests = 0;
let passedTests = 0;
let failedTests = 0;

// Colors for terminal
const colors = {
  reset: '\x1b[0m',
  red: '\x1b[31m',
  green: '\x1b[32m',
  yellow: '\x1b[33m',
  blue: '\x1b[36m'
};

function log(message, color = 'reset') {
  console.log(`${colors[color]}${message}${colors.reset}`);
}

function makeRequest(url, options = {}) {
  return new Promise((resolve, reject) => {
    const urlObj = new URL(url);
    const client = urlObj.protocol === 'https:' ? https : http;
    
    const reqOptions = {
      hostname: urlObj.hostname,
      port: urlObj.port,
      path: urlObj.pathname + urlObj.search,
      method: options.method || 'GET',
      headers: {
        'Content-Type': 'application/json',
        ...options.headers
      },
      timeout: 10000
    };

    const req = client.request(reqOptions, (res) => {
      let data = '';
      res.on('data', chunk => data += chunk);
      res.on('end', () => {
        try {
          const parsed = JSON.parse(data);
          resolve({ status: res.statusCode, data: parsed });
        } catch {
          resolve({ status: res.statusCode, data });
        }
      });
    });

    req.on('error', reject);
    req.on('timeout', () => {
      req.destroy();
      reject(new Error('Request timeout'));
    });

    if (options.body) {
      req.write(JSON.stringify(options.body));
    }
    req.end();
  });
}

async function testEndpoint(name, url, expectedStatus = 200, method = 'GET') {
  totalTests++;
  try {
    const result = await makeRequest(url, { method });
    if (result.status === expectedStatus) {
      passedTests++;
      log(`  ✓ ${name}`, 'green');
      return true;
    } else {
      failedTests++;
      log(`  ✗ ${name} (Status: ${result.status}, Expected: ${expectedStatus})`, 'red');
      return false;
    }
  } catch (error) {
    failedTests++;
    log(`  ✗ ${name} (${error.message})`, 'red');
    return false;
  }
}

async function runValidation() {
  log('\n🔍 LEO 7G Enterprise - Comprehensive Validation\n', 'blue');
  log('========================================', 'blue');

  // Phase 1: Server Health
  log('\n📡 Phase 1: Server Health Check', 'yellow');
  await testEndpoint('Homepage', BASE_URL);
  await testEndpoint('API Health', `${BASE_URL}/api/health`, 200);

  // Phase 2: Authentication
  log('\n🔐 Phase 2: Authentication APIs', 'yellow');
  await testEndpoint('Login Page', `${BASE_URL}/auth/login`);
  await testEndpoint('Sign In Page', `${BASE_URL}/auth/signin`);
  
  // Phase 3: E-commerce
  log('\n🛒 Phase 3: E-commerce APIs', 'yellow');
  await testEndpoint('Products API', `${BASE_URL}/api/products`);
  await testEndpoint('Cart API', `${BASE_URL}/api/cart`);
  await testEndpoint('Orders API', `${BASE_URL}/api/orders`);
  await testEndpoint('Shop Page', `${BASE_URL}/shop`);
  await testEndpoint('Cart Page', `${BASE_URL}/cart`);
  await testEndpoint('Checkout Page', `${BASE_URL}/checkout`);

  // Phase 4: Real-time Features
  log('\n⚡ Phase 4: Real-time Features', 'yellow');
  await testEndpoint('Notifications API', `${BASE_URL}/api/notifications`);
  await testEndpoint('Support Chat', `${BASE_URL}/api/support/chat`);
  await testEndpoint('Live Chat Page', `${BASE_URL}/live-chat`);
  
  // Phase 5: Data Sync
  log('\n🔄 Phase 5: Data Synchronization', 'yellow');
  await testEndpoint('Sync Status', `${BASE_URL}/api/sync/status`);
  await testEndpoint('Sync Products', `${BASE_URL}/api/sync/products`);
  await testEndpoint('Sync Orders', `${BASE_URL}/api/sync/orders`);

  // Phase 6: Business Features
  log('\n💼 Phase 6: Business Features', 'yellow');
  await testEndpoint('Dashboard', `${BASE_URL}/dashboard`);
  await testEndpoint('Admin Panel', `${BASE_URL}/admin`);
  await testEndpoint('Employee Panel', `${BASE_URL}/employee`);
  await testEndpoint('IndiaMart API', `${BASE_URL}/api/indiamart/leads`);
  await testEndpoint('Delivery API', `${BASE_URL}/api/delivery/tracking`);

  // Phase 7: Payment Integration
  log('\n💳 Phase 7: Payment Integration', 'yellow');
  await testEndpoint('Razorpay Config', `${BASE_URL}/api/razorpay/config`);
  
  // Phase 8: Video Communication
  log('\n📹 Phase 8: Video Communication', 'yellow');
  await testEndpoint('Video Call Page', `${BASE_URL}/video-call`);
  await testEndpoint('Video Token API', `${BASE_URL}/api/video-call/token`);

  // Results Summary
  log('\n========================================', 'blue');
  log(`\n📊 Test Results:`, 'blue');
  log(`   Total Tests: ${totalTests}`, 'yellow');
  log(`   Passed: ${passedTests}`, 'green');
  log(`   Failed: ${failedTests}`, failedTests > 0 ? 'red' : 'green');
  log(`   Success Rate: ${((passedTests/totalTests) * 100).toFixed(1)}%`, passedTests === totalTests ? 'green' : 'yellow');
  log('\n========================================\n', 'blue');

  if (failedTests === 0) {
    log('✅ All validations passed! System ready for deployment.\n', 'green');
    process.exit(0);
  } else {
    log(`⚠️  ${failedTests} validation(s) failed. Please review and fix.\n`, 'red');
    process.exit(1);
  }
}

// Wait for server to be ready
log('⏳ Waiting for server to be ready...', 'yellow');
setTimeout(() => {
  runValidation().catch(err => {
    log(`\n❌ Validation failed: ${err.message}\n`, 'red');
    process.exit(1);
  });
}, 3000);
