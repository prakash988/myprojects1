'use client'

import { useState } from 'react'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Textarea } from '@/components/ui/textarea'
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from '@/components/ui/select'
import { Label } from '@/components/ui/label'
import { Switch } from '@/components/ui/switch'
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs'
import { Dialog, DialogContent, DialogDescription, DialogHeader, DialogTitle, DialogTrigger } from '@/components/ui/dialog'
import { Plus, Upload, Edit, Trash2, Package, Tag, BarChart3 } from 'lucide-react'

interface Product {
  id: string
  name: string
  sku: string
  category: string
  brand: string
  price: number
  mrp: number
  stock: number
  status: 'Active' | 'Inactive' | 'Out of Stock'
  description: string
  images: string[]
  features: string[]
  specifications: { [key: string]: string }
}

const mockProducts: Product[] = [
  {
    id: '1',
    name: 'Brother XM2701 Lightweight Sewing Machine',
    sku: 'BR-XM2701',
    category: 'Sewing Machines',
    brand: 'Brother',
    price: 15999,
    mrp: 18999,
    stock: 25,
    status: 'Active',
    description: 'Professional lightweight sewing machine with 27 built-in stitches',
    images: ['/images/brother-xm2701-1.jpg', '/images/brother-xm2701-2.jpg'],
    features: ['27 Built-in Stitches', 'Automatic Needle Threader', 'Drop-in Bobbin System'],
    specifications: {
      'Weight': '5.5 kg',
      'Dimensions': '42 x 20 x 32 cm',
      'Warranty': '2 years',
      'Needle Type': 'Universal',
    }
  },
  {
    id: '2',
    name: 'Singer Heavy Duty 4452',
    sku: 'SG-HD4452',
    category: 'Sewing Machines',
    brand: 'Singer',
    price: 12999,
    mrp: 15999,
    stock: 5,
    status: 'Active',
    description: 'Heavy duty sewing machine for professional use',
    images: ['/images/singer-4452-1.jpg'],
    features: ['Heavy Duty Metal Frame', '32 Built-in Stitches', 'High Speed Motor'],
    specifications: {
      'Weight': '7.2 kg',
      'Dimensions': '43 x 22 x 35 cm',
      'Warranty': '3 years',
      'Max Speed': '1100 SPM',
    }
  }
]

const categories = [
  'Sewing Machines',
  'Embroidery Machines',
  'Threads',
  'Needles',
  'Accessories',
  'Spare Parts'
]

const brands = [
  'Brother',
  'Singer',
  'Usha',
  'Janome',
  'Bernina',
  'Pfaff'
]

export function ProductManager() {
  const [products, setProducts] = useState<Product[]>(mockProducts)
  const [selectedProduct, setSelectedProduct] = useState<Product | null>(null)
  const [isAddProductOpen, setIsAddProductOpen] = useState(false)
  const [newProduct, setNewProduct] = useState<Partial<Product>>({
    name: '',
    sku: '',
    category: '',
    brand: '',
    price: 0,
    mrp: 0,
    stock: 0,
    status: 'Active',
    description: '',
    features: [],
    specifications: {}
  })

  const handleAddProduct = () => {
    const product: Product = {
      id: Date.now().toString(),
      name: newProduct.name || '',
      sku: newProduct.sku || '',
      category: newProduct.category || '',
      brand: newProduct.brand || '',
      price: newProduct.price || 0,
      mrp: newProduct.mrp || 0,
      stock: newProduct.stock || 0,
      status: newProduct.status || 'Active',
      description: newProduct.description || '',
      images: [],
      features: newProduct.features || [],
      specifications: newProduct.specifications || {}
    }
    
    setProducts([...products, product])
    setNewProduct({
      name: '',
      sku: '',
      category: '',
      brand: '',
      price: 0,
      mrp: 0,
      stock: 0,
      status: 'Active',
      description: '',
      features: [],
      specifications: {}
    })
    setIsAddProductOpen(false)
  }

  const handleDeleteProduct = (id: string) => {
    setProducts(products.filter(p => p.id !== id))
  }

  const handleUpdateStock = (id: string, newStock: number) => {
    setProducts(products.map(p => 
      p.id === id 
        ? { ...p, stock: newStock, status: newStock === 0 ? 'Out of Stock' : 'Active' }
        : p
    ))
  }

  return (
    <div className="space-y-6">
      {/* Product Stats */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-6">
        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Total Products</CardTitle>
            <Package className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{products.length}</div>
            <div className="text-xs text-muted-foreground">
              {products.filter(p => p.status === 'Active').length} active
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Low Stock</CardTitle>
            <BarChart3 className="h-4 w-4 text-orange-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{products.filter(p => p.stock <= 5 && p.stock > 0).length}</div>
            <div className="text-xs text-orange-600">
              Need restocking
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Out of Stock</CardTitle>
            <Package className="h-4 w-4 text-red-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{products.filter(p => p.stock === 0).length}</div>
            <div className="text-xs text-red-600">
              Immediate attention
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium">Categories</CardTitle>
            <Tag className="h-4 w-4 text-muted-foreground" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">{categories.length}</div>
            <div className="text-xs text-muted-foreground">
              Product categories
            </div>
          </CardContent>
        </Card>
      </div>

      {/* Product Management */}
      <Card>
        <CardHeader>
          <div className="flex justify-between items-center">
            <div>
              <CardTitle>Product Catalog</CardTitle>
              <CardDescription>Manage your product inventory and details</CardDescription>
            </div>
            <Dialog open={isAddProductOpen} onOpenChange={setIsAddProductOpen}>
              <DialogTrigger asChild>
                <Button>
                  <Plus className="mr-2 h-4 w-4" />
                  Add Product
                </Button>
              </DialogTrigger>
              <DialogContent className="max-w-2xl">
                <DialogHeader>
                  <DialogTitle>Add New Product</DialogTitle>
                  <DialogDescription>Enter the details for your new product</DialogDescription>
                </DialogHeader>
                <Tabs defaultValue="basic" className="w-full">
                  <TabsList className="grid w-full grid-cols-3">
                    <TabsTrigger value="basic">Basic Info</TabsTrigger>
                    <TabsTrigger value="details">Details</TabsTrigger>
                    <TabsTrigger value="images">Images</TabsTrigger>
                  </TabsList>
                  
                  <TabsContent value="basic" className="space-y-4">
                    <div className="grid grid-cols-2 gap-4">
                      <div>
                        <Label htmlFor="name">Product Name</Label>
                        <Input
                          id="name"
                          value={newProduct.name}
                          onChange={(e) => setNewProduct({...newProduct, name: e.target.value})}
                          placeholder="Enter product name"
                        />
                      </div>
                      <div>
                        <Label htmlFor="sku">SKU</Label>
                        <Input
                          id="sku"
                          value={newProduct.sku}
                          onChange={(e) => setNewProduct({...newProduct, sku: e.target.value})}
                          placeholder="Product SKU"
                        />
                      </div>
                    </div>
                    
                    <div className="grid grid-cols-2 gap-4">
                      <div>
                        <Label htmlFor="category">Category</Label>
                        <Select value={newProduct.category} onValueChange={(value) => setNewProduct({...newProduct, category: value})}>
                          <SelectTrigger>
                            <SelectValue placeholder="Select category" />
                          </SelectTrigger>
                          <SelectContent>
                            {categories.map((category) => (
                              <SelectItem key={category} value={category}>{category}</SelectItem>
                            ))}
                          </SelectContent>
                        </Select>
                      </div>
                      <div>
                        <Label htmlFor="brand">Brand</Label>
                        <Select value={newProduct.brand} onValueChange={(value) => setNewProduct({...newProduct, brand: value})}>
                          <SelectTrigger>
                            <SelectValue placeholder="Select brand" />
                          </SelectTrigger>
                          <SelectContent>
                            {brands.map((brand) => (
                              <SelectItem key={brand} value={brand}>{brand}</SelectItem>
                            ))}
                          </SelectContent>
                        </Select>
                      </div>
                    </div>
                    
                    <div className="grid grid-cols-3 gap-4">
                      <div>
                        <Label htmlFor="price">Selling Price (₹)</Label>
                        <Input
                          id="price"
                          type="number"
                          value={newProduct.price}
                          onChange={(e) => setNewProduct({...newProduct, price: Number(e.target.value)})}
                          placeholder="0"
                        />
                      </div>
                      <div>
                        <Label htmlFor="mrp">MRP (₹)</Label>
                        <Input
                          id="mrp"
                          type="number"
                          value={newProduct.mrp}
                          onChange={(e) => setNewProduct({...newProduct, mrp: Number(e.target.value)})}
                          placeholder="0"
                        />
                      </div>
                      <div>
                        <Label htmlFor="stock">Stock Quantity</Label>
                        <Input
                          id="stock"
                          type="number"
                          value={newProduct.stock}
                          onChange={(e) => setNewProduct({...newProduct, stock: Number(e.target.value)})}
                          placeholder="0"
                        />
                      </div>
                    </div>
                  </TabsContent>
                  
                  <TabsContent value="details" className="space-y-4">
                    <div>
                      <Label htmlFor="description">Product Description</Label>
                      <Textarea
                        id="description"
                        value={newProduct.description}
                        onChange={(e) => setNewProduct({...newProduct, description: e.target.value})}
                        placeholder="Detailed product description"
                        rows={4}
                      />
                    </div>
                    
                    <div>
                      <Label>Product Status</Label>
                      <div className="flex items-center space-x-2 mt-2">
                        <Switch
                          checked={newProduct.status === 'Active'}
                          onCheckedChange={(checked) => setNewProduct({...newProduct, status: checked ? 'Active' : 'Inactive'})}
                        />
                        <Label>Active Product</Label>
                      </div>
                    </div>
                  </TabsContent>
                  
                  <TabsContent value="images" className="space-y-4">
                    <div className="border-2 border-dashed border-gray-300 rounded-lg p-6 text-center">
                      <Upload className="mx-auto h-12 w-12 text-gray-400" />
                      <div className="mt-4">
                        <Button variant="outline">
                          <Upload className="mr-2 h-4 w-4" />
                          Upload Images
                        </Button>
                      </div>
                      <p className="mt-2 text-sm text-gray-500">
                        Upload product images (JPG, PNG up to 5MB each)
                      </p>
                    </div>
                  </TabsContent>
                </Tabs>
                
                <div className="flex justify-end space-x-2 mt-6">
                  <Button variant="outline" onClick={() => setIsAddProductOpen(false)}>
                    Cancel
                  </Button>
                  <Button onClick={handleAddProduct}>
                    Add Product
                  </Button>
                </div>
              </DialogContent>
            </Dialog>
          </div>
        </CardHeader>
        <CardContent>
          <div className="space-y-4">
            {products.map((product) => (
              <div key={product.id} className="flex items-center justify-between p-4 border rounded-lg">
                <div className="flex-1">
                  <div className="flex items-center space-x-4">
                    <div className="w-16 h-16 bg-gray-200 rounded-md flex items-center justify-center">
                      <Package className="h-6 w-6 text-gray-400" />
                    </div>
                    <div className="flex-1">
                      <h3 className="font-semibold">{product.name}</h3>
                      <div className="flex items-center space-x-4 text-sm text-muted-foreground">
                        <span>SKU: {product.sku}</span>
                        <span>•</span>
                        <span>{product.category}</span>
                        <span>•</span>
                        <span>{product.brand}</span>
                      </div>
                      <div className="flex items-center space-x-4 mt-1">
                        <span className="text-lg font-bold">₹{product.price.toLocaleString()}</span>
                        {product.mrp > product.price && (
                          <span className="text-sm text-muted-foreground line-through">
                            ₹{product.mrp.toLocaleString()}
                          </span>
                        )}
                        <Badge variant={
                          product.status === 'Active' ? 'default' :
                          product.status === 'Out of Stock' ? 'destructive' : 'secondary'
                        }>
                          {product.status}
                        </Badge>
                      </div>
                    </div>
                  </div>
                </div>
                <div className="flex items-center space-x-4">
                  <div className="text-center">
                    <div className="text-sm font-medium">Stock</div>
                    <div className={`text-lg font-bold ${
                      product.stock === 0 ? 'text-red-600' :
                      product.stock <= 5 ? 'text-orange-600' : 'text-green-600'
                    }`}>
                      {product.stock}
                    </div>
                  </div>
                  <div className="flex flex-col space-y-2">
                    <Button size="sm" variant="outline">
                      <Edit className="mr-1 h-3 w-3" />
                      Edit
                    </Button>
                    <Button 
                      size="sm" 
                      variant="outline"
                      onClick={() => handleDeleteProduct(product.id)}
                    >
                      <Trash2 className="mr-1 h-3 w-3" />
                      Delete
                    </Button>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </CardContent>
      </Card>
    </div>
  )
}