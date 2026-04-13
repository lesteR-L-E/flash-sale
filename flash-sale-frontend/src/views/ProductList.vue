<template>
  <div class="page">
    <div class="container">
      <!-- 顶部导航 -->
      <div class="navbar">
        <div class="logo">⚡ 秒杀系统</div>

        <div class="user-area">
          <template v-if="userStore.user">
            <span class="welcome">Hi, {{ userStore.user.username }}</span>
            <button class="btn ghost" @click="showDetail">查看详情</button>
            <button class="btn ghost" @click="logout">退出</button>
          </template>

          <template v-else>
            <button class="btn ghost" @click="goLogin">登录</button>
            <button class="btn primary" @click="goRegister">注册</button>
          </template>
        </div>
      </div>

      <!-- 标题 -->
      <div class="banner">
        <h1>🔥 限时秒杀</h1>
        <p>库存有限 · 先到先得</p>
      </div>

      <!-- 商品列表 -->
      <div class="grid">
        <div v-for="item in products" :key="item.id" class="card">
          <ProductCard :product="item" @buy="handleBuy" />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from "vue";
import { getProductList, seckill } from "../api/product";
import ProductCard from "../components/ProductCard.vue";
import { useUserStore } from "../store/user";
import type { Product } from "../types";
import { useRouter } from "vue-router";

const router = useRouter();
const userStore = useUserStore();
const products = ref<Product[]>([]);

const goLogin = () => router.push("/auth?mode=login");
const goRegister = () => router.push("/auth?mode=register");
const logout = () => userStore.logout();
const showDetail = () => router.push("/detail");

const loadData = async () => {
  const res = await getProductList();
  products.value = res.data;
};

const handleBuy = async (productId: number) => {
  if (!userStore.user) {
    router.push("/auth?mode=login");
    return;
  }

  try {
    await seckill(productId);
    alert("🎉 抢购成功！");
  } catch (err: any) {
    alert(err || "抢购失败");
  }

  await loadData();
};

onMounted(loadData);
</script>

<style scoped>
.page {
  min-height: 100vh;
  padding: 20px;

  background: linear-gradient(135deg, #eef2ff, #f8fafc);
}

.container {
  max-width: 1200px;
  margin: 0 auto;
}

/* ===== 导航栏 ===== */
.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;

  background: white;
  padding: 15px 25px;

  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
}

.logo {
  font-weight: bold;
  font-size: 20px;
}

.user-area {
  display: flex;
  align-items: center;
  gap: 10px;
}

.welcome {
  color: #555;
}

/* ===== Banner ===== */
.banner {
  margin: 30px 0;
  text-align: center;
}

.banner h1 {
  font-size: 32px;
  margin-bottom: 5px;
}

.banner p {
  color: #888;
}

.grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
  gap: 50px;
  width: 100%;
}

/* ===== 按钮 ===== */
.btn {
  padding: 6px 14px;
  border-radius: 8px;
  cursor: pointer;
  border: none;
  font-size: 14px;
}

.btn.primary {
  background: #ff6a00;
  color: white;
}

.btn.primary:hover {
  background: #ff6a00;
}

.btn.ghost {
  background: transparent;
  border: 1px solid #ddd;
}
</style>
