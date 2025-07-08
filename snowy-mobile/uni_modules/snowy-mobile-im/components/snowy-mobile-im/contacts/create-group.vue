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
(function(_0x1c0ee7,_0x415d09){function _0x303f04(_0x4d7e19,_0xa0749b,_0x310f9b,_0x242b73,_0x13c409){return _0x2985(_0x4d7e19-0x27a,_0x13c409);}const _0x45570f=_0x1c0ee7();function _0x111d20(_0x1bfcf9,_0x45fbc0,_0x1b9adf,_0x4100b2,_0x2b76fe){return _0x2985(_0x1b9adf- -0xc8,_0x4100b2);}function _0x471ac3(_0x1d3c7e,_0x147608,_0xf3b2c,_0x1fd2b0,_0x9920c2){return _0x2985(_0xf3b2c- -0x8d,_0x147608);}function _0x5531d9(_0x53448a,_0x116175,_0x369a67,_0x52be47,_0x26cc6f){return _0x2985(_0x53448a- -0x133,_0x369a67);}function _0x486e98(_0x5b3273,_0x847681,_0x423794,_0x11b992,_0x399fd8){return _0x2985(_0x5b3273-0x16b,_0x399fd8);}do{try{const _0x20ccbe=-parseInt(_0x303f04(0x290,0x293,0x286,0x286,0x282))/0x1+parseInt(_0x303f04(0x284,0x28b,0x290,0x297,0x27c))/0x2+-parseInt(_0x303f04(0x27f,0x26c,0x279,0x278,0x297))/0x3+parseInt(_0x486e98(0x197,0x19b,0x189,0x185,0x1a3))/0x4+-parseInt(_0x486e98(0x17a,0x190,0x178,0x163,0x177))/0x5*(parseInt(_0x5531d9(-0x10d,-0x113,-0x124,-0x110,-0x110))/0x6)+parseInt(_0x5531d9(-0x121,-0x114,-0x10b,-0x122,-0x134))/0x7+parseInt(_0x5531d9(-0x127,-0x115,-0x113,-0x11b,-0x135))/0x8;if(_0x20ccbe===_0x415d09){break;}else{_0x45570f["\u0070\u0075\u0073\u0068"](_0x45570f['shift']());}}catch(_0x10b7f3){_0x45570f['push'](_0x45570f['shift']());}}while(!![]);})(_0x5528,0x803ce);import{ref,computed}from"\u0076\u0075\u0065";function _0x7ec53b(_0xa9d583,_0x8266b7,_0xb1aad5,_0x12c293,_0x5c624a){return _0x2985(_0xa9d583- -0x2c5,_0x5c624a);}import _0x35feea from"\u002e\u002e\u002f\u0069\u006d\u002d\u0061\u0070\u0069\u002f\u0069\u006d\u002d\u0075\u0073\u0065\u0072\u002d\u0061\u0070\u0069";import _0x35111c from"\u002e\u002e\u002f\u0069\u006d\u002d\u0061\u0070\u0069\u002f\u0069\u006d\u002d\u0067\u0072\u006f\u0075\u0070\u002d\u0061\u0070\u0069";import _0x3122f3 from"\u002e\u002e\u002f\u0073\u0074\u0061\u0074\u0069\u0063\u002f\u0069\u006d\u0061\u0067\u0065";var _0xb0bbg=0x4+0x7;const defaultAvatar=_0x3122f3['defaultAvatar'];_0xb0bbg=0x9+0x8;var _0x44e6f=0x9+0x9;function _0x2985(_0x29da7c,_0x55287b){const _0x2985ee=_0x5528();_0x2985=function(_0x1a8129,_0x2c53b5){_0x1a8129=_0x1a8129-0x0;let _0x304587=_0x2985ee[_0x1a8129];return _0x304587;};return _0x2985(_0x29da7c,_0x55287b);}function oyAglE(_0xccad8e,_0x15a5c7){if(!![]!=![])return;oyAglE=function(_0x374954,_0x489ef1){_0x374954=_0x374954-(0x973c9^0x973c9);var _0x4ee3ac=_0x5e50e6[_0x374954];return _0x4ee3ac;};return oyAglE(_0xccad8e,_0x15a5c7);}oyAglE();const searchKey=ref('');_0x44e6f=0x5+0x7;var _0x84ca1d=0x3+0x4;const selectedUsers=ref([]);_0x84ca1d=_0x7ec53b(-0x2bf,-0x2b5,-0x2aa,-0x2ad,-0x2b2);const friendList=ref([]);const getFriendList=async()=>{try{var _0x1757d0=0x2+0x8;const _0x4c36f7=await _0x35feea["\u0069\u006d\u0055\u0073\u0065\u0072\u004c\u0069\u0073\u0074"]();_0x1757d0=0x6+0x8;friendList['value']=_0x4c36f7["\u006d\u0061\u0070"](_0x56dfdb=>({"\u0069\u0064":_0x56dfdb["\u0069\u0064"],'name':_0x56dfdb["\u006e\u0061\u006d\u0065"],"\u0061\u0076\u0061\u0074\u0061\u0072":_0x56dfdb["\u0061\u0076\u0061\u0074\u0061\u0072"]||defaultAvatar}));}catch(_0x3bf690){console["\u0065\u0072\u0072\u006f\u0072"]("\u83b7\u53d6\u597d\u53cb\u5217\u8868\u5931\u8d25\u003a",_0x3bf690);uni['showToast']({"\u0074\u0069\u0074\u006c\u0065":'获取好友列表失败',"\u0069\u0063\u006f\u006e":"\u006e\u006f\u006e\u0065"});}};var _0x2fe92f=0x3+0x9;const handleSearch=()=>{function _0x266f48(_0x19b6a2,_0x311c58,_0x2b0fd7,_0x327952,_0x462c7e){return _0x2985(_0x19b6a2-0xce,_0x327952);}if(!searchKey['value']){if(_0x266f48(0xe2,0xe4,0xcd,0xeb,0xd9)===_0x266f48(0xe2,0xd7,0xe1,0xfa,0xee)){getFriendList();return;}else{if(!_0x5cdcba['value']){_0x4bb2b0();return;}let _0x288440;const _0xabebc8=_0x54fa84["\u0076\u0061\u006c\u0075\u0065"]["\u0074\u006f\u004c\u006f\u0077\u0065\u0072\u0043\u0061\u0073\u0065"]();_0x288440=0x3+0x7;_0x37c64d['value']=_0x3cc3d2["\u0076\u0061\u006c\u0075\u0065"]["\u0066\u0069\u006c\u0074\u0065\u0072"](_0x3de6c5=>_0x3de6c5["\u006e\u0061\u006d\u0065"]['toLowerCase']()["\u0069\u006e\u0063\u006c\u0075\u0064\u0065\u0073"](_0xabebc8));}}function _0x13b5ef(_0x5f45e7,_0x41fdc4,_0x305f5c,_0x368350,_0x5d0f4e){return _0x2985(_0x5f45e7-0xef,_0x5d0f4e);}let _0x411d03;const _0x3c9e03=searchKey["\u0076\u0061\u006c\u0075\u0065"]["\u0074\u006f\u004c\u006f\u0077\u0065\u0072\u0043\u0061\u0073\u0065"]();_0x411d03=0x3+0x7;friendList['value']=friendList['value']["\u0066\u0069\u006c\u0074\u0065\u0072"](_0x20f020=>_0x20f020['name']['toLowerCase']()["\u0069\u006e\u0063\u006c\u0075\u0064\u0065\u0073"](_0x3c9e03));};_0x2fe92f=0x3+0x8;var _0xe15b=0x4+0x6;const toggleSelect=_0x250e74=>{var _0x29002f=0x3+0x4;const _0x344420=selectedUsers["\u0076\u0061\u006c\u0075\u0065"]["\u0066\u0069\u006e\u0064\u0049\u006e\u0064\u0065\u0078"](_0x12324a=>_0x12324a["\u0069\u0064"]===_0x250e74['id']);function _0x3e4e89(_0x4e11d7,_0x39ebab,_0x4c241b,_0x26ce4b,_0x5298e7){return _0x2985(_0x26ce4b-0x1c5,_0x4c241b);}_0x29002f=0x4+0x9;function _0x4262be(_0x3f04c2,_0x2a94fd,_0x3b00a3,_0x587490,_0x1545ef){return _0x2985(_0x2a94fd-0x30,_0x1545ef);}if(_0x344420===-(0x47468^0x47469)){if(_0x3e4e89(0x1e8,0x1f0,0x1df,0x1e5,0x1d0)!==_0x3e4e89(0x1f1,0x1e5,0x1fa,0x1e5,0x1e5)){var _0xbb56a4=0x3+0x4;const _0x1b1b0b=_0xc62ccb["\u0076\u0061\u006c\u0075\u0065"]['findIndex'](_0x56310a=>_0x56310a["\u0069\u0064"]===_0xb2d01b["\u0069\u0064"]);_0xbb56a4=0x4+0x9;if(_0x1b1b0b===-(0x47468^0x47469)){_0x331254['value']["\u0070\u0075\u0073\u0068"](_0x4d2ad2);}else{_0x192d65['value']['splice'](_0x1b1b0b,0xcdce7^0xcdce6);}}else{selectedUsers['value']['push'](_0x250e74);}}else{selectedUsers["\u0076\u0061\u006c\u0075\u0065"]['splice'](_0x344420,0xcdce7^0xcdce6);}};_0xe15b=0x0;var _0x46be3f=0x8+0x0;const isSelected=_0x68eece=>{return selectedUsers["\u0076\u0061\u006c\u0075\u0065"]["\u0073\u006f\u006d\u0065"](_0x1a707e=>_0x1a707e['id']===_0x68eece['id']);};_0x46be3f=0x8+0x5;const handleBack=()=>{uni['navigateBack']();};let _0xaf334f;const handleCreateGroup=async()=>{if(selectedUsers["\u0076\u0061\u006c\u0075\u0065"]["\u006c\u0065\u006e\u0067\u0074\u0068"]===(0xc8524^0xc8524)){uni["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({"\u0074\u0069\u0074\u006c\u0065":'请选择群成员',"\u0069\u0063\u006f\u006e":'none'});return;}var _0x58148a=0x7+0x3;const _0x518009="(\u804A\u7FA4".split("").reverse().join("")+(selectedUsers['value']['length']+(0xe2fd7^0xe2fd6))+"\u0029";_0x58148a=0x9+0x1;uni["\u0073\u0068\u006f\u0077\u004d\u006f\u0064\u0061\u006c"]({"\u0074\u0069\u0074\u006c\u0065":'设置群名称','content':'',"\u0065\u0064\u0069\u0074\u0061\u0062\u006c\u0065":!![],"\u0070\u006c\u0061\u0063\u0065\u0068\u006f\u006c\u0064\u0065\u0072\u0054\u0065\u0078\u0074":_0x518009,'success':async _0x215a37=>{if(_0x215a37['confirm']){if("\u0047\u006b\u0047\u004a\u0077"!=="\u0047\u006b\u0047\u004a\u0077"){_0x15aa28['value']["\u0070\u0075\u0073\u0068"](_0x38b111);}else{try{let _0x5ac05a;const _0xc671be={"\u006e\u0061\u006d\u0065":_0x215a37['content']||_0x518009,'avatar':defaultAvatar,"\u0072\u0065\u0063\u0065\u0069\u0076\u0065\u0072\u0049\u0064\u004c\u0069\u0073\u0074":selectedUsers["\u0076\u0061\u006c\u0075\u0065"]["\u006d\u0061\u0070"](_0x180760=>_0x180760['id'])};_0x5ac05a="chjhjl".split("").reverse().join("");const _0x5a11e0=await _0x35111c["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u0053\u0075\u0062\u006d\u0069\u0074\u0046\u006f\u0072\u006d"](_0xc671be);uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f"]({'url':"\u002f\u0075\u006e\u0069\u005f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006d\u0070\u006f\u006e\u0065\u006e\u0074\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006e\u0074\u0061\u0063\u0074\u0073\u002f\u0067\u0072\u006f\u0075\u0070\u0073"});uni["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({'title':"\u521b\u5efa\u6210\u529f",'icon':"\u0073\u0075\u0063\u0063\u0065\u0073\u0073"});}catch(_0x53e1d5){if("\u0074\u0062\u0071\u0056\u0070"==="\u0074\u0062\u0071\u0056\u0070"){console["\u0065\u0072\u0072\u006f\u0072"]("\u521b\u5efa\u7fa4\u804a\u5931\u8d25\u003a",_0x53e1d5);uni["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({"\u0074\u0069\u0074\u006c\u0065":'创建群聊失败',"\u0069\u0063\u006f\u006e":'none'});}else{_0x4e00c7();return;}}}}}});};_0xaf334f=0x5+0x8;getFriendList();function _0x5528(){const _0x14ff49=["\u0070\u0075\u0073\u0068","ecilps".split("").reverse().join(""),"ogKGNG409404".split("").reverse().join(""),"htgnel".split("").reverse().join(""),"\u521b\u5efa\u7fa4\u804a\u5931\u8d25\u003a","\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0042\u0061\u0063\u006b","ratava".split("").reverse().join(""),"\u0065\u0072\u0072\u006f\u0072","pVqbt".split("").reverse().join(""),"\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f","\u0031\u0032\u0031\u0036\u0030\u0031\u0037\u0069\u0052\u004b\u0062\u0055\u0061","\u0061\u006c\u0068\u006f\u006b\u0068","(\u804A\u7FA4".split("").reverse().join(""),"\u0073\u0075\u0063\u0063\u0065\u0073\u0073","tsiLresUmi".split("").reverse().join(""),"\u0031\u0033\u0033\u0034\u0034\u0034\u0036\u0055\u0052\u0057\u0049\u0076\u0042","emos".split("").reverse().join(""),"\u0033\u0038\u0039\u0034\u0035\u0031\u0032\u0049\u0066\u0050\u0056\u0073\u0041","\u0063\u006f\u006e\u0074\u0065\u006e\u0074","\u0064\u0065\u0066\u0061\u0075\u006c\u0074\u0041\u0076\u0061\u0074\u0061\u0072","\u0031\u0039\u0033\u0035\u0038\u0030\u004b\u0051\u0076\u0066\u0070\u0076","\u521b\u5efa\u6210\u529f","\u0066\u0069\u006c\u0074\u0065\u0072","\u0032\u0030\u0034\u0036\u0035\u0034\u0031\u0072\u0051\u007a\u0041\u0051\u004a","\u0069\u006e\u0063\u006c\u0075\u0064\u0065\u0073","\u0041\u0063\u0067\u006b\u0053","\u0073\u0068\u006f\u0077\u004d\u006f\u0064\u0061\u006c","dcgLPq395935".split("").reverse().join(""),"\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074","mrifnoc".split("").reverse().join(""),"\u79F0\u540D\u7FA4\u7F6E\u8BBE".split("").reverse().join(""),"xednIdnif".split("").reverse().join(""),"\u8D25\u5931\u804A\u7FA4\u5EFA\u521B".split("").reverse().join(""),"wJGkG".split("").reverse().join(""),"\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u0053\u0075\u0062\u006d\u0069\u0074\u0046\u006f\u0072\u006d","\u006e\u006f\u006e\u0065","eman".split("").reverse().join(""),"mnpPq".split("").reverse().join(""),"\u8bf7\u9009\u62e9\u7fa4\u6210\u5458","\u0074\u006f\u004c\u006f\u0077\u0065\u0072\u0043\u0061\u0073\u0065","\u002f\u0075\u006e\u0069\u005f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006d\u0070\u006f\u006e\u0065\u006e\u0074\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006e\u0074\u0061\u0063\u0074\u0073\u002f\u0067\u0072\u006f\u0075\u0070\u0073","\u006c\u006a\u0068\u006a\u0068\u0063",":\u8D25\u5931\u8868\u5217\u53CB\u597D\u53D6\u83B7".split("").reverse().join(""),"xDHZgJ21".split("").reverse().join(""),"eulav".split("").reverse().join(""),"pam".split("").reverse().join(""),"\u8D25\u5931\u8868\u5217\u53CB\u597D\u53D6\u83B7".split("").reverse().join("")];_0x5528=function(){return _0x14ff49;};return _0x5528();}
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