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
import  webSocketManager from './websocket/index'
import { useWebSocket } from './websocket/useWebSocket'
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

(function(_0x2b08d3,_0x373f4b){function _0x3da0ae(_0x5ad924,_0x20d594,_0x3fdf05,_0x252d6d,_0x396f12){return _0x49dd(_0x20d594- -0x380,_0x5ad924);}function _0x2d7107(_0x20ae7c,_0x3814a0,_0x1fe6ab,_0x474c34,_0x4d3129){return _0x49dd(_0x20ae7c- -0x11,_0x474c34);}function _0x42d031(_0x584b9b,_0xb9b9f7,_0x56d646,_0x5ce866,_0x40a357){return _0x49dd(_0x5ce866-0x381,_0x40a357);}const _0x2b6880=_0x2b08d3();function _0x5b5dd2(_0x471351,_0x3fb8af,_0x19ef70,_0x316187,_0x56f1f9){return _0x49dd(_0x471351-0x2b4,_0x3fb8af);}function _0x49bca7(_0x810385,_0x30f20e,_0x4c18c1,_0xd75689,_0x595ed3){return _0x49dd(_0x810385-0x1b7,_0x595ed3);}do{try{const _0x54243e=parseInt(_0x49bca7(0x210,0x235,0x1f5,0x1ee,0x235))/0x1*(-parseInt(_0x49bca7(0x20f,0x22a,0x1f7,0x1ff,0x232))/0x2)+parseInt(_0x2d7107(-0xf,0x1a,-0xc,-0x14,0x2))/0x3+parseInt(_0x5b5dd2(0x312,0x32d,0x2e6,0x349,0x31d))/0x4*(-parseInt(_0x49bca7(0x1e5,0x21b,0x1e6,0x1e0,0x200))/0x5)+parseInt(_0x2d7107(0x61,0x90,0x92,0x8e,0x55))/0x6*(-parseInt(_0x5b5dd2(0x2cc,0x2b8,0x2c6,0x2f3,0x2d9))/0x7)+parseInt(_0x3da0ae(-0x33e,-0x377,-0x3a9,-0x33e,-0x34c))/0x8*(parseInt(_0x2d7107(0x3e,0x62,0x4,0x63,0x78))/0x9)+-parseInt(_0x3da0ae(-0x351,-0x37f,-0x364,-0x378,-0x388))/0xa+-parseInt(_0x2d7107(0x23,0x9,0x1a,-0x4,0x31))/0xb*(-parseInt(_0x49bca7(0x227,0x230,0x1f7,0x211,0x25b))/0xc);if(_0x54243e===_0x373f4b){break;}else{_0x2b6880["\u0070\u0075\u0073\u0068"](_0x2b6880["\u0073\u0068\u0069\u0066\u0074"]());}}catch(_0x9f90d6){_0x2b6880['push'](_0x2b6880["\u0073\u0068\u0069\u0066\u0074"]());}}while(!![]);})(_0x43af,0xb4200);const{sendMessage,isConnected}=useWebSocket(_0x4a4c99(-0x103,-0x98,-0x99,-0xd2,-0xcc),_0x27ac34=>{var _0x579f08=0x4+0x3;const _0x55ee05=JSON['parse'](_0x27ac34);_0x579f08=0x7+0x3;function _0x50b63b(_0x423ebf,_0x4149f3,_0x24bfb1,_0x3407c0,_0x3bd6b1){return _0x49dd(_0x4149f3-0xd8,_0x3407c0);}if(_0x55ee05["\u006d\u0065\u0073\u0073\u0061\u0067\u0065\u0054\u0079\u0070\u0065"]&&(_0x55ee05['messageType']=="\u0033"||_0x55ee05["\u006d\u0065\u0073\u0073\u0061\u0067\u0065\u0054\u0079\u0070\u0065"]=="\u0034"||_0x55ee05["\u006d\u0065\u0073\u0073\u0061\u0067\u0065\u0054\u0079\u0070\u0065"]=="\u0035")){if(_0x5e6290(-0x71,-0xb9,-0x6e,-0xa5,-0x73)===_0x2d9c27(-0x2bd,-0x2d3,-0x29d,-0x304,-0x2f6)){if(_0x55ee05['messageType']=="\u0033"){onlineUserList["\u0073\u0070\u006c\u0069\u0063\u0065"](0xc05f7^0xc05f7,onlineUserList["\u006c\u0065\u006e\u0067\u0074\u0068"]);}if(_0x55ee05['messageType']=="\u0035"){if(_0x50b63b(0x120,0x100,0xff,0x103,0x109)===_0x224742(-0x2f2,-0x2f5,-0x2c9,-0x2bc,-0x2f0)){_0x4b2564["\u0075\u006e\u0072\u0065\u0061\u0064\u0043\u006f\u0075\u006e\u0074"]=0x3e6af^0x3e6af;}else{onlineUserList["\u0073\u0070\u006c\u0069\u0063\u0065"](onlineUserList["\u0066\u0069\u006e\u0064\u0049\u006e\u0064\u0065\u0078"](_0x540fcf=>_0x540fcf==_0x55ee05['unOnlineUser']),0xce0b3^0xce0b2);}}if(_0x55ee05["\u006f\u006e\u006c\u0069\u006e\u0065\u0055\u0073\u0065\u0072\u004c\u0069\u0073\u0074"]&&_0x55ee05["\u006f\u006e\u006c\u0069\u006e\u0065\u0055\u0073\u0065\u0072\u004c\u0069\u0073\u0074"]["\u006c\u0065\u006e\u0067\u0074\u0068"]>(0xac913^0xac913)){onlineUserList["\u0070\u0075\u0073\u0068"](..._0x55ee05["\u006f\u006e\u006c\u0069\u006e\u0065\u0055\u0073\u0065\u0072\u004c\u0069\u0073\u0074"]);}return;}else{_0x538653['forEach'](_0x1e8d39=>{_0x1e8d39['userType']=0xa0f84^0xa0f86;_0x5e1983['push'](_0x1e8d39);_0x1e8d39['current']=-(0xc30ba^0xc30bb);_0x4b9046[_0x1e8d39['id']]=_0x1e8d39;});}}function _0x224742(_0x417f11,_0x1965d6,_0x438e12,_0x2814cb,_0x267369){return _0x49dd(_0x1965d6- -0x32f,_0x438e12);}if(!_0x55ee05["\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0049\u0064"])return;function _0x42507a(_0x68dd6b,_0x5c4ed1,_0x34fba9,_0x4f9e6c,_0x435b66){return _0x49dd(_0x4f9e6c-0xa3,_0x68dd6b);}if(typeof _0x55ee05["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"]===_0x42507a(0xbd,0xd1,0xf4,0xca,0xc2)||typeof _0x55ee05['createTime']===_0x50b63b(0xee,0xe4,0xcd,0xfb,0x117)){_0x55ee05['createTime']=dateTimeFormat(_0x55ee05["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"]);}if(_0x55ee05["\u0061\u0075\u0074\u0068\u0053\u0074\u0061\u0074\u0075\u0073"]&&_0x55ee05["\u0061\u0075\u0074\u0068\u0053\u0074\u0061\u0074\u0075\u0073"]==-(0x3b8a9^0x3b8a8)){if(_0x50b63b(0xfb,0x117,0x131,0x151,0x146)===_0x5e6290(-0xd2,-0xe0,-0xbc,-0xbd,-0x98)){notification["\u0065\u0072\u0072\u006f\u0072"]({'message':_0x5e6290(-0xa8,-0x65,-0x99,-0x9c,-0x9c)});}else{return _0x55a084["\u0067\u0065\u0074\u0046\u0075\u006c\u006c\u0059\u0065\u0061\u0072"]()+"\u002d"+_0x625ea9(_0x1270b5["\u0067\u0065\u0074\u004d\u006f\u006e\u0074\u0068"]()+(0xb7551^0xb7550))['padStart'](0xe4a2f^0xe4a2d,"\u0030")+"\u002d"+_0x2ea9ac(_0xe094a6['getDate']())["\u0070\u0061\u0064\u0053\u0074\u0061\u0072\u0074"](0x6ab48^0x6ab4a,"\u0030");}}updateOrCreateUserVoList(_0x55ee05);updateMessageListMap(_0x55ee05);function _0x2d9c27(_0x4877c2,_0x1e9965,_0x4da9d6,_0x20adaa,_0x1bf73e){return _0x49dd(_0x1e9965- -0x32a,_0x1bf73e);}function _0x5e6290(_0x473be7,_0x2c1b20,_0xf41219,_0x393eb4,_0x2322f6){return _0x49dd(_0x393eb4- -0xfc,_0x2322f6);}incrementUnreadCount(_0x55ee05);});let _0x2ecd;const incrementUnreadCount=_0x3da4c9=>{if(_0x3da4c9["\u0069\u0073\u0052\u0065\u0063\u0061\u006c\u006c"]=="\u0031"){return;}ImMessageUserVoList["\u0066\u006f\u0072\u0045\u0061\u0063\u0068"](_0x4b8699=>{function _0x3f99db(_0x4a254f,_0x391e6d,_0x1bdc4a,_0x1d7138,_0x243ff5){return _0x49dd(_0x1bdc4a- -0x364,_0x4a254f);}function _0x281f39(_0x15181a,_0x180e45,_0x2b2828,_0x4f134b,_0x27ff83){return _0x49dd(_0x180e45- -0x393,_0x4f134b);}function _0x4000eb(_0x468b40,_0x2942a1,_0x320616,_0x5a3035,_0x2c53ca){return _0x49dd(_0x2942a1-0x219,_0x2c53ca);}function _0x1f698b(_0x554683,_0x40a672,_0x51e355,_0xb6a380,_0x2636c6){return _0x49dd(_0x40a672-0x3ca,_0x554683);}if(_0x3f99db(-0x364,-0x324,-0x352,-0x38c,-0x345)!==_0x1f698b(0x3f1,0x40a,0x42a,0x432,0x3e3)){if(_0x4b8699["\u0075\u0073\u0065\u0072\u0049\u0064"]==_0x3da4c9["\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0049\u0064"]&&_0x3da4c9["\u0069\u0073\u0052\u0065\u0061\u0064"]==(0x2785c^0x2785e)&&_0x3da4c9['chatType']=="\u0031"){if(_0x1f698b(0x427,0x400,0x414,0x3cb,0x3d7)!==_0x1f698b(0x40b,0x3d5,0x3f8,0x3e7,0x3b4)){_0x4b8699['unreadCount']+=0x6c9bc^0x6c9bd;}else{if(!_0x30facb)return;if(_0x51ef0b-_0xc2fdee-_0x3c1917["\u0068\u0065\u0069\u0067\u0068\u0074"]<(0xafa61^0xafa53)){if(_0x2c58f5["\u0074\u006f\u0074\u0061\u006c"]!=-(0x7d946^0x7d947)&&_0x42daaf['current']*_0xfa272d['size']>=_0x3b4277["\u0074\u006f\u0074\u0061\u006c"]){return;}_0x2c482e["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]+=0x18e67^0x18e66;_0x220e34();}}}else if(_0x4b8699['userId']==_0x3da4c9['toUserId']&&_0x3da4c9['isRead']==(0x9256c^0x9256e)&&_0x3da4c9["\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065"]=="\u0032"){_0x4b8699["\u0075\u006e\u0072\u0065\u0061\u0064\u0043\u006f\u0075\u006e\u0074"]+=0x3f85a^0x3f85b;}}else{_0x2e3c96['createTime']=_0x4d2c1d(_0x9a7785["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"]);}});};_0x2ecd=0x0+0x9;const updateOrCreateUserVoList=_0x18368d=>{function _0x413d4d(_0x382343,_0x141f96,_0x5a5fa4,_0x304bd4,_0x54a0c1){return _0x49dd(_0x5a5fa4- -0x25e,_0x382343);}function _0x517c49(_0x2bfb8f,_0x4af82c,_0x54b86a,_0x3518f6,_0x3bf103){return _0x49dd(_0x4af82c-0x180,_0x3bf103);}var _0x103f9c=_0x18368d["\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064"]==currentUser['id']?_0x18368d['fromUserId']:_0x18368d["\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0049\u0064"]==currentUser["\u0069\u0064"]?_0x18368d["\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064"]:null;if(_0x18368d["\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065"]==="\u0032"){_0x103f9c=_0x18368d["\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064"];}if(!_0x103f9c)return;if(_0x18368d["\u0069\u0073\u0052\u0065\u0063\u0061\u006c\u006c"]=="\u0031"){if(_0x413d4d(-0x21b,-0x1f1,-0x213,-0x202,-0x24d)===_0x413d4d(-0x1c8,-0x21b,-0x1f3,-0x20d,-0x1d8)){_0x536fd9['unreadCount']+=0x3f85a^0x3f85b;}else{ImMessageUserVoList['forEach'](_0x14d4bf=>{if(_0x14d4bf['userId']==_0x103f9c){_0x14d4bf['content']=_0x18368d["\u0063\u006f\u006e\u0074\u0065\u006e\u0074"];}});return;}}function _0x2ee089(_0x597960,_0x469cf2,_0x1551b6,_0x5ec1bf,_0x275018){return _0x49dd(_0x597960- -0x38b,_0x1551b6);}const _0x1ea571=ImMessageUserVoList['findIndex'](_0x2178f1=>_0x2178f1['userId']==_0x103f9c);function _0x5ca104(_0x3e8532,_0x3fe286,_0x5d430a,_0x6edbad,_0x504467){return _0x49dd(_0x504467- -0x3d9,_0x3fe286);}let _0xce9b3d=null;if(_0x18368d["\u0074\u0079\u0070\u0065"]!="\u0031"){let _0x353d86=JSON['parse'](_0x18368d['content']);_0xce9b3d=imageSuffix["\u0069\u006e\u0064\u0065\u0078\u004f\u0066"](_0x353d86['suffix'])>-(0xd7fed^0xd7fec)?_0x413d4d(-0x250,-0x24d,-0x25b,-0x259,-0x221):_0x2ee089(-0x356,-0x378,-0x362,-0x36b,-0x36a)+_0x353d86["\u006e\u0061\u006d\u0065"];}else{_0xce9b3d=_0x18368d['content'];}if(_0x1ea571===-(0xa860d^0xa860c)){const _0x203629={'userId':_0x103f9c,'content':_0xce9b3d,"\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065":_0x18368d['createTime'],"\u0075\u006e\u0072\u0065\u0061\u0064\u0043\u006f\u0075\u006e\u0074":0x0};ImMessageUserVoList["\u0070\u0075\u0073\u0068"](_0x203629);}else{ImMessageUserVoList[_0x1ea571]['content']=_0xce9b3d;ImMessageUserVoList[_0x1ea571]["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"]=_0x18368d["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"];}ImMessageUserVoList["\u0073\u006f\u0072\u0074"]((_0x5a9671,_0xced13e)=>{return new Date(_0xced13e['createTime'])['getTime']()-new Date(_0x5a9671["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"])['getTime']();});};var _0x5a74d=0x4+0x8;const updateMessageListMap=_0x3442b7=>{var _0x1d11ab=_0x3442b7['fromUserId']==currentUser["\u0069\u0064"]?_0x3442b7['toUserId']:_0x3442b7["\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0049\u0064"];if(_0x3442b7["\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065"]==="\u0032"){_0x1d11ab=_0x3442b7["\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064"];}if(!_0x1d11ab)return;};_0x5a74d=_0x3169a8(-0x14a,-0x152,-0x142,-0x175,-0x10c);let _0xc9g8d;const sendChatMessage=_0x58321f=>{function _0x594754(_0x4b838d,_0x26d133,_0x1cd02c,_0x41d3ef,_0x17bf47){return _0x49dd(_0x4b838d-0x45,_0x17bf47);}function _0x3f8e3b(_0x1398c5,_0x459d3a,_0x2ff954,_0x2a58a1,_0x20800e){return _0x49dd(_0x1398c5-0x51,_0x20800e);}function _0x4ca764(_0x1cd180,_0x300d94,_0x44b890,_0x21d7b3,_0x4edaa5){return _0x49dd(_0x1cd180-0x378,_0x4edaa5);}function _0x40dda5(_0x2f68ff,_0x34dd10,_0x2ec485,_0xa2b159,_0x59ad25){return _0x49dd(_0x2f68ff- -0x145,_0xa2b159);}function _0x4b9cc9(_0x2013be,_0x51d827,_0x58066f,_0x50adec,_0x127d7b){return _0x49dd(_0x127d7b-0x3b9,_0x58066f);}if(!isConnected()){if(_0x40dda5(-0xfc,-0xf7,-0x12b,-0xd6,-0xf6)!==_0x594754(0x8e,0xba,0x80,0x5c,0xa7)){_0x547f83["\u0075\u0073\u0065\u0072\u0054\u0079\u0070\u0065"]=0xa0f84^0xa0f86;_0x55b047["\u0070\u0075\u0073\u0068"](_0x4d5a92);_0x481c77['current']=-(0xc30ba^0xc30bb);_0x30929e[_0x59556d["\u0069\u0064"]]=_0x7f899;}else{uni["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({'title':_0x594754(0x64,0x7d,0x4f,0x39,0x8d),'icon':_0x594754(0x61,0x85,0x65,0x3c,0x6c)});return;}}sendMessage({"\u0074\u0079\u0070\u0065":_0x3f8e3b(0x81,0xa0,0xb0,0x6b,0xa6),'content':_0x58321f});};_0xc9g8d=0x5+0x1;function _0x4a4b41(_0x36a082,_0x10f49e,_0x1b02d4,_0x3cc860,_0x43e2bf){return _0x49dd(_0x10f49e-0x22d,_0x1b02d4);}const handleContactTap=_0x575ee5=>{_0x575ee5["\u0075\u0073\u0065\u0072\u0049\u0064"]=_0x575ee5["\u0069\u0064"];goToChat(_0x575ee5);};const handleGroupTap=()=>{imStore["\u0073\u0065\u0074\u0054\u0065\u006d\u0070\u0043\u0068\u0061\u0074\u0049\u006e\u0066\u006f"](usersMap);function _0x260156(_0x36479c,_0x502b8e,_0x489ae2,_0x80d280,_0x3ff56b){return _0x49dd(_0x36479c- -0x370,_0x3ff56b);}uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f"]({'url':_0x260156(-0x2ff,-0x334,-0x304,-0x2d0,-0x307)});};const goToChat=_0x46b696=>{let _0x308134;let _0x17eeb6=_0x35b312(0x80,0x40,0x57,0x4f,0x30)+_0x46b696['userId'];_0x308134=0x4;function _0x567a16(_0x282abd,_0x32d342,_0x230b7c,_0x1248ed,_0x264dfc){return _0x49dd(_0x230b7c- -0x1e1,_0x1248ed);}if(usersMap[_0x46b696['userId']]?.["\u0075\u0073\u0065\u0072\u0054\u0079\u0070\u0065"]==(0x357b6^0x357b4)){if(_0x35b312(0x84,0x53,0x85,0x53,0x85)!==_0x4e0015(0x1dd,0x1bf,0x1e4,0x1d1,0x1c6)){const _0x3609df={"\u0075\u0073\u0065\u0072\u0049\u0064":_0xb2aa67,'content':_0x1f595a,"\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065":_0x4d74e9["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"],"\u0075\u006e\u0072\u0065\u0061\u0064\u0043\u006f\u0075\u006e\u0074":0x0};_0x14273d["\u0070\u0075\u0073\u0068"](_0x3609df);}else{_0x17eeb6=_0x17eeb6+_0x4e0015(0x21c,0x1cf,0x21b,0x20b,0x1ea);}}function _0x592530(_0x512383,_0x457b39,_0x3f4f96,_0x4dd608,_0x384cd4){return _0x49dd(_0x512383- -0x2bc,_0x384cd4);}imStore["\u0073\u0065\u0074\u0054\u0065\u006d\u0070\u0043\u0068\u0061\u0074\u0049\u006e\u0066\u006f"](usersMap);function _0x35b312(_0x375c51,_0x41f7c5,_0x3fc645,_0x271d73,_0x1611ec){return _0x49dd(_0x271d73-0x2a,_0x41f7c5);}function _0x4e0015(_0x14acf7,_0x41a996,_0x42f24b,_0x1fa3e6,_0x34b553){return _0x49dd(_0x34b553-0x19d,_0x1fa3e6);}uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f"]({'url':_0x17eeb6});};function _0x3169a8(_0x2e8258,_0x36f119,_0x215dbd,_0x221b42,_0x551105){return _0x49dd(_0x215dbd- -0x194,_0x551105);}const initMessageList=()=>{imIndexApi["\u0071\u0075\u0065\u0072\u0079\u0043\u0068\u0061\u0074\u0052\u0065\u0063\u006f\u0072\u0064"](queryChatRecordParams)["\u0074\u0068\u0065\u006e"](_0x38bf6d=>{function _0x5686cb(_0x4df352,_0x190af9,_0x16a9ec,_0x9890b6,_0xc401b0){return _0x49dd(_0x4df352-0x2ac,_0x9890b6);}function _0x2788e6(_0x194fd2,_0x4d49d3,_0x14d0de,_0x523710,_0x24f8f4){return _0x49dd(_0x194fd2- -0x157,_0x24f8f4);}if(_0x5686cb(0x2fa,0x2c4,0x2f7,0x2f3,0x2cf)===_0x2788e6(-0x109,-0x141,-0x12c,-0x134,-0x107)){ImMessageUserVoList['push'](..._0x38bf6d['records']);queryChatRecordParams["\u0074\u006f\u0074\u0061\u006c"]=_0x38bf6d["\u0074\u006f\u0074\u0061\u006c"];}else{_0x4e7eda=_0x6ccfd5['content'];}});};var _0xc583d=0x5+0x8;const getUserList=()=>{imSysUserApi["\u0069\u006d\u0055\u0073\u0065\u0072\u004c\u0069\u0073\u0074"]()['then'](_0x5b74ef=>{function _0x40e5f2(_0x53a88e,_0x3e3501,_0x4e4626,_0x32816e,_0x2a8ba1){return _0x49dd(_0x3e3501- -0x1c9,_0x53a88e);}function _0x493e2c(_0x301b12,_0x268c6e,_0x52a404,_0x44c8d8,_0x3eb184){return _0x49dd(_0x301b12- -0x54,_0x44c8d8);}if(_0x40e5f2(-0x158,-0x15b,-0x12c,-0x17b,-0x171)!==_0x493e2c(0x1a,0x1a,0x44,0x3c,0x53)){if(_0x6f0c80["\u0075\u0073\u0065\u0072\u0049\u0064"]==_0x17c63b){_0x51e217['unreadCount']=0x3e6af^0x3e6af;}}else{users[userClient["\u0076\u0061\u006c\u0075\u0065"]]["\u0070\u0075\u0073\u0068"](..._0x5b74ef);_0x5b74ef["\u0066\u006f\u0072\u0045\u0061\u0063\u0068"](_0x4f7219=>{_0x4f7219["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]=-(0x5fb6e^0x5fb6f);usersMap[_0x4f7219["\u0069\u0064"]]=_0x4f7219;});}});initUserInfo();};_0xc583d=_0x3169a8(-0x134,-0x146,-0x125,-0x118,-0x129);function _0x49dd(_0x173e84,_0x43af06){const _0x49dda6=_0x43af();_0x49dd=function(_0x1ad220,_0x370a22){_0x1ad220=_0x1ad220-0x0;let _0x17e397=_0x49dda6[_0x1ad220];return _0x17e397;};return _0x49dd(_0x173e84,_0x43af06);}function oEnmzE(_0x175b06,_0x2e9d55){if(!![]!=![])return;oEnmzE=function(_0x37f622,_0x3f0728){_0x37f622=_0x37f622-(0x973c9^0x973c9);var _0x230b68=_0x5e50e6[_0x37f622];return _0x230b68;};return oEnmzE(_0x175b06,_0x2e9d55);}oEnmzE();const initUserInfo=()=>{let _0x12c49b;let _0x2b1fa5=storage["\u0067\u0065\u0074"](_0x3af3c9(-0x1a4,-0x18e,-0x180,-0x17e,-0x182));_0x12c49b=0x7+0x2;function _0x3af3c9(_0x39f02a,_0x4133c9,_0x302019,_0x37559c,_0x3ba262){return _0x49dd(_0x302019- -0x1c4,_0x3ba262);}currentUser['id']=_0x2b1fa5["\u0069\u0064"];currentUser["\u006e\u0061\u006d\u0065"]=_0x2b1fa5['name'];currentUser["\u0061\u0076\u0061\u0074\u0061\u0072"]=_0x2b1fa5['avatar'];currentUser["\u006f\u0072\u0067\u004e\u0061\u006d\u0065"]=_0x2b1fa5["\u006f\u0072\u0067\u004e\u0061\u006d\u0065"];currentUser["\u0070\u006f\u0073\u0069\u0074\u0069\u006f\u006e\u004e\u0061\u006d\u0065"]=_0x2b1fa5["\u0070\u006f\u0073\u0069\u0074\u0069\u006f\u006e\u004e\u0061\u006d\u0065"];usersMap[_0x2b1fa5["\u0069\u0064"]+'']=currentUser;};const initGroupList=()=>{groupList['splice'](0x28e04^0x28e04,groupList["\u006c\u0065\u006e\u0067\u0074\u0068"]);imGroupApi['imGroupListByUser']({})["\u0074\u0068\u0065\u006e"](_0x230ebc=>{function _0x479ea5(_0x3b9b8e,_0x3882b5,_0x41b6ae,_0xc9fb07,_0x483871){return _0x49dd(_0x3b9b8e- -0x38b,_0xc9fb07);}function _0x2c74bd(_0x749cfe,_0x230a0c,_0x572f41,_0x3908a3,_0x9d3689){return _0x49dd(_0x230a0c-0x1f4,_0x3908a3);}if(_0x2c74bd(0x226,0x256,0x28d,0x22e,0x21f)===_0x479ea5(-0x329,-0x313,-0x322,-0x34c,-0x324)){_0x230ebc["\u0066\u006f\u0072\u0045\u0061\u0063\u0068"](_0x199d5d=>{function _0x5c5e29(_0x1aa2cd,_0x2afe86,_0x360693,_0xf2a0e,_0x2950b5){return _0x49dd(_0xf2a0e-0x3e,_0x360693);}function _0x3f9c8f(_0x5da43a,_0x102a2c,_0x459c47,_0x1f1112,_0x3c7337){return _0x49dd(_0x459c47- -0x319,_0x1f1112);}if(_0x3f9c8f(-0x27f,-0x2b6,-0x2b3,-0x28c,-0x279)===_0x3f9c8f(-0x2fe,-0x2f8,-0x2fe,-0x2eb,-0x335)){_0xd8f3a3["\u0073\u0070\u006c\u0069\u0063\u0065"](0x28e04^0x28e04,_0x30dc44["\u006c\u0065\u006e\u0067\u0074\u0068"]);_0x5e557c["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004c\u0069\u0073\u0074\u0042\u0079\u0055\u0073\u0065\u0072"]({})["\u0074\u0068\u0065\u006e"](_0x3ad1ee=>{_0x3ad1ee["\u0066\u006f\u0072\u0045\u0061\u0063\u0068"](_0x40b011=>{_0x40b011["\u0075\u0073\u0065\u0072\u0054\u0079\u0070\u0065"]=0xa0f84^0xa0f86;_0xe4871d["\u0070\u0075\u0073\u0068"](_0x40b011);_0x40b011["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]=-(0xc30ba^0xc30bb);_0x5acb3d[_0x40b011['id']]=_0x40b011;});});}else{_0x199d5d["\u0075\u0073\u0065\u0072\u0054\u0079\u0070\u0065"]=0xa0f84^0xa0f86;groupList['push'](_0x199d5d);_0x199d5d['current']=-(0xc30ba^0xc30bb);usersMap[_0x199d5d["\u0069\u0064"]]=_0x199d5d;}});}else{_0x5bc5ee["\u0063\u006f\u006e\u0074\u0065\u006e\u0074"]=_0xb1ce56['content'];}});};const scrolling=_0x550d8c=>{const{scrollTop:_0x22542a,scrollHeight:_0x440242}=_0x550d8c["\u0064\u0065\u0074\u0061\u0069\u006c"];function _0x127c81(_0x473f59,_0x4e778e,_0x23758c,_0xea93c3,_0x106daa){return _0x49dd(_0x106daa-0xa7,_0x23758c);}const _0x131de9=uni['createSelectorQuery']();_0x131de9["\u0073\u0065\u006c\u0065\u0063\u0074"](_0x127c81(0xdf,0x11a,0xf4,0xf5,0x10f))["\u0062\u006f\u0075\u006e\u0064\u0069\u006e\u0067\u0043\u006c\u0069\u0065\u006e\u0074\u0052\u0065\u0063\u0074"](_0x440e63=>{function _0x180c71(_0xc6a4cb,_0x4f5ccb,_0x443384,_0x54bce7,_0x2353f1){return _0x49dd(_0xc6a4cb- -0x138,_0x4f5ccb);}function _0x52ceea(_0x486b34,_0x197e17,_0x3a9960,_0x4c63c8,_0x581f39){return _0x49dd(_0x581f39- -0x37c,_0x486b34);}function _0x4aa6fc(_0x33aed3,_0x4ebbb1,_0x3f9563,_0x36b444,_0x264a54){return _0x49dd(_0x36b444- -0x36d,_0x264a54);}function _0x74d335(_0x23e429,_0x44748f,_0x5ba310,_0x10a4ca,_0x97292f){return _0x49dd(_0x97292f- -0x153,_0x5ba310);}function _0x5437d4(_0xb9ce46,_0x2cd262,_0x314add,_0xbc43ee,_0x5add86){return _0x49dd(_0x314add- -0x24a,_0xb9ce46);}if(_0x5437d4(-0x247,-0x25c,-0x242,-0x223,-0x225)!==_0x5437d4(-0x22f,-0x277,-0x242,-0x244,-0x225)){_0x7a50e6(_0x4218cc["\u0075\u0073\u0065\u0072\u0049\u0064"]);}else{if(!_0x440e63)return;if(_0x440242-_0x22542a-_0x440e63["\u0068\u0065\u0069\u0067\u0068\u0074"]<(0xafa61^0xafa53)){if(_0x5437d4(-0x204,-0x227,-0x23a,-0x23c,-0x20c)!==_0x4aa6fc(-0x356,-0x34d,-0x394,-0x35d,-0x368)){_0x45bf77["\u0024\u006f\u006e"](_0x5437d4(-0x20a,-0x1bb,-0x1f5,-0x1c5,-0x220),_0x528ce2);}else{if(queryChatRecordParams["\u0074\u006f\u0074\u0061\u006c"]!=-(0x7d946^0x7d947)&&queryChatRecordParams['current']*queryChatRecordParams['size']>=queryChatRecordParams['total']){return;}queryChatRecordParams["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]+=0x18e67^0x18e66;initMessageList();}}}})['exec']();};let _0x67087e;const lastMessageDate=_0x33d9cd=>{let _0x2275df;const _0x187e31=new Date();_0x2275df=_0x379a6e(-0x288,-0x263,-0x2af,-0x25a,-0x265);let _0x20c396;function _0x459656(_0x139835,_0x515f6a,_0x160334,_0x243356,_0x23aabd){return _0x49dd(_0x23aabd-0x233,_0x139835);}function _0xb5b424(_0x32ff89,_0x4624ce,_0x59324a,_0x4f2f09,_0x34893b){return _0x49dd(_0x59324a-0xdd,_0x34893b);}const _0x5b6336=new Date(_0x33d9cd);_0x20c396=0x5+0x8;const _0x972e8b=_0x4b737e=>{return _0x4b737e['getFullYear']()+"\u002d"+String(_0x4b737e["\u0067\u0065\u0074\u004d\u006f\u006e\u0074\u0068"]()+(0xb7551^0xb7550))["\u0070\u0061\u0064\u0053\u0074\u0061\u0072\u0074"](0xe4a2f^0xe4a2d,"\u0030")+"\u002d"+String(_0x4b737e["\u0067\u0065\u0074\u0044\u0061\u0074\u0065"]())['padStart'](0x6ab48^0x6ab4a,"\u0030");};const _0x292839=_0x7b67ff=>{function _0x2b1ebb(_0x3771a3,_0x47e5ed,_0x3bb3e6,_0x5d7b11,_0x35e5ba){return _0x49dd(_0x47e5ed-0x3d7,_0x35e5ba);}function _0x584d50(_0x160910,_0x1246f3,_0xb2ef23,_0x44a2ee,_0xb84103){return _0x49dd(_0x160910-0x225,_0x1246f3);}if(_0x2b1ebb(0x434,0x444,0x414,0x465,0x471)===_0x2b1ebb(0x45f,0x444,0x447,0x44e,0x454)){return String(_0x7b67ff["\u0067\u0065\u0074\u0048\u006f\u0075\u0072\u0073"]())['padStart'](0xc1d92^0xc1d90,"\u0030")+"\u003a"+String(_0x7b67ff["\u0067\u0065\u0074\u004d\u0069\u006e\u0075\u0074\u0065\u0073"]())['padStart'](0x91b61^0x91b63,"\u0030");}else{return _0x2ffde0(_0x36253c);}};function _0x3c0e4d(_0x1cd57c,_0x5b81a9,_0x32213e,_0x40fe90,_0x5994d2){return _0x49dd(_0x5994d2-0x20f,_0x40fe90);}const _0x9ba18e=new Date(_0x187e31);_0x9ba18e["\u0073\u0065\u0074\u0044\u0061\u0074\u0065"](_0x9ba18e["\u0067\u0065\u0074\u0044\u0061\u0074\u0065"]()-(0xd6ccb^0xd6cca));function _0x379a6e(_0x387503,_0x27649f,_0x39917f,_0x266515,_0x1bd87c){return _0x49dd(_0x387503- -0x2e7,_0x39917f);}function _0x3370cc(_0x44ee34,_0x414aa3,_0x293165,_0x2cfb52,_0x517415){return _0x49dd(_0x293165- -0x231,_0x517415);}if(_0x972e8b(_0x187e31)===_0x972e8b(_0x5b6336)){return _0x292839(_0x5b6336);}else if(_0x972e8b(_0x9ba18e)===_0x972e8b(_0x5b6336)){return"\u6628\u5929";}else{if(_0x3c0e4d(0x2a4,0x23a,0x26c,0x280,0x273)!==_0x3c0e4d(0x2aa,0x267,0x27c,0x26d,0x273)){_0xbc11f7['showToast']({"\u0074\u0069\u0074\u006c\u0065":_0x379a6e(-0x2c8,-0x2d3,-0x2ee,-0x29f,-0x2bc),'icon':_0x3370cc(-0x1f0,-0x232,-0x215,-0x1f5,-0x247)});return;}else{return _0x972e8b(_0x5b6336);}}};function _0x43af(){const _0x5624a7=["dIresUmorf".split("").reverse().join(""),"\u0073\u006f\u0072\u0074","etaDtes".split("").reverse().join(""),"dIresUot".split("").reverse().join(""),"\u0046\u0058\u0075\u0050\u0072","\u007a\u004b\u007a\u0048\u006e","eman".split("").reverse().join(""),"tsiLresUenilno".split("").reverse().join(""),"\u006d\u0065\u0073\u0073\u0061\u0067\u0065\u0054\u0079\u0070\u0065","ofnIresu".split("").reverse().join(""),"\u0073\u0070\u006c\u0069\u0063\u0065","egap-mi".split("").reverse().join(""),"\u0063\u006f\u006e\u0074\u0065\u006e\u0074","llaceRsi".split("").reverse().join(""),"\u0049\u0075\u0079\u0047\u0066","\u0065\u0068\u006b\u004f\u004d","\u0050\u0048\u004d\u0045\u0075","\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065","\u0026\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065\u003d\u0032","lMesj".split("").reverse().join(""),"TRXBig9297".split("").reverse().join(""),"epyTresu".split("").reverse().join(""),"resUyBtsiLpuorGmi".split("").reverse().join(""),"ceghom".split("").reverse().join(""),"vnElla".split("").reverse().join(""),"\u0024\u006f\u006e","nruteRegaPtahc".split("").reverse().join(""),"\u0066\u006f\u0072\u0045\u0061\u0063\u0068","\u0052\u0058\u0074\u0053\u0070","\u0031\u0035\u0038\u004d\u005a\u007a\u0056\u0056\u0047","hGExcV1643".split("").reverse().join(""),"\u0067\u0065\u0074\u0046\u0075\u006c\u006c\u0059\u0065\u0061\u0072","liated".split("").reverse().join(""),"\u0073\u0075\u0066\u0066\u0069\u0078","yreuQrotceleSetaerc".split("").reverse().join(""),"\u0034\u0079\u0065\u0053\u0062\u006d\u007a","\u0065\u006a\u0070\u0062\u006b\u006f","\u0049\u004d\u6a21\u5757\u672a\u6388\u6743\uff01\uff01\uff01","\u0070\u006f\u0073\u0069\u0074\u0069\u006f\u006e\u004e\u0061\u006d\u0065","\u0070\u0073\u0062\u007a\u0073","ofnItahCpmeTtes".split("").reverse().join(""),"qAfAW".split("").reverse().join(""),"etaDteg".split("").reverse().join(""),"ZTeWr".split("").reverse().join(""),"\u0067\u0065\u0074\u004d\u006f\u006e\u0074\u0068","aera-llorcs.".split("").reverse().join(""),"\u0062\u006f\u0075\u006e\u0064\u0069\u006e\u0067\u0043\u006c\u0069\u0065\u006e\u0074\u0052\u0065\u0063\u0074","\u0063\u0065\u0079\u0059\u006e","iYdMV".split("").reverse().join(""),"\u0074\u0079\u0070\u0065","\u004d\u0064\u006b\u0048\u0054","\u0070\u0042\u004f\u0046\u0061","\u0070\u0069\u0066\u006a\u006c\u006a","\u0035\u0039\u0038\u0038\u006a\u0075\u0077\u0053\u006c\u004f","\u002f\u0075\u006e\u0069\u005f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006d\u0070\u006f\u006e\u0065\u006e\u0074\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006e\u0074\u0061\u0063\u0074\u0073\u002f\u0067\u0072\u006f\u0075\u0070\u0073","\u0032\u0033\u0038\u0033\u0035\u0031\u0038\u0078\u0046\u005a\u0053\u0043\u0043","daeRsi".split("").reverse().join(""),"latot".split("").reverse().join(""),"\u0031\u0033\u0035\u0034\u0038\u0030\u0034\u0030\u004f\u0059\u0074\u005a\u004f\u0064","NFFtOD5348652".split("").reverse().join(""),"]\u7247\u56FE[".split("").reverse().join(""),"\u0070\u0075\u0073\u0068","TuPIy".split("").reverse().join(""),"\u0075\u006e\u0072\u0065\u0061\u0064\u0043\u006f\u0075\u006e\u0074","\u0070\u0061\u0072\u0073\u0065","xgMlM".split("").reverse().join(""),"\u0032\u0037\u0037\u0036\u0044\u006d\u0047\u0054\u0079\u004d","\u0071\u0075\u0065\u0072\u0079\u0043\u0068\u0061\u0074\u0052\u0065\u0063\u006f\u0072\u0064","\u0076\u0044\u0069\u0047\u0071","\u006e\u0075\u006d\u0062\u0065\u0072","neht".split("").reverse().join(""),"\u0062\u0061\u0073\u0065\u0055\u0072\u006c","\u0073\u0065\u006c\u0065\u0063\u0074","UVBkX".split("").reverse().join(""),"eulav".split("").reverse().join(""),"\u004e\u005a\u006d\u0048\u0065","\u0069\u006d\u0055\u0073\u0065\u0072\u004c\u0069\u0073\u0074","\u0063\u0075\u0072\u0072\u0065\u006e\u0074","\u0067\u0065\u0074","\u0061\u0076\u0061\u0074\u0061\u0072","\u0070\u0061\u0064\u0053\u0074\u0061\u0072\u0074","gbPiog12".split("").reverse().join(""),"\u0067\u0065\u0074\u0048\u006f\u0075\u0072\u0073","\u006f\u0072\u0067\u004e\u0061\u006d\u0065","\u006e\u0075\u0053\u0049\u004f","\u006e\u006f\u006e\u0065","xednIdnif".split("").reverse().join(""),"\u0072\u0065\u0063\u006f\u0072\u0064\u0073","\u8fde\u63a5\u5df2\u65ad\u5f00","\u0061\u0075\u0074\u0068\u0053\u0074\u0061\u0074\u0075\u0073","\u006c\u0065\u006e\u0067\u0074\u0068","emiTteg".split("").reverse().join(""),"\u0065\u006e\u0076\u004b\u0065\u0079","\u0065\u0078\u0065\u0063","\u002f\u0075\u006e\u0069\u005f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006d\u0070\u006f\u006e\u0065\u006e\u0074\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u0068\u0061\u0074\u002f\u0069\u006e\u0064\u0065\u0078\u003f\u0075\u0073\u0065\u0072\u0049\u0064\u003d","\u0069\u006e\u0069\u0074\u0057\u0065\u0062\u0053\u006f\u0063\u006b\u0065\u0074","\u0073\u0074\u0072\u0069\u006e\u0067","XnbKs".split("").reverse().join(""),"\u0052\u006f\u005a\u0066\u0062","sretteg".split("").reverse().join(""),"\u0075\u006e\u004f\u006e\u006c\u0069\u006e\u0065\u0055\u0073\u0065\u0072","thgieh".split("").reverse().join(""),"\u0065\u0072\u0072\u006f\u0072","\u0035\u0039\u0031\u0032\u0030\u0033\u0035\u0043\u006f\u0045\u0041\u004f\u0063","dIresu".split("").reverse().join(""),"tahc".split("").reverse().join(""),"setuniMteg".split("").reverse().join(""),"\u0069\u006e\u0064\u0065\u0078\u004f\u0066","epyTtahc".split("").reverse().join(""),"\u0037\u0038\u0038\u0038\u0031\u0069\u0054\u0066\u0055\u0068\u006a","]\u4EF6\u6587[".split("").reverse().join(""),"\u006d\u006e\u006f\u0053\u0078","\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074","oTetagivan".split("").reverse().join(""),"\u0073\u0069\u007a\u0065","\u0065\u004d\u0056\u0053\u0072"];_0x43af=function(){return _0x5624a7;};return _0x43af();}_0x67087e=0x3+0x8;onMounted(()=>{webSocketManager["\u0069\u006e\u0069\u0074\u0057\u0065\u0062\u0053\u006f\u0063\u006b\u0065\u0074"](store['getters']['allEnv'][store["\u0067\u0065\u0074\u0074\u0065\u0072\u0073"]["\u0065\u006e\u0076\u004b\u0065\u0079"]]["\u0062\u0061\u0073\u0065\u0055\u0072\u006c"]);});const handleChatReturn=_0x48071d=>{if(_0x48071d['userId']){handleUnreadMessages(_0x48071d["\u0075\u0073\u0065\u0072\u0049\u0064"]);}};let _0xdf_0xc45;const handleUnreadMessages=_0x4e4a73=>{ImMessageUserVoList["\u0066\u006f\u0072\u0045\u0061\u0063\u0068"](_0x34b973=>{function _0x3bc256(_0x218822,_0x35d4c8,_0x542b71,_0x1a66ed,_0x13bce8){return _0x49dd(_0x1a66ed-0x97,_0x218822);}function _0x2cae6d(_0x5f1515,_0x1404d3,_0xdde2b4,_0x4d0922,_0x4774bc){return _0x49dd(_0x4d0922-0x1c8,_0x4774bc);}function _0x50cfa0(_0x2fbfcc,_0x4e5888,_0x2a666b,_0x2f6a57,_0x168c9e){return _0x49dd(_0x2f6a57-0x54,_0x2a666b);}function _0x1a81d3(_0x4d206c,_0x4cba03,_0x187fd6,_0x2a2402,_0x5b392d){return _0x49dd(_0x4cba03-0x1bb,_0x2a2402);}if(_0x1a81d3(0x224,0x225,0x236,0x229,0x213)===_0x1a81d3(0x1c9,0x1c0,0x1f9,0x196,0x1d3)){_0x21b48b['userId']=_0x3a7096['id'];_0x21dcb2(_0xf65396);}else{if(_0x34b973['userId']==_0x4e4a73){if(_0x1a81d3(0x232,0x205,0x219,0x1ce,0x21d)!==_0x2cae6d(0x231,0x246,0x242,0x212,0x241)){return;}else{_0x34b973['unreadCount']=0x3e6af^0x3e6af;}}}});};function _0x4a4c99(_0x5a678b,_0x3dc523,_0x36f29e,_0x457fb6,_0x181406){return _0x49dd(_0x181406- -0x112,_0x3dc523);}_0xdf_0xc45=0x0+0x4;onLoad(()=>{function _0x388d1d(_0x1c56fe,_0x5070e0,_0x29c9ad,_0x39afd2,_0x4e9e4c){return _0x49dd(_0x4e9e4c-0x195,_0x1c56fe);}uni["\u0024\u006f\u006e"](_0x388d1d(0x1f8,0x220,0x215,0x1d3,0x1ea),handleChatReturn);});initMessageList();getUserList();initGroupList();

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
