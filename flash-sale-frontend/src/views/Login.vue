<template>
  <div>
    <h2>登录</h2>

    <input v-model="username" placeholder="用户名" />
    <input v-model="password" type="password" placeholder="密码" />

    <button @click="login">登录</button>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import request from "../api/request";
import { useUserStore } from "../store/user";
import { useRouter } from "vue-router";
import type { Result, User } from "../types";

const username = ref("");
const password = ref("");

const userStore = useUserStore();
const router = useRouter();

const login = async () => {
  try {
    const res = await request.post<any, Result<User>>("/user/login", {
      username: username.value,
      password: password.value,
    });

    userStore.setUser(res.data);
    router.push("/");
  } catch (err: any) {
    const msg = err || "系统错误";

    alert(msg);
  }
};
</script>
