import { defineStore } from "pinia";
import type { User } from "../types";

export const useUserStore = defineStore("user", {
  state: () => ({
    user: null as User | null,
  }),

  actions: {
    setUser(user: User) {
      this.user = user;

      // 存入本地存储
      localStorage.setItem("user", JSON.stringify(user));
    },

    loadUser() {
      const userStr = localStorage.getItem("user");

      if (!userStr || userStr === "undefined") {
        this.user = null;
        return;
      }

      try {
        this.user = JSON.parse(userStr);
      } catch (e) {
        console.error("解析 user 失败:", userStr);
        this.user = null;
      }
    },

    logout() {
      this.user = null;

      // 清除本地存储
      localStorage.removeItem("user");
    },
  },
});
