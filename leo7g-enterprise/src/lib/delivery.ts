// Delivery tracking service for multiple logistics providers
export interface DeliveryProvider {
  id: string;
  name: string;
  trackingUrlPattern: string;
  apiEndpoint?: string;
  apiKey?: string;
  supportedServices: string[];
}

export interface TrackingEvent {
  timestamp: string;
  status: string;
  description: string;
  location?: string;
  code?: string;
}

export interface DeliveryStatus {
  orderId: string;
  trackingNumber: string;
  provider: string;
  currentStatus: 'pending' | 'picked_up' | 'in_transit' | 'out_for_delivery' | 'delivered' | 'failed' | 'returned';
  estimatedDelivery?: string;
  actualDelivery?: string;
  events: TrackingEvent[];
  lastUpdated: string;
  recipientName?: string;
  recipientAddress?: string;
  recipientPhone?: string;
}

export interface ShippingRates {
  provider: string;
  service: string;
  estimatedDays: number;
  cost: number;
  currency: string;
}

export interface ShippingRequest {
  fromAddress: {
    name: string;
    phone: string;
    address: string;
    city: string;
    state: string;
    pincode: string;
    country: string;
  };
  toAddress: {
    name: string;
    phone: string;
    address: string;
    city: string;
    state: string;
    pincode: string;
    country: string;
  };
  package: {
    weight: number; // in kg
    length: number; // in cm
    width: number;
    height: number;
    value: number; // in rupees
    description: string;
  };
  serviceType: 'standard' | 'express' | 'priority';
  codAmount?: number; // Cash on delivery amount
  insurance?: boolean;
}

class DeliveryService {
  private static providers: Record<string, DeliveryProvider> = {
    'bluedart': {
      id: 'bluedart',
      name: 'Blue Dart',
      trackingUrlPattern: 'https://www.bluedart.com/tracking/{trackingNumber}',
      apiEndpoint: 'https://api.bluedart.com/v1',
      supportedServices: ['standard', 'express', 'priority']
    },
    'dtdc': {
      id: 'dtdc',
      name: 'DTDC',
      trackingUrlPattern: 'https://www.dtdc.in/tracking/{trackingNumber}',
      apiEndpoint: 'https://api.dtdc.in/v2',
      supportedServices: ['standard', 'express']
    },
    'fedex': {
      id: 'fedex',
      name: 'FedEx',
      trackingUrlPattern: 'https://www.fedex.com/fedextrack/?tracknumbers={trackingNumber}',
      apiEndpoint: 'https://api.fedex.com/v1',
      supportedServices: ['standard', 'express', 'priority']
    },
    'dhl': {
      id: 'dhl',
      name: 'DHL',
      trackingUrlPattern: 'https://www.dhl.com/in-en/home/tracking/tracking-express.html?submit=1&tracking-id={trackingNumber}',
      apiEndpoint: 'https://api.dhl.com/v1',
      supportedServices: ['express', 'priority']
    },
    'indiapost': {
      id: 'indiapost',
      name: 'India Post',
      trackingUrlPattern: 'https://www.indiapost.gov.in/_layouts/15/DOP.Portal.Tracking/TrackConsignment.aspx?tracknumber={trackingNumber}',
      supportedServices: ['standard']
    },
    'ecom': {
      id: 'ecom',
      name: 'Ecom Express',
      trackingUrlPattern: 'https://ecomexpress.in/tracking/?awb={trackingNumber}',
      apiEndpoint: 'https://api.ecomexpress.in/v1',
      supportedServices: ['standard', 'express']
    },
    'delhivery': {
      id: 'delhivery',
      name: 'Delhivery',
      trackingUrlPattern: 'https://www.delhivery.com/track/{trackingNumber}',
      apiEndpoint: 'https://api.delhivery.com/v1',
      supportedServices: ['standard', 'express']
    }
  };

  // Get shipping rates from multiple providers
  static async getShippingRates(request: ShippingRequest): Promise<ShippingRates[]> {
    const rates: ShippingRates[] = [];

    try {
      // Calculate distance-based rates (simplified logic)
      const baseRates = this.calculateBaseRates(request);
      
      for (const [providerId, provider] of Object.entries(this.providers)) {
        if (provider.supportedServices.includes(request.serviceType)) {
          const rate = baseRates[providerId] || baseRates.default;
          
          rates.push({
            provider: provider.name,
            service: request.serviceType,
            estimatedDays: this.getEstimatedDeliveryDays(providerId, request.serviceType, request),
            cost: rate,
            currency: 'INR'
          });
        }
      }

      // Sort by cost (ascending)
      return rates.sort((a, b) => a.cost - b.cost);
    } catch (error) {
      console.error('Error getting shipping rates:', error);
      return [];
    }
  }

  // Create shipping label and get tracking number
  static async createShipment(request: ShippingRequest, providerId: string): Promise<{
    trackingNumber: string;
    labelUrl?: string;
    estimatedDelivery: string;
  } | null> {
    try {
      const provider = this.providers[providerId];
      if (!provider) {
        throw new Error(`Provider ${providerId} not found`);
      }

      // In a real implementation, you would call the provider's API
      // For now, we'll simulate the response
      const trackingNumber = this.generateTrackingNumber(providerId);
      const estimatedDays = this.getEstimatedDeliveryDays(providerId, request.serviceType, request);
      const estimatedDelivery = new Date();
      estimatedDelivery.setDate(estimatedDelivery.getDate() + estimatedDays);

      // Simulate API call
      await new Promise(resolve => setTimeout(resolve, 1000));

      return {
        trackingNumber,
        labelUrl: `https://api.example.com/labels/${trackingNumber}.pdf`,
        estimatedDelivery: estimatedDelivery.toISOString()
      };
    } catch (error) {
      console.error('Error creating shipment:', error);
      return null;
    }
  }

  // Track shipment status
  static async trackShipment(trackingNumber: string, providerId?: string): Promise<DeliveryStatus | null> {
    try {
      // If provider not specified, try to detect from tracking number format
      if (!providerId) {
        providerId = this.detectProvider(trackingNumber);
      }

      const provider = this.providers[providerId || ''];
      if (!provider) {
        throw new Error('Provider not found or could not be detected');
      }

      // In a real implementation, you would call the provider's tracking API
      // For now, we'll simulate tracking data
      const simulatedStatus = this.generateSimulatedTrackingData(trackingNumber, providerId!);
      
      return simulatedStatus;
    } catch (error) {
      console.error('Error tracking shipment:', error);
      return null;
    }
  }

  // Get tracking URL for customer
  static getTrackingUrl(trackingNumber: string, providerId: string): string {
    const provider = this.providers[providerId];
    if (!provider) {
      return '#';
    }

    return provider.trackingUrlPattern.replace('{trackingNumber}', trackingNumber);
  }

  // Bulk track multiple shipments
  static async bulkTrackShipments(trackingData: Array<{ trackingNumber: string; providerId: string }>): Promise<DeliveryStatus[]> {
    const results: DeliveryStatus[] = [];

    for (const item of trackingData) {
      const status = await this.trackShipment(item.trackingNumber, item.providerId);
      if (status) {
        results.push(status);
      }
      // Add delay to avoid rate limiting
      await new Promise(resolve => setTimeout(resolve, 200));
    }

    return results;
  }

  // Get available providers
  static getAvailableProviders(): DeliveryProvider[] {
    return Object.values(this.providers);
  }

  // Validate address using pincode
  static async validateAddress(pincode: string): Promise<{
    valid: boolean;
    city?: string;
    state?: string;
    deliverable?: boolean;
    cod?: boolean;
  }> {
    try {
      // In a real implementation, you would call a pincode validation API
      // For now, we'll simulate validation
      const pincodeData = await this.simulatePincodeValidation(pincode);
      return pincodeData;
    } catch (error) {
      console.error('Error validating address:', error);
      return { valid: false };
    }
  }

  // Calculate serviceability
  static async checkServiceability(fromPincode: string, toPincode: string, providerId: string): Promise<{
    serviceable: boolean;
    estimatedDays?: number;
    codAvailable?: boolean;
    restrictions?: string[];
  }> {
    try {
      const provider = this.providers[providerId];
      if (!provider) {
        return { serviceable: false };
      }

      // Simulate serviceability check
      const isServiceable = await this.simulateServiceabilityCheck(fromPincode, toPincode, providerId);
      
      return {
        serviceable: isServiceable.serviceable,
        estimatedDays: isServiceable.estimatedDays,
        codAvailable: isServiceable.codAvailable,
        restrictions: isServiceable.restrictions
      };
    } catch (error) {
      console.error('Error checking serviceability:', error);
      return { serviceable: false };
    }
  }

  // Private helper methods
  private static calculateBaseRates(request: ShippingRequest): Record<string, number> {
    const weight = request.package.weight;
    const value = request.package.value;
    
    // Calculate distance factor (simplified)
    const distanceFactor = this.calculateDistanceFactor(
      request.fromAddress.pincode,
      request.toAddress.pincode
    );

    const baseRate = Math.max(50, weight * 25 + (value * 0.01)) * distanceFactor;

    return {
      'bluedart': baseRate * 1.3,
      'dtdc': baseRate * 1.0,
      'fedex': baseRate * 1.5,
      'dhl': baseRate * 1.8,
      'indiapost': baseRate * 0.6,
      'ecom': baseRate * 0.9,
      'delhivery': baseRate * 0.95,
      'default': baseRate
    };
  }

  private static calculateDistanceFactor(fromPincode: string, toPincode: string): number {
    // Simplified distance calculation based on pincode
    const from = parseInt(fromPincode.substring(0, 2));
    const to = parseInt(toPincode.substring(0, 2));
    const distance = Math.abs(from - to);
    
    if (distance === 0) return 1.0; // Same state
    if (distance <= 5) return 1.2; // Adjacent states
    if (distance <= 10) return 1.5; // Regional
    return 2.0; // Pan-India
  }

  private static getEstimatedDeliveryDays(providerId: string, serviceType: string, request: ShippingRequest): number {
    const baseDays: Record<string, Record<string, number>> = {
      'bluedart': { standard: 3, express: 2, priority: 1 },
      'dtdc': { standard: 4, express: 3, priority: 2 },
      'fedex': { standard: 2, express: 1, priority: 1 },
      'dhl': { standard: 3, express: 2, priority: 1 },
      'indiapost': { standard: 7, express: 5, priority: 3 },
      'ecom': { standard: 4, express: 3, priority: 2 },
      'delhivery': { standard: 4, express: 3, priority: 2 }
    };

    const base = baseDays[providerId]?.[serviceType] || 5;
    const distanceFactor = this.calculateDistanceFactor(
      request.fromAddress.pincode,
      request.toAddress.pincode
    );

    return Math.ceil(base * (distanceFactor > 1.5 ? 1.5 : 1.0));
  }

  private static generateTrackingNumber(providerId: string): string {
    const prefixes: Record<string, string> = {
      'bluedart': 'BD',
      'dtdc': 'DT',
      'fedex': 'FX',
      'dhl': 'DH',
      'indiapost': 'IP',
      'ecom': 'EC',
      'delhivery': 'DL'
    };

    const prefix = prefixes[providerId] || 'TK';
    const timestamp = Date.now().toString().slice(-8);
    const random = Math.random().toString(36).substring(2, 6).toUpperCase();
    
    return `${prefix}${random}`;
  }

  private static detectProvider(trackingNumber: string): string | null {
    const patterns: Record<string, RegExp> = {
      'bluedart': /^BD\d{8}[A-Z]{4}$/,
      'dtdc': /^DT\d{8}[A-Z]{4}$/,
      'fedex': /^FX\d{8}[A-Z]{4}$/,
      'dhl': /^DH\d{8}[A-Z]{4}$/,
      'indiapost': /^IP\d{8}[A-Z]{4}$/,
      'ecom': /^EC\d{8}[A-Z]{4}$/,
      'delhivery': /^DL\d{8}[A-Z]{4}$/
    };

    for (const [providerId, pattern] of Object.entries(patterns)) {
      if (pattern.test(trackingNumber)) {
        return providerId;
      }
    }

    return null;
  }

  private static generateSimulatedTrackingData(trackingNumber: string, providerId: string): DeliveryStatus {
    const statuses = ['pending', 'picked_up', 'in_transit', 'out_for_delivery', 'delivered'];
    const currentStatusIndex = Math.floor(Math.random() * statuses.length);
    const currentStatus = statuses[currentStatusIndex] as DeliveryStatus['currentStatus'];

    const events: TrackingEvent[] = [];
    const baseTime = Date.now() - (24 * 60 * 60 * 1000 * 3); // 3 days ago

    // Generate events up to current status
    for (let i = 0; i <= currentStatusIndex; i++) {
      const eventTime = new Date(baseTime + (i * 24 * 60 * 60 * 1000));
      events.push({
        timestamp: eventTime.toISOString(),
        status: statuses[i],
        description: this.getStatusDescription(statuses[i]),
        location: i === 0 ? "Mumbai, MH" : "Distribution Hub",
        code: `${statuses[i].toUpperCase()}_${i}`
      });
    }

    const estimatedDelivery = new Date();
    estimatedDelivery.setDate(estimatedDelivery.getDate() + (5 - currentStatusIndex));

    return {
      orderId: `ORD-${Date.now()}`,
      trackingNumber,
      provider: this.providers[providerId].name,
      currentStatus,
      estimatedDelivery: currentStatus === 'delivered' ? undefined : estimatedDelivery.toISOString(),
      actualDelivery: currentStatus === 'delivered' ? events[events.length - 1].timestamp : undefined,
      events,
      lastUpdated: new Date().toISOString(),
      recipientName: 'Rajesh Kumar',
      recipientAddress: '123 MG Road, Pune, MH 411001',
      recipientPhone: '+91 98765 43210'
    };
  }

  private static getStatusDescription(status: string): string {
    const descriptions: Record<string, string> = {
      'pending': 'Order confirmed and being prepared for shipment',
      'picked_up': 'Package picked up from seller',
      'in_transit': 'In transit to destination hub',
      'out_for_delivery': 'Out for delivery',
      'delivered': 'Delivered successfully',
      'failed': 'Delivery attempt failed',
      'returned': 'Package returned to sender'
    };

    return descriptions[status] || 'Status update';
  }

  private static async simulatePincodeValidation(pincode: string): Promise<{
    valid: boolean;
    city?: string;
    state?: string;
    deliverable?: boolean;
    cod?: boolean;
  }> {
    // Simulate API delay
    await new Promise(resolve => setTimeout(resolve, 300));

    // Simple validation - check if pincode is 6 digits
    if (!/^\d{6}$/.test(pincode)) {
      return { valid: false };
    }

    // Mock data based on pincode ranges
    const stateMap: Record<string, { state: string; cod: boolean }> = {
      '11': { state: 'Delhi', cod: true },
      '12': { state: 'Haryana', cod: true },
      '40': { state: 'Maharashtra', cod: true },
      '56': { state: 'Karnataka', cod: true },
      '60': { state: 'Tamil Nadu', cod: true },
      '50': { state: 'Telangana', cod: true }
    };

    const prefix = pincode.substring(0, 2);
    const stateInfo = stateMap[prefix] || { state: 'Unknown', cod: false };

    return {
      valid: true,
      city: `City-${Math.random().toString(36).substr(2, 5)}`,
      state: stateInfo.state,
      deliverable: true,
      cod: stateInfo.cod
    };
  }

  private static async simulateServiceabilityCheck(fromPincode: string, toPincode: string, providerId: string): Promise<{
    serviceable: boolean;
    estimatedDays?: number;
    codAvailable?: boolean;
    restrictions?: string[];
  }> {
    // Simulate API delay
    await new Promise(resolve => setTimeout(resolve, 300));

    const restrictions: string[] = [];
    
    // Some providers don't service remote areas
    if (providerId === 'dhl' && (toPincode.startsWith('79') || toPincode.startsWith('85'))) {
      return {
        serviceable: false,
        restrictions: ['Remote area not serviceable']
      };
    }

    // Some restrictions for certain pincodes
    if (toPincode.startsWith('19')) {
      restrictions.push('High security area - ID verification required');
    }

    const distanceFactor = this.calculateDistanceFactor(fromPincode, toPincode);
    const estimatedDays = Math.ceil(3 * distanceFactor);

    return {
      serviceable: true,
      estimatedDays,
      codAvailable: !['dhl', 'fedex'].includes(providerId),
      restrictions: restrictions.length > 0 ? restrictions : undefined
    };
  }
}

export default DeliveryService;


