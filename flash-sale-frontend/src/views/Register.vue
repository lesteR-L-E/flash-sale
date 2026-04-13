<template>
  <div class="page">
    <div class="card">
      <h2 class="title">用户注册</h2>

      <!-- 切换 -->
      <div class="tabs">
        <span :class="{ active: mode === 'phone' }" @click="mode = 'phone'">
          手机注册
        </span>
        <span :class="{ active: mode === 'email' }" @click="mode = 'email'">
          邮箱注册
        </span>
      </div>

      <div class="form">
        <input v-model="username" placeholder="用户名" />

        <input v-model="password" type="password" placeholder="密码（≥6位）" />

        <input
          v-model="confirmPassword"
          type="password"
          placeholder="确认密码"
        />

        <!-- 动态切换 -->
        <input v-if="mode === 'phone'" v-model="phone" placeholder="手机号" />

        <input v-if="mode === 'email'" v-model="email" placeholder="邮箱" />

        <button @click="handleRegister" :disabled="loading">
          {{ loading ? "注册中..." : "立即注册" }}
        </button>
      </div>

      <p class="login-tip">
        已有账号？
        <router-link to="/login">去登录</router-link>
      </p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { useRouter } from "vue-router";
import request from "../api/request";

const router = useRouter();

// 模式切换
const mode = ref<"phone" | "email">("phone");

// 表单
const username = ref("");
const password = ref("");
const confirmPassword = ref("");
const phone = ref("");
const email = ref("");

const loading = ref(false);

async function handleRegister() {
  if (!username.value.trim()) return alert("用户名不能为空");

  if (password.value.length < 6) return alert("密码至少6位");

  if (password.value !== confirmPassword.value) return alert("两次密码不一致");

  const phoneRegex = /^1[3-9]\d{9}$/;
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

  // 👇 关键：根据模式校验
  if (mode.value === "phone") {
    if (!phone.value.trim()) return alert("请输入手机号");
    if (!phoneRegex.test(phone.value)) return alert("手机号格式错误");
  }

  if (mode.value === "email") {
    if (!email.value.trim()) return alert("请输入邮箱");
    if (!emailRegex.test(email.value)) return alert("邮箱格式错误");
  }

  try {
    loading.value = true;

    const res = (await request.post("/user/register", {
      username: username.value,
      password: password.value,
      phone: mode.value === "phone" ? phone.value : null,
      email: mode.value === "email" ? email.value : null,
    })) as any;

    if (!res.ok) return alert(res.message || "注册失败");

    alert("注册成功");
    router.push("/login");
  } catch (e) {
    console.error(e);
    alert("服务器异常");
  } finally {
    loading.value = false;
  }
}
</script>

<style scoped>
.page {
  height: 100vh;
  background: linear-gradient(135deg, #f5f7fa, #e4ecf5);
  display: flex;
  justify-content: center;
  align-items: center;
}

.card {
  width: 360px;
  padding: 30px;
  border-radius: 12px;
  background: white;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
}

.title {
  margin-bottom: 20px;
  font-size: 22px;
  font-weight: bold;
}

.tabs {
  display: flex;
  margin-bottom: 20px;
  border-bottom: 1px solid #eee;
}

.tabs span {
  flex: 1;
  padding: 10px;
  cursor: pointer;
  color: #666;
}

.tabs .active {
  color: #ff6a00;
  border-bottom: 2px solid #ff6a00;
  font-weight: bold;
}

.form {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

input {
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 6px;
  transition: 0.2s;
}

input:focus {
  border-color: #ff6a00;
  outline: none;
}

button {
  margin-top: 10px;
  padding: 12px;
  border: none;
  border-radius: 6px;
  background: #ff6a00;
  color: white;
  font-weight: bold;
  cursor: pointer;
  transition: 0.2s;
}

button:hover {
  background: #e65c00;
}

button:disabled {
  background: #ccc;
  cursor: not-allowed;
}

.login-tip {
  margin-top: 15px;
  font-size: 14px;
}
</style>
