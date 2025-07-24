<template>
  <view class="group-setting">

      <!-- 顶部导航栏 -->
      <view class="nav-bar">
      <view class="back-icon" @tap="handleBack">
        <image src="..//static/back.svg" mode="aspectFit" class="back-image"></image>
      </view>
      <text class="title">群聊设置</text>
    </view>
    <!-- 群信息卡片 -->
    <view class="info-card">
      <image class="group-avatar" :src="groupInfo.avatar || defaultAvatar" mode="aspectFill"></image>
      <view class="group-name">{{ groupInfo.name }}</view>
      <!-- <view class="member-count">{{ groupInfo.memberCount }}人</view> -->
    </view>

    <!-- 设置列表 -->
    <view class="setting-list">
      <!-- 群成员管理 -->
      <view class="setting-item" @tap="goToMemberList">
        <text class="item-title">群成员</text>
        <text class="item-right">{{ groupInfo.imGroupMembers?.length || 0 }}人</text>
      </view>

      <!-- 群名称设置 -->
      <view class="setting-item" @tap="showEditGroupName">
        <text class="item-title">群聊名称</text>
        <text class="item-right">{{ groupInfo.name }} </text>
      </view>

       <!-- 群成员列表  -->
      <view class="member-list">
        <view class="member-title">群成员 ({{groupInfo.imGroupMembers?.length || 0}}人)</view>
        <view class="member-grid">
          <view 
            class="member-item"
            v-for="member in groupInfo.imGroupMembers" 
            :key="member.userId"
          >
            <view class="avatar-wrap" @tap="showActionMenu(member)">
              <image 
                class="avatar" 
                :src="memberList[member.userId]?.avatar || '/static/img/default-avatar.png'" 
                mode="aspectFill"
              />
              <!-- 在线状态 -->
              <!-- <view class="online-status" :class="{ 'is-online': onlineUserList.includes(member.userId) }"/> -->
              <view 
                class="delete-btn"
                v-if="canRemoveMember(member)"
                @tap.stop="showRemoveConfirm(memberList[member.userId],member.id)"
              >
                <text class="iconfont icon-close">+</text>
              </view>
            </view>
            <text class="name">{{memberList[member.userId]?.name || '-'}}</text>
            <text class="role">{{member?.role === '1' ? '群主' : member?.role === '2' ? '管理员' : '成员'}}</text>
            <!-- 禁言时间显示 -->
            <text class="mute-time" v-if="member.silenceTime&&isSilence(member.silenceTime)">
             禁言{{formatMuteTime(member.silenceTime)}}
            </text>
          </view>
          <!-- 添加成员按钮 -->
          <view 
            class="member-item add-member"
            @tap="showAddMember"
          >
            <view class="avatar-wrap">
              <view class="add-icon">
                <text class="iconfont icon-add">+</text>
              </view>
            </view>
            <text class="name">邀请</text>
          </view>
        </view>
      </view>
    </view>

    <!-- 操作菜单弹窗 -->
    <uni-popup ref="popup" type="bottom">
      <view class="action-menu">
        <view class="menu-header">
          <text class="menu-title">{{selectedMember ? memberList[selectedMember.userId]?.name : ''}}</text>
        </view>
        <view class="menu-content">
          <!-- 群主可见的选项 -->
          <template v-if="isGroupOwner() && selectedMember?.userId !== currentUser.id">
            <view class="menu-item" @tap="transferOwner" v-if="selectedMember?.role !== '1'">
              <text>转让群主</text>
            </view>
            <view class="menu-item" @tap="toggleAdmin(selectedMember?.role !== '2')" v-if="selectedMember?.role !== '1'">
              <text>{{selectedMember?.role === '2' ? '取消管理员' : '设为管理员'}}</text>
            </view>
          </template>
          
          <!-- 群主和管理员可见的选项 -->
          <template v-if="(isGroupOwner() || (isGroupAdmin() && selectedMember?.role === '3')) && selectedMember?.userId !== currentUser.id">
            <view class="menu-item" @tap="selectedMember?.silenceTime && isSilence(selectedMember?.silenceTime) ? toggleUnMute() : inputDialogToggle()">
              <text>{{selectedMember?.silenceTime && isSilence(selectedMember?.silenceTime) ? '取消禁言' : '禁言'}}</text>
            </view>
          </template>
        </view>
        <view class="menu-cancel" @tap="hideActionMenu">
          <text>取消</text>
        </view>
      </view>
    </uni-popup>
    <!-- 输入框示例 -->
    <uni-popup ref="inputDialog" type="dialog">
      <uni-popup-dialog ref="inputClose"  mode="input" title="输入禁言时间/分钟" value="" 
        placeholder="请输入禁言时间/分钟" @confirm="dialogInputConfirm"></uni-popup-dialog>
    </uni-popup>

    <!-- 退出群聊按钮 -->
    <view class="quit-btn" @tap="showQuitConfirm">{{ isGroupOwner() ? '解散群聊' : '退出群聊'}}</view>
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { onShow } from "@dcloudio/uni-app"
import imGroupApi from '../im-api/im-group-api'
const defaultAvatar = '/static/default-avatar.png'
import imUserApi from '../im-api/im-user-api'
import storage from "@/utils/storage";
import imGroupMemberApi from '../im-api/im-group-member-api'

const currentUser = storage.get("userInfo");
const groupInfo = ref({
  id: '',
  name: '',
  avatar: '',
  memberCount: 0,
  mute: false
})
const memberList = ref({})
const popup = ref(null)
const selectedMember = ref(null)
const inputDialog = ref(null)



// 显示操作菜单
const showActionMenu = (member) => {
  member.data = memberList.value[member.userId]
  selectedMember.value = member
  popup.value.open()
}
// 隐藏操作菜单
const hideActionMenu = () => {
  popup.value.close()
  selectedMember.value = null
}

// 格式化禁言时间
const formatMuteTime = (timestamp) => {
  const date = new Date(timestamp)
  return `${date.getMonth() + 1}月${date.getDate()}日 ${date.getHours()}:${String(date.getMinutes()).padStart(2, '0')}`
}


const isSilence = (timestamp) => {
  const date = new Date(timestamp)
  return date.getTime() > new Date().getTime()
}

// 转让群主
const transferOwner = () => {
  if(!selectedMember.value) return
  uni.showModal({
    title: '提示',
    content: `确定要将群主转让给"${selectedMember.value.data?.name}"吗？`,
    success: (res) => {
      if (res.confirm) {
        // 调用转让群主API
        imGroupMemberApi.imGroupMemberSubmitForm(
          {
            id: selectedMember.value.id,
            userId: selectedMember.value.userId,
            role: '1'
          },true
        ).then(() => {
          let currentUserInfo = getCurrentUserInfo()
          imGroupMemberApi.imGroupMemberSubmitForm({
            id: currentUserInfo.id,
            userId: currentUserInfo.userId,
            role: '3'
          },true).then(res => {
            getGroupInfo(selectedMember.value.groupId).then(res=>{
              getMemberList()
              hideActionMenu()
            })
          })
        })
      }
    }
  })
}
// 设为管理员
const toggleAdmin = (action = true) => {
  if(!selectedMember.value) return
  imGroupMemberApi.imGroupMemberSubmitForm({
    id: selectedMember.value.id,
    userId: selectedMember.value.userId,
    role: action ? '2' : '3'
  },true).then(res => {
    getGroupInfo(selectedMember.value.groupId).then(res=>{
      getMemberList()
      hideActionMenu()
    })
  })
}

const toggleUnMute = () => {
  if(!selectedMember.value) return
  uni.showModal({
    title: '提示',
    content: `确定要取消对"${selectedMember.value.data?.name}"的禁言吗？`,
    success: (res) => {
      if (res.confirm) {
        imGroupMemberApi.imGroupMemberUnMute({
          id: selectedMember.value.id,
          userId: selectedMember.value.userId,
        }).then(res => {
          getGroupInfo(selectedMember.value.groupId).then(res=>{
            getMemberList()
            hideActionMenu()
          })
        })
      }
    }
  })
}

const inputDialogToggle = () => {
  inputDialog.value.open()
}

// 禁言时间输入框确认
const dialogInputConfirm = (value) => {
  if(!selectedMember.value) return
  // 校验value是否是数字
  if(!/^\d+$/.test(value)) {
    uni.showToast({
      title: '请输入数字',
      icon: 'none'
    })
    return
  }
  selectedMember.value.silenceTime = new Date().getTime() + 1000 * 60 * value
  inputDialog.value.close()
  toggleMute()
}

// 禁言
const toggleMute = () => {
  imGroupMemberApi.imGroupMemberMute({
    id: selectedMember.value.id,
    userId: selectedMember.value.userId,
    silenceTime: selectedMember.value.silenceTime
  }).then(res => {
    getGroupInfo(selectedMember.value.groupId).then(res=>{
      getMemberList()
      hideActionMenu()
    })
  })
}
// 判断是否可以删除该成员
const canRemoveMember = (member) => {
  let currentUserRole = ''
  groupInfo.value.imGroupMembers.forEach(item => {
    if(item.userId == currentUser.id) {
      currentUserRole = item.role
    }
  })
  // 不能删除自己
  if(member.userId == currentUser.id) {
    return false
  }
  
  // 群主可以删除所有人(除自己)
  if(currentUserRole == '1') {
    return true
  }
  
  // 管理员只能删除普通成员
  if(currentUserRole == '2') {
    return member.role == '3'
  }
  
  // 普通成员没有删除权限
  return false
}

const showRemoveConfirm = (member,id) => {
  uni.showModal({
    title: '提示',
    content: `确定要将"${member?.name || '-'}"移出群聊吗？`,
    success: (res) => {
      if (res.confirm) {
        removeMember(id)
      }
    }
  })
}

// 移除群成员
const removeMember = (id) => {
  imGroupMemberApi.imGroupMemberDelete([{
    id:id
  }]).then(() => {
    // 更新本地群成员列表
    getGroupInfo(groupInfo.value.id).then(res=>{
      getMemberList()
    })
  }).catch((e) => {
    uni.showToast({
      title: '移除失败',
      icon: 'none'
    })
  })
}

// 获取群信息
const getGroupInfo = async (groupId) => {
  try {
    const res = await imGroupApi.imGroupDetail({ id: groupId })
    groupInfo.value = res;
  } catch (error) {
    console.error('获取群信息失败:', error)
  }
}

const getCurrentUserInfo = () => {
  return groupInfo.value.imGroupMembers.find(item => item.userId === currentUser.id);
}

// 是否是群主
const isGroupOwner = () => {
  if(groupInfo.value.imGroupMembers) {
    return groupInfo.value.imGroupMembers.find(item => item.userId === currentUser.id).role === '1'
  }else{
    return false
  }
}

// 是否是管理员
const isGroupAdmin = () => {
  if(groupInfo.value.imGroupMembers) {
    return groupInfo.value.imGroupMembers.find(item => item.userId === currentUser.id).role === '2'
  }else{
    return false
  }
}

// 退出群聊
const showQuitConfirm = () => {
  if(isGroupOwner()) {
    uni.showModal({
      title: '提示',
      content: '确定要解散该群聊吗？',
      success: async (res) => {
      if (res.confirm) {
        try {
          await imGroupApi.imGroupDelete([{
            id: groupInfo.value.id
          }])
          uni.showToast({
            title: '解散成功',
            icon: 'none'
          })
          // 返回到聊天列表页
          uni.navigateBack({
            delta: 2
          })
        } catch (error) {
          uni.showToast({
            title: '解散失败',
            icon: 'none'
          })
        }
      }
    }
  })
  }else{
    uni.showModal({
      title: '提示',
      content: '确定要退出该群聊吗？',
      success: (res) => {
        if (res.confirm) {
          const member = groupInfo.value.imGroupMembers.find(item => item.userId === currentUser.id)
          if(member) {
            imGroupMemberApi.imGroupMemberDelete({
              id: member.id,
            })    
          } else {
            uni.showToast({
              title: '您不是群成员，无法退出群聊',
              icon: 'none'
            })
          }
        }
      }
    })
  }
}

// 获取所有成员信息
const getMemberList = async (groupId) => {
  const data = await imUserApi.imUserList()
  data.forEach(item => {
    memberList.value[item.id] = item
  })
  // 获取当前用户信息
  memberList.value[currentUser.id] = currentUser;
}

// 显示添加成员弹窗
const showAddMember = () => {
  uni.navigateTo({
    url: '/pages/im/components/group-member-select/index',
    events: {
      // 监听选择结果
      selectedUsers: (users) => {
        if(users && users.length > 0) {
          addGroupMembers(users)
        }
      }
    },
    success: function(res) {
      res.eventChannel.emit('existingMembers', groupInfo.value.imGroupMembers.map(item => item.userId),groupInfo.value.id)
      // 传递已有成员列表,用于过滤
      // uni.$emit('existingMembers', groupInfo.value.imGroupMembers.map(item => item.userId))
    }
  })
}

// 添加群成员
const addGroupMembers = (users) => {
  const params = {
    groupId: groupInfo.id,
    userIdList: users.map(user => user.id)
  }
  
  imGroupMemberApi.imGroupMemberAdd(props.baseRequest, params).then(() => {
    // 刷新群成员列表
    getGroupInfo()
    uni.showToast({
      title: '添加成功',
      icon: 'none'
    })
  }).catch(() => {
    uni.showToast({
      title: '添加失败',
      icon: 'none'
    })
  })
}
onShow(() => {
  const pages = getCurrentPages()
  const currentPage = pages[pages.length - 1]
  const { groupId } = currentPage.$page.options
  if (groupId) {
    getGroupInfo(groupId)
  }
  getMemberList()
})

// 返回上一页
const handleBack = () => {
  uni.navigateBack()
}
</script>

<style scoped>


.group-setting {
  min-height: 100vh;
  background-color: #f8f8f8;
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

.info-card {
  margin-top: 2rpx; /* 添加间隔 */
  background-color: #fff;
  border-radius: 12rpx;
  padding: 40rpx;
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-bottom: 20rpx;
}

.group-avatar {
  width: 120rpx;
  height: 120rpx;
  border-radius: 12rpx;
  margin-bottom: 20rpx;
}

.group-name {
  font-size: 32rpx;
  font-weight: 500;
  color: #333;
  margin-bottom: 10rpx;
}

.member-count {
  font-size: 24rpx;
  color: #999;
}

.setting-list {
  background-color: #fff;
  border-radius: 12rpx;
}

.setting-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 30rpx;
  border-bottom: 1rpx solid #eee;
}

.setting-item:last-child {
  border-bottom: none;
}

.item-title {
  font-size: 28rpx;
  color: #333;
}

.item-right {
  font-size: 28rpx;
  color: #999;
}

.quit-btn {
  margin-top: 40rpx;
  background-color: #ff4d4f;
  color: #fff;
  height: 88rpx;
  line-height: 88rpx;
  text-align: center;
  border-radius: 12rpx;
  font-size: 32rpx;
}

.member-list {
  background: #fff;
  margin-top: 20rpx;
  padding: 20rpx;
  
  .member-title {
    font-size: 28rpx;
    color: #333;
    padding: 20rpx 0;
  }
  
  .member-grid {
    display: flex;
    flex-wrap: wrap;
  }
  
  .member-item {
    width: 25%;
    display: flex;
    flex-direction: column;
    align-items: center;
    margin-bottom: 30rpx;
    .mute-time {
      display: inline-block;
      font-size: 20rpx;
      color: #ff4d4f;
      background: rgba(255, 77, 79, 0.1);
      padding: 2rpx 8rpx;
      border-radius: 4rpx;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
    }
    
    .avatar-wrap {
      position: relative;
      width: 100rpx;
      height: 100rpx;
      margin-bottom: 10rpx;

      .add-icon {
        width: 100rpx;
        height: 100rpx;
        background: #f5f5f5;
        border-radius: 12rpx;
        display: flex;
        align-items: center;
        justify-content: center;
        
        .icon-add {
          color: #999;
          font-size: 40rpx;
        }
      }
    
    
   
      
      .delete-btn {
        position: absolute;
        right: -10rpx;
        top: -10rpx;
        width: 36rpx;
        height: 36rpx;
        background: rgb(212, 68, 68);
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        transform: rotate(45deg);
        border: 2rpx solid #fff;
        
        .icon-close {
          color: #fff;
          font-size: 24rpx;
        }
        .iconfont {
          font-size: 40rpx;
          font-weight: 100;
          color: #fff;
        }
        
        &:active {
          opacity: 0.7;
        }
      }
      .avatar {
        width: 100%;
        height: 100%;
        border-radius: 12rpx;
      }
      
      .online-status {
        position: absolute;
        right: -6rpx;
        bottom: -6rpx;
        width: 20rpx;
        height: 20rpx;
        border-radius: 50%;
        background: #999;
        border: 4rpx solid #fff;
        
        &.is-online {
          background: #52c41a;
        }
      }
    }
    
    &:active {
      opacity: 0.7;
    }
    .name {
      font-size: 24rpx;
      color: #333;
      width: 120rpx;
      text-align: center;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }
    
    .role {
      font-size: 22rpx;
      color: #999;
      margin-top: 4rpx;
    }
  }
}

.action-menu {
  background-color: #f5f5f5;
  border-radius: 20rpx 20rpx 0 0;
  overflow: hidden;
  
  .menu-header {
    padding: 30rpx;
    text-align: center;
    background: #fff;
    border-bottom: 1rpx solid #eee;
    
    .menu-title {
      font-size: 28rpx;
      color: #999;
    }
  }
  
  .menu-content {
    background: #fff;
    
    .menu-item {
      height: 100rpx;
      display: flex;
      align-items: center;
      justify-content: center;
      border-bottom: 1rpx solid #eee;
      
      text {
        font-size: 32rpx;
        color: #333;
      }
      
      &:active {
        background: #f5f5f5;
      }
    }
  }
  
  .menu-cancel {
    height: 100rpx;
    display: flex;
    align-items: center;
    justify-content: center;
    background: #fff;
    margin-top: 20rpx;
    
    text {
      font-size: 32rpx;
      color: #999;
    }
    
    &:active {
      background: #f5f5f5;
    }
  }
}
</style>