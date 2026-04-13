<template>
  <div class="container">
    <!-- 顶部 -->
    <div class="header">
      <button @click="goBack" class="goBackBtn">← 返回首页</button>
      <div class="user">
        Hi, <span>{{ username }}</span>
      </div>
    </div>

    <!-- 列表 -->
    <div class="list">
      <div v-for="item in orders" :key="item.id" class="order-item">
        <!-- 左 -->
        <div class="left">
          <div class="title">
            订单 #{{ item.id }}
            <span :class="['tag', statusClass(item.status)]">
              {{ statusText[item.status] }}
            </span>
          </div>

          <div class="info">数量：{{ item.quantity }}</div>
          <div class="time">创建：{{ formatTime(item.createAt) }}</div>
          <div class="time" v-if="item.paidAt">
            支付：{{ formatTime(item.paidAt) }}
          </div>
        </div>

        <!-- 中：核心 -->
        <div class="center">
          <div class="main-line">
            <!-- 商品名 -->
            <div class="product-name">
              {{ item.productName }}
            </div>

            <!-- 价格区（重构） -->
            <div class="price-area">
              <div class="price-label">实付金额</div>

              <div class="price-block">
                <span class="currency">￥</span>
                <span class="price">{{ item.price }}</span>
              </div>
            </div>
          </div>
        </div>

        <!-- 右 -->
        <div class="right">
          <button
            v-if="item.status === 'CREATED'"
            class="btn pay"
            @click="handlePay(item.id)"
          >
            立即付款
          </button>

          <button
            v-if="item.status === 'PAID'"
            class="btn cancel"
            @click="handleCancel(item.id)"
          >
            取消订单
          </button>

          <div v-if="item.status === 'REFUNDED'" class="done">已结束</div>
        </div>
      </div>
    </div>

    <!-- 空状态 -->
    <div v-if="orders.length === 0" class="empty">暂时无订单</div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRouter } from "vue-router";
import request from "../api/request";
import { useUserStore } from "../store/user";
import { getOrderList } from "../api/order";

const router = useRouter();
const userStore = useUserStore();

const username = userStore.user.username;
const orders = ref([]);

const statusText = {
  CREATED: "待支付",
  PAID: "已支付",
  REFUNDED: "已退款",
};

const fetchOrders = async () => {
  try {
    const res = await getOrderList();
    if (res.code === 200) {
      orders.value = res.data;
    }
  } catch (e) {
    console.error(e);
  }
};

const formatTime = (time) => {
  if (!time) return "";
  return time.replace("T", " ");
};

const statusClass = (status) => {
  switch (status) {
    case "CREATED":
      return "created";
    case "PAID":
      return "paid";
    case "REFUNDED":
      return "refunded";
    default:
      return "";
  }
};

const handlePay = async (id) => {
  try {
    const res = await request.post(`/order/pay/${id}`);
    if (res.code === 200) {
      alert("支付成功");
      location.reload();
    } else {
      alert(res.message);
    }
  } catch (e) {
    console.error(e);
    alert("支付失败");
  }
};

const handleCancel = async (id) => {
  try {
    const res = await request.post(`/order/cancel/${id}`);
    if (res.code === 200) {
      alert("已退款");
      location.reload();
    } else {
      alert(res.message);
    }
  } catch (e) {
    console.error(e);
    alert("操作失败");
  }
};

const goBack = () => {
  router.push("/");
};

onMounted(() => {
  fetchOrders();
});
</script>

<style scoped>
.container {
  padding: 30px;
  background: #f5f7fa;
  min-height: 100vh;
}

/* 顶部 */
.header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 20px;
}

.goBackBtn {
  padding: 6px 14px;
  border-radius: 8px;
  border: 1px solid #ddd;
  background: transparent;
  cursor: pointer;
}

.user span {
  color: #409eff;
  font-weight: bold;
}

/* 列表 */
.list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.order-item {
  display: flex;
  align-items: center;
  padding: 24px;
  background: #fff;
  border-radius: 14px;
  border: 1px solid #eee;
  transition: 0.2s;
}

.order-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 18px rgba(0, 0, 0, 0.08);
}

/* 左 */
.left {
  width: 35%;
}

.title {
  font-size: 14px;
  color: #666;
  display: flex;
  gap: 10px;
}

.info {
  color: #999;
  font-size: 13px;
}

.time {
  color: #bbb;
  font-size: 12px;
}

/* 中 */
.center {
  width: 40%;
}

/* 主行 */
.main-line {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 30px;
}

/* 商品 */
.product-name {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
}

/* 价格区 */
.price-area {
  display: flex;
  flex-direction: column;
  align-items: flex-start; /* 关键：左对齐 */
}

/* 小字标签 */
.price-label {
  font-size: 12px;
  color: #999;
  margin-bottom: 2px;
}

/* 金额 */
.price-block {
  display: flex;
  align-items: baseline;
}

.currency {
  font-size: 18px;
  color: #f56c6c;
}

.price {
  font-size: 34px;
  font-weight: 700;
  color: #f56c6c;
}

/* 右 */
.right {
  width: 25%;
  display: flex;
  justify-content: flex-end;
  align-items: center;
}

/* 标签 */
.tag {
  padding: 4px 10px;
  font-size: 12px;
  border-radius: 999px;
  color: #fff;
}

.created {
  background: #e6a23c;
}

.paid {
  background: #67c23a;
}

.refunded {
  background: #909399;
}

/* 按钮 */
.btn {
  padding: 8px 18px;
  border-radius: 8px;
  border: none;
  cursor: pointer;
}

.pay {
  background: #409eff;
  color: white;
}

.cancel {
  background: #f56c6c;
  color: white;
}

.done {
  color: #999;
}

.empty {
  text-align: center;
  color: #999;
  margin-top: 40px;
}
</style>
