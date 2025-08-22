<template>
  <view class="create-group-container">
    <!-- 顶部导航 -->
    <view class="header">
      <view class="back-icon" @tap="handleBack">
        <image src="../static/back.svg" mode="aspectFit" class="back-image"></image>
      </view>
      <text class="title">创建群聊</text>
      <text class="confirm-btn" :class="{ 'btn-active': selectedUsers.length > 0 }" @tap="handleCreateGroup">
        完成({{selectedUsers.length}})
      </text>
    </view>

    <!-- 搜索框 -->
    <view class="search-box">
      <view class="search-input">
        <text class="search-icon">🔍</text>
        <input 
          type="text" 
          v-model="searchKey" 
          placeholder="搜索" 
          @input="handleSearch"
        />
      </view>
    </view>

    <!-- 好友列表 -->
    <scroll-view class="friend-list" scroll-y>
      <view 
        class="friend-item" 
        v-for="friend in friendList" 
        :key="friend.id"
        @tap="toggleSelect(friend)"
      >
        <view class="friend-info">
          <image class="avatar" :src="friend.avatar"></image>
          <text class="name">{{friend.name}}</text>
        </view>
        <view class="checkbox" :class="{ 'checked': isSelected(friend) }">
          <text v-if="isSelected(friend)" class="check-icon">✓</text>
        </view>
      </view>
    </scroll-view>
  </view>

</template>

<script setup>
import { ref, computed } from 'vue'
import imUserApi from '../im-api/im-user-api'
import imGroupApi from '../im-api/im-group-api'
import defaultImage from '/static/default-avatar.png'
const defaultAvatar = defaultImage.defaultAvatar
const searchKey = ref('')
const selectedUsers = ref([])
const friendList = ref([])

// 获取好友列表
const getFriendList = async () => {
  try {
    const data = await imUserApi.imUserList()
    friendList.value = data.map(item => ({
      id: item.id,
      name: item.name,
      avatar: item.avatar || defaultAvatar
    }))
  } catch (error) {
    console.error('获取好友列表失败:', error)
    uni.showToast({
      title: '获取好友列表失败',
      icon: 'none'
    })
  }
}

// 处理搜索
const handleSearch = () => {
  // 实现搜索逻辑
  if (!searchKey.value) {
    getFriendList()
    return
  }
  
  const keyword = searchKey.value.toLowerCase()
  friendList.value = friendList.value.filter(friend =>
    friend.name.toLowerCase().includes(keyword)
  )
}

// 选择/取消选择好友
const toggleSelect = (friend) => {
  const index = selectedUsers.value.findIndex(user => user.id === friend.id)
  if (index === -1) {
    selectedUsers.value.push(friend)
  } else {
    selectedUsers.value.splice(index, 1)
  }
}

// 检查是否已选择
const isSelected = (friend) => {
  return selectedUsers.value.some(user => user.id === friend.id)
}

// 返回上一页
const handleBack = () => {
  uni.navigateBack()
}
// 创建群聊
const handleCreateGroup = async () => {
  if (selectedUsers.value.length === 0) {
    uni.showToast({
      title: '请选择群成员',
      icon: 'none'
    })
    return
  }
  
// 弹出输入框让用户输入群名称
const defaultGroupName = `群聊(${selectedUsers.value.length + 1})`
  uni.showModal({
    title: '设置群名称',
    content: '',
    editable: true,
    placeholderText: defaultGroupName,
    success: async (res) => {
      if (res.confirm) {
        try {
          // 创建群组
          const groupData = {
            name: res.content || defaultGroupName, // 如果用户没有输入，使用默认名称
            avatar: defaultAvatar,
            receiverIdList: selectedUsers.value.map(user => user.id)
          }
          
          const groupResult = await imGroupApi.imGroupSubmitForm(groupData)
          // 创建成功后跳转到群聊页面
          uni.navigateTo({
            url: `/pages/im/contacts/groups`
          })
          
          uni.showToast({
            title: '创建成功',
            icon: 'success'
          })
        } catch (error) {
          console.error('创建群聊失败:', error)
          uni.showToast({
            title: '创建群聊失败',
            icon: 'none'
          })
        }
      }
    }
  })
}

// 页面加载时获取好友列表
getFriendList()
</script>

<style scoped>
.back-image {
  width: 44rpx;
  height: 44rpx;
}
.create-group-container {
  min-height: 100vh;
  background-color: #f7f7f7;
}

.header {
  position: relative;
  height: 88rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #fff;
  border-bottom: 1rpx solid #eee;
}

.back-icon {
  position: absolute;
  left: 30rpx;
  width: 88rpx;
  height: 88rpx;
  display: flex;
  align-items: center;
}

.title {
  font-size: 32rpx;
  color: #333;
}

.confirm-btn {
  position: absolute;
  right: 30rpx;
  font-size: 28rpx;
  color: #999;
}

.btn-active {
  color: #07c160;
}

.search-box {
  padding: 20rpx;
  background-color: #fff;
}

.search-input {
  display: flex;
  align-items: center;
  height: 72rpx;
  padding: 0 20rpx;
  background-color: #f5f5f5;
  border-radius: 8rpx;
}

.search-icon {
  margin-right: 10rpx;
  font-size: 28rpx;
}

.search-input input {
  flex: 1;
  height: 100%;
  font-size: 28rpx;
}

.friend-list {
  height: calc(100vh - 280rpx);
}

.friend-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 20rpx;
  background-color: #fff;
  border-bottom: 1rpx solid #f5f5f5;
}

.friend-info {
  display: flex;
  align-items: center;
}

.avatar {
  width: 80rpx;
  height: 80rpx;
  border-radius: 8rpx;
  margin-right: 20rpx;
}

.name {
  font-size: 32rpx;
  color: #333;
}

.checkbox {
  width: 40rpx;
  height: 40rpx;
  border: 2rpx solid #ddd;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.checked {
  background-color: #5677fc;
  border-color: #5677fc;
}

.check-icon {
  color: #fff;
  font-size: 24rpx;
}


</style>