<template>
  <view class="avatar-container">
    <image class="avatar" :src="props.avatar" mode="aspectFill"></image>
     <!-- 未读消息标记 -->
     <view 
      v-if="unreadCount > 0" 
      class="badge"
      :class="{ 'badge-large': unreadCount >= 10 }"
    >
      {{ formatUnreadCount(unreadCount) }}
    </view>
    <view class="online-status" :class="{ 'status-online': isOnline }"></view>
  </view>
</template>

<script setup>
import { ref, watchEffect } from 'vue'

const props = defineProps({
  userId: {
    type: [String, Number],
    required: true
  },
  avatar: {
    type: String,
    default: '/static/default-avatar.png'
  },
  onlineFunc: {
    type: Function,
    required: true
  },
  unreadCount: {
    type: Number,
    default: 0
  }
})

// 格式化未读消息数量
const formatUnreadCount = (count) => {
  if (count > 99) {
    return '99+'
  }
  return count.toString()
}
const isOnline = ref(false)

// 监听在线状态
watchEffect(async () => {
  if (props.userId && props.onlineFunc) {
    isOnline.value = await props.onlineFunc(props.userId)
  }
})
</script>

<style scoped>
.avatar-container {
  position: relative;
  width: 80rpx;
  height: 80rpx;
}

.avatar {
  width: 100%;
  height: 100%;
  border-radius: 8rpx;
}

.online-status {
  position: absolute;
  right: -6rpx;
  bottom: -6rpx;
  width: 20rpx;
  height: 20rpx;
  border-radius: 50%;
  background-color: #999; /* 离线状态为灰色 */
  border: 4rpx solid #ffffff;
}

.status-online {
  background-color: #07c160; /* 在线状态为绿色 */
}

.badge {
  position: absolute;
  top: -10rpx;
  right: -10rpx;
  min-width: 32rpx;
  height: 32rpx;
  padding: 0 6rpx;
  background-color: #ff4d4f;
  border-radius: 16rpx;
  color: #fff;
  font-size: 20rpx;
  line-height: 32rpx;
  text-align: center;
  border: 2rpx solid #fff;
  box-sizing: border-box;
}

.badge-large {
  min-width: 40rpx;
  padding: 0 8rpx;
}
</style>