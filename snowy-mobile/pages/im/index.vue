<template>
  <view class="im-container snowy-page">
    <!-- 顶部标签页 -->
    <view class="tab-header">
      <view
        class="tab-item"
        :class="{ active: activeTab === 'message' }"
        @tap="switchTab('message')"
      >
        消息
      </view>
      <view
        class="tab-item"
        :class="{ active: activeTab === 'contacts' }"
        @tap="switchTab('contacts')"
      >
        通讯录
      </view>
    </view>

    <!-- 消息列表 -->
		<view class="message-list" v-if="activeTab === 'message'">
			<scroll-view scroll-y class="scroll-area" :scroll-with-animation="true"  @scroll="scrolling" :scroll-top="scrollTop" ref="messageContainer">
				<view
					class="message-item"
					v-for="(item, index) in ImMessageUserVoList"
					:key="index"
					@tap="goToChat(item)"
				>
        <!-- 使用在线头像组件 -->
        <online-avatar
          :user-id="item.userId"
          :avatar="usersMap[item.userId + '']?.avatar"
          :online-func="onlineFunc"
          :unread-count="item.unreadCount"
          style="margin-right: 10rpx; left: -10rpx;"
        />
					<!-- <image class="avatar" :src="usersMap[item.userId + '']?.avatar"></image> -->
					<view class="content">
						<view class="top-line">
							<text class="name">{{ usersMap[item.userId + ""]?.name }}</text>
							<text class="time">{{ lastMessageDate(item.createTime) }}</text>
						</view>
						<view class="bottom-line">
							<text class="last-message">{{ item.content.length > 30 ? item.content.substring(0, 30) + '...' : item.content }}</text>
						</view>
					</view>
				</view>
			</scroll-view>
		</view>
    <!-- 通讯录列表 -->
    <view class="contacts-list" v-if="activeTab === 'contacts'">
      <!-- 好友分类 --> 
      <!-- <view class="contact-category" @tap="userClient = '1'">
        <image class="category-icon" src="/static/images/tabbar/msg.png"></image>
        <text class="category-name">好友</text>
        <text class="arrow"></text>
      </view> -->

      <!-- 群聊分类 -->
      <view class="contact-category" @tap="handleGroupTap ">
        <image class="category-icon" src="/static/images/tabbar/msg.png"></image>
        <text class="category-name">群聊</text>
        <text class="arrow"></text>
      </view>
    <!-- 好友列表 -->
    <scroll-view 
      scroll-y 
      class="contact-list"
      v-if="userClient === '1'"
    >
      <view 
        class="contact-item"
        v-for="friend in users[userClient]"
        :key="friend.id"
        @tap="handleContactTap(friend)"
      >
        <image class="contact-avatar" :src="friend.avatar || defaultAvatar"></image>
        <view class="contact-info">
          <text class="contact-name">{{ friend.name }}</text>
          <text class="contact-account">{{ friend.account }}</text>
        </view>
      </view>
    </scroll-view>
    <!-- 群聊列表 -->
 <!--   <scroll-view 
      scroll-y 
      class="contact-list"
      v-if="userClient === '2'"
    >
      <view 
        class="contact-item"
        v-for="group in groupsList"
        :key="group.id"
        @tap="handleGroupChatTap(group)"
      >
        <image class="contact-avatar" :src="group.avatar || defaultGroupAvatar"></image>
        <view class="contact-info">
          <text class="contact-name">{{ group.name }}</text>
          <text class="contact-account">{{ group.memberCount }}人</text>
        </view>
      </view>
    </scroll-view> -->
  </view>
  
</view>
</template>

<script setup>
import { ref, reactive, onMounted, nextTick, onUnmounted } from "vue";
import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom } from "@dcloudio/uni-app"
import store from '@/store'
import { dateTimeFormat } from './im-utils/im-date'
import imIndexApi from "./im-api/im-index-api";
import imSysUserApi from "./im-api/im-user-api";
import storage from "@/utils/storage";
import imGroupApi from "./im-api/im-group-api";
import imStore from './im-utils/im-store'
import  webSocketManager from './im-websocket/index'
import { useWebSocket } from './im-websocket/useWebSocket'
import OnlineAvatar from './components/online-avatar/index.vue'
const activeTab = ref("message");
const groupMutedList = reactive({})
const ImMessageUserVoList = reactive([]);
const users = reactive({
  1: [],
  2: [],
});
// 在线用户列表
const onlineUserList = reactive([])
// 群组列表
const groupList = reactive([])
// B端用户1 C端用户2
const userClient = ref("1");
const imageSuffix = ['png', 'jpg', 'jpeg', 'ico', 'bmp', 'gif']
const messageContainer = ref(null);
// 当前用户
const currentUser = reactive({ id: "", name: "", avatar: "" });
const usersMap = reactive({});
//聊天界面用户列表参数
const queryChatRecordParams = reactive({
  current: 1,
  size: 30,
  total: -1,
});
const scrollTop = ref(0);

const switchTab = (tab) => {
  activeTab.value = tab;
};

const onlineFunc = (data) => {
  return onlineUserList.includes(data) > 0
}

// 使用WebSocket
const { sendMessage, isConnected } = useWebSocket('im-page', (data)=>{
  const json = JSON.parse(data)
  // 处理消息...
  //messageType 3 在线用户列表  4用户上线通知 5用户离线通知
  if (json.messageType && (json.messageType == '3' || json.messageType == '4' || json.messageType == '5')) {
    if (json.messageType == '3') {
      onlineUserList.splice(0, onlineUserList.length)
    }
    if (json.messageType == '5') {
      onlineUserList.splice(
        onlineUserList.findIndex((item) => item == json.unOnlineUser),
        1
      )
    }
    if (json.onlineUserList && json.onlineUserList.length > 0) {
      onlineUserList.push(...json.onlineUserList)
    }
    return
  }

  // // messageType 0 message消息  1 群组禁言(因为不在messgae中所以单独处理) 2解除禁言
  // if (json.messageType && json.messageType == '1') {
  //   // 群组禁言 当前人的那个群 被禁言了多长时间
  //   groupMutedList[json.groupId] = new Date(json.silenceTime)
  //   return
  // } else if (json.messageType && json.messageType == '2') {
  //   // 解除禁言
  //   delete groupMutedList[json.groupId]
  //   return
  // }
  if (!json.fromUserId) return
  // 格式化时间
  if (typeof json.createTime === 'string' || typeof json.createTime === 'number') {
    json.createTime = dateTimeFormat(json.createTime)
  }

  if (json.authStatus && json.authStatus == -1) {
    notification.error({
      message: 'IM模块未授权！！！'
    })
  }

  // 更新或添加消息到ImMessageUserVoList
  updateOrCreateUserVoList(json)

  // 更新消息列表
  updateMessageListMap(json)

  // 判断消息是否是已读
  incrementUnreadCount(json);
})
const incrementUnreadCount = (json) => {
  if (json.isRecall == '1') {
    return
  }
  ImMessageUserVoList.forEach((item) => {
    if (item.userId == json.fromUserId && json.isRead == 2 && json.chatType == '1') {
      item.unreadCount += 1
    } else if (item.userId == json.toUserId && json.isRead == 2 && json.chatType == '2') {
      item.unreadCount += 1
    }
  })
}
// 修改或创建用户消息列表
const updateOrCreateUserVoList = (json) => {
  var userId =
    json.toUserId == currentUser.id ? json.fromUserId : json.fromUserId == currentUser.id ? json.toUserId : null
  if (json.chatType === '2') {
    // 群聊
    userId = json.toUserId
  }
  if (!userId) return
  // //判断此条消息是否是撤回消息
  if (json.isRecall == '1') {
    // 判断是否是最后一条消息 如果是则更新消息列表
    ImMessageUserVoList.forEach((item) => {
      if (item.userId == userId) {
        item.content = json.content
      }
    })
    return
  }
  const index = ImMessageUserVoList.findIndex((item) => item.userId == userId)
  // 是什么类型的信息
  let content = null
  if (json.type != '1') {
    let itemJson = JSON.parse(json.content)
    content = imageSuffix.indexOf(itemJson.suffix) > -1 ? '[图片]' : '[文件]' + itemJson.name
  } else {
    content = json.content
  }
  if (index === -1) {
    const message = {
      userId,
      content,
      createTime: json.createTime,
      unreadCount: 0
    }
    ImMessageUserVoList.push(message)
  } else {
    ImMessageUserVoList[index].content = content
    ImMessageUserVoList[index].createTime = json.createTime
  }

  //排序
  ImMessageUserVoList.sort((a, b) => {
    return new Date(b.createTime).getTime() - new Date(a.createTime).getTime()
  })
}

const updateMessageListMap = (json) => {
  var targetUserId = json.fromUserId == currentUser.id ? json.toUserId : json.fromUserId
  if (json.chatType === '2') {
    targetUserId = json.toUserId
  }
  if (!targetUserId) return
}

// 发送消息示例
const sendChatMessage = (content) => {
  if (!isConnected()) {
    uni.showToast({
      title: '连接已断开',
      icon: 'none'
    })
    return
  }
  
  sendMessage({
    type: 'chat',
    content
  })
}

const handleContactTap = (item) => {
  item.userId = item.id;
  goToChat(item)
}

const handleGroupTap = () => {
  imStore.setTempChatInfo(usersMap)
  uni.navigateTo({
    url: "/pages/im/contacts/groups",
  });
};

const goToChat = (item) => {
  let url = '/pages/im/chat/index?userId=' + item.userId
  if(usersMap[item.userId]?.userType == 2) {
    url = url + '&chatType=2'
  }
  // 获取聊天对象的完整信息
  // 将数据存储到 IM 模块的存储中
  imStore.setTempChatInfo(usersMap)
  uni.navigateTo({
    url: url
  })
};

const initMessageList = () => {
  // 查询当前用户的所有聊天人员列表和最后一条消息
  imIndexApi.queryChatRecord(queryChatRecordParams).then((res) => {
    ImMessageUserVoList.push(...res.records);
    queryChatRecordParams.total = res.total;
  });
};

// 初始化当前用户的好友列表
const getUserList = () => {
  imSysUserApi.imUserList().then((res) => {
    users[userClient.value].push(...res);
    // 缓存头像 节省前端内存
    res.forEach((item) => {
      item.current = -1;
      usersMap[item.id] = item;
    });
  });
  initUserInfo();
};

// 获取当前帐号信息
const initUserInfo = () => {
  let user = storage.get("userInfo");
  currentUser.id = user.id;
  currentUser.name = user.name;
  currentUser.avatar = user.avatar;
  currentUser.orgName = user.orgName;
  currentUser.positionName = user.positionName;
  usersMap[user.id+""] = currentUser;
};

// 初始化群组
const initGroupList = () => {
	groupList.splice(0, groupList.length)
	imGroupApi.imGroupListByUser({}).then((res) => {
		res.forEach((element) => {
			element.userType = 2
			groupList.push(element)
			element.current = -1
			usersMap[element.id] = element
		})
	})
}

// 监听ref 滚动到底部
const scrolling = (e) => {
  const { scrollTop, scrollHeight } = e.detail
  // 获取 scroll-view 的高度
  const query = uni.createSelectorQuery()
  query.select('.scroll-area').boundingClientRect(rect => {
    if (!rect) return
    // 判断是否滚动到底部
    if (scrollHeight - scrollTop - rect.height < 50) {
      if (
      queryChatRecordParams.total != -1 &&
      queryChatRecordParams.current * queryChatRecordParams.size >= queryChatRecordParams.total
    ) {
      return
    }
    queryChatRecordParams.current += 1
    initMessageList()
    }
  }).exec()
}

const lastMessageDate = (date) => {
  const now = new Date()
  const messageDate = new Date(date)
  
  // 转换为年月日格式便于比较
  const formatYMD = (date) => {
    return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`
  }
  // 格式化时间
  const formatTime = (date) => {
    return `${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}`
  }
  
  // 获取昨天的日期
  const yesterday = new Date(now)
  yesterday.setDate(yesterday.getDate() - 1)
  
  // 比较日期
  if (formatYMD(now) === formatYMD(messageDate)) {
    // 今天，返回时间
    return formatTime(messageDate)
  } else if (formatYMD(yesterday) === formatYMD(messageDate)) {
    // 昨天
    return '昨天'
  } else {
    // 更早的日期，返回完整日期
    return formatYMD(messageDate)
  }
}

onMounted(() => {
  webSocketManager.initWebSocket(store.getters.allEnv[store.getters.envKey].baseUrl)
})

// 处理聊天页面返回
const handleChatReturn = (data) => {
  if (data.userId) {
    handleUnreadMessages(data.userId)
  }
}

const handleUnreadMessages = (userId) => {
  ImMessageUserVoList.forEach((item) => {
    if (item.userId == userId) {
      item.unreadCount = 0
    }
  })
}

// 监听页面显示
onLoad(() => {
  uni.$on('chatPageReturn',handleChatReturn)
})

initMessageList();
getUserList();
initGroupList();

</script>

<style scoped>
.im-container {
  height: 100vh;
  background-color: #ffffff;
  display: flex;
  flex-direction: column;
  position: fixed;
  left: 0;
  right: 0;
  top: 0;
  /* 显著增加底部间距 */
  bottom: 160rpx;
  overflow: hidden;
}

.tab-header {
  display: flex;
  flex-shrink: 0;
  background-color: #ffffff;
  border-bottom: 1rpx solid #eee;
}

.tab-item {
  flex: 1;
  height: 88rpx;
  line-height: 88rpx;
  text-align: center;
  font-size: 32rpx;
  color: #333;
}

.tab-item.active {
  color: #5677fc;
  position: relative;
}
.last-message {
  font-size: 28rpx;
  color: #999;
  max-width: 450rpx;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  display: inline-block;
}


.tab-item.active::after {
  content: "";
  position: absolute;
  bottom: 0;
  left: 50%;
  transform: translateX(-50%);
  width: 120rpx;
  height: 4rpx;
  background-color: #5677fc;
}

.message-list {
  flex: 1;
  overflow: hidden;
  background-color: #fff;
  position: relative;
}

.message-item {
	display: flex;
  align-items: center;
  padding: 20rpx 10rpx;
  border-bottom: 1rpx solid #eee;
	width: 93%;
}

.avatar {
  width: 96rpx;
  height: 96rpx;
  border-radius: 12rpx;
  margin-right: 20rpx;
  flex-shrink: 0;
}

.content {
  flex: 1;
  overflow: hidden;
  width: 0; /* 关键：确保 flex 布局下的省略号正常工作 */
}

.top-line {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 6rpx;
  padding-right: 10rpx;
}

.scroll-area {
  flex: 1;
	position: absolute;
  left: 0;
  right: 0;
  top: 0;
  bottom: 0;
  padding: 0 30rpx;
  padding-bottom: 100rpx;
  margin-bottom: 50rpx;
}

.name {
  font-size: 32rpx;
  color: #333;
  flex: 1;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.time {
  font-size: 24rpx;
  color: #999;
  flex-shrink: 0;
  margin-left: 30rpx;
  min-width: 120rpx;
  text-align: right;
}

.bottom-line {
  display: flex;
  align-items: center;
  width: 100%;
}

.contacts-list {
  flex: 1;
  overflow-y: auto;
  background-color: #fff;
  /* 增加底部内边距 */
  padding-bottom: 40rpx;
}

.contact-category {
  display: flex;
  align-items: center;
  padding: 10rpx 40rpx;
  border-bottom: 1rpx solid #eee;
}

.category-icon {
  width: 80rpx;
  height: 80rpx;
  margin-right: 20rpx;
}

.category-name {
  flex: 1;
  font-size: 32rpx;
  color: #333;
}

.arrow {
  font-size: 32rpx;
  color: #999;
}

.contacts-list {
  flex: 1;
  display: flex;
  flex-direction: column;
  background-color: #f5f5f5;
}

.contact-list {
  flex: 1;
}

.contact-item {
  display: flex;
  align-items: center;
  padding: 20rpx;
  background-color: #fff;
  border-bottom: 1rpx solid #eee;
}

.contact-avatar {
  width: 80rpx;
  height: 80rpx;
  border-radius: 8rpx;
  margin-right: 20rpx;
}

.contact-info {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.contact-name {
  font-size: 28rpx;
  color: #333;
  margin-bottom: 8rpx;
}

.contact-account {
  font-size: 24rpx;
  color: #999;
}
</style>
