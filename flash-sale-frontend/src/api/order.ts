import request from "./request";
import type { Order, Result } from "../types";

// 获取订单列表
export function getOrderList(): Promise<Result<Order[]>> {
  return request.get("/order/list");
}

//付款
