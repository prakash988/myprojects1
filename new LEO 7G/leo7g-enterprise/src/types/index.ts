export type UserRole = 'CUSTOMER' | 'EMPLOYEE' | 'SUPPORT' | 'ADMIN' | 'CEO'

export interface User {
  id: string
  email: string
  name: string
  role: UserRole
  avatar?: string
  isActive: boolean
}

export interface Product {
  id: string
  name: string
  description: string
  sku: string
  mrp: number
  sellingPrice: number
  discount: number
  stock: number
  images: string[]
  brand?: string
  isActive: boolean
  isFeatured: boolean
}

export interface Lead {
  id: string
  name: string
  email?: string
  phone: string
  company?: string
  status: string
  source: string
  priority: string
  value?: number
}

export interface Order {
  id: string
  orderNumber: string
  total: number
  status: string
  createdAt: Date
}
