// Placeholder image generator for missing product images
// This creates simple SVG placeholders to prevent 404 errors

const placeholderImages = [
  'brother-xm2701.jpg',
  'brother-pe770.jpg',
  'singer-4452.jpg',
  'usha-janome.jpg',
  'madeira-thread.jpg',
  'needles-pack.jpg',
  'singer-start-1304.jpg'
];

// Generate SVG placeholder for each missing image
placeholderImages.forEach(imageName => {
  const productName = imageName.replace('.jpg', '').replace(/-/g, ' ').toUpperCase();
  const svg = `<svg width="400" height="300" xmlns="http://www.w3.org/2000/svg">
    <rect width="400" height="300" fill="#f3f4f6"/>
    <rect x="20" y="20" width="360" height="260" fill="#e5e7eb" stroke="#d1d5db" stroke-width="2"/>
    <text x="200" y="140" font-family="Arial, sans-serif" font-size="16" font-weight="bold" text-anchor="middle" fill="#6b7280">
      ${productName}
    </text>
    <text x="200" y="160" font-family="Arial, sans-serif" font-size="12" text-anchor="middle" fill="#9ca3af">
      Product Image
    </text>
    <text x="200" y="180" font-family="Arial, sans-serif" font-size="12" text-anchor="middle" fill="#9ca3af">
      Coming Soon
    </text>
  </svg>`;
  
  console.log(`Generated placeholder for: ${imageName}`);
  console.log(svg);
});