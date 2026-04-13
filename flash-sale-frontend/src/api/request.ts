import axios from "axios";
import type { Result } from "../types";

const request = axios.create({
  baseURL: "http://localhost:8080",
  timeout: 5000,
  withCredentials: true,
});

// 泛型封装
request.interceptors.response.use(
  (res) => {
    const result = res.data as Result<any>;

    if (result.code !== 200) {
      return Promise.reject(result.message || "Error");
    }

    return result as any;
  },
  (err) => {
    console.error(err);
    return Promise.reject(err);
  },
);

export default request;
