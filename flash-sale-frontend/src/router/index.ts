import { createRouter, createWebHistory } from "vue-router";

import ProductList from "../views/ProductList.vue";
import Auth from "../views/Auth.vue";
import Detail from "../views/Detail.vue";

const routes = [
  { path: "/", component: ProductList },
  { path: "/auth", component: Auth },
  { path: "/detail", component: Detail },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
