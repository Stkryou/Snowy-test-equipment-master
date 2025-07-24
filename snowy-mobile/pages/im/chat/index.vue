<template>
	<view class="chat-container snowy-page">
		<!-- 顶部导航栏 -->
		<view class="chat-header">
      <view class="back-icon" @tap="handleBack">
        <image src="../static/back.svg" mode="aspectFit" class="back-image"></image>
      </view>
      <text class="chat-title">{{usersMap[targetUserId.userId]?.name}}</text>
			<!-- 群聊设置按钮 -->
			<view 
          v-if="queryChatRecordWithUserParams.chatType === '2'" 
          class="group-setting" 
          @tap="goToGroupSetting"
        >
          <text class="iconfont icon-setting">⚙️</text>
        </view>
    </view>
		
		<!-- 聊天内容区域 -->
		<scroll-view 
    class="chat-content" 
    scroll-y 
    :scroll-top="scrollTop"
    @scrolltoupper="loadMoreMessages"
    ref="messageContainer"
		:scroll-with-animation="true"
		>
			<view class="message-list">
				<!-- 有消息时显示消息列表 -->
				<block v-if="messageListMap[targetUserId.userId] && messageListMap[targetUserId.userId].length != 0">
					<block v-for="message in messageListMap[targetUserId.userId]" :key="message.id">
						<!-- 普通消息 -->
						<view 
							v-if="message.isRecall == '2'"
							class="message-item"
							:class="{
								'message-self': message.fromUserId === currentUser.userId,
								'message-other': message.fromUserId !== currentUser.userId
							}"
						>
							<image 
								class="avatar"
								:class="{ 'avatar-self': message.fromUserId === currentUser.userId }"
								:src="usersMap[message.fromUserId]?.avatar || currentUser.avatar"
							></image>
							
							<view class="message-box-column">
								<!-- 发送者名称和时间 -->
								<view class="message-sender" 
									:class="message.fromUserId === currentUser.userId ? 'text-right' : 'text-left'"
								>
									{{ usersMap[message.fromUserId]?.name || currentUser.name }}
									<text class="message-time">{{ message.createTime }}</text>
								</view>
								
								<!-- 文本消息 -->
								<view class="message-content"  v-if="message.type == '1'" @longpress="onContextMenu($event, message)">
									<view class="message-bubble" :class="message.fromUserId === currentUser.userId ? 'float-right' : 'float-left'">
										<text class="message-text" >{{ message.content }}</text>
									</view>
								</view>
								
								<!-- 文件/图片消息 -->
								<view class="message-content" v-else @longpress="onContextMenu($event, message)">
									<view 
										class="message-bubble"
										v-for="fileInfo in [JSON.parse(message.content)]"
										:key="fileInfo.id"
										@tap="onPreview(fileInfo)"
									>
										<!-- 图片类型 -->
										<image
											v-if="imageSuffix.indexOf(fileInfo.suffix) > -1"
											:src="fileInfo.downloadPath"
											mode="widthFix"
											class="message-image"
										></image>
										
										<!-- 文件类型 -->
										<view v-else class="file-message">
                      <view style="display: flex;align-items: center;flex-direction: column">
                        <view> {{fileInfo.name.length > 30 ? fileInfo.name.substring(0, 30) + '...' : fileInfo.name  }}</view>
                        <snowy-file-view :fileList="[{url: fileInfo.downloadPath, name: fileInfo.name, ext: fileInfo.suffix}]" />
                      </view>
											<!-- <image 
												:src="getFileIcon(fileInfo.suffix)"
												mode="aspectFit"
												class="file-icon"
											></image>
											<text class="file-name">{{ fileInfo.name }}</text> -->
										</view>
									</view>
								</view>
							</view>
						</view>
						
						<!-- 撤回消息 -->
						<view v-else class="recall-message">
							<text>{{ groupRecall(message.content) }}</text>
						</view>
					</block>
				</block>
			</view>
		</scroll-view>
		
		<!-- 底部输入区域 -->
		<view class="chat-footer">
    <!-- 加号按钮 -->
    <view class="plus-btn" @tap="toggleExtPanel" :disabled="groupMutedList[targetUserId.userId]">
      <text class="iconfont icon-plus" :class="{ 'active': showExtPanel }">+</text>
    </view>
    
    <!-- 输入框区域 -->
    <view class="input-box">
      <input 
        type="text" 
        v-model="inputMessage" 
        class="message-input"
        :placeholder="groupMutedList[targetUserId.userId] ? `您已被禁言，${formatCancelSilenceDateTime()}秒后解除` : '请输入消息'"
        @confirm="sendMessage"
				@focus="handleInputFocus"
        @blur="handleInputBlur"
        @click="handleInputClick"
        @keyboardheightchange="handleKeyboardHeightChange"
        :disabled="groupMutedList[targetUserId.userId]"
      />
    </view>
    
    <!-- 发送按钮 -->
    <view class="send-btn" @tap="sendMessage" :disabled="groupMutedList[targetUserId.userId]">发送</view>
    
    <!-- 扩展面板 -->
    <view class="ext-panel" v-if="showExtPanel && !isInputFocused">
      <view class="ext-item" @tap="handleImage">
        <view class="ext-icon">
          <text class="iconfont icon-image">📷</text>
        </view>
        <text class="ext-text">图片</text>
      </view>
      
      <view class="ext-item" @tap="handleFile">
        <view class="ext-icon">
          <text class="iconfont icon-file">📎</text>
        </view>
        <text class="ext-text">文件</text>
      </view>
			<!-- <snowy-file-picker-api v-model="fileList" :map="fileMap" /> -->
			<!-- <snowy-file-view :fileList="fileList" /> -->
			<!-- <snowy-file-picker :filesList="fileList" /> -->
    </view>
  </view>
	</view>
</template>

<script setup>
import { ref, onMounted, reactive, nextTick, onUnmounted } from 'vue'
import imStore from '../im-utils/im-store'
import storage from "@/utils/storage";
import { dateTimeFormat,getUploadType } from '../im-utils/im-date'
import imIndexApi from '../im-api/im-index-api';
import imGroupMemberApi from '../im-api/im-group-member-api';
import { useWebSocket } from '../im-websocket/useWebSocket'
import fileApi from '@/api/dev/file-api'

const usersMap = reactive({})
const currentUser = reactive({})
const targetUserId = reactive({})
const messageContainer = ref(null)
const messgaeScrollHeight = ref(0)
const messageListMap = reactive({})
const groupMutedList = reactive({})
const cancelSilenceDateTime = ref(0)

const showExtPanel = ref(false)
const isInputFocused = ref(false)
const keyboardHeight = ref(0)
const setIntervalTime = ref(null)

// 聊天记录参数
const queryChatRecordWithUserParams = reactive({
	current: 1,
	size: 15,
	userId: ''
})

const imageSuffix = ['png', 'jpg', 'jpeg', 'gif']
const inputMessage = ref('')
const scrollTop = ref(0)

const formatCancelSilenceDateTime = () => {
  // 超过一分钟就用分钟加秒，如果小于一分钟就用秒
  if(cancelSilenceDateTime.value > 60) {
    return `${Math.floor(cancelSilenceDateTime.value / 60)}分${cancelSilenceDateTime.value % 60}秒`
  }
  return `${cancelSilenceDateTime.value}秒`
}

const goToGroupSetting = () => {
  uni.navigateTo({
    url: `/pages/im/contacts/group-setting?groupId=${queryChatRecordWithUserParams.userId}`
  })
}


const handleBack = () => {
	// 发送全局事件
	uni.$emit('chatPageReturn', {
		userId: targetUserId.userId,
	})
   // 添加延迟确保事件发送完成
   setTimeout(() => {
    uni.navigateBack({ delta: 1 });
  }, 50);
}
// 输入框获得焦点
const handleInputFocus = (event) => {
  isInputFocused.value = true
  showExtPanel.value = false // 关闭扩展面板
	nextTick(() => {
		scrollToBottom()
	})
}

// 输入框失去焦点
const handleInputBlur = (event) => {
  isInputFocused.value = false
}

// 输入框点击
const handleInputClick = (event) => {
  showExtPanel.value = false // 关闭扩展面板、
		// 滚动到底部
	setTimeout(() => {
		nextTick(() => {
		scrollToBottom()
	})
	}, 500)
}

// 监听键盘高度变化
const handleKeyboardHeightChange = (event) => {
  keyboardHeight.value = event.detail.height
  // 可以根据键盘高度调整页面布局
  adjustLayoutForKeyboard(event.detail.height)
	nextTick(() => {
		scrollToBottom()
	})
}

// 调整布局以适应键盘
const adjustLayoutForKeyboard = (height) => {
  // 这里可以添加调整页面布局的逻辑
  // 例如：调整消息列表的底部padding
  const messageList = document.querySelector('.message-list')
  if (messageList) {
    messageList.style.paddingBottom = `${height + 120}px` // 120px是输入框的高度
  }
}

// 切换扩展面板
const toggleExtPanel = () => {
  if (groupMutedList[targetUserId.userId]) {
    return
  }
  if (isInputFocused.value) {
    // 如果输入框有焦点，先让输入框失去焦点
    uni.hideKeyboard()
  }
  showExtPanel.value = !showExtPanel.value
}

const { sendMessage : sendMessageChat, isConnected } = useWebSocket('chat-page', (data)=>{
	let msg = JSON.parse(data);
  if(msg.messageType && msg.messageType == '1') {
    // 群组禁言
    groupMutedList[msg.groupId] = new Date(msg.silenceTime)
    setIntervalTime.value = setInterval(() => {
      cancelSilenceDateTime.value = Math.floor((new Date(msg.silenceTime) - new Date().getTime()) / 1000)
      if(cancelSilenceDateTime.value < 0) {
        cancelSilenceDateTime.value = 0
        clearInterval(setIntervalTime.value)
      }
    }, 1000)
    return
  } else if(msg.messageType && msg.messageType == '2') {
    // 解除禁言
    delete groupMutedList[msg.groupId]
    clearInterval(setIntervalTime.value)
    return
  }
	msg.createTime = dateTimeFormat(msg.createTime)
	if (msg.toUserId == targetUserId.userId) {
		messageListMap[msg.toUserId].push(msg)
	}else if(msg.fromUserId == targetUserId.userId){
		messageListMap[msg.fromUserId].push(msg)
	}
	// 滚动到底部
	nextTick(() => {
    imIndexApi.setMessageRead([{
      id: msg.id
    }]).then(res => {
      scrollToBottom()
    })
	})
})
/**
 * 文件上传api
 */
const uploadApi = (param) => {
  let uploadType = getUploadType()
  return new Promise((resolve, reject) => {
    if ('Local' == uploadType) {
      fileApi.fileUploadReturnId(param).then(data => {
        resolve(data)
      }).catch((e) => {
        reject(e)
      })
    } else if ('Aliyun' == uploadType) {
      fileApi.fileUploadAliyunReturnId(param).then(data => {
        resolve(data)
      }).catch((e) => {
        reject(e)
      })
    } else if ('Tencent' == uploadType) {
      fileApi.fileUploadTencentReturnId(param).then(data => {
        resolve(data)
      }).catch((e) => {
        reject(e)
      })
    } else {
      fileApi.fileUploadDynamicReturnId(param).then(data => {
        resolve(data)
      }).catch((e) => {
        reject(e)
      })
    }
  })
}
// 处理图片
const handleImage = () => {
  uni.chooseImage({
    count: 1,
    success: (res) => {
      // 处理选择的图片
      const tempFilePath = res.tempFiles[0].path
      // 上传或发送图片
			uploadApi({
				filePath: tempFilePath
			}).then(data => {
        fileApi.fileDetail({
          id: data
        }).then(res => {
          showExtPanel.value = !showExtPanel.value
          sendImageMessage(res,data)
        })
			})
    }
  })
}
// 发送文件信息
const sendImageMessage = (res,id) => {
  const suffix = res.suffix
  let type = '4'
  if (
    suffix == 'jpg' ||
    suffix == 'png' ||
    suffix == 'gif' ||
    suffix == 'jpeg' ||
    suffix == 'bmp' ||
    suffix == 'ico'
  ) {
    type = '2'
  } else if (suffix == 'mp4' || suffix == 'avi' || suffix == 'mov' || suffix == 'rmvb') {
    type = '3'
  }

  // 拼接消息
  const msg = {
    fromUserId: currentUser.userId,
    toUserId: targetUserId.userId,
    content: id,
    chatType: queryChatRecordWithUserParams.chatType || '1',
    type: type,
    toUserType: '2',
    fromUserType: '1'
  }
  // 发送消息
  sendMessageToWebSocket(msg)
}

// 处理文件
const handleFile = () => {
  // #ifdef H5
  uni.chooseFile({
    count: 1,
    success: (res) => {
      // 处理选择的文件
      const tempFilePath = res.tempFiles[0].path
      // 上传或发送文件
      uploadApi({
        filePath: tempFilePath
      }).then(data => {
        fileApi.fileDetail({
          id: data
        }).then(res => {
          showExtPanel.value = !showExtPanel.value
          sendImageMessage(res,data)
        })
      })
    }
  })
  // #endif
  
  // #ifdef APP-PLUS
  uni.chooseFile({
    count: 1,
    extension: ['.pdf', '.doc', '.docx', '.xls', '.xlsx'],
    success: (res) => {
      // 处理选择的文件
      const tempFilePath = res.tempFiles[0].path
      // 上传或发送文件
			uploadApi({
				filePath: tempFilePath
			}).then(data => {
        fileApi.fileDetail({
          id: data
        }).then(res => {
          showExtPanel.value = !showExtPanel.value
          sendImageMessage(res,data)
        })
			})
    }
  })
  // #endif
}

// 发送消息
const sendMessage = (content,type = '1') => {
  // 检查是否选择了聊天对象
  if (!targetUserId.userId) {
    uni.showToast({
      title: '请选择聊天对象',
      icon: 'none'
    })
    return
  }

  // 检查消息内容
  if (!inputMessage.value.trim()) {
    return
  }

  // 构造消息对象
  const messageData = {
    fromUserId: currentUser.userId,
    toUserId: targetUserId.userId,
    content: inputMessage.value,
    chatType: queryChatRecordWithUserParams.chatType || '1',
    type: '1', // 文本消息类型
    toUserType: '2',
    fromUserType: '1'
  }

  // 发送消息
  sendMessageToWebSocket(messageData)
  
  // 清空输入框
  inputMessage.value = ''
}

// 发送消息到WebSocket
const sendMessageToWebSocket = (messageData) => {
  if (!isConnected()) {
    uni.showToast({
      title: '连接已断开',
      icon: 'none'
    })
    return
  }

  // 生成消息ID
  const messageId = `msg_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`

  // 构造完整的消息对象
  const fullMessage = {
    messageId,
    ...messageData,
    sendTime: Date.now(),
    status: 'sending'
  }

  // 发送消息
  sendMessageChat({
    cmd: 'chat_message',
    data: fullMessage
	})
}


// 滚动到底部
const scrollToBottom = () => {
	const query = uni.createSelectorQuery()
	query.select('.message-list').boundingClientRect()
	query.select('.chat-content').boundingClientRect()
	query.exec((res) => {
		if (res[0] && res[1]) {
			scrollTop.value = res[0].height - res[1].height
		}
	})
}

// 加载更多消息
const loadMoreMessages = (e) => {
	if(!usersMap[targetUserId.userId].total){
		usersMap[targetUserId.userId].total = 0
	}
	// 加载以前的消息 处理数据错乱问题
	if (e.detail.direction=='top' && usersMap[targetUserId.userId].total > 0) {
		if (
			queryChatRecordWithUserParams.current * queryChatRecordWithUserParams.size >= usersMap[targetUserId.userId].total ||
			usersMap[targetUserId.userId].total == 0
		) {
			return
		}
		const query = uni.createSelectorQuery()
		query.select('.message-list').boundingClientRect()
		query.select('.chat-content').boundingClientRect()
		query.exec((res) => {
		})
		queryChatRecordWithUserParams.current += 1
		usersMap[targetUserId.userId].current = queryChatRecordWithUserParams.current
		selectMessageList()
	}
}

// 查询消息记录
const selectMessageList = async () => {
	return new Promise((resolve, reject) => {
		if (!targetUserId.userId || queryChatRecordWithUserParams.userId == '') {
			reject('请选择聊天对象')
		}
		if (messageContainer.value) {
			messgaeScrollHeight.value = messageContainer.value.scrollHeight
		} else {
			messgaeScrollHeight.value = 0
		}
		imIndexApi.queryChatRecordWithUser(queryChatRecordWithUserParams).then((res) => {
			if (!messageListMap[targetUserId.userId] || usersMap[targetUserId.userId].current == -1) {
				messageListMap[targetUserId.userId] = []
			}
			messageListMap[targetUserId.userId].unshift(...res.records)
			if (!usersMap[targetUserId.userId]) {
			    usersMap[targetUserId.userId] = {};
			}
			usersMap[targetUserId.userId]['total'] = res.total;
			
			if (queryChatRecordWithUserParams.current == 1) {
				scrollToBottom()
			}
			usersMap[targetUserId.userId].current = queryChatRecordWithUserParams.current
			resolve()
		})
	})
}
// 滚动到指定位置
const scrollToPosition = () => {
  nextTick(() => {
    const query = uni.createSelectorQuery()
    query.select('.message-list').boundingClientRect()
    query.select('.chat-content').boundingClientRect()
    query.exec((res) => {
      if (res[0] && res[1]) {
        // 计算需要滚动的距离
        const scrollDistance = res[0].height - res[1].height
        // 更新 scrollTop 值
        scrollTop.value = scrollDistance
      }
    })
  })
}

const getFileIcon = (suffix) => {
  // 文件图标逻辑...
}

const groupRecall = (content) => {
  return `${content}`
}


const onContextMenu = (event, message) => {
  // 长按菜单逻辑...
	// 计算是否可以撤回（2分钟内）
  const canRecall = () => {
    const now = new Date().getTime()
    const messageTime = new Date(message.createTime).getTime()
    return (now - messageTime) <= 2 * 60 * 1000 && message.fromUserId === currentUser.userId
  }
  
  // 准备菜单项
  let menuItems = ['复制']
  if (canRecall()) {
    menuItems.push('撤回')
  }
  
  // 显示操作菜单
  uni.showActionSheet({
    itemList: menuItems,
    success: (res) => {
      switch (menuItems[res.tapIndex]) {
        case '复制':
          handleCopy(message)
          break
        case '撤回':
          handleRecall(message)
          break
      }
    }
  })
}

// 复制消息
const handleCopy = (message) => {
	uni.setClipboardData({
		data: message.content,
		success: function () {
			uni.showToast({
				title: '复制成功',
				icon: 'none'
			})
		}
	})
}

// 撤回消息
const handleRecall = (msg) => {
	//调用撤回接口
	imIndexApi.recallMessage({ id: msg.id }).then((res) => {
		notification.success({
			message: '撤回成功'
		})
	})
}

const onPreview = (fileInfo) => {
  // 预览逻辑...
	let imgsArray = [];
	imgsArray[0] = fileInfo.downloadPath;
	uni.previewImage({
		current: 0,
		urls: imgsArray,
	});
}

const initGroupMemberMuted = () => {
	imGroupMemberApi.imGroupMemberMuteList({}).then((res) => {
		res.forEach((item) => {
			groupMutedList[item.groupId] = item.silenceTime
      setIntervalTime.value = setInterval(() => {
        cancelSilenceDateTime.value = Math.floor((new Date(item.silenceTime) - new Date().getTime()) / 1000)
        if(cancelSilenceDateTime.value < 0) {
          cancelSilenceDateTime.value = 0
          clearInterval(setIntervalTime.value)
        }
      }, 1000)
		})
	})
}

onMounted(() => {
	const pages = getCurrentPages()
	
	const currentPage = pages[pages.length - 1]
	const { userId, chatType } = currentPage.$page.options
	
	targetUserId.userId = userId
	// 从 IM 存储中获取数据
	const tempChatInfo = imStore.getTempChatInfo()
		if (tempChatInfo) {
			Object.keys(tempChatInfo).forEach(key => {
				usersMap[key] = tempChatInfo[key]
				usersMap[key].current = -1	
				usersMap[key].total = 0
			})
		}
		let user = storage.get("userInfo");
		currentUser.userId = user.id;
		queryChatRecordWithUserParams.userId = targetUserId.userId;
		
		if (chatType) {
			queryChatRecordWithUserParams.chatType = chatType
		}

    initGroupMemberMuted()
		selectMessageList().then(() => {
			// 初始滚动到底部
			scrollToBottom()
		})
	})
</script>

<style scoped>
.chat-container {
	display: flex;
	flex-direction: column;
	height: 100vh;
	background-color: #f7f7f7;
}

.chat-title {
	font-size: 32rpx;
	color: #333;
}

.chat-content {
	flex: 1; /* 占据剩余空间 */
  height: 0; /* 关键：设置高度为0，让flex: 1生效 */
  overflow-y: scroll;
  padding: 3rpx;
  position: relative;
  z-index: 0;
	-webkit-overflow-scrolling: touch; /* 增加 iOS 滚动流畅度 */
}

.message-item {
	display: flex;
  margin-bottom: 30rpx;
  padding: 0 8rpx;
}

.message-self {
	flex-direction: row-reverse;
  padding-left: 80rpx; /* 给自己发送的消息左侧留出空间 */
}

.avatar {
	width: 80rpx;
  height: 80rpx;
  border-radius: 8rpx;
  flex-shrink: 0; /* 防止头像被压缩 */
}

.avatar-self {
	margin-right: 0;
	margin-left: 20rpx;
}
.message-content {
  flex-direction: column;
}

.message-bubble {
  display: inline-block; /* 关键：使气泡宽度跟随内容 */
  max-width: 100%; 
  padding: 20rpx;
  border-radius: 8rpx;
  word-break: break-all; /* 允许在任意字符间断行 */
  white-space: pre-wrap; /* 保留空格和换行 */
}
.message-self .message-bubble {
  background-color: #e6f7ff;
}

.message-other .message-bubble {
  background-color: #fff;
	margin-left: 15rpx;
}

.message-other {
  padding-right: 100rpx; /* 给他人发送的消息右侧留出空间 */
}

.message-self {
  flex-direction: row-reverse;
	
}

.message-self .message-bubble {
  margin-left: 20rpx; /* 自己发送的消息与头像的间距 */
}

.message-text {
	font-size: 28rpx;
	color: #333;
	word-break: break-all;
}

.chat-footer {
  position: relative;
  bottom: 0;
  left: 0;
  right: 0;
  display: flex;
  align-items: center;
  padding: 20rpx;
  background-color: #f8f8f8;
  border-top: 1rpx solid #eee;
}

.plus-btn {
  width: 64rpx;
  height: 64rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20rpx;
}

.icon-plus {
  font-size: 48rpx;
  color: #666;
  transition: transform 0.3s;
}

.icon-plus.active {
  transform: rotate(45deg);
}

.input-box {
  flex: 1;
  background-color: #fff;
  border-radius: 8rpx;
  padding: 0 20rpx;
}

.message-input {
  height: 64rpx;
  width: 100%;
  font-size: 28rpx;
}

.ext-panel {
  position: absolute;
  bottom: 100%;
  left: 0;
  right: 0;
  padding: 30rpx;
  background-color: #f8f8f8;
  display: flex;
  flex-wrap: wrap;
  animation: slideUp 0.3s ease;
}

.ext-item {
  width: 160rpx;
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-right: 30rpx;
  margin-bottom: 30rpx;
}

.ext-icon {
  width: 100rpx;
  height: 100rpx;
  background-color: #fff;
  border-radius: 20rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 16rpx;
}

.ext-icon .iconfont {
  font-size: 48rpx;
  color: #666;
}

.ext-text {
  font-size: 24rpx;
  color: #999;
}

@keyframes slideUp {
  from {
    transform: translateY(100%);
    opacity: 0;
  }
  to {
    transform: translateY(0);
    opacity: 1;
  }
}

.send-btn {
	width: 120rpx;
	height: 72rpx;
	line-height: 72rpx;
	text-align: center;
	background-color: #5677fc;
	color: #fff;
	margin-left: 30rpx;
	border-radius: 8rpx;
	font-size: 28rpx;
}

.chat-header {
  position: relative;
  height: 88rpx;
  line-height: 88rpx;
  text-align: center;
  background-color: #fff;
  border-bottom: 1rpx solid #eee;
}
.back-image {
  width: 44rpx;
  height: 44rpx;
}

.back-icon {
  position: absolute;
  left: 30rpx;
  width: 88rpx;
  height: 88rpx;
  display: flex;
  align-items: center;
}

/* 确保标题居中 */
.chat-title {
  font-size: 32rpx;
  color: #333;
  padding: 0 88rpx; /* 左右预留返回按钮的空间 */
}

.message-box-column {
  display: flex;
  flex-direction: column;
  max-width: 90%;
}

.message-sender {
  font-size: 24rpx;
  color: #6b6767;
  margin-bottom: 3rpx;
  padding: 0 10rpx;
}

.text-right {
  text-align: right;
}

.text-left {
  text-align: left;
}

.message-time {
  font-size: 23rpx;
  margin-left: 16rpx;
}

.message-image {
  max-width: 400rpx;
  border-radius: 8rpx;
  display: block; /* 防止图片底部有额外空隙 */
}

.message-bubble .message-image {
  margin: -10rpx; /* 抵消气泡框的padding */
}

.file-message {
  display: flex;
  align-items: center;
  padding: 20rpx;
  background: #fff;
  border-radius: 8rpx;
  max-width: 500rpx; /* 文件消息的最大宽度 */
}

.file-icon {
  width: 80rpx;
  height: 80rpx;
  flex-shrink: 0; /* 防止图标被压缩 */
  margin-right: 20rpx;
}

.file-name {
	font-size: 28rpx;
  color: #333;
  flex: 1;
  overflow: hidden;
  text-overflow: ellipsis; /* 文件名过长时显示省略号 */
  white-space: nowrap;
}

.recall-message {
	text-align: center;
  color: #999;
  font-size: 24rpx;
  padding: 10rpx 0;
}

.message-list {
  padding: 10rpx
}

.float-right {
  float: right;
}

.float-left {
  float: left;
	margin-left: 10px
}

.group-setting {
  position: absolute;
  right: 30rpx;
  top: 50%;
  transform: translateY(-50%);
  width: 80rpx;
  height: 88rpx;
  display: flex;
  align-items: center;
  justify-content: flex-end;
}

.icon-setting {
  font-size: 40rpx;
  color: #333;
}

</style>
