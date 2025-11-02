import type { Metadata } from 'next'
// Temporarily disabled due to Turbopack font issue - using system fonts via Tailwind
// import { Inter } from 'next/font/google'
import './globals.css'
import { Providers } from '@/components/providers'
import ModernLayout from '@/components/layout/ModernLayout'
import ErrorBoundary from '@/components/common/ErrorBoundary'

// const inter = Inter({ subsets: ['latin'] })

export const metadata: Metadata = {
  title: 'LEO7G Enterprise - ERP + CRM + eCommerce',
  description: 'Comprehensive business management platform for Leo7G/Ananya Sewing Machines',
}

export default function RootLayout({
  children,
}: {
  children: React.ReactNode
}) {
  return (
    <html lang="en">
      {/* suppressHydrationWarning prevents errors from browser extensions like Grammarly 
          that inject attributes into the body tag after client-side hydration */}
      <body className="font-sans antialiased" suppressHydrationWarning={true}>
        <ErrorBoundary>
          <Providers>
            <ModernLayout>
              {children}
            </ModernLayout>
          </Providers>
        </ErrorBoundary>
      </body>
    </html>
  )
}