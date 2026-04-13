export interface Product {
  id: number;
  name: string;
  description: string;
  mainImage: string;
  price: number;
  seckillPrice: number;
  stock: number;
}

export interface User {
  id: number;
  username: string;
}

export interface Order {
  id: number;
  productName: string;
  userId: number;
  productId: number;
  quantity: number;
  price: number;
  status: string;
  createAt: Date;
  paidAt: Date;
  refundedAt: Date;
}

export interface Result<T> {
  code: number;
  data: T;
  message: string;
}
