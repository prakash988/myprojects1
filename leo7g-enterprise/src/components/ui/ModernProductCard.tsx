"use client";

import React, { useState } from 'react';
import Image from 'next/image';
import Link from 'next/link';
import { 
  Heart, 
  ShoppingCart, 
  Star, 
  Eye, 
  Share2, 
  Truck,
  Shield,
  RotateCcw,
  Badge as BadgeIcon,
  Zap
} from 'lucide-react';
import { Button } from "@/components/ui/button";
import { Badge } from "@/components/ui/badge";
import { Card, CardContent } from "@/components/ui/card";
import { Tooltip, TooltipContent, TooltipProvider, TooltipTrigger } from "@/components/ui/tooltip";
import { designTokens } from '@/lib/design-tokens';

interface Product {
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
  isBestseller?: boolean;
  isNew?: boolean;
  freeShipping?: boolean;
  warranty?: string;
}

interface ModernProductCardProps {
  product: Product;
  onAddToCart?: (product: Product) => void;
  onAddToWishlist?: (product: Product) => void;
  onQuickView?: (product: Product) => void;
  isInWishlist?: boolean;
  isInCart?: boolean;
  variant?: 'grid' | 'list';
  className?: string;
}

const ModernProductCard: React.FC<ModernProductCardProps> = ({
  product,
  onAddToCart,
  onAddToWishlist,
  onQuickView,
  isInWishlist = false,
  isInCart = false,
  variant = 'grid',
  className = ''
}) => {
  const [imageLoading, setImageLoading] = useState(true);
  const [imageError, setImageError] = useState(false);

  const discountPercentage = product.discount || 
    (product.mrp > product.price ? Math.round(((product.mrp - product.price) / product.mrp) * 100) : 0);

  const savings = product.mrp - product.price;

  const renderStars = (rating: number) => {
    return Array.from({ length: 5 }, (_, i) => (
      <Star
        key={i}
        className={`h-4 w-4 ${i < Math.floor(rating) 
          ? 'text-yellow-400 fill-current' 
          : 'text-gray-300'
        }`}
      />
    ));
  };

  const formatPrice = (price: number) => {
    return new Intl.NumberFormat('en-IN', {
      style: 'currency',
      currency: 'INR',
      maximumFractionDigits: 0,
    }).format(price);
  };

  const ProductImage = () => (
    <div className="relative group overflow-hidden rounded-lg bg-gray-100">
      <div className="aspect-square relative">
        {product.image && !imageError ? (
          <Image
            src={product.image}
            alt={product.name}
            fill
            className={`object-cover transition-all duration-300 group-hover:scale-105 ${
              imageLoading ? 'blur-sm' : 'blur-0'
            }`}
            onLoad={() => setImageLoading(false)}
            onError={() => setImageError(true)}
            sizes="(max-width: 768px) 100vw, (max-width: 1200px) 50vw, 33vw"
          />
        ) : (
          <div className="w-full h-full flex items-center justify-center bg-gray-100">
            <div className="text-center">
              <div className="w-16 h-16 mx-auto mb-2 bg-gray-200 rounded-lg flex items-center justify-center">
                <BadgeIcon className="h-8 w-8 text-gray-400" />
              </div>
              <p className="text-sm text-gray-500">No Image</p>
            </div>
          </div>
        )}
      </div>

      {/* Overlay Badges */}
      <div className="absolute top-2 left-2 flex flex-col gap-1">
        {product.isNew && (
          <Badge className="bg-green-500 hover:bg-green-600 text-white font-semibold">
            NEW
          </Badge>
        )}
        {product.isBestseller && (
          <Badge className="bg-orange-500 hover:bg-orange-600 text-white font-semibold">
            BESTSELLER
          </Badge>
        )}
        {discountPercentage > 0 && (
          <Badge className="bg-red-500 hover:bg-red-600 text-white font-semibold">
            {discountPercentage}% OFF
          </Badge>
        )}
      </div>

      {/* Quick Actions */}
      <div className="absolute top-2 right-2 flex flex-col gap-1 opacity-0 group-hover:opacity-100 transition-opacity duration-200">
        <TooltipProvider>
          <Tooltip>
            <TooltipTrigger asChild>
              <Button
                size="sm"
                variant="secondary"
                className="h-8 w-8 p-0 bg-white/90 hover:bg-white"
                onClick={() => onAddToWishlist?.(product)}
              >
                <Heart className={`h-4 w-4 ${isInWishlist ? 'fill-current text-red-500' : ''}`} />
              </Button>
            </TooltipTrigger>
            <TooltipContent>
              {isInWishlist ? 'Remove from Wishlist' : 'Add to Wishlist'}
            </TooltipContent>
          </Tooltip>
        </TooltipProvider>

        <TooltipProvider>
          <Tooltip>
            <TooltipTrigger asChild>
              <Button
                size="sm"
                variant="secondary"
                className="h-8 w-8 p-0 bg-white/90 hover:bg-white"
                onClick={() => onQuickView?.(product)}
              >
                <Eye className="h-4 w-4" />
              </Button>
            </TooltipTrigger>
            <TooltipContent>Quick View</TooltipContent>
          </Tooltip>
        </TooltipProvider>

        <TooltipProvider>
          <Tooltip>
            <TooltipTrigger asChild>
              <Button
                size="sm"
                variant="secondary"
                className="h-8 w-8 p-0 bg-white/90 hover:bg-white"
              >
                <Share2 className="h-4 w-4" />
              </Button>
            </TooltipTrigger>
            <TooltipContent>Share Product</TooltipContent>
          </Tooltip>
        </TooltipProvider>
      </div>

      {/* Stock Status */}
      {!product.inStock && (
        <div className="absolute inset-0 bg-black/50 flex items-center justify-center">
          <Badge variant="secondary" className="bg-gray-600 text-white">
            Out of Stock
          </Badge>
        </div>
      )}
    </div>
  );

  const ProductInfo = () => (
    <div className="p-4 space-y-3">
      {/* Brand & Category */}
      <div className="flex items-center justify-between text-sm text-gray-500">
        <span className="font-medium">{product.brand}</span>
        <span>{product.category}</span>
      </div>

      {/* Product Name */}
      <Link href={`/products/${product.id}`}>
        <h3 className="font-semibold text-gray-900 line-clamp-2 hover:text-blue-600 transition-colors">
          {product.name}
        </h3>
      </Link>

      {/* Rating & Reviews */}
      <div className="flex items-center gap-2">
        <div className="flex items-center">
          {renderStars(product.rating)}
        </div>
        <span className="text-sm font-medium text-gray-700">{product.rating}</span>
        <span className="text-sm text-gray-500">({product.reviews.toLocaleString()} reviews)</span>
      </div>

      {/* Price */}
      <div className="space-y-1">
        <div className="flex items-center gap-2">
          <span className="text-2xl font-bold text-gray-900">
            {formatPrice(product.price)}
          </span>
          {product.mrp > product.price && (
            <span className="text-lg text-gray-500 line-through">
              {formatPrice(product.mrp)}
            </span>
          )}
        </div>
        {savings > 0 && (
          <p className="text-sm text-green-600 font-medium">
            You save {formatPrice(savings)} ({discountPercentage}%)
          </p>
        )}
      </div>

      {/* Features */}
      <div className="space-y-2">
        {product.freeShipping && (
          <div className="flex items-center gap-2 text-sm text-green-600">
            <Truck className="h-4 w-4" />
            <span>FREE Delivery</span>
          </div>
        )}
        {product.warranty && (
          <div className="flex items-center gap-2 text-sm text-blue-600">
            <Shield className="h-4 w-4" />
            <span>{product.warranty} Warranty</span>
          </div>
        )}
        <div className="flex items-center gap-2 text-sm text-gray-600">
          <RotateCcw className="h-4 w-4" />
          <span>15-day Return Policy</span>
        </div>
      </div>

      {/* Stock Info */}
      {product.inStock && product.stock <= 10 && (
        <div className="flex items-center gap-2 text-sm text-orange-600">
          <Zap className="h-4 w-4" />
          <span>Only {product.stock} left in stock!</span>
        </div>
      )}

      {/* Action Buttons */}
      <div className="flex gap-2 pt-2">
        <Button
          className="flex-1"
          onClick={() => onAddToCart?.(product)}
          disabled={!product.inStock || isInCart}
        >
          <ShoppingCart className="h-4 w-4 mr-2" />
          {isInCart ? 'In Cart' : 'Add to Cart'}
        </Button>
        <Link href={`/products/${product.id}`}>
          <Button variant="outline" className="px-4">
            View Details
          </Button>
        </Link>
      </div>
    </div>
  );

  if (variant === 'list') {
    return (
      <Card className={`hover:shadow-lg transition-shadow duration-200 ${className}`}>
        <CardContent className="p-0">
          <div className="flex">
            <div className="w-48 flex-shrink-0">
              <ProductImage />
            </div>
            <div className="flex-1">
              <ProductInfo />
            </div>
          </div>
        </CardContent>
      </Card>
    );
  }

  return (
    <Card className={`group hover:shadow-lg transition-all duration-200 ${className}`}>
      <CardContent className="p-0">
        <ProductImage />
        <ProductInfo />
      </CardContent>
    </Card>
  );
};

export default ModernProductCard;