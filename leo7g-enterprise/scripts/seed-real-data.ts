import { PrismaClient } from '@prisma/client';

const prisma = new PrismaClient();

// Real product data extracted from leo7g.com
const realProductData = [
  // SEWING MACHINES
  {
    name: "Usha Sewing Machine",
    description: "Foot operated sewing machine made in India with mild steel body",
    price: 5400,
    images: ["/images/usha-sewing-machine.jpg"],
    category: "Sewing Machine",
    brand: "Usha",
    specifications: {
      "Machine Type": "Foot Operated",
      "Country of Origin": "Made in India",
      "Body Material": "Mild Steel"
    },
    inStock: true,
    featured: true
  },
  {
    name: "Brother Gs2700 Sewing Machine",
    description: "Motor operated mechanical sewing machine with GS2700 model",
    price: 8132,
    images: ["/images/brother-gs2700.jpg"],
    category: "Sewing Machine",
    brand: "Brother",
    specifications: {
      "Machine Type": "Motor Operated",
      "Model No.": "GS2700",
      "Type of Machine": "Mechanical Sewing Machine"
    },
    inStock: true,
    featured: false
  },
  {
    name: "Brother LX27NT Traditional Home Sewing Machine",
    description: "Motor operated mechanical home sewing machine",
    price: 7918,
    images: ["/images/brother-lx27nt.jpg"],
    category: "Sewing Machine",
    brand: "Brother",
    specifications: {
      "Machine Type": "Motor Operated",
      "Model No.": "LX27NT",
      "Type of Machine": "Mechanical Sewing Machine"
    },
    inStock: true,
    featured: false
  },
  {
    name: "Brother GS3700 Mechanical Sewing Machine",
    description: "Motor operated mechanical sewing machine GS3700 model",
    price: 8560,
    images: ["/images/brother-gs3700.jpg"],
    category: "Sewing Machine",
    brand: "Brother",
    specifications: {
      "Model No.": "GS3700",
      "Machine Type": "Motor Operated",
      "Type of Machine": "Mechanical Sewing Machine"
    },
    inStock: true,
    featured: false
  },
  {
    name: "Brother Innovis BP3600",
    description: "Motor operated advanced sewing machine with 9mm maximum stitch length",
    price: 220000,
    images: ["/images/brother-bp3600.jpg"],
    category: "Sewing Machine",
    brand: "Brother",
    specifications: {
      "Machine Type": "Motor Operated",
      "Maximum Stitch Length": "9mm",
      "Power Consumption": "100 W"
    },
    inStock: true,
    featured: true
  },

  // EMBROIDERY MACHINES
  {
    name: "Brother PR 1050X Single Head Embroidery Machine",
    description: "Professional single head embroidery machine with 12 needles",
    price: 350000,
    images: ["/images/brother-pr1050x.jpg"],
    category: "Embroidery Machine",
    brand: "Brother",
    specifications: {
      "Number Of Needles": "12 Needles",
      "Machine Type": "Automatic",
      "Brand": "Brother"
    },
    inStock: true,
    featured: true
  },
  {
    name: "Ananya Ft1201 600mm Single Head Embroidery Machine",
    description: "Single head embroidery machine with 12 needles and 220-318V voltage",
    price: 280000,
    images: ["/images/ananya-ft1201-600mm.jpg"],
    category: "Embroidery Machine",
    brand: "Ananya",
    specifications: {
      "Number of Needles": "12",
      "Voltage": "220-318 V",
      "Automation Grade": "Automatic"
    },
    inStock: true,
    featured: true
  },
  {
    name: "Fortever Embroidery Machine",
    description: "High-speed sequin embroidery machine with 1000 spm max speed",
    price: 40000,
    images: ["/images/fortever-embroidery.jpg"],
    category: "Embroidery Machine",
    brand: "Fortever",
    specifications: {
      "Max Speed For Flat Stitch": "1000 spm",
      "Machine Type": "Automatic",
      "Types Of Embroidery Machine": "Sequin Machine"
    },
    inStock: true,
    featured: false
  },
  {
    name: "ANANYA Cap Embroidery Machine",
    description: "Specialized cap embroidery machine for automated cap embroidery work",
    price: 450000,
    images: ["/images/ananya-cap-embroidery.jpg"],
    category: "Embroidery Machine",
    brand: "ANANYA",
    specifications: {
      "Brand": "ANANYA",
      "Machine Type": "Automatic",
      "Model Name/Number": "ANANYA CAP EMBROIDERY MACHINE"
    },
    inStock: true,
    featured: true
  },
  {
    name: "Multi Head Embroidery Machine",
    description: "Professional multi-head embroidery machine with 12 needles per head",
    price: 400000,
    images: ["/images/multi-head-embroidery.jpg"],
    category: "Embroidery Machine",
    brand: "ANANYA",
    specifications: {
      "Number Of Needles": "12 needles",
      "Machine Type": "Automatic",
      "Brand": "ANANYA"
    },
    inStock: true,
    featured: true
  },

  // SINGER SEWING MACHINES
  {
    name: "Singer FM 6180 Brilliance Zig Zag Sewing Machines",
    description: "Automatic zig zag sewing machine with single needle",
    price: 37000,
    images: ["/images/singer-fm6180.jpg"],
    category: "Singer Sewing Machine",
    brand: "Singer",
    specifications: {
      "Brand": "Singer",
      "Machine Type": "Automatic",
      "Number Of Needles": "1"
    },
    inStock: true,
    featured: false
  },
  {
    name: "Singer Multipurpose Zig Zag Sewing Machines",
    description: "Manual multipurpose zig zag sewing machine with high speed",
    price: 10100,
    images: ["/images/singer-multipurpose.jpg"],
    category: "Singer Sewing Machine",
    brand: "Singer",
    specifications: {
      "Machine Condition": "New Only",
      "Machine Type": "Manual",
      "Max Sewing Speed": "2000-3000 (stitch/min)"
    },
    inStock: true,
    featured: false
  },
  {
    name: "Singer FM 1306 Start Motorised Zig Zag Sewing Machines",
    description: "Automatic motorised zig zag sewing machine for thick thread applications",
    price: 7995,
    images: ["/images/singer-fm1306.jpg"],
    category: "Singer Sewing Machine",
    brand: "Singer",
    specifications: {
      "Machine Type": "Automatic",
      "Max Sewing Speed": "4000-5000 (stitch/min)",
      "Usage/Application": "Thick Thread"
    },
    inStock: true,
    featured: false
  },

  // COMPUTERIZED EMBROIDERY MACHINES
  {
    name: "Brother JA1400 Home Sewing Machine",
    description: "Computerized and embroidery sewing machine for home use",
    price: 25000,
    images: ["/images/brother-ja1400.jpg"],
    category: "Computerized Embroidery Machine",
    brand: "Brother",
    specifications: {
      "Model No.": "Ja1400",
      "Machine Type": "Motor Operated",
      "Type of Machine": "Computerised and Embroidery Sewing Machine"
    },
    inStock: true,
    featured: false
  },
  {
    name: "Brother INNOV-IS V5 Computer Embroidery Machine",
    description: "Automatic computer embroidery machine with sequin capability",
    price: 220000,
    images: ["/images/brother-v5.jpg"],
    category: "Computerized Embroidery Machine",
    brand: "Brother",
    specifications: {
      "Machine Type": "Automatic",
      "Brand": "Brother",
      "Types Of Embroidery Machine": "Sequin Machine"
    },
    inStock: true,
    featured: true
  },

  // FORTEVER EMBROIDERY MACHINES
  {
    name: "FORTEVER FT1201 500X1200 SINGLE HEAD EMBROIDERY MACHINE",
    description: "Professional single head embroidery machine with 500x1200mm work area",
    price: 505000,
    images: ["/images/fortever-ft1201-500x1200.jpg"],
    category: "FORTEVER EMBROIDERY MACHINE",
    brand: "FORTEVER",
    specifications: {
      "Brand": "FORTEVER",
      "Machine Type": "Automatic",
      "Model Name/Number": "FT1201 500X1200"
    },
    inStock: true,
    featured: true
  },
  {
    name: "Fortever New Chenille & Chain Stitches Model",
    description: "Advanced chenille and chain stitches embroidery machine",
    price: 885000,
    images: ["/images/fortever-chenille.jpg"],
    category: "FORTEVER EMBROIDERY MACHINE",
    brand: "FORTEVER",
    specifications: {
      "Brand": "FORTEVER",
      "Machine Type": "Automatic",
      "Model Name/Number": "FT-1201+1CT (560*1200MM)"
    },
    inStock: true,
    featured: true
  },

  // DOUBLE HEAD EMBROIDERY MACHINES
  {
    name: "LEO 7G Double Head Embroidery Machine",
    description: "Professional double head embroidery machine with 12 needles per head",
    price: 480000,
    images: ["/images/leo7g-double-head.jpg"],
    category: "Double Head Embroidery Machine",
    brand: "LEO 7G",
    specifications: {
      "Number of Needles": "12",
      "Machine Type": "Automatic",
      "No. Of Heads": "Double Head"
    },
    inStock: true,
    featured: true
  },
  {
    name: "Ricoma Double Head Embroidery Machine",
    description: "Professional Ricoma double head embroidery machine with 15 needles",
    price: 520000,
    images: ["/images/ricoma-double-head.jpg"],
    category: "Double Head Embroidery Machine",
    brand: "RICOMA",
    specifications: {
      "Number Of Needles": "15 NEEDLES",
      "Machine Type": "Automatic",
      "Brand": "RICOMA"
    },
    inStock: true,
    featured: true
  },

  // EMBROIDERY THREADS
  {
    name: "Jerry Metal Embroidery Thread",
    description: "High-quality metal embroidery thread for embroidery machines",
    price: 120,
    images: ["/images/jerry-metal-thread.jpg"],
    category: "Embroidery Thread",
    brand: "Jerry",
    specifications: {
      "Material": "Zari",
      "Usage/Application": "Embroidery Machine",
      "Brand": "Jerry"
    },
    inStock: true,
    featured: false
  },
  {
    name: "Jolly Embroidery Thread",
    description: "Multicolor silk embroidery thread for embroidery work",
    price: 480,
    images: ["/images/jolly-thread.jpg"],
    category: "Embroidery Thread",
    brand: "Jolly",
    specifications: {
      "Material": "Silk",
      "Usage/Application": "Embroidary Work",
      "Color": "Multicolor"
    },
    inStock: true,
    featured: false
  }
];

// Categories for the products
const categories = [
  { name: "Sewing Machine", description: "Traditional and modern sewing machines for all needs" },
  { name: "Embroidery Machine", description: "Professional embroidery machines for commercial use" },
  { name: "Singer Sewing Machine", description: "Premium Singer brand sewing machines" },
  { name: "Computerized Embroidery Machine", description: "Computer-controlled embroidery machines" },
  { name: "FORTEVER EMBROIDERY MACHINE", description: "High-end Fortever embroidery machines" },
  { name: "Double Head Embroidery Machine", description: "Dual-head embroidery machines for productivity" },
  { name: "Embroidery Thread", description: "Quality threads for all embroidery needs" },
];

async function seedDatabase() {
  console.log('🌱 Starting database seeding with real product data from leo7g.com...');

  try {
    // Clear existing data
    console.log('🧹 Clearing existing data...');
    await prisma.product.deleteMany();
    await prisma.category.deleteMany();

    // Create categories
    console.log('📁 Creating categories...');
    const createdCategories = await Promise.all(
      categories.map(category =>
        prisma.category.create({
          data: category
        })
      )
    );
    console.log(`✅ Created ${createdCategories.length} categories`);

    // Create products
    console.log('📦 Creating products...');
    const createdProducts = [];
    
    for (const productData of realProductData) {
      // Find matching category
      const category = createdCategories.find(cat => cat.name === productData.category);
      
      if (!category) {
        console.warn(`⚠️ Category not found for product: ${productData.name}`);
        continue;
      }

      const product = await prisma.product.create({
        data: {
          name: productData.name,
          description: productData.description,
          price: productData.price,
          images: productData.images,
          categoryId: category.id,
          brand: productData.brand,
          specifications: productData.specifications,
          inStock: productData.inStock,
          featured: productData.featured,
          stockQuantity: Math.floor(Math.random() * 50) + 10, // Random stock between 10-60
          rating: parseFloat((4.0 + Math.random() * 1.0).toFixed(1)), // Random rating 4.0-5.0
          reviewCount: Math.floor(Math.random() * 100) + 5, // Random reviews 5-105
        }
      });
      
      createdProducts.push(product);
    }

    console.log(`✅ Created ${createdProducts.length} products`);

    // Create some sample orders and leads for testing
    console.log('📋 Creating sample orders and leads...');
    
    // Sample customer user
    const sampleUser = await prisma.user.create({
      data: {
        name: "Sample Customer",
        email: "customer@example.com",
        role: "CUSTOMER",
        phone: "+91 9876543210",
        address: "Sample Address, Hyderabad, Telangana"
      }
    });

    // Sample orders
    const sampleOrders = await Promise.all([
      prisma.order.create({
        data: {
          userId: sampleUser.id,
          totalAmount: 15000,
          status: "DELIVERED",
          shippingAddress: "123 Main St, Hyderabad, Telangana",
          items: [
            {
              productId: createdProducts[0].id,
              quantity: 1,
              price: createdProducts[0].price
            }
          ]
        }
      }),
      prisma.order.create({
        data: {
          userId: sampleUser.id,
          totalAmount: 450000,
          status: "PROCESSING",
          shippingAddress: "456 Business Ave, Mumbai, Maharashtra",
          items: [
            {
              productId: createdProducts.find(p => p.name.includes('ANANYA Cap'))?.id || createdProducts[0].id,
              quantity: 1,
              price: 450000
            }
          ]
        }
      })
    ]);

    // Sample leads
    const sampleLeads = await Promise.all([
      prisma.lead.create({
        data: {
          name: "Rajesh Textiles",
          email: "rajesh@textiles.com",
          phone: "+91 9876543211",
          company: "Rajesh Textiles Pvt Ltd",
          requirement: "Looking for bulk embroidery machines for garment manufacturing",
          source: "INDIAMART",
          status: "NEW",
          priority: "HIGH"
        }
      }),
      prisma.lead.create({
        data: {
          name: "Priya Fashion House",
          email: "priya@fashionhouse.com",
          phone: "+91 9876543212",
          company: "Priya Fashion House",
          requirement: "Need computerized embroidery machine for custom designs",
          source: "WEBSITE",
          status: "CONTACTED",
          priority: "MEDIUM"
        }
      })
    ]);

    console.log(`✅ Created ${sampleOrders.length} sample orders`);
    console.log(`✅ Created ${sampleLeads.length} sample leads`);

    console.log('\n🎉 Database seeding completed successfully!');
    console.log('\n📊 Summary:');
    console.log(`   Categories: ${createdCategories.length}`);
    console.log(`   Products: ${createdProducts.length}`);
    console.log(`   Sample Orders: ${sampleOrders.length}`);
    console.log(`   Sample Leads: ${sampleLeads.length}`);
    console.log('\n🚀 Your LEO7G Enterprise system is now loaded with real product data!');

  } catch (error) {
    console.error('❌ Error seeding database:', error);
    throw error;
  } finally {
    await prisma.$disconnect();
  }
}

// Run the seeding function
if (require.main === module) {
  seedDatabase()
    .catch((error) => {
      console.error('❌ Seeding failed:', error);
      process.exit(1);
    });
}

export default seedDatabase;