export type RootStackParamList = {
  Login: undefined;
  Main: undefined;
  Search: { initialQuery?: string } | undefined;
};

export type MainTabParamList = {
  Dashboard: undefined;
  Shop: undefined;
  Orders: undefined;
  Cart: undefined;
  Support: undefined;
  Profile: undefined;
};

export type User = {
  id: string;
  name: string;
  email: string;
  role: 'CEO' | 'ADMIN' | 'EMPLOYEE' | 'SUPPORT' | 'CUSTOMER';
  company?: string;
  phone?: string;
  avatar?: string;
};

export type Product = {
  id: string;
  name: string;
  sku: string;
  category: string;
  brand: string;
  price: number;
  mrp: number;
  discount?: number;
  rating: number;
  reviews: number;
  image?: string;
  images?: string[];
  inStock: boolean;
  stock: number;
  description: string;
  features: string[];
  specifications: { [key: string]: string };
};

export type CartItem = {
  id: string;
  product: Product;
  quantity: number;
  selectedPrice: number;
  addedAt: string;
};

export type Order = {
  id: string;
  items: CartItem[];
  customer: User;
  status: 'Pending' | 'Processing' | 'Shipped' | 'Delivered' | 'Cancelled';
  paymentStatus: 'Pending' | 'Paid' | 'Failed' | 'Refunded';
  total: number;
  subtotal: number;
  tax: number;
  shipping: number;
  discount: number;
  createdAt: string;
  updatedAt: string;
  trackingId?: string;
  estimatedDelivery?: string;
  shippingAddress: string;
  billingAddress: string;
};

export type SupportTicket = {
  id: string;
  title: string;
  description: string;
  status: 'Open' | 'In Progress' | 'Resolved' | 'Closed';
  priority: 'Low' | 'Medium' | 'High' | 'Critical';
  customer: User;
  assignedTo?: string;
  createdAt: string;
  updatedAt: string;
  messages: {
    id: string;
    content: string;
    sender: User;
    timestamp: string;
  }[];
};