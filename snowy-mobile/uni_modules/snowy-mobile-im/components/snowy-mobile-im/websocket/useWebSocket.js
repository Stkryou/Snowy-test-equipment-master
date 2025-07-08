import { onMounted, onUnmounted } from 'vue'
import webSocketManager from './index'

export function useWebSocket(pageId, messageCallback) {
  onMounted(() => {
    webSocketManager.registerMessageCallback(pageId, messageCallback)
  })

  onUnmounted(() => {
    webSocketManager.removeMessageCallback(pageId)
  })

  return {
    sendMessage: (data) => webSocketManager.sendMessage(data),
    isConnected: () => webSocketManager.isConnected()
  }
}