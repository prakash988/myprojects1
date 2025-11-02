'use client'

import { SessionProvider } from 'next-auth/react'
import { Toaster } from '@/components/ui/sonner'
import { NotificationProvider } from '@/components/ui/NotificationSystem'

export function Providers({ children }: { children: React.ReactNode }) {
  return (
    <SessionProvider>
      <NotificationProvider>
        {children}
        <Toaster />
      </NotificationProvider>
    </SessionProvider>
  )
}