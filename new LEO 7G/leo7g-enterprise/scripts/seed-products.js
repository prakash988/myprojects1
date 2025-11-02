const { PrismaClient } = require('@prisma/client');

const prisma = new PrismaClient();

const products = [
  {
    name: 'Brother XM2701 Lightweight Sewing Machine',
    description: 'Advanced computerized sewing machine with 27 built-in stitches perfect for beginners and experienced sewers alike. Features automatic needle threader, drop-in bobbin system, and free arm for circular sewing.',
    category: 'Sewing Machines',
    price: 15999,
    comparePrice: 18999,
    images: ['/images/brother-xm2701.svg', '/images/brother-xm2701.svg'],
    sku: 'BRO-XM2701',
    tags: ['sewing', 'brother', 'bestseller'],
    inStock: true,
    stockQuantity: 25,
    specifications: {
      'Stitch Width': 'Up to 7mm',
      'Stitch Length': 'Up to 6mm',
      'Buttonhole': '1-Step Auto',
      'Presser Feet': '8 Included',
      'Built-in Stitches': '27',
      'Warranty': '2 Years'
    },
    isActive: true,
  },
  {
    name: 'Singer Heavy Duty 4452 Sewing Machine',
    description: 'Heavy-duty sewing machine designed for tough fabrics and demanding projects. Features 60% stronger motor, heavy-duty metal frame, and stainless steel bedplate for durability.',
    category: 'Sewing Machines',
    price: 12999,
    comparePrice: 15999,
    images: ['/images/singer-4452.svg'],
    sku: 'SNG-4452',
    tags: ['sewing', 'singer', 'heavy-duty'],
    inStock: true,
    stockQuantity: 18,
    specifications: {
      'Speed': '1100 SPM',
      'Motor': '60% Stronger',
      'Frame': 'Heavy Duty Metal',
      'Stitch Types': '32',
      'Warranty': '3 Years'
    },
    isActive: true,
  },
  {
    name: 'Usha Janome Wonder Stitch Plus',
    description: 'Affordable and reliable sewing machine perfect for home use and small projects. Features automatic threading, 13 built-in stitches, free arm, and LED light for better visibility.',
    category: 'Sewing Machines',
    price: 8999,
    comparePrice: 11999,
    images: ['/images/usha-janome.svg'],
    sku: 'USH-WSP',
    tags: ['sewing', 'usha', 'affordable'],
    inStock: true,
    stockQuantity: 32,
    specifications: {
      'Stitches': '13 Built-in',
      'Buttonhole': 'Auto 4-Step',
      'Weight': '5.5 kg',
      'Warranty': '2 Years'
    },
    isActive: true,
  },
  {
    name: 'Brother PE770 Embroidery Machine',
    description: 'Professional embroidery machine with built-in designs and large embroidery area. Features 136 built-in designs, 6 fonts, USB connectivity, and large LCD touchscreen display.',
    category: 'Embroidery Machines',
    price: 89999,
    comparePrice: 99999,
    images: ['/images/brother-pe770.svg'],
    sku: 'BRO-PE770',
    tags: ['embroidery', 'brother', 'professional'],
    inStock: true,
    stockQuantity: 8,
    specifications: {
      'Embroidery Area': '5" x 7"',
      'Built-in Designs': '136',
      'Built-in Fonts': '6',
      'Memory': 'Yes',
      'USB': 'Yes',
      'Warranty': '3 Years'
    },
    isActive: true,
  },
  {
    name: 'LEO 7G Single Head Embroidery Machine',
    description: 'Professional-grade single head embroidery machine with 12 needles, computer-controlled operations, and automatic features for commercial use. ISI Certified and Made in India.',
    category: 'Embroidery Machines',
    price: 430000,
    comparePrice: 480000,
    images: [
      '/images/leo7g-embroidery-1.jpg',
      '/images/leo7g-embroidery-2.jpg',
      '/images/leo7g-embroidery-3.jpg',
      '/images/leo7g-embroidery-4.jpg'
    ],
    sku: 'LEO-7G-SH',
    tags: ['embroidery', 'leo7g', 'commercial', 'bestseller'],
    inStock: true,
    stockQuantity: 5,
    specifications: {
      'Number of Needles': '12',
      'Machine Type': 'Automatic',
      'Number of Heads': 'Single Head',
      'ISI Certified': 'Yes',
      'Country of Origin': 'Made in India',
      'Max Embroidery Area': '360mm x 680mm',
      'Max Speed': '1000 SPM',
      'Memory': '1.44MB',
      'Warranty': '2 Years'
    },
    isActive: true,
  },
  {
    name: 'Madeira Rayon Embroidery Thread Set',
    description: 'Premium quality rayon embroidery thread set with vibrant colors. Includes 40 spools with 200m each. Machine washable and colorfast for long-lasting results.',
    category: 'Threads',
    price: 2499,
    comparePrice: 2999,
    images: ['/images/madeira-thread.svg'],
    sku: 'MAD-RT40',
    tags: ['thread', 'madeira', 'embroidery'],
    inStock: true,
    stockQuantity: 45,
    specifications: {
      'Thread Count': '40 Spools',
      'Material': '100% Rayon',
      'Length': '200m per spool',
      'Colors': 'Assorted',
      'Warranty': '1 Year'
    },
    isActive: true,
  },
  {
    name: 'Universal Sewing Machine Needles Pack',
    description: 'Assorted pack of universal sewing machine needles for various fabric types. Premium quality Schmetz needles in assorted sizes suitable for all sewing projects.',
    category: 'Accessories',
    price: 199,
    comparePrice: 299,
    images: ['/images/needles-pack.svg'],
    sku: 'SCH-UNI25',
    tags: ['needles', 'schmetz', 'accessories'],
    inStock: true,
    stockQuantity: 150,
    specifications: {
      'Sizes': '70/10, 80/12, 90/14',
      'Type': 'Universal',
      'Quantity': '25 Needles',
      'Brand': 'Schmetz',
      'Warranty': '6 Months'
    },
    isActive: true,
  },
  {
    name: 'Bobbins Set - Universal Compatible',
    description: 'High-quality plastic bobbins compatible with most sewing machines. Pack of 25 bobbins in assorted colors for easy thread organization.',
    category: 'Accessories',
    price: 149,
    comparePrice: 199,
    images: ['/images/bobbins-set.svg'],
    sku: 'BOB-UNI25',
    tags: ['bobbins', 'accessories'],
    inStock: true,
    stockQuantity: 200,
    specifications: {
      'Material': 'Plastic',
      'Quantity': '25 Pieces',
      'Colors': 'Assorted',
      'Compatibility': 'Universal'
    },
    isActive: true,
  },
];

async function main() {
  console.log('🌱 Starting seed...');

  // Clear existing products
  console.log('🗑️  Clearing existing products...');
  await prisma.product.deleteMany({});

  // Create products
  console.log('📦 Creating products...');
  for (const product of products) {
    const created = await prisma.product.create({
      data: product,
    });
    console.log(`✅ Created product: ${created.name} (${created.id})`);
  }

  console.log('✨ Seed completed!');
  console.log(`📊 Total products created: ${products.length}`);
}

main()
  .catch((e) => {
    console.error('❌ Error seeding database:', e);
    process.exit(1);
  })
  .finally(async () => {
    await prisma.$disconnect();
  });
