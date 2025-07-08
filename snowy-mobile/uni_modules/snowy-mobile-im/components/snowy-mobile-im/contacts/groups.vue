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
  </template>

<script setup>
(function(_0x594537,_0x4576fb){function _0x2bceac(_0x54a631,_0x139ebb,_0x263bdc,_0x139379,_0x1ad9bf){return _0x283a(_0x139ebb- -0x324,_0x139379);}function _0x4aef00(_0x1dd138,_0x50d499,_0x1dd7a0,_0x3300e2,_0x113653){return _0x283a(_0x3300e2- -0x12c,_0x113653);}function _0x287260(_0x226ad5,_0x30172b,_0x3a2da,_0x186612,_0xe3cefe){return _0x283a(_0xe3cefe- -0x52,_0x186612);}function _0x35da7d(_0x3fec0f,_0x6eb46b,_0x3345df,_0x700b00,_0x6e42da){return _0x283a(_0x3fec0f-0x2e1,_0x6eb46b);}function _0x4c9e05(_0x25e247,_0x3eed68,_0x599e71,_0x54b122,_0x2b5c49){return _0x283a(_0x3eed68- -0x139,_0x25e247);}const _0xf16ff=_0x594537();do{try{const _0xdc4258=parseInt(_0x2bceac(-0x31b,-0x311,-0x31d,-0x31f,-0x31c))/0x1+parseInt(_0x4c9e05(-0x11c,-0x124,-0x118,-0x126,-0x120))/0x2*(-parseInt(_0x4c9e05(-0x127,-0x135,-0x144,-0x143,-0x13c))/0x3)+parseInt(_0x35da7d(0x2e1,0x2f0,0x2df,0x2e0,0x2d6))/0x4*(-parseInt(_0x35da7d(0x2fd,0x307,0x302,0x306,0x2ee))/0x5)+-parseInt(_0x287260(-0x40,-0x43,-0x3b,-0x4b,-0x3e))/0x6*(-parseInt(_0x35da7d(0x2fe,0x30a,0x2fe,0x305,0x30a))/0x7)+parseInt(_0x4aef00(-0x131,-0x128,-0x138,-0x12a,-0x12f))/0x8*(parseInt(_0x2bceac(-0x31b,-0x312,-0x30e,-0x306,-0x321))/0x9)+-parseInt(_0x4c9e05(-0x139,-0x12c,-0x135,-0x12e,-0x131))/0xa*(parseInt(_0x4c9e05(-0x12e,-0x133,-0x13b,-0x12b,-0x136))/0xb)+parseInt(_0x2bceac(-0x31b,-0x31c,-0x314,-0x321,-0x31d))/0xc;if(_0xdc4258===_0x4576fb){break;}else{_0xf16ff["\u0070\u0075\u0073\u0068"](_0xf16ff['shift']());}}catch(_0x4c70a4){_0xf16ff['push'](_0xf16ff['shift']());}}while(!![]);})(_0x543a,0x50887);import{onShow}from"\u0040\u0064\u0063\u006c\u006f\u0075\u0064\u0069\u006f\u002f\u0075\u006e\u0069\u002d\u0061\u0070\u0070";import{reactive}from"\u0076\u0075\u0065";import _0x582894 from"\u002e\u002e\u002f\u0069\u006d\u002d\u0061\u0070\u0069\u002f\u0069\u006d\u002d\u0067\u0072\u006f\u0075\u0070\u002d\u0061\u0070\u0069";import _0x2cd1aa from"\u002e\u002e\u002f\u0069\u006d\u002d\u0075\u0074\u0069\u006c\u0073\u002f\u0069\u006d\u002d\u0073\u0074\u006f\u0072\u0065";let _0x3a43a;const groupList=reactive([]);_0x3a43a=0x4;const usersMap=reactive({});function _0x283a(_0x4aa35a,_0x543a3b){const _0x283a87=_0x543a();_0x283a=function(_0xe07899,_0x3ec90b){_0xe07899=_0xe07899-0x0;let _0x50ec46=_0x283a87[_0xe07899];return _0x50ec46;};return _0x283a(_0x4aa35a,_0x543a3b);}function hIShaj(_0xe297b3,_0xf287){if(!![]!=![])return;hIShaj=function(_0x117a67,_0x3b5a0e){_0x117a67=_0x117a67-(0x973c9^0x973c9);var _0x227e99=_0x5e50e6[_0x117a67];return _0x227e99;};return hIShaj(_0xe297b3,_0xf287);}hIShaj();const handleBack=()=>{uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0042\u0061\u0063\u006b"]();_0x2cd1aa["\u0073\u0065\u0074\u0054\u0065\u006d\u0070\u0043\u0068\u0061\u0074\u0049\u006e\u0066\u006f"](usersMap);};let _0xd2c;const handleCreateGroup=()=>{function _0x336fdb(_0x10ec91,_0x5759be,_0x372532,_0x4097dd,_0x410bd5){return _0x283a(_0x372532- -0x189,_0x5759be);}uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f"]({"\u0075\u0072\u006c":_0x336fdb(-0x177,-0x177,-0x16e,-0x173,-0x16e)});};function _0x543a(){const _0x3089ad=["\u0063\u0075\u0072\u0072\u0065\u006e\u0074","\u0033\u0034\u0037\u0034\u006a\u0069\u0074\u0073\u0043\u0046","\u0033\u0037\u0035\u0036\u0067\u004d\u0075\u0073\u006c\u0070","\u0031\u0038\u0032\u0037\u0030\u0030\u0036\u0069\u0065\u0062\u0079\u0065\u0074","\u0031\u0035\u0033\u0032\u0036\u0032\u0058\u007a\u0046\u004c\u0067\u0067","\u0074\u0068\u0065\u006e","\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004c\u0069\u0073\u0074\u0042\u0079\u0055\u0073\u0065\u0072","\u0073\u0070\u006c\u0069\u0063\u0065","\u0070\u005a\u0074\u0074\u006b","\u0075\u0073\u0065\u0072\u0054\u0079\u0070\u0065","\u002f\u0075\u006e\u0069\u005f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006d\u0070\u006f\u006e\u0065\u006e\u0074\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006e\u0074\u0061\u0063\u0074\u0073\u002f\u0063\u0072\u0065\u0061\u0074\u0065\u002d\u0067\u0072\u006f\u0075\u0070","\u0035\u0049\u0073\u0041\u006e\u0058\u004e","\u0037\u0069\u0070\u0050\u0057\u0053\u005a","WhhXQK460215".split("").reverse().join(""),"kcaBetagivan".split("").reverse().join(""),"\u0031\u0031\u0036\u0030\u0038\u0054\u0042\u006d\u0048\u0075\u006f","ofnItahCpmeTtes".split("").reverse().join(""),"\u0031\u0035\u0059\u0042\u006f\u0053\u0066\u0066","hsup".split("").reverse().join(""),"\u0032\u0032\u0041\u006d\u0070\u004d\u0077\u0067","=dIresu?xedni/tahc/mi-elibom-ywons/stnenopmoc/mi-elibom-ywons/seludom_inu/".split("").reverse().join(""),"BtUkJZ0072996".split("").reverse().join(""),"\u0062\u0062\u0070\u0051\u0045","\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f","hcaErof".split("").reverse().join(""),"\u0061\u0073\u0073\u0069\u0067\u006e","\u0033\u0030\u0035\u0030\u0031\u0037\u0030\u0047\u0046\u0074\u004b\u0071\u0078","\u0026\u0063\u0068\u0061\u0074\u0054\u0079\u0070\u0065\u003d\u0032","\u0067\u0065\u0074\u0054\u0065\u006d\u0070\u0043\u0068\u0061\u0074\u0049\u006e\u0066\u006f","\u006c\u0065\u006e\u0067\u0074\u0068"];_0x543a=function(){return _0x3089ad;};return _0x543a();}_0xd2c=0x8;const goToChat=_0x285915=>{function _0x30aaac(_0x358274,_0x331a96,_0x229f34,_0x26ce3e,_0x1d4d08){return _0x283a(_0x26ce3e-0x15f,_0x1d4d08);}_0x2cd1aa['setTempChatInfo'](usersMap);function _0x3acdd8(_0x330f93,_0x3f86ed,_0x3f3f44,_0x32befd,_0x5bdb69){return _0x283a(_0x3f86ed- -0x54,_0x3f3f44);}uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0054\u006f"]({'url':_0x3acdd8(-0x4f,-0x4d,-0x40,-0x46,-0x45)+_0x285915['id']+_0x30aaac(0x169,0x15e,0x17c,0x16d,0x177)});};var _0xc6513e=0x1+0x6;const initGroupList=()=>{groupList['splice'](0x66c1d^0x66c1d,groupList['length']);let _0x787ad4;const _0x53bd22=_0x2cd1aa["\u0067\u0065\u0074\u0054\u0065\u006d\u0070\u0043\u0068\u0061\u0074\u0049\u006e\u0066\u006f"]();_0x787ad4=0x1+0x7;Object['assign'](usersMap,_0x53bd22);groupList["\u0073\u0070\u006c\u0069\u0063\u0065"](0x81034^0x81034,groupList["\u006c\u0065\u006e\u0067\u0074\u0068"]);_0x582894["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004c\u0069\u0073\u0074\u0042\u0079\u0055\u0073\u0065\u0072"]({})["\u0074\u0068\u0065\u006e"](_0x4ac61c=>{_0x4ac61c['forEach'](_0x51bec8=>{function _0x1d8d5d(_0x318adb,_0x4b1864,_0x393156,_0x47279c,_0x3cab13){return _0x283a(_0x393156-0xe9,_0x47279c);}function _0x20532d(_0x2061e9,_0x91c9a8,_0x58b94d,_0x35ac4c,_0x42a440){return _0x283a(_0x2061e9-0xae,_0x42a440);}if(_0x20532d(0xc7,0xc5,0xd2,0xbf,0xc2)===_0x1d8d5d(0xfa,0xf6,0xf2,0xf6,0xe9)){_0x35c393['splice'](0x66c1d^0x66c1d,_0xa00159['length']);let _0x1256c2;const _0x14c6b7=_0x461d32["\u0067\u0065\u0074\u0054\u0065\u006d\u0070\u0043\u0068\u0061\u0074\u0049\u006e\u0066\u006f"]();_0x1256c2=0x1+0x7;_0xeac658["\u0061\u0073\u0073\u0069\u0067\u006e"](_0x115ae3,_0x14c6b7);_0x359877["\u0073\u0070\u006c\u0069\u0063\u0065"](0x81034^0x81034,_0x30013f['length']);_0xa83187['imGroupListByUser']({})["\u0074\u0068\u0065\u006e"](_0x28d217=>{_0x28d217['forEach'](_0x4bd1e5=>{_0x4bd1e5["\u0075\u0073\u0065\u0072\u0054\u0079\u0070\u0065"]=0xdf438^0xdf43a;_0x219336["\u0070\u0075\u0073\u0068"](_0x4bd1e5);_0x4bd1e5['current']=-(0xbe923^0xbe922);_0x3f0b7a[_0x4bd1e5['id']]=_0x4bd1e5;});});}else{_0x51bec8["\u0075\u0073\u0065\u0072\u0054\u0079\u0070\u0065"]=0xdf438^0xdf43a;groupList['push'](_0x51bec8);_0x51bec8['current']=-(0xbe923^0xbe922);usersMap[_0x51bec8["\u0069\u0064"]]=_0x51bec8;}});});};_0xc6513e=0x2+0x4;onShow(()=>{initGroupList();});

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