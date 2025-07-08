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
(function(_0x273453,_0x5b7a56){function _0x3f7ef8(_0x47efab,_0x3860f4,_0x62e7aa,_0x598d8f,_0x53e53){return _0x3760(_0x3860f4- -0x3ad,_0x47efab);}function _0x25b3b3(_0x2018ae,_0x46bd28,_0x4aa3fc,_0x49b05f,_0x399667){return _0x3760(_0x46bd28-0xf5,_0x399667);}function _0x4009aa(_0x1ec57b,_0x349fe2,_0x2e1507,_0x4ad37a,_0x2a1edd){return _0x3760(_0x349fe2-0x2c8,_0x4ad37a);}function _0x2a93b7(_0x2e73c0,_0x4d40c7,_0x1a7e06,_0x20c196,_0x56150e){return _0x3760(_0x20c196-0x28d,_0x56150e);}function _0x4f857c(_0x5a0213,_0x4709be,_0x2ad6ab,_0x1ec26d,_0x952470){return _0x3760(_0x952470-0x38,_0x2ad6ab);}const _0x5d13d8=_0x273453();do{try{const _0x2c62fd=parseInt(_0x2a93b7(0x2d5,0x2b1,0x2f5,0x2db,0x2ad))/0x1*(parseInt(_0x4009aa(0x348,0x364,0x322,0x383,0x39c))/0x2)+parseInt(_0x2a93b7(0x2d3,0x2a5,0x28f,0x28e,0x276))/0x3*(parseInt(_0x4f857c(0x8b,0x4f,0xe7,0xa5,0x95))/0x4)+-parseInt(_0x3f7ef8(-0x3aa,-0x3a7,-0x37d,-0x3df,-0x3a4))/0x5+parseInt(_0x2a93b7(0x2c4,0x32d,0x2b8,0x2f5,0x2d0))/0x6+-parseInt(_0x4009aa(0x2d6,0x2d1,0x2d2,0x27f,0x322))/0x7*(parseInt(_0x3f7ef8(-0x3b8,-0x3a2,-0x3c3,-0x35e,-0x383))/0x8)+-parseInt(_0x3f7ef8(-0x3c9,-0x3a8,-0x3a2,-0x3cb,-0x3f1))/0x9*(parseInt(_0x25b3b3(0x19e,0x150,0x14a,0x11f,0x173))/0xa)+parseInt(_0x4f857c(0x4d,0x7e,0x70,0x90,0x7b))/0xb;if(_0x2c62fd===_0x5b7a56){break;}else{_0x5d13d8["\u0070\u0075\u0073\u0068"](_0x5d13d8["\u0073\u0068\u0069\u0066\u0074"]());}}catch(_0x34d8b5){_0x5d13d8["\u0070\u0075\u0073\u0068"](_0x5d13d8["\u0073\u0068\u0069\u0066\u0074"]());}}while(!![]);})(_0x98c2,0x3eeeb);import{ref,onMounted,reactive,nextTick,onUnmounted}from"\u0076\u0075\u0065";import _0x1b429e from"\u002e\u002e\u002f\u0069\u006d\u002d\u0075\u0074\u0069\u006c\u0073\u002f\u0069\u006d\u002d\u0073\u0074\u006f\u0072\u0065";import _0x5b12f5 from"\u0040\u002f\u0075\u0074\u0069\u006c\u0073\u002f\u0073\u0074\u006f\u0072\u0061\u0067\u0065";import{dateTimeFormat,getUploadType}from"\u002e\u002e\u002f\u0069\u006d\u002d\u0075\u0074\u0069\u006c\u0073\u002f\u0069\u006d\u002d\u0064\u0061\u0074\u0065";import _0xb3c0bf from"\u002e\u002e\u002f\u0069\u006d\u002d\u0061\u0070\u0069\u002f\u0069\u006d\u002d\u0069\u006e\u0064\u0065\u0078\u002d\u0061\u0070\u0069";import _0x2d2a81 from"\u002e\u002e\u002f\u0069\u006d\u002d\u0061\u0070\u0069\u002f\u0069\u006d\u002d\u0067\u0072\u006f\u0075\u0070\u002d\u006d\u0065\u006d\u0062\u0065\u0072\u002d\u0061\u0070\u0069";import{useWebSocket}from"\u002e\u002e\u002f\u0077\u0065\u0062\u0073\u006f\u0063\u006b\u0065\u0074\u002f\u0075\u0073\u0065\u0057\u0065\u0062\u0053\u006f\u0063\u006b\u0065\u0074";import _0xb3483c from"\u0040\u002f\u0061\u0070\u0069\u002f\u0064\u0065\u0076\u002f\u0066\u0069\u006c\u0065\u002d\u0061\u0070\u0069";let _0xd5369f;function _0x4df6e4(_0x2e7502,_0x24c81b,_0x5bd04c,_0x34ea37,_0x23e7c8){return _0x3760(_0x5bd04c- -0x20c,_0x24c81b);}const usersMap=reactive({});_0xd5369f=0x4;var _0x_0x87d=0x8+0x6;const currentUser=reactive({});_0x_0x87d=_0x4df6e4(-0x18c,-0x1f6,-0x1b8,-0x1c2,-0x161);var _0x2_0x39f=0x4+0x7;const targetUserId=reactive({});_0x2_0x39f=_0x5d4bfe(0x0,-0x53,-0x42,0x9,-0x25);const messageContainer=ref(null);let _0x2db9f;const messgaeScrollHeight=ref(0x1c230^0x1c230);_0x2db9f=0x3+0x2;var _0xd3ge4a=0x8+0x3;const messageListMap=reactive({});_0xd3ge4a=0x3;const groupMutedList=reactive({});const cancelSilenceDateTime=ref(0xa3fa0^0xa3fa0);const showExtPanel=ref(![]);const isInputFocused=ref(![]);const keyboardHeight=ref(0x7d382^0x7d382);var _0x4121d=0x7+0x0;const setIntervalTime=ref(null);_0x4121d=_0x5d4bfe(0x61,0x50,0x20,-0xd,0x68);function _0xd77347(_0x3a9d62,_0x2a10aa,_0x4fa39a,_0x2f77f3,_0x36a988){return _0x3760(_0x2a10aa- -0x22e,_0x2f77f3);}const queryChatRecordWithUserParams=reactive({'current':0x1,"\u0073\u0069\u007a\u0065":0xf,"\u0075\u0073\u0065\u0072\u0049\u0064":''});const imageSuffix=[_0xd77347(-0x23b,-0x20b,-0x255,-0x1ca,-0x24e),_0x5d4bfe(-0x6,-0x6e,-0x38,-0x80,0x8),_0x22c818(-0x106,-0x178,-0x163,-0x175,-0x137),_0x4df6e4(-0x1d2,-0x204,-0x1d7,-0x215,-0x1e3)];var _0x2d2c7e=0x5+0x5;const inputMessage=ref('');function _0x22c818(_0x5a4db8,_0x5a6173,_0x922cba,_0x73d106,_0x2e67b8){return _0x3760(_0x2e67b8- -0x151,_0x5a6173);}function _0x51621b(_0x441275,_0x3e053a,_0x4a9719,_0x56cf8f,_0x572e35){return _0x3760(_0x4a9719- -0x214,_0x3e053a);}_0x2d2c7e=_0x4df6e4(-0x1ee,-0x13d,-0x19b,-0x199,-0x199);var _0xf7g38f=0x4+0x6;const scrollTop=ref(0xb84cf^0xb84cf);_0xf7g38f=0x5;function _0x98c2(){const _0x562d84=["tceRtneilCgnidnuob".split("").reverse().join(""),"snoitpo".split("").reverse().join(""),"\u0067\u0065\u0074","UpaJB".split("").reverse().join(""),"\u0066\u006c\u006f\u006f\u0072","WHHDm".split("").reverse().join(""),"mirt".split("").reverse().join(""),"dInruteRcimanyDdaolpUelif".split("").reverse().join(""),"nxovF".split("").reverse().join(""),"\u0055\u005a\u007a\u0055\u0059","\u0064\u0069\u0072\u0065\u0063\u0074\u0069\u006f\u006e","\u0051\u006a\u0043\u007a\u0048","yreuQrotceleSetaerc".split("").reverse().join(""),"jUHJs".split("").reverse().join(""),"dAToV".split("").reverse().join(""),"\u002e\u0078\u006c\u0073\u0078","\u0043\u0055\u0041\u0065\u006a","\u0076\u0061\u006c\u0075\u0065","\u0024\u0065\u006d\u0069\u0074","nruteRegaPtahc".split("").reverse().join(""),"\u002e\u0078\u006c\u0073","nNopf".split("").reverse().join(""),"\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065","hmOaJ".split("").reverse().join(""),"htgnel".split("").reverse().join(""),"\u006c\u0066\u006a\u006c\u0063\u0066","\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0049\u0064","\u004f\u0051\u0071\u004d\u0047","neht".split("").reverse().join(""),"\u0073\u0074\u0079\u006c\u0065","pot".split("").reverse().join(""),"pwhPl".split("").reverse().join(""),"egamIesoohc".split("").reverse().join(""),"\u8fde\u63a5\u5df2\u65ad\u5f00","SaisUD6".split("").reverse().join(""),"\u006d\u0069\u0062\u0063\u0063\u0061","\u0073\u0069\u007a\u0065","dIpuorg".split("").reverse().join(""),"DwqGL".split("").reverse().join(""),"dqmloi".split("").reverse().join(""),"sseccus".split("").reverse().join(""),"xednIpat".split("").reverse().join(""),"\u0046\u0061\u0078\u006a\u0072","\u006d\u0073\u0067\u005f","\u0064\u0065\u0074\u0061\u0069\u006c","YPpDT".split("").reverse().join(""),"\u0067\u0070\u006f\u004f\u0061","MEVzl".split("").reverse().join(""),"\u004b\u0078\u0048\u0041\u0044","htap".split("").reverse().join(""),"DlOqN".split("").reverse().join(""),"\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u004d\u0075\u0074\u0065\u004c\u0069\u0073\u0074","\u0066\u0069\u006c\u0065\u0055\u0070\u006c\u006f\u0061\u0064\u0041\u006c\u0069\u0079\u0075\u006e\u0052\u0065\u0074\u0075\u0072\u006e\u0049\u0064","\u0062\u006d\u0070","\u0071\u0075\u0065\u0072\u0079\u0043\u0068\u0061\u0074\u0052\u0065\u0063\u006f\u0072\u0064\u0057\u0069\u0074\u0068\u0055\u0073\u0065\u0072","cexe".split("").reverse().join(""),"\u006b\u0065\u0079\u0073","\u0064\u006f\u0077\u006e\u006c\u006f\u0061\u0064\u0050\u0061\u0074\u0068","\u0048\u0068\u0062\u0076\u0049","thgieh".split("").reverse().join(""),"pQnwp".split("").reverse().join(""),"\u0076\u0071\u0075\u0041\u0065","mottoBgniddap".split("").reverse().join(""),"\u0067\u0065\u0074\u0054\u0069\u006d\u0065","\u0049\u0079\u0079\u0076\u0067","\u0076\u0044\u0046\u0041\u0074","\u0070\u0075\u0073\u0068","\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065","\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074","ViNQSq5502".split("").reverse().join(""),"NLGhm".split("").reverse().join(""),"\u0024\u0070\u0061\u0067\u0065","Dvttk".split("").reverse().join(""),"\u0037\u0036\u0030\u0035\u0071\u0067\u004c\u0046\u007a\u0045","\u0032\u0030\u0039\u0030\u0030\u0030\u0030\u0076\u004e\u0076\u0056\u004a\u0064","NvxuK".split("").reverse().join(""),"xiffus".split("").reverse().join(""),"XMNYkh329591".split("").reverse().join(""),"\u0066\u0069\u0072\u0047\u0069","\u0031\u0036\u0065\u0052\u006c\u0074\u0067\u0042","khbecg".split("").reverse().join(""),"\u0073\u0065\u0074\u0043\u006c\u0069\u0070\u0062\u006f\u0061\u0072\u0064\u0044\u0061\u0074\u0061","\u0062\u0064\u0070\u0079\u006a","\u0070\u0049\u0071\u0055\u0044","\u0058\u0044\u006f\u0059\u0075","\u0073\u0065\u0074\u004d\u0065\u0073\u0073\u0061\u0067\u0065\u0052\u0065\u0061\u0064","tceles".split("").reverse().join(""),"\u0049\u0078\u0041\u004c\u0078","tnetnoc-tahc.".split("").reverse().join(""),"\u006e\u006f\u006e\u0065","\u0076\u0070\u006f\u0067\u0048","eliFesoohc".split("").reverse().join(""),"hcaErof".split("").reverse().join(""),"seliFpmet".split("").reverse().join(""),"\u006a\u0070\u0065\u0067","gfbKU".split("").reverse().join(""),"\u0067\u0065\u0074\u0054\u0065\u006d\u0070\u0043\u0068\u0061\u0074\u0049\u006e\u0066\u006f","OFJxD".split("").reverse().join(""),"\u0044\u0061\u0077\u004a\u0042","\u0075\u0073\u0065\u0072\u0049\u006e\u0066\u006f","\u0046\u006f\u0047\u0070\u0055","\u0056\u006a\u0062\u004d\u0064","\u006b\u004f\u0056\u0076\u0046","\u0070\u006e\u0067","\u590d\u5236\u6210\u529f","\u0053\u0057\u006f\u0062\u0069","\u0046\u0061\u004d\u0078\u0067","\u0074\u0044\u0043\u0063\u006a","liateDelif".split("").reverse().join(""),"\u0070\u0072\u0065\u0076\u0069\u0065\u0077\u0049\u006d\u0061\u0067\u0065","\u0071\u0075\u0065\u0072\u0079\u0053\u0065\u006c\u0065\u0063\u0074\u006f\u0072","alorQ".split("").reverse().join(""),"xcod.".split("").reverse().join(""),"\u0075\u006e\u0073\u0068\u0069\u0066\u0074","=dIpuorg?gnittes-puorg/stcatnoc/mi-elibom-ywons/stnenopmoc/mi-elibom-ywons/seludom_inu/".split("").reverse().join(""),"\u0061\u0076\u0069","tuWwk".split("").reverse().join(""),"nuyilA".split("").reverse().join(""),"oci".split("").reverse().join(""),"\u0062\u006e\u0052\u006e\u0057","\u004c\u006f\u0063\u0061\u006c","fig".split("").reverse().join(""),"\u006d\u006f\u0076","\u0068\u0069\u0064\u0065\u004b\u0065\u0079\u0062\u006f\u0061\u0072\u0064","tnerruc".split("").reverse().join(""),"\u0064\u0072\u0072\u0054\u004b","dInruteRdaolpUelif".split("").reverse().join(""),"won".split("").reverse().join(""),"\u0075\u0073\u0065\u0072\u0049\u0064","epyTegassem".split("").reverse().join(""),"\u8C61\u5BF9\u5929\u804A\u62E9\u9009\u8BF7".split("").reverse().join(""),"\u0063\u006a\u0062\u0068\u006c\u0065","\u529F\u6210\u56DE\u64A4".split("").reverse().join(""),"\u0043\u0054\u0073\u006c\u0043","\u0070\u0061\u0072\u0073\u0065","jbdSkI4354042".split("").reverse().join(""),"\u002e\u006d\u0065\u0073\u0073\u0061\u0067\u0065\u002d\u006c\u0069\u0073\u0074","\u0066\u0069\u006c\u0065\u0055\u0070\u006c\u006f\u0061\u0064\u0054\u0065\u006e\u0063\u0065\u006e\u0074\u0052\u0065\u0074\u0075\u0072\u006e\u0049\u0064","\u0064\u0056\u0057\u004f\u0046","ncnmhh".split("").reverse().join(""),"\u0064\u0067\u0069\u0065\u006e\u006b","gpj".split("").reverse().join(""),"tnetnoc".split("").reverse().join(""),"teehSnoitcAwohs".split("").reverse().join(""),"4pm".split("").reverse().join(""),"\u0056\u0063\u004b\u0067\u0062","gNXusq11344".split("").reverse().join(""),"\u0070\u004c\u0047\u004a\u006b","CsUsF".split("").reverse().join(""),"\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f","latot".split("").reverse().join(""),"MeGEX".split("").reverse().join(""),"dbbqip".split("").reverse().join(""),"\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064","\u0063\u0061\u0074\u0063\u0068","\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0042\u0061\u0063\u006b","\u0063\u0068\u0061\u0074\u005f\u006d\u0065\u0073\u0073\u0061\u0067\u0065","\u0073\u0069\u006c\u0065\u006e\u0063\u0065\u0054\u0069\u006d\u0065","tJjZR".split("").reverse().join(""),"WRvZDG032".split("").reverse().join(""),"uYLIL".split("").reverse().join(""),"\u0031\u0033\u0038\u0038\u004c\u006e\u0079\u0063\u006c\u0076","Opsjw".split("").reverse().join(""),"modnar".split("").reverse().join(""),"gnidnes".split("").reverse().join(""),"\u002e\u0064\u006f\u0063","sdrocer".split("").reverse().join(""),"rtsbus".split("").reverse().join(""),"GTBDA".split("").reverse().join(""),"\u0057\u0064\u0041\u004e\u0050","\u002e\u0070\u0064\u0066","bihvM".split("").reverse().join(""),"\u0039\u0037\u0031\u0037\u0037\u0032\u004d\u0071\u0051\u0053\u0077\u0053","reicp".split("").reverse().join(""),"\u0074\u006f\u0053\u0074\u0072\u0069\u006e\u0067","tnecneT".split("").reverse().join(""),"\u0069\u006d\u0063\u004f\u004b","iYdJv".split("").reverse().join(""),"\u0063\u0068\u0061\u0074\u002d\u0070\u0061\u0067\u0065","\u0065\u0052\u0054\u0076\u006e","\u0054\u0047\u0057\u006d\u0046","\u006f\u0062\u0067\u0070\u0069\u006b","EBrui".split("").reverse().join(""),"\u0072\u006d\u0076\u0062","\u0041\u004a\u0069\u0064\u0043","\u0073\u0063\u0072\u006f\u006c\u006c\u0048\u0065\u0069\u0067\u0068\u0074","kcploc".split("").reverse().join(""),"\u0072\u0065\u0063\u0061\u006c\u006c\u004d\u0065\u0073\u0073\u0061\u0067\u0065","LdMWE".split("").reverse().join(""),"msgFB".split("").reverse().join("")];_0x98c2=function(){return _0x562d84;};return _0x98c2();}const formatCancelSilenceDateTime=()=>{function _0x35bf32(_0x476ef5,_0x16eb4f,_0x2a22b0,_0x2bde26,_0x9607b8){return _0x3760(_0x9607b8- -0x1f6,_0x2a22b0);}if(cancelSilenceDateTime["\u0076\u0061\u006c\u0075\u0065"]>(0x5bc0d^0x5bc31)){if(_0x2aac0e(0x415,0x43d,0x437,0x440,0x419)===_0x2aac0e(0x415,0x457,0x431,0x3c1,0x418)){return Math["\u0066\u006c\u006f\u006f\u0072"](cancelSilenceDateTime["\u0076\u0061\u006c\u0075\u0065"]/(0xa1216^0xa122a))+"\u5206"+cancelSilenceDateTime['value']%(0x39da8^0x39d94)+"\u79d2";}else{_0x1ccdbf['value']=0xe6722^0xe6722;_0x3bd84c(_0x2b9234['value']);}}function _0x2aac0e(_0x3adb26,_0x3a0dd2,_0x3681fa,_0x5b9c59,_0x278352){return _0x3760(_0x3adb26-0x38b,_0x3681fa);}return cancelSilenceDateTime['value']+"\u79d2";};let _0x645fa;const goToGroupSetting=()=>{function _0x265f57(_0x3761aa,_0x3a0022,_0x2378cd,_0x13252b,_0x29c755){return _0x3760(_0x3a0022- -0x172,_0x2378cd);}uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f"]({'url':_0x265f57(-0xe7,-0x144,-0xf7,-0x15a,-0x12c)+queryChatRecordWithUserParams['userId']});};_0x645fa=0x0+0x3;var _0xb3dgec=0x8+0x9;const handleBack=()=>{function _0xa18e52(_0x21af22,_0x502168,_0x4fbbbd,_0xfea5f7,_0x32d867){return _0x3760(_0x21af22- -0x3b,_0xfea5f7);}uni['$emit'](_0xa18e52(0x52,0x8d,0x5e,0x5b,0x74),{'userId':targetUserId['userId']});setTimeout(()=>{function _0x4b3899(_0x4e1785,_0x55cf43,_0x4d0978,_0x2f3205,_0x312afc){return _0x3760(_0x4d0978- -0xfb,_0x2f3205);}function _0x11e26d(_0x3f5dde,_0x54fe0e,_0x1d93c2,_0xa02ea8,_0x2213eb){return _0x3760(_0x54fe0e-0x388,_0x1d93c2);}if(_0x4b3899(-0xae,-0x69,-0x78,-0xb8,-0x8f)===_0x4b3899(-0xb8,-0xa4,-0xd0,-0xcf,-0xce)){_0x5e3d2d["\u0063\u0068\u006f\u006f\u0073\u0065\u0049\u006d\u0061\u0067\u0065"]({"\u0063\u006f\u0075\u006e\u0074":0x1,"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":_0xe2e11a=>{const _0x13e991=_0xe2e11a["\u0074\u0065\u006d\u0070\u0046\u0069\u006c\u0065\u0073"][0xc8d4f^0xc8d4f]['path'];_0x72b081({'filePath':_0x13e991})["\u0074\u0068\u0065\u006e"](_0x48cf49=>{_0x5c6e62['fileDetail']({"\u0069\u0064":_0x48cf49})["\u0074\u0068\u0065\u006e"](_0x195eaa=>{_0x7840fd["\u0076\u0061\u006c\u0075\u0065"]=!_0x5b424a['value'];_0x58cbf9(_0x195eaa,_0x48cf49);});});}});}else{uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0042\u0061\u0063\u006b"]({'delta':0x1});}},0x542e1^0x542d3);};_0xb3dgec=0x5+0x2;const handleInputFocus=_0x759859=>{isInputFocused['value']=!![];showExtPanel['value']=![];nextTick(()=>{function _0x526f84(_0x4a3e3c,_0x142943,_0x2ec1b7,_0x50c3c6,_0x68f226){return _0x3760(_0x50c3c6-0x108,_0x68f226);}function _0x2ba486(_0x940dd6,_0x51917a,_0x202564,_0x3a177a,_0x12b1eb){return _0x3760(_0x12b1eb-0x84,_0x940dd6);}if(_0x526f84(0x16c,0x17f,0x123,0x12d,0x127)===_0x526f84(0x143,0x11f,0x11e,0x12d,0x107)){scrollToBottom();}else{if(_0x4ff86e[_0xdcc3d['userId']]){return;}if(_0xfee0f7["\u0076\u0061\u006c\u0075\u0065"]){_0x2a6871["\u0068\u0069\u0064\u0065\u004b\u0065\u0079\u0062\u006f\u0061\u0072\u0064"]();}_0x14a38c["\u0076\u0061\u006c\u0075\u0065"]=!_0xd9095f["\u0076\u0061\u006c\u0075\u0065"];}});};var _0x2fd8bc=0x9+0x6;const handleInputBlur=_0x19169a=>{isInputFocused["\u0076\u0061\u006c\u0075\u0065"]=![];};_0x2fd8bc=_0xd77347(-0x25f,-0x222,-0x21d,-0x23f,-0x280);var _0x3_0xg66=0x6+0x6;const handleInputClick=_0x4a1a77=>{showExtPanel['value']=![];setTimeout(()=>{nextTick(()=>{scrollToBottom();});},0xcc1a6^0xcc052);};_0x3_0xg66=0x4+0x5;let _0xdfe;const handleKeyboardHeightChange=_0x416e4d=>{keyboardHeight['value']=_0x416e4d['detail']['height'];adjustLayoutForKeyboard(_0x416e4d["\u0064\u0065\u0074\u0061\u0069\u006c"]["\u0068\u0065\u0069\u0067\u0068\u0074"]);nextTick(()=>{function _0x3d2b00(_0x3ae8e2,_0x1e82ee,_0xb9e356,_0x4d47ea,_0x4af893){return _0x3760(_0x4af893- -0x32,_0xb9e356);}function _0x21dcd4(_0x384888,_0x405f39,_0x1bf1b5,_0x4927a1,_0x123c0d){return _0x3760(_0x384888- -0x71,_0x123c0d);}if(_0x3d2b00(0x98,0x60,-0x9,0x1a,0x46)!==_0x3d2b00(-0xc,0x6,0x3d,-0x4e,-0x10)){scrollToBottom();}else{const _0x2aaf9a=_0x543672["\u0074\u0065\u006d\u0070\u0046\u0069\u006c\u0065\u0073"][0xa2f0c^0xa2f0c]["\u0070\u0061\u0074\u0068"];_0xec9ee7({"\u0066\u0069\u006c\u0065\u0050\u0061\u0074\u0068":_0x2aaf9a})['then'](_0x48d9fc=>{_0x3e131e['fileDetail']({"\u0069\u0064":_0x48d9fc})["\u0074\u0068\u0065\u006e"](_0x33c976=>{_0x207c2d["\u0076\u0061\u006c\u0075\u0065"]=!_0x23e2fe["\u0076\u0061\u006c\u0075\u0065"];_0x19933e(_0x33c976,_0x48d9fc);});});}});};_0xdfe=_0x22c818(-0x7e,-0xab,-0xe7,-0xce,-0xdb);let _0x3fa9b;const adjustLayoutForKeyboard=_0x5d0d32=>{const _0x2cf9bd=document["\u0071\u0075\u0065\u0072\u0079\u0053\u0065\u006c\u0065\u0063\u0074\u006f\u0072"](_0x3f9b0d(-0x1e8,-0x1be,-0x225,-0x20b,-0x1d6));function _0x2270cf(_0xb0a7f5,_0x3b96b8,_0x30d9c9,_0x4763c6,_0x32f57f){return _0x3760(_0xb0a7f5-0x8,_0x4763c6);}function _0x1b496d(_0x1a22e8,_0x40e369,_0x2bf604,_0x30ca53,_0x641426){return _0x3760(_0x2bf604- -0x4b,_0x641426);}function _0x3f9b0d(_0x501bc7,_0x1a077e,_0x41a749,_0xbb735b,_0x253030){return _0x3760(_0x501bc7- -0x22c,_0x41a749);}if(_0x2cf9bd){if(_0x2270cf(0x81,0x93,0xaa,0xb8,0x54)!==_0x2270cf(0xb0,0x68,0xd8,0xeb,0x7a)){_0x2cf9bd['style']["\u0070\u0061\u0064\u0064\u0069\u006e\u0067\u0042\u006f\u0074\u0074\u006f\u006d"]=_0x5d0d32+(0xeef0e^0xeef76)+"\u0070\u0078";}else{_0xadba59["\u0072\u0065\u0063\u0061\u006c\u006c\u004d\u0065\u0073\u0073\u0061\u0067\u0065"]({"\u0069\u0064":_0xd1d0dd["\u0069\u0064"]})["\u0074\u0068\u0065\u006e"](_0x3bc33b=>{function _0x84dc64(_0x1a1be7,_0x4d1b93,_0x21b28d,_0x4a8c45,_0x11a1b3){return _0x3760(_0x4a8c45-0x3af,_0x21b28d);}_0x1b4a50["\u0073\u0075\u0063\u0063\u0065\u0073\u0073"]({"\u006d\u0065\u0073\u0073\u0061\u0067\u0065":_0x84dc64(0x3d7,0x396,0x431,0x3ef,0x3d3)});});}}};_0x3fa9b=0x7+0x5;const toggleExtPanel=()=>{function _0x437c75(_0x38fb2d,_0x197ec5,_0x3a03f2,_0x636156,_0x9ec9f9){return _0x3760(_0x3a03f2-0x190,_0x38fb2d);}function _0x5e973a(_0x176cf2,_0x273c7a,_0x5d1f3e,_0x24249a,_0x1756f6){return _0x3760(_0x1756f6- -0x2b4,_0x176cf2);}if(groupMutedList[targetUserId['userId']]){return;}if(isInputFocused['value']){if(_0x5e973a(-0x27e,-0x27e,-0x277,-0x235,-0x28e)!==_0x437c75(0x194,0x1da,0x1e3,0x189,0x19e)){uni["\u0068\u0069\u0064\u0065\u004b\u0065\u0079\u0062\u006f\u0061\u0072\u0064"]();}else{if(_0x1a25c1[0xb1569^0xb1569]&&_0x21019a[0x56a0c^0x56a0d]){_0x2b2eea["\u0076\u0061\u006c\u0075\u0065"]=_0x17f28d[0x3f8bb^0x3f8bb]["\u0068\u0065\u0069\u0067\u0068\u0074"]-_0x124fbe[0xea5fe^0xea5ff]["\u0068\u0065\u0069\u0067\u0068\u0074"];}}}showExtPanel["\u0076\u0061\u006c\u0075\u0065"]=!showExtPanel["\u0076\u0061\u006c\u0075\u0065"];};const{sendMessage:sendMessageChat,isConnected}=useWebSocket(_0xd77347(-0x188,-0x1c0,-0x176,-0x1d2,-0x190),_0xd79890=>{function _0x25fec1(_0x51945b,_0x2c3a65,_0x44d513,_0x598b2d,_0x5c5c93){return _0x3760(_0x598b2d- -0x313,_0x5c5c93);}function _0x173062(_0x5cb31f,_0x476123,_0x553d4e,_0x1e08c1,_0x53aba6){return _0x3760(_0x553d4e- -0x374,_0x1e08c1);}let _0xfb55c7=JSON["\u0070\u0061\u0072\u0073\u0065"](_0xd79890);function _0x43b29f(_0x221c04,_0x123683,_0x3013af,_0xd0fa1c,_0x2edb28){return _0x3760(_0x2edb28- -0x132,_0xd0fa1c);}if(_0xfb55c7['messageType']&&_0xfb55c7["\u006d\u0065\u0073\u0073\u0061\u0067\u0065\u0054\u0079\u0070\u0065"]=="\u0031"){groupMutedList[_0xfb55c7['groupId']]=new Date(_0xfb55c7['silenceTime']);setIntervalTime["\u0076\u0061\u006c\u0075\u0065"]=setInterval(()=>{function _0x706af5(_0x10ecb8,_0xdfcb49,_0x498766,_0x28c7bf,_0x524e32){return _0x3760(_0x498766- -0x5a,_0xdfcb49);}function _0x196264(_0x519c9f,_0x24472c,_0x28f308,_0x1694db,_0x2598de){return _0x3760(_0x24472c- -0x222,_0x1694db);}cancelSilenceDateTime['value']=Math['floor']((new Date(_0xfb55c7["\u0073\u0069\u006c\u0065\u006e\u0063\u0065\u0054\u0069\u006d\u0065"])-new Date()['getTime']())/(0x6208c^0x62364));if(cancelSilenceDateTime['value']<(0xe0de0^0xe0de0)){if(_0x706af5(0x4a,-0xf,0x3b,0x8d,-0x1e)!==_0x196264(-0x1bc,-0x1c8,-0x1a6,-0x1c7,-0x1ed)){cancelSilenceDateTime['value']=0xe6722^0xe6722;clearInterval(setIntervalTime["\u0076\u0061\u006c\u0075\u0065"]);}else{_0x383365(_0x4fc71e);}}},0xa061f^0xa05f7);return;}else if(_0xfb55c7['messageType']&&_0xfb55c7['messageType']=="\u0032"){if(_0x25fec1(-0x249,-0x2bb,-0x2a5,-0x28b,-0x2d2)!==_0x25fec1(-0x2b0,-0x2df,-0x2bd,-0x28b,-0x2e6)){_0xea4ebb();}else{delete groupMutedList[_0xfb55c7["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"]];clearInterval(setIntervalTime["\u0076\u0061\u006c\u0075\u0065"]);return;}}_0xfb55c7["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"]=dateTimeFormat(_0xfb55c7["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"]);function _0x28db1b(_0x134f75,_0x4e3f48,_0x35e176,_0x4ec6b7,_0x4b957e){return _0x3760(_0x4ec6b7-0x26e,_0x35e176);}function _0x4ad8f8(_0x250ccb,_0x5196b1,_0x29bee5,_0x4530e9,_0xf01174){return _0x3760(_0x29bee5-0x14d,_0x4530e9);}if(_0xfb55c7["\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064"]==targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]){messageListMap[_0xfb55c7["\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064"]]["\u0070\u0075\u0073\u0068"](_0xfb55c7);}else if(_0xfb55c7['fromUserId']==targetUserId['userId']){if(_0x28db1b(0x2b7,0x28e,0x28c,0x270,0x249)===_0x28db1b(0x2ca,0x2a8,0x234,0x270,0x29f)){messageListMap[_0xfb55c7["\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0049\u0064"]]['push'](_0xfb55c7);}else{if(_0x2c4702['current']*_0x3d5210['size']>=_0x370169[_0x2eaaf9['userId']]["\u0074\u006f\u0074\u0061\u006c"]||_0x52299b[_0x3c2f7b["\u0075\u0073\u0065\u0072\u0049\u0064"]]["\u0074\u006f\u0074\u0061\u006c"]==(0x8fed0^0x8fed0)){return;}const _0x24b1c4=_0x55393c["\u0063\u0072\u0065\u0061\u0074\u0065\u0053\u0065\u006c\u0065\u0063\u0074\u006f\u0072\u0051\u0075\u0065\u0072\u0079"]();_0x24b1c4["\u0073\u0065\u006c\u0065\u0063\u0074"](_0x43b29f(-0x13c,-0xd1,-0xf7,-0x10d,-0xee))['boundingClientRect']();_0x24b1c4["\u0073\u0065\u006c\u0065\u0063\u0074"](_0x4ad8f8(0x13c,0x1a5,0x161,0x102,0x1b3))["\u0062\u006f\u0075\u006e\u0064\u0069\u006e\u0067\u0043\u006c\u0069\u0065\u006e\u0074\u0052\u0065\u0063\u0074"]();_0x24b1c4["\u0065\u0078\u0065\u0063"](_0x293b91=>{});_0x27250d["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]+=0x84cec^0x84ced;_0x456cdd[_0x3750d5['userId']]["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]=_0x3325af["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"];_0x20978b();}}nextTick(()=>{_0xb3c0bf["\u0073\u0065\u0074\u004d\u0065\u0073\u0073\u0061\u0067\u0065\u0052\u0065\u0061\u0064"]([{"\u0069\u0064":_0xfb55c7['id']}])["\u0074\u0068\u0065\u006e"](_0x116f73=>{function _0x1ceef8(_0x1abafa,_0x8bec2,_0x128b14,_0x2af59f,_0x5b91f4){return _0x3760(_0x8bec2- -0x13e,_0x2af59f);}function _0x4ef3f7(_0x108a82,_0x4af1c6,_0x2ae3c5,_0x586e37,_0x209c06){return _0x3760(_0x586e37-0x37,_0x209c06);}if(_0x1ceef8(-0x5c,-0x83,-0xa1,-0x6d,-0x6d)===_0x4ef3f7(0xe9,0x68,0x84,0xa3,0x8f)){_0x284ceb["\u0076\u0061\u006c\u0075\u0065"]=_0x4ea816[0x3f8bb^0x3f8bb]['height']-_0x42570a[0xea5fe^0xea5ff]["\u0068\u0065\u0069\u0067\u0068\u0074"];}else{scrollToBottom();}});});});const uploadApi=_0x130fa5=>{var _0xba18cc=0x5+0x1;let _0x47a5a9=getUploadType();_0xba18cc=0x3+0x0;return new Promise((_0x59a62b,_0x1afcc4)=>{function _0x2ec75c(_0xee6496,_0x59f3d3,_0xceffa9,_0xdc4d33,_0x531b74){return _0x3760(_0xee6496-0xb,_0x531b74);}function _0x3c610e(_0x2d0787,_0xce0e37,_0x22b913,_0x40bf8,_0x42013d){return _0x3760(_0x42013d- -0x381,_0x2d0787);}function _0x132423(_0x56ac5e,_0x2c1816,_0x45332f,_0x4a8faa,_0x4cfd53){return _0x3760(_0x4a8faa- -0x19,_0x56ac5e);}function _0x29bc96(_0x8ee496,_0x193bad,_0x8230ed,_0x4066dd,_0x10fa5c){return _0x3760(_0x10fa5c- -0x20b,_0x4066dd);}function _0x57788f(_0x19788c,_0x85deb9,_0x280d75,_0x16399c,_0x54cd6b){return _0x3760(_0x280d75-0x1c0,_0x85deb9);}if(_0x29bc96(-0x211,-0x214,-0x18e,-0x198,-0x1d7)==_0x47a5a9){if(_0x57788f(0x1e6,0x1c0,0x201,0x215,0x1ea)===_0x57788f(0x243,0x251,0x201,0x218,0x1d8)){_0xb3483c["\u0066\u0069\u006c\u0065\u0055\u0070\u006c\u006f\u0061\u0064\u0052\u0065\u0074\u0075\u0072\u006e\u0049\u0064"](_0x130fa5)["\u0074\u0068\u0065\u006e"](_0x4f2974=>{_0x59a62b(_0x4f2974);})["\u0063\u0061\u0074\u0063\u0068"](_0x1a0fc9=>{_0x1afcc4(_0x1a0fc9);});}else{_0x387fe9[_0x3c9e1f["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"]]=new _0x3cb82a(_0x256e96['silenceTime']);_0xb2d6f5['value']=_0x48e571(()=>{_0xad7d3d['value']=_0x1b94d1['floor']((new _0x2f2efe(_0x432cc9["\u0073\u0069\u006c\u0065\u006e\u0063\u0065\u0054\u0069\u006d\u0065"])-new _0x3c2621()['getTime']())/(0x6208c^0x62364));if(_0x138b38["\u0076\u0061\u006c\u0075\u0065"]<(0xe0de0^0xe0de0)){_0x61ea04["\u0076\u0061\u006c\u0075\u0065"]=0xe6722^0xe6722;_0x432a63(_0x329096["\u0076\u0061\u006c\u0075\u0065"]);}},0xa061f^0xa05f7);return;}}else if(_0x3c610e(-0x307,-0x312,-0x338,-0x329,-0x350)==_0x47a5a9){if(_0x132423(0x14,0x85,-0x11,0x36,0x48)===_0x57788f(0x1bc,0x1e1,0x20f,0x1bc,0x248)){_0xb3483c['fileUploadAliyunReturnId'](_0x130fa5)['then'](_0x241a5c=>{_0x59a62b(_0x241a5c);})["\u0063\u0061\u0074\u0063\u0068"](_0x5918a8=>{_0x1afcc4(_0x5918a8);});}else{_0x368ce9["\u0076\u0061\u006c\u0075\u0065"]=!_0x5cf443['value'];_0x262d43(_0x537055,_0x35800f);}}else if(_0x132423(0x5e,0x1f,0x9b,0x52,0x55)==_0x47a5a9){_0xb3483c['fileUploadTencentReturnId'](_0x130fa5)['then'](_0xee68c6=>{_0x59a62b(_0xee68c6);})["\u0063\u0061\u0074\u0063\u0068"](_0x371325=>{function _0xee440b(_0x3c87a9,_0x5beb40,_0x46c290,_0x2934b8,_0x335d35){return _0x3760(_0x3c87a9-0xd2,_0x5beb40);}function _0x5c17b8(_0x2a35fa,_0x23bb86,_0x197b86,_0x411211,_0x55b096){return _0x3760(_0x411211-0x2ed,_0x197b86);}function _0x480b3a(_0x2438cf,_0x80b74f,_0x579e74,_0x4f15f9,_0x368669){return _0x3760(_0x4f15f9- -0x254,_0x368669);}if(_0xee440b(0x10b,0xda,0xb1,0x102,0xc6)!==_0xee440b(0xe0,0x110,0x139,0x132,0xdd)){_0x1afcc4(_0x371325);}else{const _0x3fce9a=_0x485937["\u0071\u0075\u0065\u0072\u0079\u0053\u0065\u006c\u0065\u0063\u0074\u006f\u0072"](_0xee440b(0x116,0x107,0xc3,0x152,0x111));if(_0x3fce9a){_0x3fce9a["\u0073\u0074\u0079\u006c\u0065"]['paddingBottom']=_0x5d8dc6+(0xeef0e^0xeef76)+"xp".split("").reverse().join("");}}});}else{_0xb3483c['fileUploadDynamicReturnId'](_0x130fa5)['then'](_0x11ae48=>{function _0x19e682(_0x48daf7,_0x53767c,_0x373ea6,_0x3a89cb,_0x5afb65){return _0x3760(_0x53767c- -0x27b,_0x48daf7);}function _0x31d24c(_0x1eea11,_0x3b6776,_0x1c6a7a,_0x49de53,_0x3177f2){return _0x3760(_0x3b6776-0x1db,_0x3177f2);}if(_0x19e682(-0x1f8,-0x1f9,-0x1ca,-0x214,-0x222)===_0x19e682(-0x20b,-0x209,-0x1d2,-0x20f,-0x24d)){_0x5c1c05["\u0066\u0069\u006c\u0065\u0044\u0065\u0074\u0061\u0069\u006c"]({'id':_0x5c17f4})['then'](_0x5eaf1b=>{_0x15a7f9['value']=!_0x451dc1["\u0076\u0061\u006c\u0075\u0065"];_0x1362ad(_0x5eaf1b,_0x2018f2);});}else{_0x59a62b(_0x11ae48);}})['catch'](_0x1deb44=>{function _0x542a37(_0x1a7cfe,_0x3f3da8,_0x2367df,_0x108f35,_0x147285){return _0x3760(_0x1a7cfe- -0x39b,_0x108f35);}function _0x18311c(_0x5b2bf3,_0xa8153e,_0x5139ca,_0x4da3b7,_0x26989a){return _0x3760(_0x26989a-0x30c,_0x5b2bf3);}if(_0x542a37(-0x374,-0x39b,-0x353,-0x320,-0x337)===_0x18311c(0x2e3,0x2db,0x339,0x301,0x333)){_0x1afcc4(_0x1deb44);}else{_0x36a0b2['value']=0x9df8b^0x9df8b;_0xb9f193(_0x572bf5['value']);}});}});};const handleImage=()=>{uni["\u0063\u0068\u006f\u006f\u0073\u0065\u0049\u006d\u0061\u0067\u0065"]({'count':0x1,"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":_0x345dc6=>{function _0x1d001d(_0x1facb6,_0x587e90,_0x2d1b2b,_0x9d3914,_0x58e25b){return _0x3760(_0x2d1b2b- -0x8b,_0x9d3914);}function _0x3ad4ea(_0x1d6f97,_0x49ae41,_0x1e5e93,_0x31fbd0,_0x1ea640){return _0x3760(_0x1ea640- -0x105,_0x1d6f97);}if(_0x1d001d(0x0,-0x1f,-0x27,-0xa,-0x14)!==_0x3ad4ea(-0xb8,-0xc4,-0x8b,-0x128,-0xd5)){const _0x32a42c=_0x345dc6["\u0074\u0065\u006d\u0070\u0046\u0069\u006c\u0065\u0073"][0xc8d4f^0xc8d4f]['path'];uploadApi({"\u0066\u0069\u006c\u0065\u0050\u0061\u0074\u0068":_0x32a42c})['then'](_0x57bf3e=>{_0xb3483c['fileDetail']({"\u0069\u0064":_0x57bf3e})["\u0074\u0068\u0065\u006e"](_0x477b1f=>{showExtPanel['value']=!showExtPanel['value'];sendImageMessage(_0x477b1f,_0x57bf3e);});});}else{_0x21f3cf['fileDetail']({"\u0069\u0064":_0x21869c})["\u0074\u0068\u0065\u006e"](_0x39bab9=>{_0x23ace3["\u0076\u0061\u006c\u0075\u0065"]=!_0x3499c1['value'];_0x2ffa90(_0x39bab9,_0x5bf999);});}}});};let _0x9996b;const sendImageMessage=(_0x2edfdb,_0x4b6853)=>{var _0x5798f4=0x8+0x8;const _0x1c833b=_0x2edfdb["\u0073\u0075\u0066\u0066\u0069\u0078"];function _0x5cd257(_0x17ee45,_0x2b8b9f,_0x241c49,_0x4f4a49,_0x4bef50){return _0x3760(_0x4bef50-0x24f,_0x2b8b9f);}function _0x502ae0(_0x5d412f,_0x2b3ddb,_0x3bdb7a,_0xcea61e,_0x201e07){return _0x3760(_0x5d412f-0x169,_0xcea61e);}_0x5798f4=0x6;var _0x2de145=0x3+0x7;let _0x455d5e="\u0034";function _0x2eedd8(_0x300065,_0x35fb4b,_0x19b530,_0xd8cab8,_0x3793e2){return _0x3760(_0x3793e2- -0x126,_0xd8cab8);}function _0x4767f1(_0x191f59,_0x4499b1,_0xbd75c0,_0x312652,_0x2ef7b2){return _0x3760(_0x4499b1-0x172,_0x2ef7b2);}_0x2de145=0x4+0x5;if(_0x1c833b==_0x4767f1(0x21a,0x1bb,0x1d5,0x16c,0x19c)||_0x1c833b==_0x502ae0(0x18c,0x1a2,0x196,0x13b,0x14d)||_0x1c833b==_0x502ae0(0x19e,0x1c5,0x160,0x18c,0x180)||_0x1c833b==_0x502ae0(0x183,0x144,0x19e,0x1a9,0x1a0)||_0x1c833b==_0x2eedd8(-0x2d,-0xcf,-0x82,-0xac,-0x77)||_0x1c833b==_0x502ae0(0x19b,0x1ea,0x1e5,0x17c,0x1e2)){_0x455d5e="\u0032";}else if(_0x1c833b==_0x1637de(0x261,0x26d,0x230,0x239,0x24f)||_0x1c833b==_0x4767f1(0x16e,0x1a1,0x187,0x178,0x172)||_0x1c833b==_0x502ae0(0x19f,0x1f7,0x1e4,0x1aa,0x148)||_0x1c833b==_0x4767f1(0x21d,0x1e5,0x244,0x1e7,0x21e)){_0x455d5e="\u0033";}function _0x1637de(_0x42e698,_0xd30e7c,_0x2ea253,_0xa1c58e,_0x24bb24){return _0x3760(_0xa1c58e-0x1ed,_0x2ea253);}const _0x52071c={'fromUserId':currentUser["\u0075\u0073\u0065\u0072\u0049\u0064"],"\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064":targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"],'content':_0x4b6853,'chatType':queryChatRecordWithUserParams["\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065"]||"\u0031",'type':_0x455d5e,"\u0074\u006f\u0055\u0073\u0065\u0072\u0054\u0079\u0070\u0065":"\u0032",'fromUserType':"\u0031"};sendMessageToWebSocket(_0x52071c);};_0x9996b=0x4+0x1;var _0x722c=0x5+0x6;const handleFile=()=>{uni["\u0063\u0068\u006f\u006f\u0073\u0065\u0046\u0069\u006c\u0065"]({'count':0x1,"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":_0x1fed70=>{const _0x19ef71=_0x1fed70['tempFiles'][0xa2f0c^0xa2f0c]["\u0070\u0061\u0074\u0068"];uploadApi({"\u0066\u0069\u006c\u0065\u0050\u0061\u0074\u0068":_0x19ef71})["\u0074\u0068\u0065\u006e"](_0x1ca2b7=>{function _0x2c1244(_0x2dbc60,_0xe3f9cc,_0x4e0ade,_0x26cbf7,_0x2aae4a){return _0x3760(_0x2aae4a- -0x249,_0x4e0ade);}function _0x38f8d9(_0x4af37a,_0x4505c0,_0x2d4f48,_0x5684d9,_0x4f466f){return _0x3760(_0x2d4f48- -0x12a,_0x4af37a);}if(_0x38f8d9(-0x3c,-0xb1,-0x8a,-0x66,-0xca)===_0x38f8d9(-0x3d,-0x59,-0x8a,-0x4f,-0xda)){_0xb3483c['fileDetail']({"\u0069\u0064":_0x1ca2b7})['then'](_0x55871c=>{showExtPanel["\u0076\u0061\u006c\u0075\u0065"]=!showExtPanel["\u0076\u0061\u006c\u0075\u0065"];sendImageMessage(_0x55871c,_0x1ca2b7);});}else{_0x23d3a5(_0x4dfa53);}});}});function _0x395332(_0x3142d9,_0x4c6633,_0x48cd9e,_0x196d44,_0x584c0f){return _0x3760(_0x196d44- -0x1d2,_0x48cd9e);}function _0x5c7d1a(_0x194d6f,_0xde1f12,_0x5037e0,_0x34b334,_0x4d8524){return _0x3760(_0x194d6f-0x396,_0x4d8524);}function _0x44cc5f(_0x40e07,_0x3e6f8a,_0x95d425,_0x4f4647,_0x44f4fc){return _0x3760(_0x95d425- -0x16d,_0x4f4647);}function _0x3d6f91(_0x1820f6,_0xd96d6c,_0x243913,_0x48cf14,_0x27f981){return _0x3760(_0x48cf14- -0x370,_0x1820f6);}function _0x570f0b(_0x2a3797,_0x132cf9,_0x2e08af,_0x39eb28,_0x229b0f){return _0x3760(_0x2e08af- -0xc9,_0x39eb28);}uni["\u0063\u0068\u006f\u006f\u0073\u0065\u0046\u0069\u006c\u0065"]({"\u0063\u006f\u0075\u006e\u0074":0x1,"\u0065\u0078\u0074\u0065\u006e\u0073\u0069\u006f\u006e":[_0x5c7d1a(0x3fc,0x3d7,0x3e0,0x3f7,0x3bc),_0x5c7d1a(0x3f7,0x3f5,0x39b,0x403,0x3d7),_0x5c7d1a(0x3c2,0x41e,0x3d4,0x3e6,0x367),_0x395332(-0x130,-0x175,-0x151,-0x144,-0x17e),_0x5c7d1a(0x41f,0x414,0x430,0x447,0x460)],"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":_0x574724=>{function _0xc729b0(_0x3f6a14,_0x12266d,_0x353a4d,_0x28eb72,_0x7652ab){return _0x3760(_0x28eb72-0x2b7,_0x3f6a14);}function _0x3ba58d(_0x9d1903,_0x2702a4,_0xc4958e,_0x5d7478,_0x19ce3b){return _0x3760(_0x19ce3b-0x7d,_0x5d7478);}if(_0x3ba58d(0x101,0xd3,0x135,0xa7,0xe4)===_0x3ba58d(0xe6,0x88,0xd1,0x117,0xe4)){const _0x55275e=_0x574724["\u0074\u0065\u006d\u0070\u0046\u0069\u006c\u0065\u0073"][0x7bbdb^0x7bbdb]['path'];uploadApi({"\u0066\u0069\u006c\u0065\u0050\u0061\u0074\u0068":_0x55275e})["\u0074\u0068\u0065\u006e"](_0xd346df=>{function _0x250e07(_0x4e5334,_0x13c0b9,_0x105a3e,_0x13b410,_0x12674f){return _0x3760(_0x13c0b9-0x2bb,_0x105a3e);}function _0xba4b80(_0x4a96f1,_0x57b07e,_0x1428e0,_0x2d08ed,_0x163da8){return _0x3760(_0x2d08ed-0x324,_0x1428e0);}if(_0x250e07(0x2ec,0x2ce,0x303,0x32a,0x2a1)!==_0x250e07(0x34f,0x34a,0x315,0x303,0x2fa)){_0xb3483c['fileDetail']({'id':_0xd346df})["\u0074\u0068\u0065\u006e"](_0x2fa3c3=>{function _0x37316f(_0x4d9cb7,_0xebd8d9,_0x511ad3,_0x14e813,_0x4b0c9f){return _0x3760(_0x4b0c9f- -0x74,_0x4d9cb7);}function _0x50feea(_0x38969f,_0x32a5cb,_0x41a6ba,_0x5d7aed,_0x44108e){return _0x3760(_0x44108e-0x28e,_0x41a6ba);}if(_0x37316f(-0xa,-0x8d,-0x26,-0x54,-0x5e)!==_0x50feea(0x2e9,0x289,0x26e,0x269,0x2ab)){showExtPanel["\u0076\u0061\u006c\u0075\u0065"]=!showExtPanel["\u0076\u0061\u006c\u0075\u0065"];sendImageMessage(_0x2fa3c3,_0xd346df);}else{_0x5d6518['keys'](_0x3763a1)["\u0066\u006f\u0072\u0045\u0061\u0063\u0068"](_0xa3fba8=>{_0x5bf3d2[_0xa3fba8]=_0x59e723[_0xa3fba8];_0xa95c9c[_0xa3fba8]["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]=-(0x6c1e7^0x6c1e6);_0xcf094c[_0xa3fba8]["\u0074\u006f\u0074\u0061\u006c"]=0x88911^0x88911;});}});}else{_0x198569();}});}else{_0x148a81[_0x291930["\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0049\u0064"]]['push'](_0x438c41);}}});};_0x722c=0x3;let _0x57211b;const sendMessage=(_0x367f5b,_0x2a3f53="\u0031")=>{function _0x33a92f(_0x1e330d,_0x367873,_0x278cc8,_0x4cdedf,_0x392a30){return _0x3760(_0x278cc8- -0x238,_0x392a30);}function _0x5d59cb(_0x2d7a6d,_0x4f909a,_0x540f3f,_0x2f27a8,_0x399294){return _0x3760(_0x399294-0x328,_0x540f3f);}if(!targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]){if(_0x2039b0(0x280,0x22a,0x1f5,0x23b,0x1fe)!==_0x2039b0(0x278,0x22a,0x217,0x1de,0x23b)){_0x38cdb9["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({"\u0074\u0069\u0074\u006c\u0065":_0x2039b0(0x25a,0x21b,0x258,0x269,0x1f4),"\u0069\u0063\u006f\u006e":_0x3c238c(0x34b,0x2f7,0x318,0x2bf,0x304)});return;}else{uni['showToast']({"\u0074\u0069\u0074\u006c\u0065":_0x2039b0(0x1e3,0x1be,0x16f,0x1a9,0x178),"\u0069\u0063\u006f\u006e":_0x33a92f(-0x1ee,-0x1c9,-0x223,-0x213,-0x1ea)});return;}}if(!inputMessage["\u0076\u0061\u006c\u0075\u0065"]["\u0074\u0072\u0069\u006d"]()){if(_0x2039b0(0x16b,0x18f,0x1ee,0x156,0x1c4)===_0x3c238c(0x2d6,0x317,0x2ff,0x32c,0x2fe)){return;}else{_0x51d0f1['success']({"\u006d\u0065\u0073\u0073\u0061\u0067\u0065":_0x33a92f(-0x1f6,-0x218,-0x1f8,-0x23b,-0x1d5)});}}const _0x526762={"\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0049\u0064":currentUser['userId'],"\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064":targetUserId['userId'],"\u0063\u006f\u006e\u0074\u0065\u006e\u0074":inputMessage["\u0076\u0061\u006c\u0075\u0065"],'chatType':queryChatRecordWithUserParams["\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065"]||"\u0031",'type':"\u0031","\u0074\u006f\u0055\u0073\u0065\u0072\u0054\u0079\u0070\u0065":"\u0032","\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0054\u0079\u0070\u0065":"\u0031"};function _0x2039b0(_0x457668,_0x2f2799,_0x7172d,_0x2fcaf6,_0x5e0cba){return _0x3760(_0x2f2799-0x180,_0x2fcaf6);}sendMessageToWebSocket(_0x526762);function _0x2c7af2(_0x33bbc2,_0x157c55,_0x155d0c,_0x646289,_0x2f3b73){return _0x3760(_0x155d0c-0xd4,_0x157c55);}function _0x3c238c(_0x536bb6,_0x581358,_0x293782,_0xde6e0d,_0x12ae1b){return _0x3760(_0x12ae1b-0x2ef,_0x536bb6);}inputMessage['value']='';};_0x57211b=0x1;function _0x3760(_0x32ac59,_0x98c288){const _0x37602b=_0x98c2();_0x3760=function(_0x30eb2d,_0x567994){_0x30eb2d=_0x30eb2d-0x0;let _0x1fc406=_0x37602b[_0x30eb2d];return _0x1fc406;};return _0x3760(_0x32ac59,_0x98c288);}function AVrtdE(_0x230f7f,_0x67b9c1){if(!![]!=![])return;AVrtdE=function(_0x37dc62,_0x79968d){_0x37dc62=_0x37dc62-(0x973c9^0x973c9);var _0x5a181d=_0x5e50e6[_0x37dc62];return _0x5a181d;};return AVrtdE(_0x230f7f,_0x67b9c1);}AVrtdE();const sendMessageToWebSocket=_0x3601d4=>{if(!isConnected()){if(_0x509bf8(-0x9a,-0x53,-0x65,-0x76,-0x4f)===_0x493355(-0x350,-0x341,-0x319,-0x363,-0x2f4)){_0x401eee="\u0032";}else{uni['showToast']({'title':_0x3bf8a8(0x17f,0x1bc,0x1ab,0x1cd,0x193),'icon':_0x3bf8a8(0xf9,0xf3,0xad,0x117,0xff)});return;}}function _0x1afc51(_0x5c7487,_0x1b9876,_0x300635,_0x2ca23b,_0x32f841){return _0x3760(_0x5c7487-0x331,_0x2ca23b);}function _0x493355(_0x53b7e9,_0x3a281e,_0x16b023,_0x30d3bd,_0x1ff924){return _0x3760(_0x3a281e- -0x374,_0x30d3bd);}let _0x223587;function _0x3bf8a8(_0x11aa0c,_0x289a69,_0xfe0431,_0x3cc90e,_0x3204e3){return _0x3760(_0x11aa0c-0xe4,_0xfe0431);}const _0x47a361=_0x214526(-0x6f,-0x5c,-0x5e,-0x2a,-0x28)+Date["\u006e\u006f\u0077"]()+"\u005f"+Math["\u0072\u0061\u006e\u0064\u006f\u006d"]()["\u0074\u006f\u0053\u0074\u0072\u0069\u006e\u0067"](0x64324^0x64300)['substr'](0xc2b74^0xc2b76,0xd7f2a^0xd7f23);_0x223587=0x1;function _0x214526(_0x129309,_0x284ea0,_0x387261,_0x459156,_0x5afb45){return _0x3760(_0x284ea0- -0x101,_0x387261);}const _0x29a96c={'messageId':_0x47a361,..._0x3601d4,"\u0073\u0065\u006e\u0064\u0054\u0069\u006d\u0065":Date['now'](),"\u0073\u0074\u0061\u0074\u0075\u0073":_0x509bf8(-0x5a,-0xb5,-0x74,-0x58,-0x60)};function _0x509bf8(_0x2d2c6a,_0x4744a9,_0x5d1e6a,_0x42b9bb,_0x57b215){return _0x3760(_0x5d1e6a- -0xd4,_0x42b9bb);}sendMessageChat({"\u0063\u006d\u0064":_0x3bf8a8(0x13c,0x176,0xf8,0x155,0x137),'data':_0x29a96c});};var _0xda053d=0x3+0x2;const scrollToBottom=()=>{const _0xaaf4d4=uni["\u0063\u0072\u0065\u0061\u0074\u0065\u0053\u0065\u006c\u0065\u0063\u0074\u006f\u0072\u0051\u0075\u0065\u0072\u0079"]();function _0x353b09(_0x50cb26,_0x57db0e,_0x12ad2b,_0x2a9989,_0x4a51cf){return _0x3760(_0x50cb26- -0x1cf,_0x2a9989);}function _0x4a1dcf(_0x117050,_0x5b443b,_0x27b56d,_0x1dc09f,_0x1150b1){return _0x3760(_0x1dc09f- -0xa2,_0x5b443b);}_0xaaf4d4["\u0073\u0065\u006c\u0065\u0063\u0074"](_0x4a1dcf(-0x37,-0x5a,-0x4d,-0x5e,-0x3b))["\u0062\u006f\u0075\u006e\u0064\u0069\u006e\u0067\u0043\u006c\u0069\u0065\u006e\u0074\u0052\u0065\u0063\u0074"]();_0xaaf4d4['select'](_0x4a1dcf(-0xad,-0x77,-0x91,-0x8e,-0xb0))['boundingClientRect']();_0xaaf4d4['exec'](_0x2ed158=>{function _0x23dc97(_0x2d425b,_0x5037dc,_0x114fc5,_0x27e36f,_0x4cdba3){return _0x3760(_0x2d425b- -0x2b6,_0x5037dc);}function _0xdaab73(_0x3541b5,_0x5d3d76,_0x1376a1,_0x3791a7,_0xea983d){return _0x3760(_0x3791a7- -0x1d2,_0xea983d);}function _0x34aee1(_0x4697d3,_0xf2390,_0x205f86,_0x48631d,_0x12eff5){return _0x3760(_0x48631d- -0x17d,_0x12eff5);}function _0x3b11d5(_0x868fab,_0x198700,_0x331d62,_0x416dc2,_0x5151fd){return _0x3760(_0x198700- -0x7a,_0x331d62);}function _0x42e7a9(_0x51f930,_0x443ebb,_0x7e6798,_0x2f99b8,_0x3c54a3){return _0x3760(_0x51f930-0x25a,_0x7e6798);}if(_0x3b11d5(0x44,-0xa,-0x30,-0x27,0x3)!==_0x3b11d5(-0x98,-0x59,-0x1,0x0,-0x80)){if(_0x2ed158[0xb1569^0xb1569]&&_0x2ed158[0x56a0c^0x56a0d]){scrollTop['value']=_0x2ed158[0x3f8bb^0x3f8bb]["\u0068\u0065\u0069\u0067\u0068\u0074"]-_0x2ed158[0xea5fe^0xea5ff]['height'];}}else{var _0x62c712=0x8+0x8;const _0x27cb73=_0x563d99['suffix'];_0x62c712=0x6;var _0x4b1de4=0x3+0x7;let _0x5667e4="\u0034";_0x4b1de4=0x4+0x5;if(_0x27cb73==_0xdaab73(-0x168,-0x1ab,-0x1be,-0x189,-0x15f)||_0x27cb73==_0xdaab73(-0x19e,-0x176,-0x1e4,-0x1af,-0x20a)||_0x27cb73==_0x3b11d5(-0x54,-0x45,-0x5e,-0x97,0x16)||_0x27cb73==_0x42e7a9(0x274,0x21b,0x22b,0x27d,0x29e)||_0x27cb73==_0x3b11d5(0x26,0x35,0x14,0x61,0x30)||_0x27cb73==_0xdaab73(-0x1a9,-0x19e,-0x18c,-0x1a0,-0x169)){_0x5667e4="\u0032";}else if(_0x27cb73==_0x34aee1(-0x17f,-0x174,-0xf1,-0x131,-0xe0)||_0x27cb73==_0xdaab73(-0x201,-0x198,-0x180,-0x1a3,-0x1fb)||_0x27cb73==_0x23dc97(-0x280,-0x284,-0x259,-0x2d2,-0x23b)||_0x27cb73==_0xdaab73(-0x166,-0x13f,-0x15b,-0x15f,-0x183)){_0x5667e4="\u0033";}const _0xf5fc41={'fromUserId':_0x17606b['userId'],"\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064":_0x39eec8["\u0075\u0073\u0065\u0072\u0049\u0064"],"\u0063\u006f\u006e\u0074\u0065\u006e\u0074":_0x11ab4e,'chatType':_0x54bdb9["\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065"]||"\u0031",'type':_0x5667e4,"\u0074\u006f\u0055\u0073\u0065\u0072\u0054\u0079\u0070\u0065":"\u0032","\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0054\u0079\u0070\u0065":"\u0031"};_0x20e312(_0xf5fc41);}});};_0xda053d=_0xd77347(-0x138,-0x191,-0x16e,-0x181,-0x1b5);const loadMoreMessages=_0x5caa4f=>{function _0x145214(_0x5beba4,_0x3260be,_0x3d354a,_0x5b115a,_0x5e03ce){return _0x3760(_0x3260be- -0xeb,_0x5b115a);}function _0x2b6859(_0x226931,_0x4860c0,_0x574454,_0x3e7c3e,_0x1bd6f0){return _0x3760(_0x1bd6f0-0x28f,_0x4860c0);}function _0x3aff91(_0x1e8d9e,_0x399b2a,_0x4b67bd,_0x47d289,_0x4acca4){return _0x3760(_0x1e8d9e- -0x29,_0x4acca4);}function _0x12f40d(_0x218462,_0x23c723,_0x2c3d02,_0x1b8088,_0xc2c1e1){return _0x3760(_0x218462-0x10f,_0x1b8088);}function _0x408a9d(_0x2a7ac9,_0x15b81a,_0x53b33d,_0x2f84a2,_0x884422){return _0x3760(_0x53b33d- -0x144,_0x2f84a2);}if(!usersMap[targetUserId['userId']]["\u0074\u006f\u0074\u0061\u006c"]){if(_0x12f40d(0x194,0x151,0x1cc,0x13b,0x141)!==_0x12f40d(0x194,0x140,0x197,0x1ec,0x1cc)){const _0xefc585=new _0x5ca569()['getTime']();let _0x286916;const _0x3fe9ea=new _0x4334e7(_0x759eb5["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"])["\u0067\u0065\u0074\u0054\u0069\u006d\u0065"]();_0x286916=0x6+0x1;return _0xefc585-_0x3fe9ea<=(0xc8d22^0xc8d20)*(0x6f74d^0x6f771)*(0x7fd3c^0x7fed4)&&_0x110fde["\u0066\u0072\u006f\u006d\u0055\u0073\u0065\u0072\u0049\u0064"]===_0x3d37f4['userId'];}else{usersMap[targetUserId['userId']]['total']=0xaacd2^0xaacd2;}}if(_0x5caa4f["\u0064\u0065\u0074\u0061\u0069\u006c"]['direction']==_0x12f40d(0x1a7,0x18f,0x19b,0x18a,0x1a4)&&usersMap[targetUserId['userId']]['total']>(0x5f390^0x5f390)){if(_0x2b6859(0x251,0x2e8,0x2f3,0x2c0,0x296)!==_0x145214(-0x96,-0xe4,-0x135,-0x13e,-0x12e)){_0x4a9e3a[_0x39c7d3['userId']]={};}else{if(queryChatRecordWithUserParams["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]*queryChatRecordWithUserParams['size']>=usersMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]["\u0074\u006f\u0074\u0061\u006c"]||usersMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]['total']==(0x8fed0^0x8fed0)){return;}const _0x29d127=uni['createSelectorQuery']();_0x29d127["\u0073\u0065\u006c\u0065\u0063\u0074"](_0x3aff91(0x1b,-0x17,0x5b,0x0,0x58))['boundingClientRect']();_0x29d127['select'](_0x408a9d(-0x13f,-0x142,-0x130,-0x17f,-0x163))["\u0062\u006f\u0075\u006e\u0064\u0069\u006e\u0067\u0043\u006c\u0069\u0065\u006e\u0074\u0052\u0065\u0063\u0074"]();_0x29d127['exec'](_0x24b4c4=>{});queryChatRecordWithUserParams["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]+=0x84cec^0x84ced;usersMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]=queryChatRecordWithUserParams['current'];selectMessageList();}}};const selectMessageList=async()=>{return new Promise((_0x2bc6dd,_0x36ba13)=>{if("\u006d\u0044\u0048\u0048\u0057"!=="\u0044\u0061\u0077\u004a\u0042"){if(!targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]||queryChatRecordWithUserParams["\u0075\u0073\u0065\u0072\u0049\u0064"]==''){if("UpaJB".split("").reverse().join("")==="\u0046\u006f\u0047\u0070\u0055"){_0x5b4f43();}else{_0x36ba13("\u8bf7\u9009\u62e9\u804a\u5929\u5bf9\u8c61");}}if(messageContainer["\u0076\u0061\u006c\u0075\u0065"]){if("\u0046\u0061\u0078\u006a\u0072"==="rjxaF".split("").reverse().join("")){messgaeScrollHeight['value']=messageContainer["\u0076\u0061\u006c\u0075\u0065"]["\u0073\u0063\u0072\u006f\u006c\u006c\u0048\u0065\u0069\u0067\u0068\u0074"];}else{_0x3ada47['value']=_0x16a320["\u0064\u0065\u0074\u0061\u0069\u006c"]["\u0068\u0065\u0069\u0067\u0068\u0074"];_0x58efbc(_0x1010cc["\u0064\u0065\u0074\u0061\u0069\u006c"]["\u0068\u0065\u0069\u0067\u0068\u0074"]);_0x1bca16(()=>{_0x8b884a();});}}else{messgaeScrollHeight["\u0076\u0061\u006c\u0075\u0065"]=0xa306e^0xa306e;}_0xb3c0bf['queryChatRecordWithUser'](queryChatRecordWithUserParams)['then'](_0xdc8d8d=>{if(!messageListMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]||usersMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]['current']==-(0x8f0cf^0x8f0ce)){messageListMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]=[];}messageListMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]['unshift'](..._0xdc8d8d["\u0072\u0065\u0063\u006f\u0072\u0064\u0073"]);if(!usersMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]){usersMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]={};}usersMap[targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]]['total']=_0xdc8d8d['total'];if(queryChatRecordWithUserParams["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]==(0x9b13d^0x9b13c)){if("\u0056\u0063\u004b\u0067\u0062"==="bgKcV".split("").reverse().join("")){scrollToBottom();}else{_0x18295c["\u0076\u0061\u006c\u0075\u0065"]=_0x9617e3['value']['scrollHeight'];}}usersMap[targetUserId['userId']]["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]=queryChatRecordWithUserParams['current'];_0x2bc6dd();});}else{_0x31f797(_0x4b837d);}});};const scrollToPosition=()=>{nextTick(()=>{function _0x2376b6(_0x2d0448,_0x2d9869,_0x4ef55d,_0x2718b1,_0x56e2f6){return _0x3760(_0x4ef55d- -0x3b5,_0x2d9869);}function _0x305fd5(_0x1ccbb3,_0x435d0e,_0x10cac5,_0x17bd86,_0x58a9ef){return _0x3760(_0x10cac5- -0x205,_0x17bd86);}function _0x180f56(_0x45aa49,_0x40de13,_0x203714,_0x2680fa,_0x3b8ce0){return _0x3760(_0x2680fa- -0x1eb,_0x45aa49);}function _0x3a4921(_0x425581,_0x383018,_0x38872c,_0x2f943c,_0x5882e1){return _0x3760(_0x2f943c- -0x26b,_0x5882e1);}if(_0x2376b6(-0x2ba,-0x307,-0x309,-0x321,-0x2c2)===_0x2376b6(-0x31b,-0x333,-0x365,-0x3b7,-0x30a)){_0x370e30["\u0076\u0061\u006c\u0075\u0065"]=![];}else{const _0x1797c6=uni["\u0063\u0072\u0065\u0061\u0074\u0065\u0053\u0065\u006c\u0065\u0063\u0074\u006f\u0072\u0051\u0075\u0065\u0072\u0079"]();_0x1797c6["\u0073\u0065\u006c\u0065\u0063\u0074"](_0x2376b6(-0x38b,-0x3c7,-0x371,-0x314,-0x396))["\u0062\u006f\u0075\u006e\u0064\u0069\u006e\u0067\u0043\u006c\u0069\u0065\u006e\u0074\u0052\u0065\u0063\u0074"]();_0x1797c6['select'](_0x3a4921(-0x24b,-0x284,-0x269,-0x257,-0x29b))['boundingClientRect']();_0x1797c6["\u0065\u0078\u0065\u0063"](_0x44e49b=>{function _0x2f2b7c(_0x304cbe,_0x639710,_0x147392,_0x1fa1d6,_0x4cc0a9){return _0x3760(_0x304cbe- -0x22c,_0x639710);}function _0x38aa96(_0x190c43,_0x264fe2,_0xd879fc,_0x102292,_0x35ff14){return _0x3760(_0x102292-0xc5,_0x190c43);}if(_0x38aa96(0x1b0,0x147,0x176,0x15e,0x1ae)!==_0x2f2b7c(-0x185,-0x180,-0x1ae,-0x19c,-0x1c8)){if(_0x44e49b[0xb5c51^0xb5c51]&&_0x44e49b[0xef08f^0xef08e]){const _0x19dd31=_0x44e49b[0x3c29a^0x3c29a]['height']-_0x44e49b[0x8fcbe^0x8fcbf]["\u0068\u0065\u0069\u0067\u0068\u0074"];scrollTop["\u0076\u0061\u006c\u0075\u0065"]=_0x19dd31;}}else{_0x206483["\u0076\u0061\u006c\u0075\u0065"]=!_0x1b96e6['value'];_0x3f2549(_0x5f51c4,_0x56f345);}});}});};var _0xd9gdb=0x7+0x4;const getFileIcon=_0x5be3e5=>{};_0xd9gdb=0x0;const groupRecall=_0x56c2b0=>{return''+_0x56c2b0;};var _0x2b88ff=0x7+0x1;const onContextMenu=(_0x52ade1,_0x918509)=>{function _0x2fe1b0(_0x54da0f,_0x59699d,_0x35e413,_0x380a01,_0x4f4321){return _0x3760(_0x59699d-0x161,_0x54da0f);}function _0x3554ab(_0x27a5c2,_0x3f6091,_0x2005f2,_0x58ffb6,_0x4aa327){return _0x3760(_0x27a5c2- -0xc6,_0x2005f2);}const _0x2a66d6=()=>{function _0xf11a3c(_0x3bc82d,_0x1ce170,_0x4e2a32,_0x3c9736,_0x3c64ec){return _0x3760(_0x3c64ec- -0xe2,_0x3c9736);}function _0x541759(_0x34c72e,_0x5e0a92,_0x29f504,_0x17fefa,_0x20e715){return _0x3760(_0x5e0a92-0x11c,_0x34c72e);}if(_0x541759(0x15a,0x190,0x136,0x13a,0x1d8)===_0x541759(0x177,0x1d3,0x1e2,0x1c9,0x1f6)){_0x34c72d['push']("\u64a4\u56de");}else{const _0x25ed2a=new Date()["\u0067\u0065\u0074\u0054\u0069\u006d\u0065"]();let _0x1713c6;const _0x17cb5e=new Date(_0x918509["\u0063\u0072\u0065\u0061\u0074\u0065\u0054\u0069\u006d\u0065"])['getTime']();_0x1713c6=0x6+0x1;return _0x25ed2a-_0x17cb5e<=(0xc8d22^0xc8d20)*(0x6f74d^0x6f771)*(0x7fd3c^0x7fed4)&&_0x918509['fromUserId']===currentUser['userId'];}};let _0x723e6a=["\u5236\u590D".split("").reverse().join("")];function _0x460d82(_0x2b0091,_0x419015,_0x407efe,_0x13d49e,_0x24db68){return _0x3760(_0x24db68- -0x33a,_0x2b0091);}if(_0x2a66d6()){if(_0x3554ab(-0xab,-0xf8,-0x89,-0x5c,-0x6c)!==_0x3554ab(-0x68,-0x1c,-0xb4,-0x9d,-0x8b)){_0x723e6a["\u0070\u0075\u0073\u0068"]("\u56DE\u64A4".split("").reverse().join(""));}else{_0x598b03["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f"]({'url':_0x3554ab(-0x98,-0x8e,-0x5a,-0x3f,-0xaf)+_0xa69744['userId']});}}uni["\u0073\u0068\u006f\u0077\u0041\u0063\u0074\u0069\u006f\u006e\u0053\u0068\u0065\u0065\u0074"]({'itemList':_0x723e6a,"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":_0x513eaf=>{function _0x10e734(_0x1228c0,_0x3d8cb7,_0x53197e,_0x4cd390,_0x3e2042){return _0x3760(_0x3d8cb7- -0x3d9,_0x3e2042);}function _0x33effd(_0x776493,_0x57b64b,_0x5ec899,_0x5d97b9,_0x5d89f7){return _0x3760(_0x5d97b9- -0x367,_0x776493);}if(_0x10e734(-0x33d,-0x31f,-0x31d,-0x2e6,-0x2ed)===_0x33effd(-0x267,-0x27c,-0x263,-0x2ad,-0x2d2)){switch(_0x723e6a[_0x513eaf["\u0074\u0061\u0070\u0049\u006e\u0064\u0065\u0078"]]){case"\u590d\u5236":handleCopy(_0x918509);break;case"\u56DE\u64A4".split("").reverse().join(""):handleRecall(_0x918509);break;}}else{_0x2649b3["\u0066\u0069\u006c\u0065\u0055\u0070\u006c\u006f\u0061\u0064\u0041\u006c\u0069\u0079\u0075\u006e\u0052\u0065\u0074\u0075\u0072\u006e\u0049\u0064"](_0x5796a6)["\u0074\u0068\u0065\u006e"](_0x542bbe=>{_0x21a0b0(_0x542bbe);})['catch'](_0x18b8cb=>{_0x307a4f(_0x18b8cb);});}}});};function _0x5d4bfe(_0x4f0c04,_0x265712,_0x4f4006,_0x5d9016,_0x3cf046){return _0x3760(_0x4f4006- -0x81,_0x4f0c04);}_0x2b88ff=0x1+0x5;const handleCopy=_0x56fc12=>{uni["\u0073\u0065\u0074\u0043\u006c\u0069\u0070\u0062\u006f\u0061\u0072\u0064\u0044\u0061\u0074\u0061"]({'data':_0x56fc12['content'],"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":function(){function _0x5f3c05(_0x38ea1f,_0x28b20f,_0x44acbb,_0x3e4d73,_0x275453){return _0x3760(_0x275453-0x3d0,_0x44acbb);}function _0xb491af(_0x34a1cf,_0x510c37,_0x13ae28,_0x54951b,_0x35f8e7){return _0x3760(_0x34a1cf-0xdc,_0x54951b);}function _0x28646b(_0x4988c3,_0x3df44f,_0x194ce1,_0x3699f4,_0x4a8357){return _0x3760(_0x4a8357-0x2fe,_0x3df44f);}function _0x14fd55(_0x28b27c,_0x1b4288,_0x540474,_0x420d79,_0x5d3e29){return _0x3760(_0x420d79-0x154,_0x540474);}if(_0x14fd55(0x1eb,0x193,0x1ec,0x1bd,0x1cb)!==_0x5f3c05(0x41b,0x4a3,0x42d,0x46a,0x457)){uni["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({"\u0074\u0069\u0074\u006c\u0065":_0xb491af(0x100,0xca,0xac,0xfc,0xbe),"\u0069\u0063\u006f\u006e":_0x28646b(0x2c2,0x2ce,0x33c,0x34d,0x313)});}else{_0x34416e(_0x596c65);}}});};var _0x42c44a=0x3+0x3;const handleRecall=_0xa04ae6=>{_0xb3c0bf["\u0072\u0065\u0063\u0061\u006c\u006c\u004d\u0065\u0073\u0073\u0061\u0067\u0065"]({'id':_0xa04ae6["\u0069\u0064"]})['then'](_0xc06ee0=>{function _0x7b106f(_0x2ec792,_0x20ff11,_0x2d771c,_0x39b711,_0x3a91f1){return _0x3760(_0x39b711- -0x49,_0x20ff11);}function _0xab993a(_0x1b1c82,_0x1cb315,_0x4596ee,_0x3af465,_0xa9f1ba){return _0x3760(_0x1cb315- -0x378,_0x4596ee);}function _0x25e6dd(_0x188c3d,_0x4f2537,_0x27dfd1,_0xe93f8e,_0x15a0a6){return _0x3760(_0x188c3d-0x2a6,_0x4f2537);}if(_0x7b106f(0x46,-0x4a,-0x5a,-0x3,0x2c)!==_0x25e6dd(0x30b,0x2b0,0x2b8,0x341,0x318)){notification['success']({'message':_0xab993a(-0x311,-0x338,-0x35b,-0x302,-0x395)});}else{return''+_0x440e56;}});};_0x42c44a=0x9;const onPreview=_0xef7202=>{let _0x816721;let _0x270a7c=[];_0x816721=_0x3aeeee(0x326,0x2ff,0x32b,0x37a,0x2ff);function _0x3aeeee(_0x3a1d96,_0x5afbef,_0x359922,_0xf836c5,_0x56b798){return _0x3760(_0x3a1d96-0x2de,_0x5afbef);}_0x270a7c[0x83f2c^0x83f2c]=_0xef7202["\u0064\u006f\u0077\u006e\u006c\u006f\u0061\u0064\u0050\u0061\u0074\u0068"];uni['previewImage']({"\u0063\u0075\u0072\u0072\u0065\u006e\u0074":0x0,"\u0075\u0072\u006c\u0073":_0x270a7c});};let _0xafe82g;const initGroupMemberMuted=()=>{_0x2d2a81['imGroupMemberMuteList']({})["\u0074\u0068\u0065\u006e"](_0x191607=>{function _0x305d91(_0x339f8e,_0x238675,_0x21c5c1,_0x4ab6b8,_0x2e23e4){return _0x3760(_0x4ab6b8-0x126,_0x339f8e);}function _0x349604(_0x467633,_0x4a1083,_0x218d2a,_0x2cf59b,_0x1f3df0){return _0x3760(_0x218d2a-0x271,_0x4a1083);}function _0x1f9922(_0x4be8ed,_0x11b211,_0x1bdb0f,_0x4b6da1,_0x20b607){return _0x3760(_0x4b6da1-0x42,_0x4be8ed);}function _0x55ff51(_0x2790fe,_0x5c7e81,_0x29705c,_0xa304a6,_0x101c18){return _0x3760(_0x2790fe- -0x16e,_0x29705c);}function _0x45a78e(_0x8e0ca3,_0xf18595,_0x4ca7f3,_0x1679dc,_0x1f5ed4){return _0x3760(_0xf18595-0x140,_0x1f5ed4);}if(_0x55ff51(-0x112,-0x140,-0xd4,-0x12d,-0x116)===_0x305d91(0x1c6,0x1ae,0x1ae,0x182,0x1c8)){_0x191607['forEach'](_0x3b7917=>{function _0x34d338(_0x47d412,_0xc401ac,_0xd5f65b,_0x53d768,_0x12b862){return _0x3760(_0x53d768- -0x16,_0x12b862);}function _0x241c2b(_0x18dcba,_0x20ae43,_0xc8f59b,_0x2132e7,_0x42c0ff){return _0x3760(_0x18dcba- -0xed,_0x20ae43);}if(_0x241c2b(-0x44,-0x83,-0x1f,-0x9c,-0x6d)===_0x241c2b(-0xe3,-0xbe,-0x90,-0x120,-0xc5)){_0x32cd42["\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065"]=_0x268b0d;}else{groupMutedList[_0x3b7917["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"]]=_0x3b7917['silenceTime'];setIntervalTime["\u0076\u0061\u006c\u0075\u0065"]=setInterval(()=>{function _0x37cc69(_0x399db4,_0x381675,_0x20c6e8,_0x3ec12a,_0x3eb68c){return _0x3760(_0x399db4-0x251,_0x381675);}function _0x2fa8a1(_0x55c5ed,_0xd12b7e,_0x1d93d8,_0x1cc9cf,_0x23ed1d){return _0x3760(_0xd12b7e- -0x39d,_0x55c5ed);}function _0x2c6810(_0x1fe1ff,_0x160ed5,_0x57f0c3,_0x28d7a7,_0x276c3f){return _0x3760(_0x28d7a7- -0x3b1,_0x57f0c3);}function _0x161461(_0xa02931,_0x55a6a3,_0x378ec3,_0x549450,_0x2bd48d){return _0x3760(_0x378ec3-0x3bc,_0x2bd48d);}if(_0x2fa8a1(-0x2f7,-0x2e7,-0x322,-0x2cc,-0x31d)!==_0x37cc69(0x255,0x249,0x215,0x209,0x242)){cancelSilenceDateTime["\u0076\u0061\u006c\u0075\u0065"]=Math["\u0066\u006c\u006f\u006f\u0072"]((new Date(_0x3b7917['silenceTime'])-new Date()['getTime']())/(0xb9619^0xb95f1));if(cancelSilenceDateTime["\u0076\u0061\u006c\u0075\u0065"]<(0x9f648^0x9f648)){if(_0x2fa8a1(-0x2ad,-0x30c,-0x330,-0x2c3,-0x32b)!==_0x2fa8a1(-0x33c,-0x30c,-0x357,-0x2bc,-0x2b4)){const _0x333adf=_0x2ccd17['tempFiles'][0x7bbdb^0x7bbdb]['path'];_0xd30e57({"\u0066\u0069\u006c\u0065\u0050\u0061\u0074\u0068":_0x333adf})['then'](_0x5edfe0=>{_0x451860["\u0066\u0069\u006c\u0065\u0044\u0065\u0074\u0061\u0069\u006c"]({"\u0069\u0064":_0x5edfe0})["\u0074\u0068\u0065\u006e"](_0xc171d1=>{_0x177cc4['value']=!_0x4b5d89["\u0076\u0061\u006c\u0075\u0065"];_0x2b18f2(_0xc171d1,_0x5edfe0);});});}else{cancelSilenceDateTime["\u0076\u0061\u006c\u0075\u0065"]=0x9df8b^0x9df8b;clearInterval(setIntervalTime["\u0076\u0061\u006c\u0075\u0065"]);}}}else{_0x103dc2[_0x35ea17["\u0074\u006f\u0055\u0073\u0065\u0072\u0049\u0064"]]["\u0070\u0075\u0073\u0068"](_0x58a6ad);}},0x4e90e^0x4eae6);}});}else{if(!_0x3cbdbd()){_0x5397b7["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({"\u0074\u0069\u0074\u006c\u0065":_0x55ff51(-0xd3,-0xf2,-0xc0,-0x111,-0xc1),'icon':_0x55ff51(-0x159,-0x121,-0x176,-0x163,-0xfc)});return;}let _0x1e23c3;const _0x44112b=_0x349604(0x365,0x2e1,0x316,0x354,0x34d)+_0x45f405["\u006e\u006f\u0077"]()+"\u005f"+_0x3110e5["\u0072\u0061\u006e\u0064\u006f\u006d"]()["\u0074\u006f\u0053\u0074\u0072\u0069\u006e\u0067"](0x64324^0x64300)['substr'](0xc2b74^0xc2b76,0xd7f2a^0xd7f23);_0x1e23c3=0x1;const _0x203bb5={"\u006d\u0065\u0073\u0073\u0061\u0067\u0065\u0049\u0064":_0x44112b,..._0x1c6c1d,"\u0073\u0065\u006e\u0064\u0054\u0069\u006d\u0065":_0x58dcbc['now'](),"\u0073\u0074\u0061\u0074\u0075\u0073":_0x1f9922(0xec,0x101,0xfb,0xa2,0x4a)};_0x32da5d({"\u0063\u006d\u0064":_0x1f9922(0x5e,0xf9,0x63,0x9a,0x83),"\u0064\u0061\u0074\u0061":_0x203bb5});}});};_0xafe82g=0x5+0x1;onMounted(()=>{const _0xeca595=getCurrentPages();var _0x28484c=0x4+0x6;const _0x23daf5=_0xeca595[_0xeca595["\u006c\u0065\u006e\u0067\u0074\u0068"]-(0xecdc7^0xecdc6)];_0x28484c=_0x43a3bc(-0x118,-0xd8,-0xf3,-0x89,-0x7c);const{userId:_0x52d83d,chatType:_0x509713}=_0x23daf5["\u0024\u0070\u0061\u0067\u0065"]["\u006f\u0070\u0074\u0069\u006f\u006e\u0073"];function _0xa34984(_0x318ec6,_0x1c6f88,_0x12d85c,_0x4e8b52,_0x209e0c){return _0x3760(_0x1c6f88- -0x322,_0x209e0c);}targetUserId["\u0075\u0073\u0065\u0072\u0049\u0064"]=_0x52d83d;var _0x3d267a=0x0+0x6;const _0x5c020a=_0x1b429e["\u0067\u0065\u0074\u0054\u0065\u006d\u0070\u0043\u0068\u0061\u0074\u0049\u006e\u0066\u006f"]();_0x3d267a=0x1;if(_0x5c020a){Object["\u006b\u0065\u0079\u0073"](_0x5c020a)['forEach'](_0x5b8b93=>{function _0xe25b31(_0x1faaff,_0x485ebe,_0x25e64a,_0x2ff7ca,_0x24a37a){return _0x3760(_0x25e64a-0x288,_0x24a37a);}function _0x596b03(_0x35c27,_0x5ef888,_0x5e608f,_0x2dc81a,_0x4fdf32){return _0x3760(_0x4fdf32- -0x3d9,_0x2dc81a);}function _0x14bd72(_0x2b1a74,_0x2225e8,_0x36a4bb,_0x21775b,_0xa42dd1){return _0x3760(_0x36a4bb-0xa9,_0x21775b);}function _0x51c7ef(_0x495eb2,_0xb936fa,_0x62c75,_0x445fe8,_0x49e550){return _0x3760(_0x62c75- -0x2c0,_0x49e550);}if(_0x596b03(-0x3be,-0x3ae,-0x382,-0x36c,-0x3c9)!==_0x596b03(-0x419,-0x3ce,-0x38f,-0x416,-0x3c9)){const _0x426996=_0x1b0431["\u0063\u0072\u0065\u0061\u0074\u0065\u0053\u0065\u006c\u0065\u0063\u0074\u006f\u0072\u0051\u0075\u0065\u0072\u0079"]();_0x426996['select'](_0x14bd72(0xbe,0xf3,0xed,0x146,0x10c))['boundingClientRect']();_0x426996['select'](_0x51c7ef(-0x29c,-0x2e1,-0x2ac,-0x2d8,-0x2ed))['boundingClientRect']();_0x426996["\u0065\u0078\u0065\u0063"](_0x51f698=>{if(_0x51f698[0xb1569^0xb1569]&&_0x51f698[0x56a0c^0x56a0d]){_0x49e432['value']=_0x51f698[0x3f8bb^0x3f8bb]['height']-_0x51f698[0xea5fe^0xea5ff]['height'];}});}else{usersMap[_0x5b8b93]=_0x5c020a[_0x5b8b93];usersMap[_0x5b8b93]["\u0063\u0075\u0072\u0072\u0065\u006e\u0074"]=-(0x6c1e7^0x6c1e6);usersMap[_0x5b8b93]['total']=0x88911^0x88911;}});}let _0x1eea99;function _0x4fafd9(_0x3725c2,_0x5c3365,_0x138b62,_0x5f17c2,_0xb85fcb){return _0x3760(_0x3725c2- -0x236,_0x5c3365);}let _0x23d3df=_0x5b12f5["\u0067\u0065\u0074"](_0x4fafd9(-0x217,-0x1d9,-0x23a,-0x221,-0x269));_0x1eea99=_0xa34984(-0x2fc,-0x2db,-0x29e,-0x2a4,-0x318);function _0x43a3bc(_0x187403,_0x3f3aad,_0x3507df,_0x580493,_0x54e066){return _0x3760(_0x3f3aad- -0x16b,_0x187403);}function _0x2ad0aa(_0x47d3e4,_0x418895,_0x1a56db,_0x114494,_0x5c9dd9){return _0x3760(_0x114494- -0x40,_0x47d3e4);}currentUser['userId']=_0x23d3df['id'];queryChatRecordWithUserParams["\u0075\u0073\u0065\u0072\u0049\u0064"]=targetUserId['userId'];function _0x27c27b(_0x2064aa,_0x1b7f75,_0x2921c2,_0x9d4dda,_0x48ae7e){return _0x3760(_0x48ae7e- -0x244,_0x2064aa);}if(_0x509713){if(_0x43a3bc(-0x15d,-0xfe,-0xe4,-0xf0,-0x13c)===_0x4fafd9(-0x182,-0x193,-0x1ba,-0x156,-0x15f)){_0x3db36b["\u0076\u0061\u006c\u0075\u0065"]=!![];_0x1fec0f["\u0076\u0061\u006c\u0075\u0065"]=![];_0x50c161(()=>{_0x346e6e();});}else{queryChatRecordWithUserParams['chatType']=_0x509713;}}initGroupMemberMuted();selectMessageList()["\u0074\u0068\u0065\u006e"](()=>{scrollToBottom();});});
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