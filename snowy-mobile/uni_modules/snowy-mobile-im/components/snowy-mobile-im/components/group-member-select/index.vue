<template>
  <view class="member-select">
    <!-- 顶部导航栏 -->
    <view class="nav-bar">
      <view class="back-icon" @tap="handleBack">
        <image src="../../static/back.svg" mode="aspectFit" class="back-image"></image>
      </view>
      <text class="title">选择联系人</text>
    </view>
    <!-- 搜索框 -->
    <view class="search-box">
      <view class="search-input">
        <text class="iconfont icon-search">🔍</text>
        <input 
          v-model="searchKey"
          placeholder="搜索" 
          @input="handleSearch"
        />
      </view>
    </view>

    <!-- 用户列表 -->
    <scroll-view 
      class="user-list"
      scroll-y
      @scrolltolower="loadMore"
    >
      <checkbox-group @change="handleSelect">
        <view 
          class="user-item"
          v-for="user in userList" 
          :key="user.id"
        >
          <view class="user-info">
            <image 
              class="avatar" 
              :src="user.avatar || '/static/img/default-avatar.png'" 
              mode="aspectFill"
            />
            <text class="name">{{ user.name }}</text>
          </view>
          <checkbox 
            :value="user.id"
            :checked="selectedIds.includes(user.id)"
          />
        </view>
      </checkbox-group>

      <!-- 加载状态 -->
      <view class="load-more" v-if="loading">
        <text>加载中...</text>
      </view>
    </scroll-view>

    <!-- 底部按钮 -->
    <view class="footer">
      <view class="selected-count" v-if="selectedIds.length">
        已选择 {{selectedIds.length}} 人
      </view>
      <button 
        class="confirm-btn" 
        :disabled="!selectedIds.length"
        @tap="confirmSelect"
      >
        确定
      </button>
    </view>
  </view>
</template>

<script setup>
import { ref, onMounted, onUnmounted, getCurrentInstance } from 'vue'
import imUserApi from '../../im-api/im-user-api'
import imGroupApi from '../../im-api/im-group-api'
const searchKey = ref('')
const userList = ref([])
const selectedIds = ref([])
const loading = ref(false)
const pageNo = ref(1)
const pageSize = ref(20)
const hasMore = ref(true)
const existingMembers = ref([]) // 已有成员ID列表
const groupId = ref('')

// 获取用户列表
const getUserList = async (isLoadMore = false) => {
  if(!isLoadMore) {
    pageNo.value = 1
    userList.value = []
  }
  
  loading.value = true
  try {
    const params = {
      pageNo: pageNo.value,
      pageSize: pageSize.value,
      searchKey: searchKey.value
    }
    
    const res = await imUserApi.imUserList(params)
    
    // 过滤掉已有成员
    const filteredList = res.filter(user => !existingMembers.value.includes(user.id))
    
    if(isLoadMore) {
      userList.value.push(...filteredList)
    } else {
      userList.value = filteredList
    }
    
    hasMore.value = res.length === pageSize.value
  } catch(err) {
    console.error(err)
  }
  loading.value = false
}

// 搜索
const handleSearch = () => {
  getUserList()
}

// 加载更多
const loadMore = () => {
  if(loading.value || !hasMore.value) return
  pageNo.value++
  getUserList(true)
}

// 选择用户
const handleSelect = (e) => {
  selectedIds.value = e.detail.value
}

// 确认选择
const confirmSelect = () => {
  const selectedUsers = userList.value.filter(user => selectedIds.value.includes(user.id))
  let userIds = [...existingMembers.value, ...selectedUsers.map(user => user.id)]
  const params = {
    id: groupId.value,
    receiverIdList: userIds
  }
  imGroupApi.imGroupSubmitForm(params,true).then(() => {
    uni.showToast({
      title: '添加成功',
      icon: 'none'
    })
    uni.navigateBack()
  }).catch(() => {
    uni.showToast({
      title: '添加失败',
      icon: 'none'
    })
  })
}

const {proxy} = getCurrentInstance();

onMounted(() => {
  // 获取页面通道
  const eventChannel = proxy.getOpenerEventChannel()
  // 监听existingMembers事件
  eventChannel.on('existingMembers', (members,id) => {
    existingMembers.value = members
    groupId.value = id
    getUserList()
  })
})

// 返回上一页
const handleBack = () => {
  uni.navigateBack()
}

</script>

<style scoped>
.member-select {
  min-height: 100vh;
  background: #f5f5f5;
  display: flex;
  flex-direction: column;
  
  .search-box {
    margin-top: 2rpx; /* 添加间隔 */
    padding: 20rpx;
    background: #fff;
    
    .search-input {
      display: flex;
      align-items: center;
      background: #f5f5f5;
      border-radius: 8rpx;
      padding: 0 20rpx;
      
      .icon-search {
        font-size: 28rpx;
        color: #999;
        margin-right: 10rpx;
      }
      
      input {
        flex: 1;
        height: 70rpx;
        font-size: 28rpx;
      }
    }
  }
  
  .user-list {
    flex: 1;
    
    .user-item {
      display: flex;
      align-items: center;
      justify-content: space-between;
      padding: 20rpx;
      background: #fff;
      margin-bottom: 2rpx;
      
      .user-info {
        display: flex;
        align-items: center;
        
        .avatar {
          width: 80rpx;
          height: 80rpx;
          border-radius: 8rpx;
          margin-right: 20rpx;
        }
        
        .name {
          font-size: 28rpx;
          color: #333;
        }
      }
    }
    
    .load-more {
      text-align: center;
      padding: 20rpx;
      color: #999;
      font-size: 24rpx;
    }
  }
  
  .footer {
    padding: 20rpx;
    background: #fff;
    display: flex;
    align-items: center;
    justify-content: space-between;
    
    .selected-count {
      font-size: 28rpx;
      color: #666;
    }
    
    .confirm-btn {
      width: 200rpx;
      height: 80rpx;
      line-height: 80rpx;
      background: #1890ff;
      color: #fff;
      font-size: 28rpx;
      border-radius: 8rpx;
      
      &:disabled {
        opacity: 0.5;
      }
    }
  }
}

/* 导航栏样式 */
.nav-bar {
  position: relative;
  display: flex;
  align-items: center;
  height: 88rpx;
  background-color: #fff;
  padding: 0 30rpx;
  
  .back-icon {
    position: absolute;
    left: 30rpx;
    display: flex;
    align-items: center;
    height: 100%;
    
    .back-image {
      width: 44rpx;
      height: 44rpx;
    }
  }
  
  .title {
    flex: 1;
    text-align: center;
    font-size: 32rpx;
    color: #333;
    padding: 0 88rpx; /* 为两侧留出空间 */
  }
}
</style>