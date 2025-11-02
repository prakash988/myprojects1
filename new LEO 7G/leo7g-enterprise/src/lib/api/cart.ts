/**
 * Cart API Service Layer
 * All cart-related API calls
 */

export interface CartItem {
  id: string;
  quantity: number;
  product: {
    id: string;
    name: string;
    description?: string;
    price: number;
    images: string[];
    category: string;
    inStock: boolean;
    stockQuantity: number;
  };
}

export interface Cart {
  id: string;
  userId: string;
  items: CartItem[];
  createdAt: string;
  updatedAt: string;
}

export interface CartResponse {
  cart: Cart | null;
  items: CartItem[];
  total: number;
  itemCount: number;
}

export interface AddToCartData {
  productId: string;
  quantity?: number;
}

export interface UpdateCartItemData {
  itemId: string;
  quantity: number;
}

/**
 * Fetch user's cart
 */
export async function fetchCart(): Promise<CartResponse> {
  const response = await fetch('/api/cart');
  
  if (!response.ok) {
    if (response.status === 401) {
      throw new Error('Please log in to view your cart');
    }
    throw new Error('Failed to fetch cart');
  }

  return response.json();
}

/**
 * Add item to cart
 */
export async function addToCart(data: AddToCartData): Promise<{ message: string; cart: Cart }> {
  const response = await fetch('/api/cart', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to add item to cart');
  }

  return response.json();
}

/**
 * Update cart item quantity
 */
export async function updateCartItem(data: UpdateCartItemData): Promise<{ message: string }> {
  const response = await fetch('/api/cart', {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to update cart item');
  }

  return response.json();
}

/**
 * Remove item from cart
 */
export async function removeFromCart(itemId: string): Promise<{ message: string }> {
  const response = await fetch(`/api/cart?itemId=${itemId}`, {
    method: 'DELETE',
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.error || 'Failed to remove item from cart');
  }

  return response.json();
}

/**
 * Clear entire cart
 */
export async function clearCart(): Promise<{ message: string }> {
  const cartData = await fetchCart();
  
  if (!cartData.items.length) {
    return { message: 'Cart is already empty' };
  }

  // Remove all items one by one
  for (const item of cartData.items) {
    await removeFromCart(item.id);
  }

  return { message: 'Cart cleared successfully' };
}

/**
 * Get cart count for header display
 */
export async function getCartCount(): Promise<number> {
  try {
    const cartData = await fetchCart();
    return cartData.itemCount;
  } catch (error) {
    // Return 0 if user not logged in or error
    return 0;
  }
}

/**
 * Sync localStorage cart with API cart (for guest to authenticated user)
 */
export async function syncLocalStorageCart(): Promise<void> {
  const localCart = localStorage.getItem('cart');
  
  if (!localCart) return;

  try {
    const cartItems = JSON.parse(localCart);
    
    // Add each item to API cart
    for (const item of cartItems) {
      await addToCart({
        productId: item.productId,
        quantity: item.quantity,
      });
    }

    // Clear localStorage after sync
    localStorage.removeItem('cart');
  } catch (error) {
    console.error('Failed to sync localStorage cart:', error);
  }
}

/**
 * Calculate cart totals
 */
export function calculateCartTotals(items: CartItem[]): {
  subtotal: number;
  tax: number;
  shipping: number;
  total: number;
  itemCount: number;
} {
  const subtotal = items.reduce(
    (sum, item) => sum + item.product.price * item.quantity,
    0
  );

  const itemCount = items.reduce((sum, item) => sum + item.quantity, 0);

  // Calculate tax (18% GST)
  const tax = subtotal * 0.18;

  // Free shipping over ₹1000
  const shipping = subtotal > 1000 ? 0 : 100;

  const total = subtotal + tax + shipping;

  return {
    subtotal,
    tax,
    shipping,
    total,
    itemCount,
  };
}