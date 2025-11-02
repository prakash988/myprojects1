import Razorpay from 'razorpay';
import crypto from 'crypto';
import { RazorpayOrderRequest, PaymentVerificationRequest } from '@/types/razorpay';

// Initialize Razorpay instance
const razorpay = new Razorpay({
  key_id: process.env.RAZORPAY_KEY_ID!,
  key_secret: process.env.RAZORPAY_KEY_SECRET!,
});

export class RazorpayService {
  /**
   * Create a Razorpay order
   */
  static async createOrder(orderData: RazorpayOrderRequest) {
    try {
      const options = {
        amount: orderData.amount * 100, // Convert to paise
        currency: orderData.currency || 'INR',
        receipt: orderData.receipt,
        notes: orderData.notes || {},
      };

      const order = await razorpay.orders.create(options);
      return {
        success: true,
        order,
      };
    } catch (error) {
      console.error('Error creating Razorpay order:', error);
      return {
        success: false,
        error: 'Failed to create order',
      };
    }
  }

  /**
   * Verify payment signature
   */
  static verifyPaymentSignature(paymentData: PaymentVerificationRequest): boolean {
    try {
      const {
        razorpay_payment_id,
        razorpay_order_id,
        razorpay_signature,
      } = paymentData;

      const body = razorpay_order_id + '|' + razorpay_payment_id;
      
      const expectedSignature = crypto
        .createHmac('sha256', process.env.RAZORPAY_KEY_SECRET!)
        .update(body.toString())
        .digest('hex');

      return expectedSignature === razorpay_signature;
    } catch (error) {
      console.error('Error verifying payment signature:', error);
      return false;
    }
  }

  /**
   * Get payment details
   */
  static async getPaymentDetails(paymentId: string) {
    try {
      const payment = await razorpay.payments.fetch(paymentId);
      return {
        success: true,
        payment,
      };
    } catch (error) {
      console.error('Error fetching payment details:', error);
      return {
        success: false,
        error: 'Failed to fetch payment details',
      };
    }
  }

  /**
   * Refund payment
   */
  static async refundPayment(paymentId: string, amount?: number) {
    try {
      const refundData: any = {
        speed: 'normal',
      };

      if (amount) {
        refundData.amount = amount * 100; // Convert to paise
      }

      const refund = await razorpay.payments.refund(paymentId, refundData);
      return {
        success: true,
        refund,
      };
    } catch (error) {
      console.error('Error processing refund:', error);
      return {
        success: false,
        error: 'Failed to process refund',
      };
    }
  }

  /**
   * Get order details
   */
  static async getOrderDetails(orderId: string) {
    try {
      const order = await razorpay.orders.fetch(orderId);
      return {
        success: true,
        order,
      };
    } catch (error) {
      console.error('Error fetching order details:', error);
      return {
        success: false,
        error: 'Failed to fetch order details',
      };
    }
  }
}