'use client';

import React from 'react';
import { useSearchParams } from 'next/navigation';
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Alert, AlertDescription } from '@/components/ui/alert';
import { AlertCircle, Home, RefreshCcw } from 'lucide-react';
import Link from 'next/link';

export default function AuthErrorPage() {
  const searchParams = useSearchParams();
  const error = searchParams.get('error');

  const getErrorMessage = (error: string | null) => {
    switch (error) {
      case 'Configuration':
        return {
          title: 'Server Configuration Error',
          description: 'There is a problem with the server configuration. Please contact support.',
        };
      case 'AccessDenied':
        return {
          title: 'Access Denied',
          description: 'You do not have permission to sign in. Please contact an administrator.',
        };
      case 'Verification':
        return {
          title: 'Verification Error',
          description: 'The verification token has expired or is invalid. Please try signing in again.',
        };
      case 'OAuthSignin':
      case 'OAuthCallback':
      case 'OAuthCreateAccount':
        return {
          title: 'OAuth Error',
          description: 'There was an error with the OAuth provider. Please try again or use a different sign-in method.',
        };
      case 'EmailCreateAccount':
        return {
          title: 'Account Creation Error',
          description: 'Could not create an account with this email. The email might already be in use.',
        };
      case 'Callback':
        return {
          title: 'Callback Error',
          description: 'There was an error in the authentication callback. Please try signing in again.',
        };
      case 'OAuthAccountNotLinked':
        return {
          title: 'Account Not Linked',
          description: 'This email is already associated with another account. Please sign in using your original method.',
        };
      case 'EmailSignin':
        return {
          title: 'Email Sign-in Error',
          description: 'Could not send the sign-in email. Please check your email address and try again.',
        };
      case 'CredentialsSignin':
        return {
          title: 'Sign-in Failed',
          description: 'The email or password you entered is incorrect. Please check your credentials and try again.',
        };
      case 'SessionRequired':
        return {
          title: 'Session Required',
          description: 'You must be signed in to view this page.',
        };
      default:
        return {
          title: 'Authentication Error',
          description: 'An unexpected authentication error occurred. Please try again.',
        };
    }
  };

  const errorInfo = getErrorMessage(error);

  return (
    <div className="min-h-screen bg-gradient-to-br from-red-50 to-orange-50 flex items-center justify-center py-12 px-4">
      <div className="w-full max-w-md">
        {/* Logo */}
        <div className="text-center mb-8">
          <Link href="/" className="inline-flex items-center space-x-2">
            <h1 className="text-4xl font-bold">
              LEO<span className="text-blue-600">7</span><span className="text-orange-500">G</span>
            </h1>
          </Link>
          <p className="text-gray-600 mt-2">Enterprise Management Platform</p>
        </div>

        <Card className="shadow-xl">
          <CardHeader className="space-y-1">
            <CardTitle className="text-2xl font-bold text-center text-red-600">
              Authentication Error
            </CardTitle>
            <CardDescription className="text-center">
              We encountered an issue while trying to sign you in
            </CardDescription>
          </CardHeader>
          
          <CardContent className="space-y-6">
            {/* Error Alert */}
            <Alert variant="destructive">
              <AlertCircle className="h-4 w-4" />
              <AlertDescription>
                <div className="space-y-1">
                  <p className="font-semibold">{errorInfo.title}</p>
                  <p className="text-sm">{errorInfo.description}</p>
                </div>
              </AlertDescription>
            </Alert>

            {/* Error Code */}
            {error && (
              <div className="text-center">
                <p className="text-sm text-gray-600">
                  Error Code: <code className="bg-gray-200 px-2 py-1 rounded text-xs">{error}</code>
                </p>
              </div>
            )}

            {/* Action Buttons */}
            <div className="space-y-3">
              <Link href="/auth/signin">
                <Button className="w-full" size="lg">
                  <RefreshCcw className="mr-2 h-4 w-4" />
                  Try Again
                </Button>
              </Link>
              
              <Link href="/">
                <Button variant="outline" className="w-full" size="lg">
                  <Home className="mr-2 h-4 w-4" />
                  Go Home
                </Button>
              </Link>
            </div>

            {/* Help Text */}
            <div className="text-center space-y-2 pt-4 border-t">
              <p className="text-sm text-gray-600">
                If this problem persists, please contact support at{' '}
                <a 
                  href="mailto:support@leo7g.com" 
                  className="text-blue-600 hover:underline"
                >
                  support@leo7g.com
                </a>
              </p>
              
              <div className="text-xs text-gray-500">
                <p>Include the error code above when contacting support</p>
              </div>
            </div>

            {/* Troubleshooting Tips */}
            <div className="text-xs text-gray-500 space-y-2 pt-4 border-t">
              <p className="font-semibold">Troubleshooting Tips:</p>
              <ul className="list-disc list-inside space-y-1">
                <li>Clear your browser cache and cookies</li>
                <li>Try using a different browser or incognito mode</li>
                <li>Check if you have any browser extensions blocking cookies</li>
                <li>Ensure JavaScript is enabled in your browser</li>
              </ul>
            </div>
          </CardContent>
        </Card>

        {/* Footer */}
        <div className="text-center mt-8 text-sm text-gray-600">
          <p>© 2025 LEO7G Enterprise. All rights reserved.</p>
        </div>
      </div>
    </div>
  );
}