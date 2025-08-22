import { getToken } from '@/utils/auth'

class WebSocketManager {
  constructor() {
    this.websocket = null
    this.isReconnecting = false
    this.reconnectTimer = null
    this.isReconnectingNum = 0
    this.isReconnectingRun = false
    this.closeWebSocketAsync = false
    this.messageCallbacks = new Map()
    this.uri = ''
  }

  static instance = null

  static getInstance() {
    if (!this.instance) {
      this.instance = new WebSocketManager()
    }
    return this.instance
  }

  initWebSocket(uri) {
    
    this.uri = uri
	console.log("uri",uri)
    let url = uri.replace('https', 'ws').replace('http', 'ws') + '/ws/im' + '?token=' + getToken()
    console.log("uri",uri,url)
    if (this.websocket) return

    this.websocket = uni.connectSocket({
      url: url,
      complete: () => {}
    })

    this.initWebSocketListeners()
  }

  initWebSocketListeners() {
    this.websocket.onOpen(() => {
      this.closeWebSocketAsync = false
      uni.showToast({
        title: '初始化IM成功',
        icon: 'success'
      })
      this.isReconnectingNum = 0
      this.isReconnecting = false
      this.isReconnectingRun = false
      this.reconnectTimer && clearTimeout(this.reconnectTimer)
    })

    uni.onSocketError(() => {
      if (this.closeWebSocketAsync) return
      
      if (this.isReconnectingNum <= 5) {
        uni.showToast({
          title: `IM连接异常,${this.isReconnectingNum > 0 ? '连接失败重连中...' : '准备重新连接'}`,
          icon: 'none'
        })
      }
      
      this.isReconnectingRun && this.reconnect()
    })

    uni.onSocketMessage((res) => {
      if (res.data === 'ok') return
      // 广播消息给所有注册的回调
      this.messageCallbacks.forEach(callback => {
        callback(res.data)
      })
    })

     this.websocket.onClose((res) => {
      if (res.code === 1000) {
        uni.showToast({
          title: 'IM连接关闭',
          icon: 'success'
        })
      } else {
        !this.isReconnectingRun && this.reconnect()
      }
    })
  }

  reconnect() {
    if (this.isReconnecting) return
    
    this.reconnectTimer && clearTimeout(this.reconnectTimer)
    this.isReconnectingRun = true
    
    this.reconnectTimer = setTimeout(() => {
      this.isReconnectingNum++
      this.websocket = null
      this.initWebSocket(this.uri)
      this.isReconnecting = false
      this.isReconnectingRun = false
    }, 4000)
  }

  sendMessage(data) {
    try {
       this.websocket.onMessage({
        data: JSON.stringify(data.data),
        fail: () => {
          uni.showToast({
            title: 'IM发送消息失败',
            icon: 'none'
          })
          this.reconnect()
        }
      })
    } catch (e) {
      uni.showToast({
        title: 'IM发送消息失败',
        icon: 'none'
      })
      this.reconnect()
    }
  }

  registerMessageCallback(pageId, callback) {
    this.messageCallbacks.set(pageId, callback)
  }

  removeMessageCallback(pageId) {
    this.messageCallbacks.delete(pageId)
  }

  closeWebSocket() {
    this.isReconnecting = true
     this.websocket.onClose()
  }

  isConnected() {
    return this.websocket !== null
  }
}

// 创建单例
const webSocketManager = new WebSocketManager()

// 导出单例
export default webSocketManager
