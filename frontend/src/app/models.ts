export type UserRole = 'CUSTOMER' | 'ADMIN';
export type PaymentMethod = 'CREDIT_CARD' | 'PIX' | 'BOLETO';

export interface User {
  id: string;
  name: string;
  email: string;
  role: UserRole;
}

export interface Product {
  id: string;
  name: string;
  price: number;
  stock: number;
}

export interface OrderItem {
  productId: string;
  productName: string;
  quantity: number;
  unitPrice: number;
}

export interface Order {
  id: string;
  userId: string;
  items: OrderItem[];
  total: number;
  paymentMethod: PaymentMethod;
  status: 'CREATED' | 'PAID' | 'CANCELLED';
  createdAt: string;
}
