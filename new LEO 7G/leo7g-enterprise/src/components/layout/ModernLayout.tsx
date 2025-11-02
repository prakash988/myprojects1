"use client";

import React, { useState } from 'react';
import ModernHeader from './ModernHeader';
import ModernFooter from './ModernFooter';
import { NotificationProvider, NotificationCenter } from '../ui/NotificationSystem';
import { LoadingOverlay } from '../ui/LoadingComponents';
import { Bell } from 'lucide-react';
import { Button } from "@/components/ui/button";
import { Badge } from "@/components/ui/badge";

interface ModernLayoutProps {
  children: React.ReactNode;
  showHeader?: boolean;
  showFooter?: boolean;
  loading?: boolean;
  loadingMessage?: string;
  className?: string;
}

const ModernLayout: React.FC<ModernLayoutProps> = ({
  children,
  showHeader = true,
  showFooter = true,
  loading = false,
  loadingMessage = "Loading...",
  className = ''
}) => {
  const [showNotificationCenter, setShowNotificationCenter] = useState(false);

  return (
    <NotificationProvider>
      <div className={`min-h-screen bg-gray-50 flex flex-col ${className}`}>
        {/* Header */}
        {showHeader && (
          <ModernHeader 
            onNotificationClick={() => setShowNotificationCenter(true)}
          />
        )}

        {/* Main Content */}
        <main className="flex-1">
          <LoadingOverlay 
            isVisible={loading} 
            message={loadingMessage}
          >
            {children}
          </LoadingOverlay>
        </main>

        {/* Footer */}
        {showFooter && <ModernFooter />}

        {/* Notification Center */}
        <NotificationCenter 
          isOpen={showNotificationCenter}
          onClose={() => setShowNotificationCenter(false)}
        />

        {/* Floating Elements */}
        <FloatingElements />
      </div>
    </NotificationProvider>
  );
};

// Floating action buttons and quick access elements
const FloatingElements: React.FC = () => {
  const [showScrollTop, setShowScrollTop] = useState(false);
  const [mounted, setMounted] = useState(false);

  React.useEffect(() => {
    setMounted(true);
    
    const handleScroll = () => {
      setShowScrollTop(window.scrollY > 300);
    };

    window.addEventListener('scroll', handleScroll);
    return () => window.removeEventListener('scroll', handleScroll);
  }, []);

  if (!mounted) {
    return null;
  }

  const scrollToTop = () => {
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  return (
    <>
      {/* Scroll to Top Button */}
      {showScrollTop && (
        <Button
          onClick={scrollToTop}
          className="fixed bottom-6 right-6 z-40 rounded-full w-12 h-12 p-0 shadow-lg bg-blue-600 hover:bg-blue-700 transition-all duration-300"
          aria-label="Scroll to top"
        >
          <svg
            className="h-5 w-5"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M5 10l7-7m0 0l7 7m-7-7v18"
            />
          </svg>
        </Button>
      )}

      {/* Quick Support Chat (placeholder) */}
      <div className="fixed bottom-6 left-6 z-40">
        <Button
          className="rounded-full w-14 h-14 p-0 shadow-lg bg-green-600 hover:bg-green-700 transition-all duration-300"
          aria-label="Chat support"
        >
          <svg
            className="h-6 w-6"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M8 12h.01M12 12h.01M16 12h.01M21 12c0 4.418-4.03 8-9 8a9.863 9.863 0 01-4.255-.949L3 20l1.395-3.72C3.512 15.042 3 13.574 3 12c0-4.418 4.03-8 9-8s9 3.582 9 8z"
            />
          </svg>
        </Button>
      </div>
    </>
  );
};

export default ModernLayout;