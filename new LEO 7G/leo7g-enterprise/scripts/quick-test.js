/**
 * Quick API test using native fetch
 */

const BASE_URL = 'http://localhost:3000';

async function quickTest() {
  console.log('\n🔍 LEO 7G - Quick API Test\n');
  console.log('========================================\n');
  
  const tests = [
    { name: 'Homepage', url: '/' },
    { name: 'Products API', url: '/api/products' },
    { name: 'Cart API', url: '/api/cart' },
    { name: 'Shop Page', url: '/shop' },
    { name: 'Dashboard', url: '/dashboard' }
  ];

  let passed = 0;
  let failed = 0;

  for (const test of tests) {
    try {
      const response = await fetch(`${BASE_URL}${test.url}`);
      if (response.ok || response.status === 401 || response.status === 302) {
        console.log(`\x1b[32m✓ ${test.name} (${response.status})\x1b[0m`);
        passed++;
      } else {
        console.log(`\x1b[31m✗ ${test.name} (${response.status})\x1b[0m`);
        failed++;
      }
    } catch (error) {
      console.log(`\x1b[31m✗ ${test.name} (${error.message})\x1b[0m`);
      failed++;
    }
  }

  console.log('\n========================================');
  console.log(`\nPassed: ${passed}  Failed: ${failed}\n`);
  
  process.exit(failed > 0 ? 1 : 0);
}

// Wait then test
setTimeout(() => {
  quickTest().catch(console.error);
}, 1000);
