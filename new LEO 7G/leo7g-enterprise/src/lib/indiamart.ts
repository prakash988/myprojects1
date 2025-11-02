// IndiaMART API Integration Service
// This service handles lead generation and product inquiries from IndiaMART

interface IndiaMartLead {
  UNIQUE_QUERY_ID: string;
  QUERY_TYPE: string;
  QUERY_TIME: string;
  SENDER_NAME: string;
  SENDER_EMAIL: string;
  SENDER_MOBILE: string;
  SENDER_COMPANY?: string;
  SENDER_ADDRESS?: string;
  SENDER_CITY?: string;
  SENDER_STATE?: string;
  SENDER_PINCODE?: string;
  SENDER_COUNTRY_ISO?: string;
  QUERY_PRODUCT_NAME?: string;
  QUERY_MESSAGE?: string;
  SENDER_OTHER_MOBILES?: string;
  SENDER_PHONE?: string;
  SENDER_PHONE_ALT?: string;
  CALL_DURATION?: string;
  RECEIVER_MOBILE?: string;
}

interface IndiaMartProduct {
  id: string;
  name: string;
  description: string;
  category: string;
  price: number;
  images: string[];
  specifications: Record<string, string>;
  availability: boolean;
}

interface IndiaMartApiResponse {
  success: boolean;
  message: string;
  data?: any;
  error?: string;
}

class IndiaMartService {
  private apiKey: string;
  private baseUrl: string = 'https://mapi.indiamart.com/wservce/enquiry/listing/GLUSR_MOBILE';

  constructor() {
    // API key should be stored in environment variables
    this.apiKey = process.env.INDIAMART_API_KEY || '';
    
    if (!this.apiKey) {
      console.warn('IndiaMART API key not found in environment variables');
    }
  }

  /**
   * Fetch leads from IndiaMART API
   */
  async fetchLeads(params: {
    startTime?: string;
    endTime?: string;
    limit?: number;
  } = {}): Promise<IndiaMartApiResponse> {
    try {
      const queryParams = new URLSearchParams({
        glusr_crm_key: this.apiKey,
        start_time: params.startTime || this.getDefaultStartTime(),
        end_time: params.endTime || this.getCurrentTime(),
        limit: (params.limit || 100).toString()
      });

      const response = await fetch(`${this.baseUrl}?${queryParams}`, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          'Accept': 'application/json'
        }
      });

      if (!response.ok) {
        throw new Error(`IndiaMART API error: ${response.status} ${response.statusText}`);
      }

      const data = await response.json();
      
      return {
        success: true,
        message: 'Leads fetched successfully',
        data: data
      };

    } catch (error) {
      console.error('Error fetching IndiaMART leads:', error);
      return {
        success: false,
        message: 'Failed to fetch leads',
        error: error instanceof Error ? error.message : 'Unknown error'
      };
    }
  }

  /**
   * Process and format IndiaMART lead data for our CRM
   */
  processLeadData(indiaMartLead: IndiaMartLead) {
    return {
      id: indiaMartLead.UNIQUE_QUERY_ID,
      name: indiaMartLead.SENDER_COMPANY || indiaMartLead.SENDER_NAME,
      contact: indiaMartLead.SENDER_NAME,
      email: indiaMartLead.SENDER_EMAIL,
      phone: indiaMartLead.SENDER_MOBILE,
      alternatePhone: indiaMartLead.SENDER_OTHER_MOBILES,
      company: indiaMartLead.SENDER_COMPANY,
      address: indiaMartLead.SENDER_ADDRESS,
      city: indiaMartLead.SENDER_CITY,
      state: indiaMartLead.SENDER_STATE,
      pincode: indiaMartLead.SENDER_PINCODE,
      country: indiaMartLead.SENDER_COUNTRY_ISO,
      productInquiry: indiaMartLead.QUERY_PRODUCT_NAME,
      message: indiaMartLead.QUERY_MESSAGE,
      queryType: indiaMartLead.QUERY_TYPE,
      queryTime: new Date(indiaMartLead.QUERY_TIME),
      source: 'INDIAMART',
      status: 'NEW',
      priority: this.determinePriority(indiaMartLead),
      estimatedValue: this.estimateLeadValue(indiaMartLead)
    };
  }

  /**
   * Determine lead priority based on query data
   */
  private determinePriority(lead: IndiaMartLead): 'HIGH' | 'MEDIUM' | 'LOW' {
    // High priority criteria
    if (
      lead.SENDER_COMPANY && 
      lead.QUERY_PRODUCT_NAME &&
      lead.QUERY_MESSAGE &&
      lead.QUERY_MESSAGE.length > 50
    ) {
      return 'HIGH';
    }

    // Medium priority criteria
    if (lead.SENDER_COMPANY || (lead.QUERY_MESSAGE && lead.QUERY_MESSAGE.length > 20)) {
      return 'MEDIUM';
    }

    return 'LOW';
  }

  /**
   * Estimate lead value based on product inquiry
   */
  private estimateLeadValue(lead: IndiaMartLead): number {
    const productName = lead.QUERY_PRODUCT_NAME?.toLowerCase() || '';
    const message = lead.QUERY_MESSAGE?.toLowerCase() || '';

    // Industrial/Commercial keywords suggest higher value
    const highValueKeywords = [
      'industrial', 'commercial', 'factory', 'manufacturing', 
      'bulk', 'wholesale', 'large quantity', 'business'
    ];

    // Product categories and estimated values
    const categoryValues: Record<string, number> = {
      'embroidery': 200000,
      'industrial': 500000,
      'overlock': 150000,
      'quilting': 100000,
      'sewing': 75000
    };

    let estimatedValue = 50000; // Base value

    // Check for high-value keywords
    if (highValueKeywords.some(keyword => 
      productName.includes(keyword) || message.includes(keyword)
    )) {
      estimatedValue *= 2;
    }

    // Check product categories
    for (const [category, value] of Object.entries(categoryValues)) {
      if (productName.includes(category)) {
        estimatedValue = Math.max(estimatedValue, value);
        break;
      }
    }

    // Check for quantity mentions
    const quantityMatch = message.match(/(\d+)\s*(piece|unit|machine)/i);
    if (quantityMatch) {
      const quantity = parseInt(quantityMatch[1]);
      if (quantity > 1) {
        estimatedValue *= Math.min(quantity, 10); // Cap multiplier at 10
      }
    }

    return estimatedValue;
  }

  /**
   * Get default start time (24 hours ago)
   */
  private getDefaultStartTime(): string {
    const date = new Date();
    date.setHours(date.getHours() - 24);
    return this.formatDateForAPI(date);
  }

  /**
   * Get current time
   */
  private getCurrentTime(): string {
    return this.formatDateForAPI(new Date());
  }

  /**
   * Format date for IndiaMART API (DD-MM-YYYY HH:MM:SS)
   */
  private formatDateForAPI(date: Date): string {
    const day = date.getDate().toString().padStart(2, '0');
    const month = (date.getMonth() + 1).toString().padStart(2, '0');
    const year = date.getFullYear();
    const hours = date.getHours().toString().padStart(2, '0');
    const minutes = date.getMinutes().toString().padStart(2, '0');
    const seconds = date.getSeconds().toString().padStart(2, '0');
    
    return `${day}-${month}-${year} ${hours}:${minutes}:${seconds}`;
  }

  /**
   * Sync leads with our database
   */
  async syncLeadsToDatabase(leads: any[]): Promise<{
    created: number;
    updated: number;
    errors: string[];
  }> {
    const result = {
      created: 0,
      updated: 0,
      errors: [] as string[]
    };

    for (const lead of leads) {
      try {
        const processedLead = this.processLeadData(lead);
        
        // Here you would implement the database logic
        // This is a placeholder for the actual database operations
        console.log('Processing lead:', processedLead.name);
        
        // Simulate database operation
        result.created++;
        
      } catch (error) {
        result.errors.push(
          `Failed to process lead ${lead.UNIQUE_QUERY_ID}: ${
            error instanceof Error ? error.message : 'Unknown error'
          }`
        );
      }
    }

    return result;
  }

  /**
   * Get lead statistics
   */
  async getLeadStatistics(dateRange: {
    startDate: Date;
    endDate: Date;
  }): Promise<{
    totalLeads: number;
    newLeads: number;
    convertedLeads: number;
    averageValue: number;
    topSources: Array<{ source: string; count: number }>;
  }> {
    // This would typically query your database
    // Placeholder implementation
    return {
      totalLeads: 150,
      newLeads: 25,
      convertedLeads: 8,
      averageValue: 125000,
      topSources: [
        { source: 'INDIAMART', count: 80 },
        { source: 'WEBSITE', count: 35 },
        { source: 'REFERRAL', count: 20 },
        { source: 'DIRECT', count: 15 }
      ]
    };
  }

  /**
   * Create automatic follow-up tasks for new leads
   */
  async createFollowUpTasks(leadId: string, priority: 'HIGH' | 'MEDIUM' | 'LOW') {
    const taskSchedule = {
      HIGH: [
        { delay: 0, type: 'CALL', description: 'Immediate follow-up call' },
        { delay: 1, type: 'EMAIL', description: 'Follow-up email with product catalog' },
        { delay: 3, type: 'CALL', description: 'Second follow-up call' }
      ],
      MEDIUM: [
        { delay: 2, type: 'EMAIL', description: 'Welcome email with product information' },
        { delay: 7, type: 'CALL', description: 'Follow-up call' }
      ],
      LOW: [
        { delay: 7, type: 'EMAIL', description: 'Weekly newsletter signup' }
      ]
    };

    const tasks = taskSchedule[priority];
    
    for (const task of tasks) {
      const dueDate = new Date();
      dueDate.setHours(dueDate.getHours() + (task.delay * 24));
      
      // Here you would create tasks in your task management system
      console.log(`Creating ${task.type} task for lead ${leadId}: ${task.description}`);
    }
  }
}

export default IndiaMartService;
export type { IndiaMartLead, IndiaMartProduct, IndiaMartApiResponse };