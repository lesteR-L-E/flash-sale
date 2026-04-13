<template>
  <div class="page">
    <div class="card">
      <!-- 一级切换 -->
      <div class="switch">
        <span :class="{ active: mode === 'login' }" @click="mode = 'login'">
          登录
        </span>
        <span
          :class="{ active: mode === 'register' }"
          @click="mode = 'register'"
        >
          注册
        </span>
      </div>

      <!-- 滑动 -->
      <div class="slider" :style="sliderStyle">
        <!-- 登录 -->
        <div class="panel">
          <h2>欢迎登录</h2>

          <!-- 二级切换 -->
          <div class="tabs">
            <span
              :class="{ active: loginType === 'phone' }"
              @click="loginType = 'phone'"
              >手机号</span
            >
            <span
              :class="{ active: loginType === 'email' }"
              @click="loginType = 'email'"
              >邮箱</span
            >
          </div>

          <input
            v-if="loginType === 'phone'"
            v-model="loginForm.phone"
            placeholder="手机号"
          />

          <input
            v-if="loginType === 'email'"
            v-model="loginForm.email"
            placeholder="邮箱"
          />

          <input
            v-model="loginForm.password"
            type="password"
            placeholder="密码"
          />

          <button @click="handleLogin">登录</button>
        </div>

        <!-- 注册 -->
        <div class="panel">
          <h2>创建账号</h2>

          <div class="tabs">
            <span
              :class="{ active: registerType === 'phone' }"
              @click="registerType = 'phone'"
              >手机号</span
            >
            <span
              :class="{ active: registerType === 'email' }"
              @click="registerType = 'email'"
              >邮箱</span
            >
          </div>

          <input v-model="registerForm.username" placeholder="用户名" />

          <input
            v-model="registerForm.password"
            type="password"
            placeholder="密码"
          />
          <input
            v-model="registerForm.confirmPassword"
            type="password"
            placeholder="确认密码"
          />

          <input
            v-if="registerType === 'phone'"
            v-model="registerForm.phone"
            placeholder="手机号"
          />

          <input
            v-if="registerType === 'email'"
            v-model="registerForm.email"
            placeholder="邮箱"
          />

          <div class="code-row">
            <input
              v-model="registerForm.code"
              placeholder="验证码"
              class="code-input"
            />
            <button
              class="code-btn"
              :disabled="countdown > 0"
              @click="sendCode"
            >
              {{ countdown > 0 ? `${countdown}s` : "发送" }}
            </button>
          </div>

          <button @click="handleRegister">注册</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from "vue";
import request from "../api/request";
import { useUserStore } from "../store/user";
import { useRouter, useRoute } from "vue-router";
import type { Result, User } from "../types";
import { watch } from "vue";

// 一级模式（支持路由传参）
const route = useRoute();
const mode = ref<"login" | "register">(
  (route.query.mode as "login" | "register") || "login",
);

// 二级模式
const loginType = ref<"phone" | "email">("phone");
const registerType = ref<"phone" | "email">("phone");

const router = useRouter();
const userStore = useUserStore();

// 登录表单
const loginForm = ref({
  phone: "",
  email: "",
  password: "",
});

// 注册表单
const registerForm = ref({
  username: "",
  password: "",
  confirmPassword: "",
  phone: "",
  email: "",
  code: "", // 验证码
});

// 滑动动画
const sliderStyle = computed(() => ({
  transform: mode.value === "login" ? "translateX(0%)" : "translateX(-50%)",
}));

// 登录
const handleLogin = async () => {
  if (!loginForm.value.password) return alert("请输入密码");

  let payload: any;

  if (loginType.value === "phone") {
    if (!loginForm.value.phone) return alert("请输入手机号");
    payload = {
      phone: loginForm.value.phone,
      password: loginForm.value.password,
    };
  } else {
    if (!loginForm.value.email) return alert("请输入邮箱");
    payload = {
      email: loginForm.value.email,
      password: loginForm.value.password,
    };
  }

  try {
    const res = await request.post<any, Result<User>>("/user/login", payload);
    userStore.setUser(res.data);
    router.push("/");
  } catch (err: any) {
    alert(err || "登录失败");
  }
};

const countdown = ref(0);

// 注册
const handleRegister = async () => {
  if (!registerForm.value.username) return alert("请输入用户名");
  if (registerForm.value.password.length < 6) return alert("密码至少6位");

  if (registerForm.value.password !== registerForm.value.confirmPassword) {
    return alert("密码不一致");
  }

  if (!registerForm.value.code) return alert("请输入验证码");

  let payload: any = {
    username: registerForm.value.username,
    password: registerForm.value.password,
    code: registerForm.value.code,
  };

  if (registerType.value === "phone") {
    if (!registerForm.value.phone) return alert("请输入手机号");
    payload.phone = registerForm.value.phone;
  } else {
    if (!registerForm.value.email) return alert("请输入邮箱");
    payload.email = registerForm.value.email;
  }

  try {
    await request.post("/user/register", payload);
    alert("注册成功");

    mode.value = "login";
  } catch (err: any) {
    alert(err || "注册失败");
  }
};

const sendCode = async () => {
  if (countdown.value > 0) return;

  if (!registerForm.value.phone && !registerForm.value.email) {
    alert("手机或邮箱必须填写一个");
    return;
  }

  await request.post("/user/sendCode", {
    phone: registerForm.value.phone,
    email: registerForm.value.email,
  });

  alert("验证码已发送");

  countdown.value = 60;

  const timer = setInterval(() => {
    countdown.value--;
    if (countdown.value <= 0) clearInterval(timer);
  }, 1000);
};

watch(registerType, () => {
  registerForm.value.phone = "";
  registerForm.value.email = "";
  registerForm.value.code = "";
});
</script>

<style scoped>
.page {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #f5f7fa, #e4ecf5);
}

.card {
  width: 380px;
  overflow: hidden;
  border-radius: 12px;
  background: white;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
}

/* 顶部切换 */
.switch {
  display: flex;
  border-bottom: 1px solid #eee;
}

.switch span {
  flex: 1;
  padding: 12px;
  text-align: center;
  cursor: pointer;
  color: #666;
}

.switch .active {
  color: #ff6a00;
  border-bottom: 2px solid #ff6a00;
  font-weight: bold;
}

/* 滑动容器 */
.slider {
  display: flex;
  width: 200%;
  transition: transform 0.4s ease;
}

/* 每一页 */
.panel {
  width: 50%;
  padding: 30px;
  box-sizing: border-box;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

input {
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 6px;
}

input:focus {
  border-color: #ff6a00;
  outline: none;
}

button {
  margin-top: 10px;
  padding: 12px;
  background: #ff6a00;
  color: white;
  border: none;
  border-radius: 6px;
  font-weight: bold;
  cursor: pointer;
}

.tabs {
  display: flex;
  margin-bottom: 10px;
}

.tabs span {
  flex: 1;
  padding: 8px;
  text-align: center;
  cursor: pointer;
  color: #666;
}

.tabs .active {
  color: #ff6a00;
  font-weight: bold;
  border-bottom: 2px solid #ff6a00;
}

.code-row {
  display: flex;
  gap: 8px;
}

.code-input {
  flex: 3;
}

.code-btn {
  flex: 1;
  padding: 0;
  font-size: 12px;
}
</style>
