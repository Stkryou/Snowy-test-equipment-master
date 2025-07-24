<template>
  <view class="groups-container">
    <!-- 顶部导航 -->
    <view class="header">
      <view class="back-icon" @tap="handleBack">
        <image src="../static/back.svg" mode="aspectFit" class="back-image"></image>
      </view>
      <text class="title">群聊</text>
    </view>

    <!-- 群聊列表 -->
    <view class="group-list">
      <view 
        class="group-item" 
        v-for="group in groupList" 
        :key="group.id"
        @tap="goToChat(group)"
      >
        <image class="group-avatar" :src="group.avatar"></image>
        <view class="group-info">
          <text class="group-name">{{group.name}}</text>
        </view>
      </view>
    </view>
	<!-- 添加悬浮按钮 -->
	  <view
	    class="float-button"
	    @tap="handleCreateGroup"
	  >
	    <text class="plus-icon">+</text>
	  </view>
	</view>
  </view>
</template>

<script setup>
import { onShow } from "@dcloudio/uni-app"
import { reactive } from 'vue'
import imGroupApi from '../im-api/im-group-api'
import imStore from '../im-utils/im-store'

const groupList = reactive([])
const usersMap = reactive({})
const handleBack = () => {
  uni.navigateBack()
  imStore.setTempChatInfo(usersMap)
}

const handleCreateGroup = () => {
  uni.navigateTo({
    url: "/pages/im/contacts/create-group",
  });
};
const goToChat = (group) => {
  imStore.setTempChatInfo(usersMap)
  uni.navigateTo({
    url: `/pages/im/chat/index?userId=${group.id}&chatType=2`
  })
}

// 初始化群组
const initGroupList = () => {
  groupList.splice(0, groupList.length)
  const tempChatInfo = imStore.getTempChatInfo()
  Object.assign(usersMap, tempChatInfo)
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

onShow(()=>{
	initGroupList()
})

</script>

<style scoped>
.groups-container {
  min-height: 100vh;
  background-color: #f7f7f7;
}

.header {
  position: relative;
  height: 88rpx;
  line-height: 88rpx;
  text-align: center;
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

.back-image {
  width: 44rpx;
  height: 44rpx;
}

.plus-icon {
  color: #fff;
  font-size: 60rpx;
  font-weight: 300;
}

.float-button {
  position: fixed;
  right: 30rpx;
  bottom: 130rpx;
  width: 100rpx;
  height: 100rpx;
  background-color: #5677fc;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 4rpx 8rpx rgba(0, 0, 0, 0.1);
}
.title {
  font-size: 32rpx;
  color: #333;
}

.group-list {
  padding: 20rpx;
}

.group-item {
  display: flex;
  align-items: center;
  padding: 20rpx;
  background-color: #fff;
  margin-bottom: 10rpx;
  border-radius: 12rpx;
}

.group-avatar {
  width: 80rpx;
  height: 80rpx;
  border-radius: 12rpx;
  margin-right: 20rpx;
}

.group-info {
  flex: 1;
}

.group-name {
  font-size: 28rpx;
  color: #333;
  margin-bottom: 8rpx;
}

</style>