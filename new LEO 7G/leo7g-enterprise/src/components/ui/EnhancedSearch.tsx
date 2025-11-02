"use client";

import React, { useState, useEffect, useRef, useCallback } from 'react';
import { 
  Search, 
  X, 
  Clock, 
  TrendingUp, 
  Filter,
  SlidersHorizontal,
  Star,
  MapPin,
  Tag,
  ArrowRight,
  History
} from 'lucide-react';
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Badge } from "@/components/ui/badge";
import { Separator } from "@/components/ui/separator";
import { Card } from "@/components/ui/card";
import { Checkbox } from "@/components/ui/checkbox";
import { Label } from "@/components/ui/label";
import { Slider } from "@/components/ui/slider";

interface SearchResult {
  id: string;
  title: string;
  description: string;
  category: string;
  price?: number;
  rating?: number;
  image?: string;
  tags?: string[];
  location?: string;
  type: 'product' | 'category' | 'brand' | 'article';
}

interface SearchFilters {
  categories: string[];
  priceRange: [number, number];
  rating: number;
  location?: string;
  inStock: boolean;
  brands: string[];
  sortBy: 'relevance' | 'price-low' | 'price-high' | 'rating' | 'newest';
}

interface EnhancedSearchProps {
  placeholder?: string;
  onSearch?: (query: string, filters: SearchFilters) => void;
  onResultClick?: (result: SearchResult) => void;
  showFilters?: boolean;
  showSuggestions?: boolean;
  className?: string;
}

const mockRecentSearches = [
  'Industrial sewing machine',
  'Embroidery equipment',
  'Brother machines',
  'Overlock serger'
];

const mockTrendingSearches = [
  'Smart sewing machines',
  'Quilting accessories',
  'Leather sewing tools',
  'Computerized embroidery'
];

const mockSuggestions: SearchResult[] = [
  {
    id: '1',
    title: 'Brother XM2701 Lightweight Sewing Machine',
    description: 'Computerized sewing machine with 27 built-in stitches',
    category: 'Sewing Machines',
    price: 45999,
    rating: 4.5,
    type: 'product',
    tags: ['computerized', 'lightweight'],
    location: 'Mumbai'
  },
  {
    id: '2',
    title: 'Singer Heavy Duty 4423',
    description: 'Heavy duty sewing machine for tough fabrics',
    category: 'Industrial',
    price: 32999,
    rating: 4.7,
    type: 'product',
    tags: ['heavy-duty', 'industrial'],
    location: 'Delhi'
  },
  {
    id: '3',
    title: 'Embroidery Machines',
    description: 'Complete collection of embroidery equipment',
    category: 'Categories',
    type: 'category'
  }
];

const categories = [
  'Sewing Machines',
  'Embroidery Machines',
  'Industrial Equipment',
  'Accessories',
  'Parts & Services',
  'Software'
];

const brands = [
  'Brother',
  'Singer',
  'Janome',
  'Husqvarna',
  'Bernina',
  'Juki'
];

const sortOptions = [
  { value: 'relevance', label: 'Most Relevant' },
  { value: 'price-low', label: 'Price: Low to High' },
  { value: 'price-high', label: 'Price: High to Low' },
  { value: 'rating', label: 'Highest Rated' },
  { value: 'newest', label: 'Newest First' }
];

export const EnhancedSearch: React.FC<EnhancedSearchProps> = ({
  placeholder = "Search for sewing machines, accessories, and more...",
  onSearch,
  onResultClick,
  showFilters = true,
  showSuggestions = true,
  className = ''
}) => {
  const [query, setQuery] = useState('');
  const [isOpen, setIsOpen] = useState(false);
  const [showFilterPanel, setShowFilterPanel] = useState(false);
  const [results, setResults] = useState<SearchResult[]>([]);
  const [recentSearches, setRecentSearches] = useState<string[]>(mockRecentSearches);
  const [filters, setFilters] = useState<SearchFilters>({
    categories: [],
    priceRange: [0, 100000],
    rating: 0,
    inStock: false,
    brands: [],
    sortBy: 'relevance'
  });

  const searchRef = useRef<HTMLDivElement>(null);
  const inputRef = useRef<HTMLInputElement>(null);

  // Handle search
  const handleSearch = useCallback((searchQuery: string) => {
    if (searchQuery.trim()) {
      // Add to recent searches
      setRecentSearches(prev => {
        const updated = [searchQuery, ...prev.filter(s => s !== searchQuery)].slice(0, 5);
        return updated;
      });

      // Perform search
      const filteredResults = mockSuggestions.filter(item =>
        item.title.toLowerCase().includes(searchQuery.toLowerCase()) ||
        item.description.toLowerCase().includes(searchQuery.toLowerCase()) ||
        item.category.toLowerCase().includes(searchQuery.toLowerCase())
      );

      setResults(filteredResults);
      onSearch?.(searchQuery, filters);
    }
  }, [filters, onSearch]);

  // Handle input change
  const handleInputChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const value = e.target.value;
    setQuery(value);
    
    if (value.trim()) {
      handleSearch(value);
    } else {
      setResults([]);
    }
  };

  // Handle result click
  const handleResultClick = (result: SearchResult) => {
    setQuery(result.title);
    setIsOpen(false);
    onResultClick?.(result);
  };

  // Handle filter change
  const handleFilterChange = (key: keyof SearchFilters, value: any) => {
    setFilters(prev => ({ ...prev, [key]: value }));
  };

  // Clear search
  const clearSearch = () => {
    setQuery('');
    setResults([]);
    inputRef.current?.focus();
  };

  // Click outside handler
  useEffect(() => {
    const handleClickOutside = (event: MouseEvent) => {
      if (searchRef.current && !searchRef.current.contains(event.target as Node)) {
        setIsOpen(false);
        setShowFilterPanel(false);
      }
    };

    document.addEventListener('mousedown', handleClickOutside);
    return () => document.removeEventListener('mousedown', handleClickOutside);
  }, []);

  // Keyboard navigation
  const handleKeyDown = (e: React.KeyboardEvent) => {
    if (e.key === 'Enter') {
      handleSearch(query);
      setIsOpen(false);
    } else if (e.key === 'Escape') {
      setIsOpen(false);
      inputRef.current?.blur();
    }
  };

  return (
    <div ref={searchRef} className={`relative w-full max-w-2xl ${className}`}>
      {/* Search Input */}
      <div className="relative">
        <div className="relative flex items-center">
          <Search className="absolute left-3 h-4 w-4 text-gray-400" />
          <Input
            ref={inputRef}
            type="text"
            placeholder={placeholder}
            value={query}
            onChange={handleInputChange}
            onFocus={() => setIsOpen(true)}
            onKeyDown={handleKeyDown}
            className="pl-10 pr-20 h-12 text-base border-2 border-gray-200 focus:border-blue-500 rounded-xl"
          />
          <div className="absolute right-2 flex items-center space-x-1">
            {query && (
              <Button
                size="sm"
                variant="ghost"
                onClick={clearSearch}
                className="h-8 w-8 p-0 hover:bg-gray-100"
              >
                <X className="h-4 w-4" />
              </Button>
            )}
            {showFilters && (
              <Button
                size="sm"
                variant="ghost"
                onClick={() => setShowFilterPanel(!showFilterPanel)}
                className={`h-8 w-8 p-0 hover:bg-gray-100 ${showFilterPanel ? 'bg-blue-50 text-blue-600' : ''}`}
              >
                <SlidersHorizontal className="h-4 w-4" />
              </Button>
            )}
          </div>
        </div>
      </div>

      {/* Search Dropdown */}
      {isOpen && (
        <Card className="absolute top-full left-0 right-0 mt-2 bg-white border shadow-xl rounded-xl z-50 max-h-96 overflow-hidden">
          <div className="p-4">
            {/* Recent & Trending Searches */}
            {!query && showSuggestions && (
              <div className="space-y-4">
                {recentSearches.length > 0 && (
                  <div>
                    <div className="flex items-center space-x-2 mb-3">
                      <History className="h-4 w-4 text-gray-500" />
                      <h3 className="text-sm font-medium text-gray-700">Recent Searches</h3>
                    </div>
                    <div className="flex flex-wrap gap-2">
                      {recentSearches.map((search, index) => (
                        <Button
                          key={index}
                          size="sm"
                          variant="outline"
                          onClick={() => {
                            setQuery(search);
                            handleSearch(search);
                          }}
                          className="text-xs h-7"
                        >
                          <Clock className="h-3 w-3 mr-1" />
                          {search}
                        </Button>
                      ))}
                    </div>
                  </div>
                )}

                <div>
                  <div className="flex items-center space-x-2 mb-3">
                    <TrendingUp className="h-4 w-4 text-gray-500" />
                    <h3 className="text-sm font-medium text-gray-700">Trending</h3>
                  </div>
                  <div className="flex flex-wrap gap-2">
                    {mockTrendingSearches.map((search, index) => (
                      <Button
                        key={index}
                        size="sm"
                        variant="outline"
                        onClick={() => {
                          setQuery(search);
                          handleSearch(search);
                        }}
                        className="text-xs h-7"
                      >
                        <TrendingUp className="h-3 w-3 mr-1" />
                        {search}
                      </Button>
                    ))}
                  </div>
                </div>
              </div>
            )}

            {/* Search Results */}
            {query && results.length > 0 && (
              <div className="space-y-2">
                <h3 className="text-sm font-medium text-gray-700 mb-3">
                  Results for "{query}"
                </h3>
                <div className="max-h-64 overflow-y-auto space-y-1">
                  {results.map((result) => (
                    <div
                      key={result.id}
                      onClick={() => handleResultClick(result)}
                      className="flex items-start space-x-3 p-3 hover:bg-gray-50 rounded-lg cursor-pointer transition-colors duration-200"
                    >
                      <div className="flex-shrink-0 w-12 h-12 bg-gray-200 rounded-lg flex items-center justify-center">
                        {result.type === 'product' ? (
                          <Tag className="h-5 w-5 text-gray-500" />
                        ) : (
                          <Filter className="h-5 w-5 text-gray-500" />
                        )}
                      </div>
                      <div className="flex-1 min-w-0">
                        <h4 className="text-sm font-medium text-gray-900 truncate">
                          {result.title}
                        </h4>
                        <p className="text-xs text-gray-600 truncate mt-1">
                          {result.description}
                        </p>
                        <div className="flex items-center space-x-4 mt-2">
                          <Badge variant="secondary" className="text-xs">
                            {result.category}
                          </Badge>
                          {result.price && (
                            <span className="text-xs font-medium text-green-600">
                              ₹{result.price.toLocaleString()}
                            </span>
                          )}
                          {result.rating && (
                            <div className="flex items-center space-x-1">
                              <Star className="h-3 w-3 fill-yellow-400 text-yellow-400" />
                              <span className="text-xs text-gray-600">{result.rating}</span>
                            </div>
                          )}
                          {result.location && (
                            <div className="flex items-center space-x-1">
                              <MapPin className="h-3 w-3 text-gray-400" />
                              <span className="text-xs text-gray-600">{result.location}</span>
                            </div>
                          )}
                        </div>
                      </div>
                      <ArrowRight className="h-4 w-4 text-gray-400" />
                    </div>
                  ))}
                </div>
              </div>
            )}

            {/* No Results */}
            {query && results.length === 0 && (
              <div className="text-center py-8">
                <Search className="h-12 w-12 text-gray-300 mx-auto mb-4" />
                <h3 className="text-sm font-medium text-gray-900 mb-2">No results found</h3>
                <p className="text-xs text-gray-600">
                  Try adjusting your search or filters to find what you're looking for.
                </p>
              </div>
            )}
          </div>
        </Card>
      )}

      {/* Filter Panel */}
      {showFilterPanel && (
        <Card className="absolute top-full left-0 right-0 mt-2 bg-white border shadow-xl rounded-xl z-40 p-4">
          <div className="space-y-6">
            <div className="flex items-center justify-between">
              <h3 className="text-lg font-semibold text-gray-900">Filters</h3>
              <Button
                size="sm"
                variant="ghost"
                onClick={() => setShowFilterPanel(false)}
              >
                <X className="h-4 w-4" />
              </Button>
            </div>

            {/* Categories */}
            <div>
              <Label className="text-sm font-medium mb-3 block">Categories</Label>
              <div className="grid grid-cols-2 gap-2">
                {categories.map((category) => (
                  <div key={category} className="flex items-center space-x-2">
                    <Checkbox
                      id={category}
                      checked={filters.categories.includes(category)}
                      onCheckedChange={(checked) => {
                        if (checked) {
                          handleFilterChange('categories', [...filters.categories, category]);
                        } else {
                          handleFilterChange('categories', filters.categories.filter(c => c !== category));
                        }
                      }}
                    />
                    <Label htmlFor={category} className="text-sm">
                      {category}
                    </Label>
                  </div>
                ))}
              </div>
            </div>

            {/* Price Range */}
            <div>
              <Label className="text-sm font-medium mb-3 block">
                Price Range: ₹{filters.priceRange[0].toLocaleString()} - ₹{filters.priceRange[1].toLocaleString()}
              </Label>
              <Slider
                value={filters.priceRange}
                onValueChange={(value) => handleFilterChange('priceRange', value)}
                max={100000}
                step={1000}
                className="w-full"
              />
            </div>

            {/* Brands */}
            <div>
              <Label className="text-sm font-medium mb-3 block">Brands</Label>
              <div className="grid grid-cols-3 gap-2">
                {brands.map((brand) => (
                  <div key={brand} className="flex items-center space-x-2">
                    <Checkbox
                      id={brand}
                      checked={filters.brands.includes(brand)}
                      onCheckedChange={(checked) => {
                        if (checked) {
                          handleFilterChange('brands', [...filters.brands, brand]);
                        } else {
                          handleFilterChange('brands', filters.brands.filter(b => b !== brand));
                        }
                      }}
                    />
                    <Label htmlFor={brand} className="text-sm">
                      {brand}
                    </Label>
                  </div>
                ))}
              </div>
            </div>

            {/* Additional Filters */}
            <div className="flex flex-wrap gap-4">
              <div className="flex items-center space-x-2">
                <Checkbox
                  id="inStock"
                  checked={filters.inStock}
                  onCheckedChange={(checked) => handleFilterChange('inStock', checked)}
                />
                <Label htmlFor="inStock" className="text-sm">
                  In Stock Only
                </Label>
              </div>
            </div>

            {/* Sort By */}
            <div>
              <Label className="text-sm font-medium mb-3 block">Sort By</Label>
              <div className="grid grid-cols-2 gap-2">
                {sortOptions.map((option) => (
                  <Button
                    key={option.value}
                    size="sm"
                    variant={filters.sortBy === option.value ? "default" : "outline"}
                    onClick={() => handleFilterChange('sortBy', option.value)}
                    className="justify-start text-xs"
                  >
                    {option.label}
                  </Button>
                ))}
              </div>
            </div>

            {/* Filter Actions */}
            <div className="flex justify-between pt-4 border-t">
              <Button
                variant="outline"
                onClick={() => {
                  setFilters({
                    categories: [],
                    priceRange: [0, 100000],
                    rating: 0,
                    inStock: false,
                    brands: [],
                    sortBy: 'relevance'
                  });
                }}
              >
                Clear All
              </Button>
              <Button
                onClick={() => {
                  handleSearch(query);
                  setShowFilterPanel(false);
                }}
              >
                Apply Filters
              </Button>
            </div>
          </div>
        </Card>
      )}
    </div>
  );
};

export default EnhancedSearch;