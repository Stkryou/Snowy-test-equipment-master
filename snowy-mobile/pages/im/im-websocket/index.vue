<template>
  <view>
    <!-- 这个组件不需要任何模板内容，因为它只处理WebSocket逻辑 -->
  </view>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import tool from '@/utils/tool'
import { prefixUrl } from '../../utils/request'

const websocketInstance = ref(null)
const isReconnecting = ref(false)
const reconnectTimer = ref(null)
const onMessageCallback = ref(null)
const isReconnectingNum = ref(0)
const isReconnectingRun = ref(false)
const closeWebSocketAsync = ref(false)

const props = defineProps({
  uri: {
    type: String,
    default: ''
  }
})

const emit = defineEmits(['setWebSocket'])

// 重连方法
const reconnect = () => {
  if (isReconnecting.value) return
  
  reconnectTimer.value && clearTimeout(reconnectTimer.value)
  isReconnectingRun.value = true
  
  reconnectTimer.value = setTimeout(() => {
    isReconnectingNum.value++
    websocketInstance.value = null
    initWebSocket()
    isReconnecting.value = false
    isReconnectingRun.value = false
  }, 4000)
}

const initWebSocket = () => {
  let url = props.uri.replace('https', 'ws').replace('http', 'ws') + 
           prefixUrl('/ws/im') + '?token=' + tool.data.get('TOKEN')
           
  if (websocketInstance.value) return

  // 创建WebSocket连接
  websocketInstance.value = uni.connectSocket({
    url: url,
    complete: () => {}
  })

  // 监听WebSocket连接打开
  uni.onSocketOpen(() => {
    closeWebSocketAsync.value = false
    uni.showToast({
      title: '初始化IM成功',
      icon: 'success'
    })
    
    isReconnectingNum.value = 0
    isReconnecting.value = false
    isReconnectingRun.value = false
    reconnectTimer.value && clearTimeout(reconnectTimer.value)
    emit('setWebSocket', websocketInstance.value)
  })

  // 监听WebSocket错误
  uni.onSocketError(() => {
    if (closeWebSocketAsync.value) return
    
    if (isReconnectingNum.value <= 5) {
      uni.showToast({
        title: `IM连接异常,${isReconnectingNum.value > 0 ? '连接失败重连中...' : '准备重新连接'}`,
        icon: 'none'
      })
    }
    
    emit('setWebSocket', null)
    isReconnectingRun.value && reconnect()
  })

  // 监听WebSocket接收到服务器的消息
  uni.onSocketMessage((res) => {
    if (res.data === 'ok') return
    if (onMessageCallback.value) {
      onMessageCallback.value(res.data)
    }
  })

  // 监听WebSocket关闭
  uni.onSocketClose((res) => {
    if (res.code === 1000) {
      uni.showToast({
        title: 'IM连接关闭',
        icon: 'success'
      })
    } else {
      !isReconnectingRun.value && reconnect()
    }
  })

  // 添加发送消息方法
  if (websocketInstance.value) {
    websocketInstance.value.setMessageCallback = (callback) => {
      onMessageCallback.value = callback
    }
    
    websocketInstance.value.sendWebSocketMessage = (data) => {
      const msg = JSON.stringify(data)
      try {
        uni.sendSocketMessage({
          data: msg,
          fail: () => {
            uni.showToast({
              title: 'IM发送消息失败',
              icon: 'none'
            })
            reconnect()
          }
        })
      } catch (e) {
        uni.showToast({
          title: 'IM发送消息失败',
          icon: 'none'
        })
        reconnect()
      }
    }
  }
}

// 关闭WebSocket连接
const closeWebSocket = () => {
  isReconnecting.value = true
  uni.closeSocket()
}

onMounted(() => {
  initWebSocket()
})

onUnmounted(() => {
  if (closeWebSocketAsync.value) return
  closeWebSocketAsync.value = true
  closeWebSocket()
})

// 页面卸载前关闭连接
onBeforeUnmount(() => {
  closeWebSocket()
})

// 暴露方法给父组件
defineExpose({
  initWebSocket,
  closeWebSocket,
  websocketInstance
})
</script>