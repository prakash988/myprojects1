'use client';

import React from 'react';
import { useSession } from 'next-auth/react';
import { redirect } from 'next/navigation';
import LiveChat from '@/components/support/LiveChat';

export default function LiveChatPage() {
  const { data: session, status } = useSession();

  if (status === 'loading') {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <div className="animate-spin rounded-full h-32 w-32 border-b-2 border-blue-600"></div>
      </div>
    );
  }

  if (!session) {
    redirect('/auth/signin');
  }

  // Only allow access to support-related roles
  const allowedRoles = ['SUPPORT', 'ADMIN', 'CEO'];
  if (!allowedRoles.includes(session.user.role)) {
    redirect('/unauthorized');
  }

  return (
    <div className="min-h-screen bg-gray-50">
      <div className="container mx-auto px-4 py-8">
        <LiveChat
          mode="agent"
          userId={session.user.id}
          userRole={session.user.role as any}
        />
      </div>
    </div>
  );
}
