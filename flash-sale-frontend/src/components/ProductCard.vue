<template>
  <div class="card">
    <!-- 图片区域 -->
    <div class="image-wrapper">
      <img :src="product.mainImage" />
    </div>

    <!-- 内容区域 -->
    <div class="content">
      <h3 class="title">{{ product.name }}</h3>
      <div class="desc-wrapper">
        <p class="desc">
          {{ product.description }}
        </p>
        <div class="tooltip">
          {{ product.description }}
        </div>
      </div>

      <div class="price">
        <span class="original">￥{{ product.price }}</span>
        <span class="seckill">￥{{ product.seckillPrice }}</span>
      </div>

      <div class="bottom">
        <span class="stock">库存：{{ product.stock }}</span>
        <button @click="$emit('buy', product.id)">秒杀</button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { Product } from "../types";

defineProps<{
  product: Product;
}>();
</script>

<style scoped>
.card {
  width: 100%;
  border: 1px solid #eee;
  border-radius: 12px;
  overflow: hidden;
  background: #fff;
  transition: all 0.2s ease;
}

/* 悬浮效果 */
.card:hover {
  transform: translateY(-4px);
  box-shadow: 0 6px 16px rgba(0, 0, 0, 0.1);
}

/* 图片容器：关键点 */
.image-wrapper {
  width: 100%;
  height: 160px;
  overflow: hidden;
}

.image-wrapper img {
  width: 100%;
  height: 100%;
  object-fit: cover; /* 核心：裁剪而不是拉伸 */
}

/* 内容区域 */
.content {
  padding: 12px;
}

.title {
  font-size: 16px;
  margin: 0 0 6px;
}

.desc-wrapper {
  position: relative;
}

.desc {
  font-size: 13px;
  color: #666;
  height: 36px;
  display: -webkit-box;
  -webkit-line-clamp: 2; /* 显示2行 */
  line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.tooltip {
  position: absolute;
  left: 50%;
  bottom: calc(100% + 8px);
  transform: translateX(-50%) translateY(4px);

  max-width: 460px;
  padding: 8px 12px;

  background: rgba(30, 30, 30, 0.95);
  color: #fff;

  font-size: 12px;
  line-height: 1.5;

  border-radius: 8px;
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.2);

  opacity: 0;
  pointer-events: none;

  transition: all 0.2s ease;

  z-index: 999;
}

/* 小三角（关键细节） */
.tooltip::after {
  content: "";
  position: absolute;
  top: 100%;
  left: 50%;
  transform: translateX(-50%);

  border-width: 6px;
  border-style: solid;
  border-color: rgba(30, 30, 30, 0.95) transparent transparent transparent;
}

/* hover触发 */
.desc-wrapper:hover .tooltip {
  opacity: 1;
  transform: translateX(-50%) translateY(0);
}

/* 价格 */
.price {
  margin: 8px 0;
}

.original {
  text-decoration: line-through;
  color: #999;
  margin-right: 8px;
}

.seckill {
  color: red;
  font-weight: bold;
}

/* 底部 */
.bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

button {
  background: red;
  color: #fff;
  border: none;
  padding: 4px 10px;
  border-radius: 6px;
  cursor: pointer;
}

button:hover {
  opacity: 0.8;
}
</style>
