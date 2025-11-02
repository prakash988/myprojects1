import NextAuth, { DefaultSession, NextAuthOptions } from 'next-auth'
import GoogleProvider from 'next-auth/providers/google'
import CredentialsProvider from 'next-auth/providers/credentials'
import { PrismaAdapter } from '@next-auth/prisma-adapter'
import { prisma } from './prisma'
import bcrypt from 'bcryptjs'

// Extend the built-in session types
declare module 'next-auth' {
  interface Session {
    user: {
      id: string
      role: 'CEO' | 'ADMIN' | 'EMPLOYEE' | 'SUPPORT' | 'CUSTOMER'
      department?: string
      permissions?: string[]
    } & DefaultSession['user']
  }

  interface User {
    role: 'CEO' | 'ADMIN' | 'EMPLOYEE' | 'SUPPORT' | 'CUSTOMER'
    department?: string
    permissions?: string[]
  }
}

declare module 'next-auth/jwt' {
  interface JWT {
    role: 'CEO' | 'ADMIN' | 'EMPLOYEE' | 'SUPPORT' | 'CUSTOMER'
    department?: string
    permissions?: string[]
  }
}

export const authOptions: NextAuthOptions = {
  adapter: PrismaAdapter(prisma),
  providers: [
    GoogleProvider({
      clientId: process.env.GOOGLE_CLIENT_ID!,
      clientSecret: process.env.GOOGLE_CLIENT_SECRET!,
      authorization: {
        params: {
          prompt: 'consent',
          access_type: 'offline',
          response_type: 'code'
        }
      }
    }),
    CredentialsProvider({
      name: 'credentials',
      credentials: {
        email: { label: 'Email', type: 'email' },
        password: { label: 'Password', type: 'password' }
      },
      async authorize(credentials) {
        if (!credentials?.email || !credentials?.password) return null

        const user = await prisma.user.findUnique({
          where: { email: credentials.email }
        })

        if (!user || !user.password) return null

        const isPasswordValid = await bcrypt.compare(credentials.password, user.password)

        if (!isPasswordValid) return null

        return {
          id: user.id,
          email: user.email,
          name: user.name,
          role: user.role,
          department: user.department,
          permissions: user.permissions
        }
      }
    })
  ],

  callbacks: {
    async signIn({ user, account, profile }) {
      if (account?.provider === 'google') {
        try {
          // Check if user exists in database
          const existingUser = await prisma.user.findUnique({
            where: { email: user.email! }
          })

          // If user doesn't exist, create them with default CUSTOMER role
          if (!existingUser) {
            await prisma.user.create({
              data: {
                name: user.name!,
                email: user.email!,
                image: user.image,
                role: 'CUSTOMER', // Default role
                emailVerified: new Date(),
              }
            })
          }

          return true
        } catch (error) {
          console.error('Error during sign in:', error)
          return false
        }
      }
      return true
    },

    async jwt({ token, user, trigger, session }) {
      // If this is the first time the JWT is created (user just signed in)
      if (user) {
        // Fetch the user from database to get role and permissions
        const dbUser = await prisma.user.findUnique({
          where: { email: user.email! },
          select: {
            id: true,
            role: true,
            department: true,
            permissions: true
          }
        })

        if (dbUser) {
          token.id = dbUser.id
          token.role = dbUser.role as 'CEO' | 'ADMIN' | 'EMPLOYEE' | 'SUPPORT' | 'CUSTOMER'
          token.department = dbUser.department
          token.permissions = dbUser.permissions
        }
      }

      // If session is being updated
      if (trigger === 'update' && session) {
        // Re-fetch user data from database
        const dbUser = await prisma.user.findUnique({
          where: { email: token.email! },
          select: {
            id: true,
            role: true,
            department: true,
            permissions: true
          }
        })

        if (dbUser) {
          token.role = dbUser.role as 'CEO' | 'ADMIN' | 'EMPLOYEE' | 'SUPPORT' | 'CUSTOMER'
          token.department = dbUser.department
          token.permissions = dbUser.permissions
        }
      }

      return token
    },

    async session({ session, token }) {
      // Send properties to the client
      if (session.user) {
        session.user.id = token.id as string
        session.user.role = token.role
        session.user.department = token.department
        session.user.permissions = token.permissions
      }
      return session
    },

    async redirect({ url, baseUrl }) {
      // Redirect to appropriate dashboard based on user role
      if (url.startsWith('/')) return `${baseUrl}${url}`
      else if (new URL(url).origin === baseUrl) return url
      return baseUrl
    }
  },

  pages: {
    signIn: '/auth/signin',
    error: '/auth/error',
  },

  session: {
    strategy: 'jwt',
    maxAge: 30 * 24 * 60 * 60, // 30 days
  },

  events: {
    async signIn({ user, account, profile, isNewUser }) {
      console.log('User signed in:', { user: user.email, isNewUser })
    },
    async signOut({ session, token }) {
      console.log('User signed out:', { user: session?.user?.email })
    }
  },

  debug: process.env.NODE_ENV === 'development',
}