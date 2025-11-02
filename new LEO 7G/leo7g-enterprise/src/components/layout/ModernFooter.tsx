"use client";

import React from 'react';
import Link from 'next/link';
import { 
  Facebook, 
  Twitter, 
  Instagram, 
  Linkedin, 
  Youtube,
  Mail,
  Phone,
  MapPin,
  Send,
  Shield,
  Truck,
  RotateCcw,
  CreditCard,
  Award,
  Users,
  Building2
} from 'lucide-react';
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Separator } from "@/components/ui/separator";
import { Badge } from "@/components/ui/badge";

const ModernFooter: React.FC = () => {
  const handleNewsletterSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    // Handle newsletter subscription
  };

  const footerLinks = {
    company: [
      { name: 'About LEO7G', href: '/about' },
      { name: 'Our Story', href: '/story' },
      { name: 'Careers', href: '/careers' },
      { name: 'Press & Media', href: '/press' },
      { name: 'Investor Relations', href: '/investors' },
      { name: 'Sustainability', href: '/sustainability' }
    ],
    products: [
      { name: 'Sewing Machines', href: '/shop?category=sewing-machines' },
      { name: 'Embroidery Machines', href: '/shop?category=embroidery-machines' },
      { name: 'Industrial Equipment', href: '/shop?category=industrial' },
      { name: 'Accessories', href: '/shop?category=accessories' },
      { name: 'Parts & Services', href: '/shop?category=parts' },
      { name: 'Custom Solutions', href: '/custom-solutions' }
    ],
    support: [
      { name: 'Help Center', href: '/help' },
      { name: 'Contact Support', href: '/support' },
      { name: 'Technical Documentation', href: '/docs' },
      { name: 'Video Tutorials', href: '/tutorials' },
      { name: 'Warranty Info', href: '/warranty' },
      { name: 'Service Centers', href: '/service-centers' }
    ],
    account: [
      { name: 'My Account', href: '/profile' },
      { name: 'Order History', href: '/orders' },
      { name: 'Track Orders', href: '/track' },
      { name: 'Wishlist', href: '/wishlist' },
      { name: 'Returns', href: '/returns' },
      { name: 'Gift Cards', href: '/gift-cards' }
    ]
  };

  const trustFeatures = [
    {
      icon: Shield,
      title: 'Secure Payments',
      description: '256-bit SSL encryption'
    },
    {
      icon: Truck,
      title: 'Free Shipping',
      description: 'On orders above ₹50,000'
    },
    {
      icon: RotateCcw,
      title: '15-Day Returns',
      description: 'Hassle-free returns'
    },
    {
      icon: Award,
      title: '2-Year Warranty',
      description: 'On all products'
    }
  ];

  const paymentMethods = [
    'Visa', 'Mastercard', 'American Express', 'RuPay', 'UPI', 'Net Banking', 'EMI', 'COD'
  ];

  const certifications = [
    'ISO 9001:2015', 'CE Certified', 'RoHS Compliant', 'Made in India', 'MSME Certified'
  ];

  return (
    <footer className="bg-gray-900 text-white">
      {/* Trust Features */}
      <div className="bg-gray-800 py-8">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
            {trustFeatures.map((feature, index) => {
              const Icon = feature.icon;
              return (
                <div key={index} className="flex items-center space-x-4">
                  <div className="bg-blue-600 p-3 rounded-lg">
                    <Icon className="h-6 w-6" />
                  </div>
                  <div>
                    <h3 className="font-semibold text-white">{feature.title}</h3>
                    <p className="text-sm text-gray-300">{feature.description}</p>
                  </div>
                </div>
              );
            })}
          </div>
        </div>
      </div>

      {/* Main Footer Content */}
      <div className="py-16">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 lg:grid-cols-6 gap-8">
            {/* Company Info */}
            <div className="lg:col-span-2">
              <div className="flex items-center space-x-3 mb-6">
                <div className="w-12 h-12 bg-gradient-to-br from-blue-600 to-blue-700 rounded-lg flex items-center justify-center">
                  <span className="text-white font-bold text-xl">L7G</span>
                </div>
                <div>
                  <h2 className="text-xl font-bold">LEO7G Enterprise</h2>
                  <p className="text-sm text-gray-400">Sewing Solutions Since 2005</p>
                </div>
              </div>
              
              <p className="text-gray-300 mb-6 leading-relaxed">
                Leading manufacturer and distributor of premium sewing machines, embroidery equipment, 
                and industrial textile solutions. Trusted by over 50,000+ businesses worldwide.
              </p>

              {/* Contact Info */}
              <div className="space-y-3">
                <div className="flex items-center space-x-3">
                  <Phone className="h-4 w-4 text-blue-400" />
                  <span className="text-sm">1800-123-4567 (Toll Free)</span>
                </div>
                <div className="flex items-center space-x-3">
                  <Mail className="h-4 w-4 text-blue-400" />
                  <span className="text-sm">support@leo7g.com</span>
                </div>
                <div className="flex items-start space-x-3">
                  <MapPin className="h-4 w-4 text-blue-400 mt-0.5" />
                  <span className="text-sm">
                    LEO7G House, Industrial Area Phase 1,<br />
                    Chandigarh - 160002, India
                  </span>
                </div>
              </div>
            </div>

            {/* Footer Links */}
            <div className="lg:col-span-4">
              <div className="grid grid-cols-2 md:grid-cols-4 gap-8">
                <div>
                  <h3 className="font-semibold text-white mb-4">Company</h3>
                  <ul className="space-y-2">
                    {footerLinks.company.map((link, index) => (
                      <li key={index}>
                        <Link 
                          href={link.href}
                          className="text-gray-300 hover:text-white transition-colors duration-200 text-sm"
                        >
                          {link.name}
                        </Link>
                      </li>
                    ))}
                  </ul>
                </div>

                <div>
                  <h3 className="font-semibold text-white mb-4">Products</h3>
                  <ul className="space-y-2">
                    {footerLinks.products.map((link, index) => (
                      <li key={index}>
                        <Link 
                          href={link.href}
                          className="text-gray-300 hover:text-white transition-colors duration-200 text-sm"
                        >
                          {link.name}
                        </Link>
                      </li>
                    ))}
                  </ul>
                </div>

                <div>
                  <h3 className="font-semibold text-white mb-4">Support</h3>
                  <ul className="space-y-2">
                    {footerLinks.support.map((link, index) => (
                      <li key={index}>
                        <Link 
                          href={link.href}
                          className="text-gray-300 hover:text-white transition-colors duration-200 text-sm"
                        >
                          {link.name}
                        </Link>
                      </li>
                    ))}
                  </ul>
                </div>

                <div>
                  <h3 className="font-semibold text-white mb-4">My Account</h3>
                  <ul className="space-y-2">
                    {footerLinks.account.map((link, index) => (
                      <li key={index}>
                        <Link 
                          href={link.href}
                          className="text-gray-300 hover:text-white transition-colors duration-200 text-sm"
                        >
                          {link.name}
                        </Link>
                      </li>
                    ))}
                  </ul>
                </div>
              </div>
            </div>
          </div>

          {/* Newsletter */}
          <div className="mt-12 pt-8 border-t border-gray-700">
            <div className="grid grid-cols-1 lg:grid-cols-2 gap-8 items-center">
              <div>
                <h3 className="text-xl font-semibold text-white mb-2">Stay Updated</h3>
                <p className="text-gray-300">
                  Get the latest updates on new products, special offers, and industry insights.
                </p>
              </div>
              <form onSubmit={handleNewsletterSubmit} className="flex space-x-2">
                <Input
                  type="email"
                  placeholder="Enter your email address"
                  className="flex-1 bg-gray-800 border-gray-600 text-white placeholder-gray-400"
                  required
                />
                <Button type="submit" className="bg-blue-600 hover:bg-blue-700">
                  <Send className="h-4 w-4 mr-2" />
                  Subscribe
                </Button>
              </form>
            </div>
          </div>
        </div>
      </div>

      {/* Payment & Certifications */}
      <div className="bg-gray-800 py-8">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
            {/* Payment Methods */}
            <div>
              <h3 className="font-semibold text-white mb-4">We Accept</h3>
              <div className="flex flex-wrap gap-3">
                {paymentMethods.map((method, index) => (
                  <Badge key={index} variant="secondary" className="bg-gray-700 text-gray-300">
                    <CreditCard className="h-3 w-3 mr-1" />
                    {method}
                  </Badge>
                ))}
              </div>
            </div>

            {/* Certifications */}
            <div>
              <h3 className="font-semibold text-white mb-4">Certifications</h3>
              <div className="flex flex-wrap gap-3">
                {certifications.map((cert, index) => (
                  <Badge key={index} variant="secondary" className="bg-gray-700 text-gray-300">
                    <Award className="h-3 w-3 mr-1" />
                    {cert}
                  </Badge>
                ))}
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Bottom Bar */}
      <div className="bg-gray-900 py-6 border-t border-gray-700">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex flex-col lg:flex-row justify-between items-center space-y-4 lg:space-y-0">
            {/* Copyright */}
            <div className="text-center lg:text-left">
              <p className="text-gray-400 text-sm">
                © 2025 LEO7G Enterprise. All rights reserved. | 
                <Link href="/privacy" className="hover:text-white ml-1">Privacy Policy</Link> | 
                <Link href="/terms" className="hover:text-white ml-1">Terms of Service</Link>
              </p>
            </div>

            {/* Social Links */}
            <div className="flex items-center space-x-4">
              <span className="text-gray-400 text-sm">Follow us:</span>
              <div className="flex space-x-3">
                {[
                  { icon: Facebook, href: 'https://facebook.com/leo7g', label: 'Facebook' },
                  { icon: Twitter, href: 'https://twitter.com/leo7g', label: 'Twitter' },
                  { icon: Instagram, href: 'https://instagram.com/leo7g', label: 'Instagram' },
                  { icon: Linkedin, href: 'https://linkedin.com/company/leo7g', label: 'LinkedIn' },
                  { icon: Youtube, href: 'https://youtube.com/leo7g', label: 'YouTube' }
                ].map((social, index) => {
                  const Icon = social.icon;
                  return (
                    <a
                      key={index}
                      href={social.href}
                      target="_blank"
                      rel="noopener noreferrer"
                      className="text-gray-400 hover:text-white transition-colors duration-200"
                      aria-label={social.label}
                    >
                      <Icon className="h-5 w-5" />
                    </a>
                  );
                })}
              </div>
            </div>

            {/* Stats */}
            <div className="flex items-center space-x-6 text-sm text-gray-400">
              <div className="flex items-center space-x-1">
                <Users className="h-4 w-4" />
                <span>50K+ Customers</span>
              </div>
              <div className="flex items-center space-x-1">
                <Building2 className="h-4 w-4" />
                <span>20+ Years</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </footer>
  );
};

export default ModernFooter;