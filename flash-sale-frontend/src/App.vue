<script setup lang="ts">
import { onMounted } from "vue";
import { useUserStore } from "./store/user";

const userStore = useUserStore();

onMounted(() => {
  userStore.loadUser();
});
</script>

<template>
  <router-view />
</template>

<style>
body {
  margin: 0;
}
</style>
