import request from "./request";
import type { Product, Result } from "../types";

// 获取商品列表
export function getProductList(): Promise<Result<Product[]>> {
  return request.get("/product/list");
}

// 秒杀
export const seckill = (productId: number): Promise<Result<null>> => {
  return request.post(`/seckill/${productId}`);
};
