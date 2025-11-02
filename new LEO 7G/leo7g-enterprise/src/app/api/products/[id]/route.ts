import { NextRequest, NextResponse } from 'next/server';
import { prisma } from '@/lib/prisma';

// Mock products data for when database is not available  
const mockProducts = [
  {
    id: '1',
    name: 'Brother XM2701 Lightweight Sewing Machine',
    sku: 'BRO-XM2701',
    category: 'Sewing Machines',
    price: 15999,
    comparePrice: 18999,
    images: ['/images/brother-xm2701.svg'],
    tags: ['sewing', 'beginner', 'brother'],
    inStock: true,
    stockQuantity: 25,
    description: 'Advanced computerized sewing machine with 27 built-in stitches perfect for beginners and experienced sewers alike.',
    specifications: {
      'Stitch Width': 'Up to 7mm',
      'Stitch Length': 'Up to 6mm',
      'Buttonhole': '1-Step Auto',
      'Presser Feet': '8 Included'
    },
    isActive: true,
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString()
  },
  {
    id: '2',
    name: 'Singer Heavy Duty 4452 Sewing Machine',
    sku: 'SNG-4452',
    category: 'Sewing Machines',
    price: 12999,
    comparePrice: 15999,
    images: ['/images/singer-4452.svg'],
    tags: ['sewing', 'heavy-duty', 'singer'],
    inStock: true,
    stockQuantity: 18,
    description: 'Heavy-duty sewing machine designed for tough fabrics and demanding projects.',
    specifications: {
      'Speed': '1100 SPM',
      'Motor': '60% Stronger',
      'Frame': 'Heavy Duty Metal',
      'Stitch Types': '32'
    },
    isActive: true,
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString()
  },
  {
    id: '3',
    name: 'Usha Janome Wonder Stitch Plus',
    sku: 'USH-WSP',
    category: 'Sewing Machines',
    price: 8999,
    comparePrice: 11999,
    images: ['/images/usha-janome.svg'],
    tags: ['sewing', 'affordable', 'usha'],
    inStock: true,
    stockQuantity: 32,
    description: 'Affordable and reliable sewing machine perfect for home use and small projects.',
    specifications: {
      'Stitches': '13 Built-in',
      'Buttonhole': 'Auto 4-Step',
      'Weight': '5.5 kg',
      'Warranty': '2 Years'
    },
    isActive: true,
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString()
  },
  {
    id: '4',
    name: 'Brother PE770 Embroidery Machine',
    sku: 'BRO-PE770',
    category: 'Embroidery Machines',
    price: 89999,
    comparePrice: 99999,
    images: ['/images/brother-pe770.svg'],
    tags: ['embroidery', 'professional', 'brother'],
    inStock: true,
    stockQuantity: 8,
    description: 'Professional embroidery machine with built-in designs and large embroidery area.',
    specifications: {
      'Embroidery Area': '5" x 7"',
      'Built-in Designs': '136',
      'Built-in Fonts': '6',
      'Memory': 'Yes'
    },
    isActive: true,
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString()
  },
  {
    id: '5',
    name: 'LEO 7G Single Head Embroidery Machine',
    sku: 'LEO-7G-SH',
    category: 'Embroidery Machines',
    price: 430000,
    comparePrice: 480000,
    images: ['/images/leo7g-embroidery-1.jpg', '/images/leo7g-embroidery-2.jpg'],
    tags: ['embroidery', 'commercial', 'professional'],
    inStock: true,
    stockQuantity: 5,
    description: 'Professional-grade single head embroidery machine with 12 needles, computer-controlled operations, and automatic features for commercial use.',
    specifications: {
      'Number of Needles': '12',
      'Machine Type': 'Automatic',
      'Number of Heads': 'Single Head',
      'ISI Certified': 'Yes',
      'Max Embroidery Area': '360mm x 680mm',
      'Max Speed': '1000 SPM'
    },
    isActive: true,
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString()
  },
  {
    id: '6',
    name: 'Madeira Rayon Embroidery Thread Set',
    sku: 'MAD-RT40',
    category: 'Threads',
    price: 2499,
    comparePrice: 2999,
    images: ['/images/madeira-thread.svg'],
    tags: ['thread', 'embroidery', 'colorful'],
    inStock: true,
    stockQuantity: 45,
    description: 'Premium quality rayon embroidery thread set with vibrant colors.',
    specifications: {
      'Thread Count': '40 Spools',
      'Material': '100% Rayon',
      'Length': '200m per spool',
      'Colors': 'Assorted'
    },
    isActive: true,
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString()
  },
  {
    id: '7',
    name: 'Universal Sewing Machine Needles Pack',
    sku: 'SCH-UNI25',
    category: 'Accessories',
    price: 199,
    comparePrice: 299,
    images: ['/images/needles-pack.svg'],
    tags: ['needles', 'accessories', 'essential'],
    inStock: true,
    stockQuantity: 150,
    description: 'Assorted pack of universal sewing machine needles for various fabric types.',
    specifications: {
      'Sizes': '70/10, 80/12, 90/14',
      'Type': 'Universal',
      'Quantity': '25 Needles',
      'Brand': 'Schmetz'
    },
    isActive: true,
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString()
  },
  {
    id: '8',
    name: 'Bobbins Set',
    sku: 'BOB-SET50',
    category: 'Accessories',
    price: 149,
    comparePrice: 199,
    images: ['/images/bobbins-set.svg'],
    tags: ['bobbins', 'accessories', 'essential'],
    inStock: true,
    stockQuantity: 200,
    description: 'Set of 50 high-quality bobbins compatible with most sewing machines.',
    specifications: {
      'Quantity': '50 Pieces',
      'Material': 'Plastic',
      'Color': 'Transparent',
      'Compatibility': 'Universal'
    },
    isActive: true,
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString()
  }
];

export async function GET(
  request: NextRequest,
  { params }: { params: Promise<{ id: string }> }
) {
  try {
    const { id } = await params;
    const product = await prisma.product.findUnique({
      where: { id },
    });

    if (product) {
      return NextResponse.json({ product });
    }

    // Fallback to mock data if database returns nothing
    const mockProduct = mockProducts.find(p => p.id === id);
    
    if (mockProduct) {
      return NextResponse.json({ product: mockProduct });
    }

    return NextResponse.json(
      { error: 'Product not found' },
      { status: 404 }
    );
  } catch (error: any) {
    console.error('Product fetch error:', error);
    
    // If database error, try mock data
    const { id } = await params;
    const mockProduct = mockProducts.find(p => p.id === id);
    
    if (mockProduct) {
      console.log('Using mock data due to database error');
      return NextResponse.json({ product: mockProduct });
    }
    
    return NextResponse.json(
      { error: 'Product not found' },
      { status: 404 }
    );
  }
}

export async function PUT(
  request: NextRequest,
  { params }: { params: { id: string } }
) {
  try {
    const body = await request.json();
    const {
      name,
      description,
      price,
      images,
      category,
      stock,
      specifications,
    } = body;

    const product = await prisma.product.update({
      where: { id: params.id },
      data: {
        ...(name && { name }),
        ...(description !== undefined && { description }),
        ...(price && { price: parseFloat(price) }),
        ...(images && { images }),
        ...(category && { category }),
        ...(stock !== undefined && { stock }),
        ...(specifications && { specifications }),
      },
    });

    return NextResponse.json({
      message: 'Product updated successfully',
      product,
    });
  } catch (error: any) {
    console.error('Product update error:', error);
    return NextResponse.json(
      { error: error.message || 'Failed to update product' },
      { status: 500 }
    );
  }
}

export async function DELETE(
  request: NextRequest,
  { params }: { params: { id: string } }
) {
  try {
    await prisma.product.delete({
      where: { id: params.id },
    });

    return NextResponse.json({
      message: 'Product deleted successfully',
    });
  } catch (error: any) {
    console.error('Product deletion error:', error);
    return NextResponse.json(
      { error: error.message || 'Failed to delete product' },
      { status: 500 }
    );
  }
}
