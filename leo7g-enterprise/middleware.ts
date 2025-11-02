import { withAuth } from 'next-auth/middleware'
import { NextResponse } from 'next/server'

export default withAuth(
  function middleware(req) {
    const token = req.nextauth.token
    const { pathname } = req.nextUrl

    // Allow access to auth pages
    if (pathname.startsWith('/auth/')) {
      return NextResponse.next()
    }

    // Public routes that don't require authentication
    if (pathname === '/' || pathname.startsWith('/shop') || pathname.startsWith('/api/')) {
      return NextResponse.next()
    }

    // Check if user is authenticated
    if (!token) {
      return NextResponse.redirect(new URL('/auth/signin', req.url))
    }

    // Role-based access control
    const userRole = token.role as string

    // CEO Dashboard - only CEO can access
    if (pathname.startsWith('/dashboard')) {
      if (userRole !== 'CEO') {
        return NextResponse.redirect(new URL('/auth/error?error=AccessDenied', req.url))
      }
    }

    // Admin Dashboard - only ADMIN can access
    if (pathname.startsWith('/admin')) {
      if (userRole !== 'ADMIN') {
        return NextResponse.redirect(new URL('/auth/error?error=AccessDenied', req.url))
      }
    }

    // Employee CRM - only EMPLOYEE can access
    if (pathname.startsWith('/employee')) {
      if (userRole !== 'EMPLOYEE') {
        return NextResponse.redirect(new URL('/auth/error?error=AccessDenied', req.url))
      }
    }

    // Support Dashboard - only SUPPORT can access
    if (pathname.startsWith('/support')) {
      if (userRole !== 'SUPPORT') {
        return NextResponse.redirect(new URL('/auth/error?error=AccessDenied', req.url))
      }
    }

    // Checkout - authenticated users only
    if (pathname.startsWith('/checkout') || pathname.startsWith('/order-success')) {
      if (!token) {
        return NextResponse.redirect(new URL('/auth/signin', req.url))
      }
    }

    return NextResponse.next()
  },
  {
    callbacks: {
      authorized: ({ token, req }) => {
        const { pathname } = req.nextUrl

        // Allow access to public routes
        if (
          pathname === '/' ||
          pathname.startsWith('/auth/') ||
          pathname.startsWith('/api/auth/') ||
          pathname.startsWith('/shop')
        ) {
          return true
        }

        // For protected routes, require a token
        return !!token
      },
    },
  }
)

export const config = {
  matcher: [
    /*
     * Match all request paths except for the ones starting with:
     * - _next/static (static files)
     * - _next/image (image optimization files)
     * - favicon.ico (favicon file)
     * - public folder
     */
    '/((?!_next/static|_next/image|favicon.ico|public/).*)',
  ],
}