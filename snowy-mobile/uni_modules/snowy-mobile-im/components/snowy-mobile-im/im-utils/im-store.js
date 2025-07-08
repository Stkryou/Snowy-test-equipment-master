let tempChatInfo = null

export default {
  // 设置临时聊天信息
  setTempChatInfo(info) {
    tempChatInfo = info
  },
  
  // 获取临时聊天信息
  getTempChatInfo() {
    const info = tempChatInfo
    tempChatInfo = null  // 获取后清空
    return info
  }
}