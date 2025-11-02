/**
 * API Endpoint Validation Script
 * Tests all critical API endpoints to ensure they're working
 */

const BASE_URL = 'http://localhost:3000';

// Color codes for terminal output
const colors = {
  green: '\x1b[32m',
  red: '\x1b[31m',
  yellow: '\x1b[33m',
  blue: '\x1b[36m',
  reset: '\x1b[0m'
};

const log = {
  success: (msg) => console.log(`${colors.green}✓${colors.reset} ${msg}`),
  error: (msg) => console.log(`${colors.red}✗${colors.reset} ${msg}`),
  info: (msg) => console.log(`${colors.blue}ℹ${colors.reset} ${msg}`),
  warn: (msg) => console.log(`${colors.yellow}⚠${colors.reset} ${msg}`)
};

// Test results tracker
const results = {
  total: 0,
  passed: 0,
  failed: 0,
  skipped: 0
};

/**
 * Test a single endpoint
 */
async function testEndpoint(name, url, options = {}) {
  results.total++;
  
  try {
    const response = await fetch(`${BASE_URL}${url}`, {
      method: options.method || 'GET',
      headers: {
        'Content-Type': 'application/json',
        ...options.headers
      },
      body: options.body ? JSON.stringify(options.body) : undefined
    });

    const contentType = response.headers.get('content-type');
    let data;
    
    if (contentType?.includes('application/json')) {
      data = await response.json();
    } else if (contentType?.includes('text/event-stream')) {
      data = { sse: true };
    } else {
      data = await response.text();
    }

    const success = options.expectedStatus 
      ? response.status === options.expectedStatus
      : response.ok;

    if (success) {
      results.passed++;
      log.success(`${name} - Status: ${response.status}`);
      return { success: true, data };
    } else {
      results.failed++;
      log.error(`${name} - Status: ${response.status}`);
      if (data) log.error(`  Response: ${JSON.stringify(data).substring(0, 100)}`);
      return { success: false, data, status: response.status };
    }
  } catch (error) {
    results.failed++;
    log.error(`${name} - Error: ${error.message}`);
    return { success: false, error: error.message };
  }
}

/**
 * Run all API tests
 */
async function runTests() {
  console.log('\n' + '='.repeat(60));
  log.info('Starting API Endpoint Validation');
  console.log('='.repeat(60) + '\n');

  // Test 1: Health Check (Homepage)
  log.info('Testing: Basic Connectivity');
  await testEndpoint('Homepage', '/');

  // Test 2: API Routes
  log.info('\nTesting: API Routes');
  
  // Products API
  await testEndpoint('Get Products', '/api/products');
  await testEndpoint('Search Products', '/api/products/search?q=machine');
  
  // Cart API (requires auth - expect 401)
  await testEndpoint('Get Cart (No Auth)', '/api/cart', { expectedStatus: 401 });
  
  // Orders API (requires auth - expect 401)
  await testEndpoint('Get Orders (No Auth)', '/api/orders', { expectedStatus: 401 });

  // Test 3: Sync Endpoints
  log.info('\nTesting: Sync Endpoints');
  await testEndpoint('Sync Endpoint (No Auth)', '/api/sync', { 
    method: 'POST',
    expectedStatus: 401 
  });

  // Test 4: Notifications
  log.info('\nTesting: Notification Endpoints');
  await testEndpoint('Register Push Token (No Auth)', '/api/notifications/register', {
    method: 'POST',
    expectedStatus: 401
  });

  // Test 5: SSE Streams (these require auth but we test connection)
  log.info('\nTesting: Server-Sent Events');
  log.warn('Note: SSE endpoints require authentication, testing availability only');
  
  // Test 6: Support Chat
  log.info('\nTesting: Support Chat');
  await testEndpoint('Support Chat (No Auth)', '/api/support/chat/test-ticket', {
    expectedStatus: 401
  });

  // Print Summary
  console.log('\n' + '='.repeat(60));
  log.info('Test Summary');
  console.log('='.repeat(60));
  console.log(`Total Tests: ${results.total}`);
  console.log(`${colors.green}Passed: ${results.passed}${colors.reset}`);
  console.log(`${colors.red}Failed: ${results.failed}${colors.reset}`);
  console.log(`${colors.yellow}Skipped: ${results.skipped}${colors.reset}`);
  
  const successRate = ((results.passed / results.total) * 100).toFixed(1);
  console.log(`\nSuccess Rate: ${successRate}%`);
  
  if (results.failed === 0) {
    log.success('\n🎉 All tests passed!');
  } else {
    log.warn(`\n⚠️  ${results.failed} test(s) failed. Review errors above.`);
  }
  
  console.log('='.repeat(60) + '\n');

  // Return exit code
  process.exit(results.failed > 0 ? 1 : 0);
}

// Run tests
runTests().catch(error => {
  log.error(`Fatal error: ${error.message}`);
  process.exit(1);
});
