/**
 * Global Loading Components and States
 * Reusable loading skeletons and spinners for consistent UX
 */

import React from 'react';
import { Loader2 } from 'lucide-react';
import { Card, CardContent, CardHeader } from '@/components/ui/card';

/**
 * Primary Loading Spinner
 */
interface LoaderProps {
  size?: 'sm' | 'md' | 'lg' | 'xl';
  text?: string;
  className?: string;
}

export const Loader: React.FC<LoaderProps> = ({ 
  size = 'md', 
  text, 
  className = '' 
}) => {
  const sizeClasses = {
    sm: 'w-4 h-4',
    md: 'w-6 h-6',
    lg: 'w-8 h-8',
    xl: 'w-12 h-12'
  };

  return (
    <div className={`flex items-center justify-center ${className}`}>
      <div className="flex flex-col items-center gap-2">
        <Loader2 className={`animate-spin text-primary ${sizeClasses[size]}`} />
        {text && (
          <p className="text-sm text-muted-foreground animate-pulse">
            {text}
          </p>
        )}
      </div>
    </div>
  );
};

/**
 * Full Page Loading
 */
export const PageLoader: React.FC<{ text?: string }> = ({ text = 'Loading...' }) => (
  <div className="min-h-screen flex items-center justify-center bg-gray-50">
    <Loader size="xl" text={text} />
  </div>
);

/**
 * Content Area Loading
 */
export const ContentLoader: React.FC<{ text?: string }> = ({ text = 'Loading content...' }) => (
  <div className="flex items-center justify-center min-h-[400px]">
    <Loader size="lg" text={text} />
  </div>
);

/**
 * Button Loading State
 */
interface LoadingButtonProps {
  loading: boolean;
  children: React.ReactNode;
  loadingText?: string;
  className?: string;
  disabled?: boolean;
  onClick?: () => void;
}

export const LoadingButton: React.FC<LoadingButtonProps> = ({ 
  loading, 
  children, 
  loadingText,
  className = '',
  disabled,
  onClick 
}) => (
  <button
    className={`flex items-center justify-center gap-2 ${className}`}
    disabled={loading || disabled}
    onClick={onClick}
  >
    {loading && <Loader2 className="w-4 h-4 animate-spin" />}
    {loading ? (loadingText || 'Loading...') : children}
  </button>
);

/**
 * Card Skeleton
 */
export const CardSkeleton: React.FC = () => (
  <Card>
    <CardHeader>
      <div className="h-6 bg-gray-200 rounded animate-pulse" />
      <div className="h-4 bg-gray-200 rounded animate-pulse w-2/3" />
    </CardHeader>
    <CardContent className="space-y-3">
      <div className="h-4 bg-gray-200 rounded animate-pulse" />
      <div className="h-4 bg-gray-200 rounded animate-pulse w-5/6" />
      <div className="h-4 bg-gray-200 rounded animate-pulse w-4/6" />
    </CardContent>
  </Card>
);

/**
 * Table Skeleton
 */
export const TableSkeleton: React.FC<{ rows?: number; cols?: number }> = ({ 
  rows = 5, 
  cols = 4 
}) => (
  <div className="space-y-3">
    {/* Header */}
    <div className="grid gap-4" style={{ gridTemplateColumns: `repeat(${cols}, 1fr)` }}>
      {Array.from({ length: cols }).map((_, i) => (
        <div key={i} className="h-6 bg-gray-200 rounded animate-pulse" />
      ))}
    </div>
    {/* Rows */}
    {Array.from({ length: rows }).map((_, i) => (
      <div key={i} className="grid gap-4" style={{ gridTemplateColumns: `repeat(${cols}, 1fr)` }}>
        {Array.from({ length: cols }).map((_, j) => (
          <div key={j} className="h-5 bg-gray-100 rounded animate-pulse" />
        ))}
      </div>
    ))}
  </div>
);

/**
 * Dashboard Stats Skeleton
 */
export const DashboardStatsSkeleton: React.FC = () => (
  <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
    {Array.from({ length: 4 }).map((_, i) => (
      <Card key={i}>
        <CardContent className="p-6">
          <div className="flex items-center justify-between">
            <div className="space-y-2">
              <div className="h-4 bg-gray-200 rounded animate-pulse w-20" />
              <div className="h-8 bg-gray-200 rounded animate-pulse w-16" />
            </div>
            <div className="w-8 h-8 bg-gray-200 rounded animate-pulse" />
          </div>
        </CardContent>
      </Card>
    ))}
  </div>
);

/**
 * Product Grid Skeleton
 */
export const ProductGridSkeleton: React.FC<{ count?: number }> = ({ count = 8 }) => (
  <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
    {Array.from({ length: count }).map((_, i) => (
      <Card key={i}>
        <div className="aspect-square bg-gray-200 rounded-t animate-pulse" />
        <CardContent className="p-4 space-y-3">
          <div className="h-5 bg-gray-200 rounded animate-pulse" />
          <div className="h-4 bg-gray-200 rounded animate-pulse w-2/3" />
          <div className="flex justify-between items-center">
            <div className="h-6 bg-gray-200 rounded animate-pulse w-16" />
            <div className="h-9 bg-gray-200 rounded animate-pulse w-20" />
          </div>
        </CardContent>
      </Card>
    ))}
  </div>
);

/**
 * List Skeleton
 */
export const ListSkeleton: React.FC<{ items?: number }> = ({ items = 5 }) => (
  <div className="space-y-4">
    {Array.from({ length: items }).map((_, i) => (
      <Card key={i}>
        <CardContent className="p-4">
          <div className="flex items-center space-x-4">
            <div className="w-10 h-10 bg-gray-200 rounded-full animate-pulse" />
            <div className="flex-1 space-y-2">
              <div className="h-4 bg-gray-200 rounded animate-pulse w-3/4" />
              <div className="h-3 bg-gray-200 rounded animate-pulse w-1/2" />
            </div>
            <div className="h-8 bg-gray-200 rounded animate-pulse w-20" />
          </div>
        </CardContent>
      </Card>
    ))}
  </div>
);

/**
 * Chart Skeleton
 */
export const ChartSkeleton: React.FC<{ height?: string }> = ({ height = '300px' }) => (
  <Card>
    <CardHeader>
      <div className="h-6 bg-gray-200 rounded animate-pulse w-1/3" />
    </CardHeader>
    <CardContent>
      <div 
        className="bg-gray-200 rounded animate-pulse" 
        style={{ height }}
      />
    </CardContent>
  </Card>
);

/**
 * Form Skeleton
 */
export const FormSkeleton: React.FC<{ fields?: number }> = ({ fields = 5 }) => (
  <Card>
    <CardHeader>
      <div className="h-7 bg-gray-200 rounded animate-pulse w-1/4" />
    </CardHeader>
    <CardContent className="space-y-6">
      {Array.from({ length: fields }).map((_, i) => (
        <div key={i} className="space-y-2">
          <div className="h-4 bg-gray-200 rounded animate-pulse w-1/6" />
          <div className="h-10 bg-gray-200 rounded animate-pulse" />
        </div>
      ))}
      <div className="h-10 bg-gray-200 rounded animate-pulse w-24" />
    </CardContent>
  </Card>
);

/**
 * Custom Hook for Loading States
 */
export const useLoadingState = (initialState = false) => {
  const [loading, setLoading] = React.useState(initialState);

  const withLoading = React.useCallback(async <T,>(
    asyncFn: () => Promise<T>
  ): Promise<T> => {
    setLoading(true);
    try {
      const result = await asyncFn();
      return result;
    } finally {
      setLoading(false);
    }
  }, []);

  return { loading, setLoading, withLoading };
};