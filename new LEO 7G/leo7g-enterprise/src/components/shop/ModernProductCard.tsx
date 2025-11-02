'use client';

import React, { useState } from 'react';
import Link from 'next/link';
import Image from 'next/image';
import { Star, Heart, ShoppingCart } from 'lucide-react';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';

interface ModernProductCardProps {
  id: string;
  name: string;
  price: number;
  comparePrice?: number;
  rating: number;
  reviews: number;
  image: string;
  inStock: boolean;
  badge?: string;
  freeShipping?: boolean;
  prime?: boolean;
}

export default function ModernProductCard({
  id,
  name,
  price,
  comparePrice,
  rating,
  reviews,
  image,
  inStock,
  badge,
  freeShipping = false,
  prime = false
}: ModernProductCardProps) {
  const [isWishlisted, setIsWishlisted] = useState(false);
  const [isHovered, setIsHovered] = useState(false);

  const discount = comparePrice
    ? Math.round(((comparePrice - price) / comparePrice) * 100)
    : 0;

  const renderStars = (rating: number) => {
    const stars = [];
    const fullStars = Math.floor(rating);
    const hasHalfStar = rating % 1 >= 0.5;

    for (let i = 0; i < 5; i++) {
      if (i < fullStars) {
        stars.push(
          <Star key={i} className="h-4 w-4 fill-[#FF9900] text-[#FF9900]" />
        );
      } else if (i === fullStars && hasHalfStar) {
        stars.push(
          <div key={i} className="relative">
            <Star className="h-4 w-4 text-[#FF9900]" />
            <Star
              className="h-4 w-4 fill-[#FF9900] text-[#FF9900] absolute top-0 left-0"
              style={{ clipPath: 'inset(0 50% 0 0)' }}
            />
          </div>
        );
      } else {
        stars.push(<Star key={i} className="h-4 w-4 text-gray-300" />);
      }
    }
    return stars;
  };

  return (
    <div
      className="bg-white border border-gray-200 rounded-sm hover:shadow-lg transition-shadow duration-200 overflow-hidden group"
      onMouseEnter={() => setIsHovered(true)}
      onMouseLeave={() => setIsHovered(false)}
    >
      <Link href={`/products/${id}`} className="block">
        {/* Image Container */}
        <div className="relative aspect-square bg-gray-50 p-4">
          {/* Wishlist Heart */}
          <button
            onClick={(e) => {
              e.preventDefault();
              setIsWishlisted(!isWishlisted);
            }}
            className="absolute top-2 right-2 z-10 bg-white rounded-full p-2 shadow-sm hover:shadow-md transition-shadow"
          >
            <Heart
              className={`h-5 w-5 ${
                isWishlisted ? 'fill-red-500 text-red-500' : 'text-gray-400'
              }`}
            />
          </button>

          {/* Badges */}
          <div className="absolute top-2 left-2 flex flex-col gap-1">
            {badge && (
              <Badge className="bg-[#CC0C39] text-white hover:bg-[#CC0C39]">
                {badge}
              </Badge>
            )}
            {discount > 0 && (
              <Badge className="bg-[#CC0C39] text-white hover:bg-[#CC0C39]">
                {discount}% off
              </Badge>
            )}
            {prime && (
              <Badge className="bg-[#00A8E1] text-white hover:bg-[#00A8E1]">
                PRIME
              </Badge>
            )}
          </div>

          {/* Product Image */}
          <div className="relative w-full h-full">
            <Image
              src={image || '/images/placeholder.svg'}
              alt={name}
              fill
              className="object-contain group-hover:scale-105 transition-transform duration-200"
            />
          </div>
        </div>

        {/* Product Info */}
        <div className="p-4">
          {/* Product Name */}
          <h3 className="text-sm text-gray-900 line-clamp-2 mb-2 min-h-[40px]">
            {name}
          </h3>

          {/* Rating & Reviews */}
          <div className="flex items-center gap-2 mb-2">
            <div className="flex items-center">
              {renderStars(rating)}
            </div>
            <span className="text-sm text-[#007185]">
              ({reviews.toLocaleString()})
            </span>
          </div>

          {/* Price */}
          <div className="flex items-baseline gap-2 mb-1">
            <span className="text-2xl font-normal text-gray-900">
              ₹{price.toLocaleString('en-IN')}
            </span>
            {comparePrice && comparePrice > price && (
              <span className="text-sm text-gray-500 line-through">
                ₹{comparePrice.toLocaleString('en-IN')}
              </span>
            )}
          </div>

          {/* Free Shipping */}
          {freeShipping && (
            <p className="text-sm text-gray-700 mb-2">
              FREE Delivery by <span className="font-semibold">Tomorrow</span>
            </p>
          )}

          {/* Stock Status */}
          <div className="mb-3">
            {inStock ? (
              <span className="text-sm text-[#007600] font-medium">
                In Stock
              </span>
            ) : (
              <span className="text-sm text-[#B12704] font-medium">
                Currently Unavailable
              </span>
            )}
          </div>

          {/* Add to Cart Button (appears on hover) */}
          {isHovered && inStock && (
            <Button
              onClick={(e) => {
                e.preventDefault();
                // Add to cart logic here
                console.log('Add to cart:', id);
              }}
              className="w-full bg-[#FFD814] hover:bg-[#F7CA00] text-gray-900 font-normal"
            >
              <ShoppingCart className="h-4 w-4 mr-2" />
              Add to Cart
            </Button>
          )}
        </div>
      </Link>
    </div>
  );
}
