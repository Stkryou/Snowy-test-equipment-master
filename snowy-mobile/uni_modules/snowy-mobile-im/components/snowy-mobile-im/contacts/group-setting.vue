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
(function(_0x3b160b,_0x20d29a){function _0x4caa37(_0x4d39a1,_0x467f5e,_0x384956,_0x433fc7,_0x8f5ca5){return _0x451e(_0x4d39a1- -0x78,_0x467f5e);}function _0x10aef9(_0x5280a4,_0x475264,_0xbd7b71,_0x29b9e4,_0x34a764){return _0x451e(_0x475264-0x73,_0x34a764);}function _0x4d3b7b(_0x26b9b4,_0x358c30,_0x2dd0a4,_0x4b3d19,_0x457609){return _0x451e(_0x2dd0a4- -0x274,_0x457609);}const _0x20882d=_0x3b160b();function _0x1f7590(_0x56eef2,_0x344fe9,_0xc232d3,_0x7d1a18,_0x2d7377){return _0x451e(_0xc232d3- -0x98,_0x344fe9);}function _0x5a9233(_0x1e1f82,_0x2ffdb2,_0x54cdd6,_0xcc3a63,_0x17b107){return _0x451e(_0x17b107- -0x375,_0x54cdd6);}do{try{const _0xa65f99=-parseInt(_0x4caa37(-0x4,0x2c,-0xe,0xc,0x14))/0x1*(-parseInt(_0x4caa37(-0x21,-0x47,-0x19,-0xb,0x19))/0x2)+parseInt(_0x1f7590(-0x95,-0x59,-0x71,-0x87,-0x9d))/0x3*(parseInt(_0x5a9233(-0x320,-0x2fe,-0x2e7,-0x306,-0x31a))/0x4)+parseInt(_0x4caa37(-0x32,-0x1f,-0x12,-0x8,-0x35))/0x5+parseInt(_0x5a9233(-0x34d,-0x35a,-0x37a,-0x322,-0x34c))/0x6+-parseInt(_0x4d3b7b(-0x222,-0x263,-0x231,-0x1fe,-0x234))/0x7+parseInt(_0x5a9233(-0x356,-0x362,-0x348,-0x315,-0x34a))/0x8+-parseInt(_0x4d3b7b(-0x1ef,-0x20d,-0x220,-0x1f0,-0x234))/0x9;if(_0xa65f99===_0x20d29a){break;}else{_0x20882d['push'](_0x20882d["\u0073\u0068\u0069\u0066\u0074"]());}}catch(_0x609c84){_0x20882d["\u0070\u0075\u0073\u0068"](_0x20882d["\u0073\u0068\u0069\u0066\u0074"]());}}while(!![]);})(_0x1124,0x30615);import{ref,onMounted}from"\u0076\u0075\u0065";import{onShow}from"\u0040\u0064\u0063\u006c\u006f\u0075\u0064\u0069\u006f\u002f\u0075\u006e\u0069\u002d\u0061\u0070\u0070";import _0x2ada9f from"\u002e\u002e\u002f\u0069\u006d\u002d\u0061\u0070\u0069\u002f\u0069\u006d\u002d\u0067\u0072\u006f\u0075\u0070\u002d\u0061\u0070\u0069";var _0x4fe9f=0x7+0x9;const defaultAvatar=_0x439285(0x2c9,0x2fb,0x2a2,0x2e1,0x2f6);_0x4fe9f=0x1;import _0x36064b from"\u002e\u002e\u002f\u0069\u006d\u002d\u0061\u0070\u0069\u002f\u0069\u006d\u002d\u0075\u0073\u0065\u0072\u002d\u0061\u0070\u0069";import _0x2af738 from"\u0040\u002f\u0075\u0074\u0069\u006c\u0073\u002f\u0073\u0074\u006f\u0072\u0061\u0067\u0065";import _0x56567a from"\u002e\u002e\u002f\u0069\u006d\u002d\u0061\u0070\u0069\u002f\u0069\u006d\u002d\u0067\u0072\u006f\u0075\u0070\u002d\u006d\u0065\u006d\u0062\u0065\u0072\u002d\u0061\u0070\u0069";var _0x1c89f=0x0+0x7;function _0x451e(_0x1bba8c,_0x1124fb){const _0x451e5f=_0x1124();_0x451e=function(_0x113ade,_0x25830f){_0x113ade=_0x113ade-0x0;let _0x40f13e=_0x451e5f[_0x113ade];return _0x40f13e;};return _0x451e(_0x1bba8c,_0x1124fb);}function juJeOL(_0x9125a5,_0x4a6fcb){if(!![]!=![])return;juJeOL=function(_0x44255f,_0x219449){_0x44255f=_0x44255f-(0x973c9^0x973c9);var _0x3cc27e=_0x5e50e6[_0x44255f];return _0x3cc27e;};return juJeOL(_0x9125a5,_0x4a6fcb);}juJeOL();const currentUser=_0x2af738["\u0067\u0065\u0074"](_0x439285(0x27c,0x266,0x2a7,0x254,0x2ab));_0x1c89f=0x3+0x3;const groupInfo=ref({"\u0069\u0064":'',"\u006e\u0061\u006d\u0065":'','avatar':'',"\u006d\u0065\u006d\u0062\u0065\u0072\u0043\u006f\u0075\u006e\u0074":0x0,'mute':![]});const memberList=ref({});const popup=ref(null);const selectedMember=ref(null);const inputDialog=ref(null);var _0x8e21a=0x4+0x6;const showActionMenu=_0x2cf3f8=>{_0x2cf3f8["\u0064\u0061\u0074\u0061"]=memberList["\u0076\u0061\u006c\u0075\u0065"][_0x2cf3f8["\u0075\u0073\u0065\u0072\u0049\u0064"]];selectedMember['value']=_0x2cf3f8;popup['value']["\u006f\u0070\u0065\u006e"]();};_0x8e21a=_0x408c95(0xb9,0x102,0xdc,0xd8,0xb4);const hideActionMenu=()=>{popup['value']['close']();selectedMember['value']=null;};var _0xc62dbb=0x3+0x8;const formatMuteTime=_0x1befe8=>{let _0x31dba0;const _0x2acd0f=new Date(_0x1befe8);_0x31dba0=0x1+0x3;return _0x2acd0f["\u0067\u0065\u0074\u004d\u006f\u006e\u0074\u0068"]()+(0x9a7f0^0x9a7f1)+"\u6708"+_0x2acd0f['getDate']()+'日\x20'+_0x2acd0f["\u0067\u0065\u0074\u0048\u006f\u0075\u0072\u0073"]()+"\u003a"+String(_0x2acd0f['getMinutes']())['padStart'](0x5dab4^0x5dab6,"\u0030");};function _0x3b4533(_0x33b9cc,_0x178cfb,_0x1baf69,_0x336eeb,_0x2d41d0){return _0x451e(_0x336eeb-0x253,_0x2d41d0);}_0xc62dbb=_0x3b4533(0x28a,0x2df,0x2d3,0x2ab,0x2c8);const isSilence=_0x163ed6=>{var _0x21309e=0x8+0x2;function _0x3dc63c(_0x294953,_0x2cc89c,_0x315024,_0x17319b,_0x39b672){return _0x451e(_0x17319b- -0x2d1,_0x2cc89c);}const _0x2e5e4f=new Date(_0x163ed6);_0x21309e=_0x3dc63c(-0x270,-0x26b,-0x263,-0x262,-0x232);return _0x2e5e4f['getTime']()>new Date()['getTime']();};var _0x27d2gd=0x4+0x9;const transferOwner=()=>{function _0x36d0c1(_0x467b5b,_0x424947,_0x4852d9,_0x16084d,_0x3ace0c){return _0x451e(_0x467b5b-0x303,_0x16084d);}function _0x27bec1(_0x278c4d,_0x4b1b54,_0x2104e4,_0x26e90c,_0x530b4a){return _0x451e(_0x530b4a- -0xa3,_0x2104e4);}if(!selectedMember["\u0076\u0061\u006c\u0075\u0065"])return;uni['showModal']({"\u0074\u0069\u0074\u006c\u0065":"\u63d0\u793a",'content':_0x27bec1(-0x4a,-0xae,-0xa3,-0x79,-0x77)+selectedMember["\u0076\u0061\u006c\u0075\u0065"]['data']?.["\u006e\u0061\u006d\u0065"]+_0x36d0c1(0x33b,0x32e,0x359,0x314,0x324),"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":_0x41a86c=>{if(_0x41a86c["\u0063\u006f\u006e\u0066\u0069\u0072\u006d"]){_0x56567a["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0053\u0075\u0062\u006d\u0069\u0074\u0046\u006f\u0072\u006d"]({'id':selectedMember['value']["\u0069\u0064"],'userId':selectedMember['value']["\u0075\u0073\u0065\u0072\u0049\u0064"],'role':"\u0031"},!![])['then'](()=>{function _0x1024a5(_0x4ce08f,_0x523f38,_0x18f750,_0x43f750,_0xf2f04b){return _0x451e(_0x43f750-0x32f,_0xf2f04b);}function _0x1a55db(_0x30228e,_0x3114d7,_0x8e97fc,_0x3bd692,_0x41c768){return _0x451e(_0x3114d7- -0x2be,_0x8e97fc);}if(_0x1a55db(-0x2cc,-0x2be,-0x295,-0x2b7,-0x2d7)!==_0x1024a5(0x2fd,0x34d,0x369,0x331,0x333)){var _0x304a0d=0x9+0x0;let _0xf13062=getCurrentUserInfo();_0x304a0d=0x5+0x0;_0x56567a["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0053\u0075\u0062\u006d\u0069\u0074\u0046\u006f\u0072\u006d"]({'id':_0xf13062["\u0069\u0064"],"\u0075\u0073\u0065\u0072\u0049\u0064":_0xf13062["\u0075\u0073\u0065\u0072\u0049\u0064"],'role':"\u0033"},!![])['then'](_0x4d5ab2=>{getGroupInfo(selectedMember["\u0076\u0061\u006c\u0075\u0065"]['groupId'])["\u0074\u0068\u0065\u006e"](_0x52d66c=>{getMemberList();hideActionMenu();});});}else{_0x2a6689();_0x201808();}});}}});};function _0x1124(){const _0x395b17=["\u0066\u006f\u0072\u0045\u0061\u0063\u0068","AABBI".split("").reverse().join(""),"\uFF1F\u5417\u804A\u7FA4\u8BE5\u6563\u89E3\u8981\u5B9A\u786E".split("").reverse().join(""),"\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0041\u0064\u0064","esolc".split("").reverse().join(""),"\u0050\u0054\u0075\u0070\u004f","\u0075\u0073\u0065\u0072\u0049\u006e\u0066\u006f","\u0033\u0039\u0033\u0064\u0073\u0077\u0074\u0048\u0074","\u0067\u0065\u0074\u0044\u0061\u0074\u0065","Tebewf4953612".split("").reverse().join(""),"\u006a\u0043\u004f\u004c\u0048","\u0032\u0036\u0038\u0035\u0031\u0033\u0036\u0066\u0044\u004b\u0050\u0066\u0068",'确定要将群主转让给\x22',"\u0058\u004a\u006e\u0055\u0071","\u0024\u0070\u0061\u0067\u0065","\u004a\u0074\u0048\u0052\u004e","\u0065\u0072\u0072\u006f\u0072","\u006b\u0079\u0062\u0062\u0078","tseuqeResab".split("").reverse().join(""),"\u0076\u006b\u0057\u0052\u0077","\u0069\u006d\u0055\u0073\u0065\u0072\u004c\u0069\u0073\u0074","vcmsH".split("").reverse().join(""),'确定要将\x22',"dIpuorg".split("").reverse().join(""),'\x22吗？',"dnif".split("").reverse().join(""),"\u0067\u0065\u0074\u0054\u0069\u006d\u0065","yaxbk".split("").reverse().join(""),"\u006b\u0066\u0074\u0043\u006c","mdlefm".split("").reverse().join(""),"vLtPl".split("").reverse().join(""),'\x22的禁言吗？',"mrifnoc".split("").reverse().join(""),'确定要取消对\x22',"\u007a\u0069\u0064\u006a\u0068","hVNnml168235".split("").reverse().join(""),"dIresu".split("").reverse().join(""),"\u006f\u0070\u0065\u006e","\u0034\u0031\u0035\u0037\u0034\u0030\u006b\u0073\u0074\u0076\u0064\u004a","emiTecnelis".split("").reverse().join(""),"\u006f\u0061\u006f\u006e\u0063\u0061","\u0067\u0065\u0074\u004d\u0069\u006e\u0075\u0074\u0065\u0073","srebmeMgnitsixe".split("").reverse().join(""),'^\x5cd+$',"eman".split("").reverse().join(""),"pVLjW".split("").reverse().join(""),"neht".split("").reverse().join(""),'\x22移出群聊吗？',"\u83b7\u53d6\u7fa4\u4fe1\u606f\u5931\u8d25\u003a","\u0052\u004b\u0077\u006d\u004e","elor".split("").reverse().join(""),"enon".split("").reverse().join(""),"\u0037\u0032\u0038\u0036\u0033\u0037\u0033\u0051\u004e\u0044\u0069\u0074\u0064","\u0067\u0065\u0074\u0048\u006f\u0075\u0072\u0073","liateDpuorGmi".split("").reverse().join(""),"loyQhp4993".split("").reverse().join(""),"khgnmb".split("").reverse().join(""),"\u006d\u0061\u0070","\u0070\u006b\u0071\u0075\u0044","MvfPet212".split("").reverse().join(""),"\u006a\u006e\u0062\u0073\u0046","\u0065\u0076\u0065\u006e\u0074\u0043\u0068\u0061\u006e\u006e\u0065\u006c","\u0050\u004b\u006a\u0053\u006d","eteleDpuorGmi".split("").reverse().join(""),"tsaoTwohs".split("").reverse().join(""),"\u0078\u0051\u0041\u0047\u0077","klcdgc".split("").reverse().join(""),"\u0072\u0062\u0053\u0050\u004c","KvufC".split("").reverse().join(""),"\u6dfb\u52a0\u6210\u529f","iqodmi".split("").reverse().join(""),"lagmpg".split("").reverse().join(""),"\u0046\u0065\u0049\u006d\u0041","atad".split("").reverse().join(""),"srebmeMpuorGmi".split("").reverse().join(""),"\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0042\u0061\u0063\u006b","eteleDrebmeMpuorGmi".split("").reverse().join(""),"xrmye".split("").reverse().join(""),"\u89e3\u6563\u5931\u8d25","\u006d\u0063\u006d\u0067\u006b\u0065","teg".split("").reverse().join(""),"\u786e\u5b9a\u8981\u9000\u51fa\u8be5\u7fa4\u804a\u5417\uff1f","\u004a\u0053\u0077\u0069\u0073","\u002f\u0073\u0074\u0061\u0074\u0069\u0063\u002f\u0064\u0065\u0066\u0061\u0075\u006c\u0074\u002d\u0061\u0076\u0061\u0074\u0061\u0072\u002e\u0070\u006e\u0067","\u0031\u0034\u0039\u0055\u0054\u005a\u0054\u004d\u0045","\u0066\u0043\u004f\u0045\u0065","snoitpo".split("").reverse().join(""),"sYAtA".split("").reverse().join(""),"\u006a\u0050\u0063\u0066\u004d","\u0049\u0068\u0073\u0074\u004c","tset".split("").reverse().join(""),"\u0055\u0066\u0043\u0075\u0071","\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0055\u006e\u004d\u0075\u0074\u0065","\u8bf7\u8f93\u5165\u6570\u5b57","\u0064\u0066\u006b\u0064\u0066\u0069","\u002f\u0075\u006e\u0069\u005f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006d\u0070\u006f\u006e\u0065\u006e\u0074\u0073\u002f\u0073\u006e\u006f\u0077\u0079\u002d\u006d\u006f\u0062\u0069\u006c\u0065\u002d\u0069\u006d\u002f\u0063\u006f\u006d\u0070\u006f\u006e\u0065\u006e\u0074\u0073\u002f\u0067\u0072\u006f\u0075\u0070\u002d\u006d\u0065\u006d\u0062\u0065\u0072\u002d\u0073\u0065\u006c\u0065\u0063\u0074\u002f\u0069\u006e\u0064\u0065\u0078","\u804A\u7FA4\u51FA\u9000\u6CD5\u65E0\uFF0C\u5458\u6210\u7FA4\u662F\u4E0D\u60A8".split("").reverse().join(""),"\u0065\u006d\u0069\u0074","\u8D25\u5931\u52A0\u6DFB".split("").reverse().join(""),"\u0066\u004e\u0067\u0058\u005a","ffuIS".split("").reverse().join(""),"\u79fb\u9664\u5931\u8d25","htnoMteg".split("").reverse().join(""),"mroFtimbuSrebmeMpuorGmi".split("").reverse().join(""),"htgnel".split("").reverse().join(""),"\u89e3\u6563\u6210\u529f","tratSdap".split("").reverse().join(""),"\u0059\u0069\u006e\u006c\u004a","\u0073\u0068\u006f\u0077\u004d\u006f\u0064\u0061\u006c","\u0063\u0052\u0041\u004b\u007a","oTetagivan".split("").reverse().join(""),"\u0076\u0061\u006c\u0075\u0065","uJaEH".split("").reverse().join(""),"\u0063\u0061\u0074\u0063\u0068","hbfphj".split("").reverse().join(""),"\u0061\u0049\u0075\u0042\u0069","etuMrebmeMpuorGmi".split("").reverse().join("")];_0x1124=function(){return _0x395b17;};return _0x1124();}_0x27d2gd=0x7+0x7;let _0xa94a;function _0x408c95(_0x3e72d2,_0x5f2cff,_0x4422ed,_0x111478,_0x129199){return _0x451e(_0x4422ed-0xd3,_0x129199);}const toggleAdmin=(_0x4b9b64=!![])=>{if(!selectedMember['value'])return;_0x56567a["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0053\u0075\u0062\u006d\u0069\u0074\u0046\u006f\u0072\u006d"]({"\u0069\u0064":selectedMember['value']['id'],"\u0075\u0073\u0065\u0072\u0049\u0064":selectedMember["\u0076\u0061\u006c\u0075\u0065"]['userId'],'role':_0x4b9b64?"\u0032":"\u0033"},!![])["\u0074\u0068\u0065\u006e"](_0x427e5f=>{function _0x45937f(_0x179ecd,_0x48fc5c,_0x483a7f,_0x33b53e,_0x1e8aa4){return _0x451e(_0x1e8aa4-0x315,_0x48fc5c);}function _0x59555c(_0x5e28b2,_0xc3f888,_0x2efec2,_0x13bb7f,_0x21dfa1){return _0x451e(_0x21dfa1-0x3e1,_0x5e28b2);}if(_0x45937f(0x3ac,0x3af,0x3ba,0x392,0x382)===_0x45937f(0x35f,0x35c,0x358,0x373,0x382)){getGroupInfo(selectedMember['value']["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"])['then'](_0x131bba=>{getMemberList();hideActionMenu();});}else{if(_0x36a8d5['value']['imGroupMembers']){return _0x512da6['value']['imGroupMembers']["\u0066\u0069\u006e\u0064"](_0xfb6199=>_0xfb6199['userId']===_0x287823["\u0069\u0064"])['role']==="\u0032";}else{return![];}}});};_0xa94a=0x4;var _0x0fcfe=0x4+0x6;const toggleUnMute=()=>{if(!selectedMember["\u0076\u0061\u006c\u0075\u0065"])return;function _0x32847b(_0x4767b4,_0x3b86c1,_0x44fd03,_0x2c2eab,_0x5a0820){return _0x451e(_0x4767b4-0x139,_0x5a0820);}function _0x126f43(_0x7e5a2d,_0x4d2140,_0x453c5a,_0x4c7154,_0x510ccc){return _0x451e(_0x453c5a- -0x2d1,_0x7e5a2d);}uni["\u0073\u0068\u006f\u0077\u004d\u006f\u0064\u0061\u006c"]({"\u0074\u0069\u0074\u006c\u0065":"\u63d0\u793a",'content':_0x126f43(-0x2a1,-0x276,-0x290,-0x2a2,-0x26d)+selectedMember["\u0076\u0061\u006c\u0075\u0065"]["\u0064\u0061\u0074\u0061"]?.["\u006e\u0061\u006d\u0065"]+_0x126f43(-0x2be,-0x28d,-0x292,-0x294,-0x266),"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":_0x55041b=>{function _0xc7fc36(_0x2d7fbb,_0x26fe89,_0x487504,_0x420fd8,_0x3c9019){return _0x451e(_0x3c9019-0x8d,_0x420fd8);}function _0x5dce04(_0x31eaeb,_0x272b69,_0x21e61c,_0x42f964,_0x551f61){return _0x451e(_0x272b69-0x2c6,_0x42f964);}if(_0x5dce04(0x30e,0x301,0x2c9,0x307,0x2c8)===_0x5dce04(0x2f7,0x32a,0x2f9,0x34f,0x30c)){if(!_0x290f45['value'])return;_0x3e216f["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0053\u0075\u0062\u006d\u0069\u0074\u0046\u006f\u0072\u006d"]({'id':_0x11db82["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u0064"],"\u0075\u0073\u0065\u0072\u0049\u0064":_0x24998f["\u0076\u0061\u006c\u0075\u0065"]['userId'],"\u0072\u006f\u006c\u0065":_0x2bee32?"\u0032":"\u0033"},!![])["\u0074\u0068\u0065\u006e"](_0xf92cf4=>{_0x4faf30(_0x4d6202["\u0076\u0061\u006c\u0075\u0065"]["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"])['then'](_0x2c5760=>{_0x24ee22();_0x5b3a45();});});}else{if(_0x55041b["\u0063\u006f\u006e\u0066\u0069\u0072\u006d"]){_0x56567a["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0055\u006e\u004d\u0075\u0074\u0065"]({"\u0069\u0064":selectedMember['value']['id'],'userId':selectedMember['value']["\u0075\u0073\u0065\u0072\u0049\u0064"]})["\u0074\u0068\u0065\u006e"](_0x432c05=>{getGroupInfo(selectedMember["\u0076\u0061\u006c\u0075\u0065"]["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"])["\u0074\u0068\u0065\u006e"](_0x4e5312=>{function _0x5cabde(_0x11462a,_0x3b8733,_0x31f501,_0x36063b,_0x951f2a){return _0x451e(_0x11462a-0x1e6,_0x3b8733);}function _0x37e416(_0x562e58,_0x40ceed,_0x50bb46,_0x370e91,_0x171980){return _0x451e(_0x171980- -0x1b9,_0x50bb46);}if(_0x5cabde(0x201,0x21c,0x1e3,0x232,0x1e9)!==_0x37e416(-0x16e,-0x157,-0x184,-0x12a,-0x156)){getMemberList();hideActionMenu();}else{if(_0x3c14b8["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0073"]){return _0x974347['value']["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0073"]["\u0066\u0069\u006e\u0064"](_0x1d6283=>_0x1d6283['userId']===_0x33f7d2['id'])['role']==="\u0031";}else{return![];}}});});}}}});};_0x0fcfe=_0x408c95(0x101,0x160,0x139,0x16d,0x118);var _0x2f582d=0x4+0x2;const inputDialogToggle=()=>{inputDialog["\u0076\u0061\u006c\u0075\u0065"]['open']();};_0x2f582d=0x0+0x6;let _0xd1269d;const dialogInputConfirm=_0x389731=>{function _0x3101c9(_0x294cba,_0x40dea0,_0x1e1e8b,_0x32205f,_0x3ec141){return _0x451e(_0x32205f-0x39f,_0x1e1e8b);}if(!selectedMember['value'])return;if(!new RegExp(_0x4ec6c5(0x154,0x16f,0x17d,0x179,0x152),'')["\u0074\u0065\u0073\u0074"](_0x389731)){if(_0x2b6296(-0x160,-0x164,-0x14d,-0x180,-0x15d)!==_0x3101c9(0x3ac,0x3fb,0x408,0x3dd,0x402)){uni['showToast']({"\u0074\u0069\u0074\u006c\u0065":_0x3101c9(0x3d4,0x3a0,0x3cc,0x3a7,0x3c0),"\u0069\u0063\u006f\u006e":_0x4ec6c5(0x177,0x162,0x185,0x1a3,0x193)});return;}else{_0x3c462c(_0x1ea918);}}function _0x53c836(_0x59f38a,_0x45782b,_0x1f3e19,_0xf15168,_0x2f7eb6){return _0x451e(_0xf15168-0x1eb,_0x1f3e19);}function _0x4ec6c5(_0x5a4e20,_0x5f5177,_0x24e966,_0x14d0ac,_0x4e8387){return _0x451e(_0x24e966-0x132,_0x5f5177);}selectedMember["\u0076\u0061\u006c\u0075\u0065"]['silenceTime']=new Date()["\u0067\u0065\u0074\u0054\u0069\u006d\u0065"]()+(0xe7c9c^0xe7f74)*(0x196c3^0x196ff)*_0x389731;function _0x2b6296(_0x37f01a,_0x18389a,_0x34c627,_0x4547e8,_0x39b9b4){return _0x451e(_0x4547e8- -0x1dc,_0x39b9b4);}function _0x4b4503(_0x45fda3,_0x5305df,_0x16d153,_0x1eb206,_0x805d78){return _0x451e(_0x1eb206- -0x2b3,_0x5305df);}inputDialog["\u0076\u0061\u006c\u0075\u0065"]['close']();toggleMute();};_0xd1269d=_0x3b4533(0x28f,0x2a6,0x2a2,0x290,0x269);function _0x367a8a(_0x3ec105,_0x506f2f,_0xffade0,_0x307af4,_0x52d87e){return _0x451e(_0xffade0-0x1a1,_0x307af4);}let _0xecc0fb;const toggleMute=()=>{_0x56567a["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u004d\u0075\u0074\u0065"]({"\u0069\u0064":selectedMember["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u0064"],'userId':selectedMember["\u0076\u0061\u006c\u0075\u0065"]["\u0075\u0073\u0065\u0072\u0049\u0064"],'silenceTime':selectedMember['value']["\u0073\u0069\u006c\u0065\u006e\u0063\u0065\u0054\u0069\u006d\u0065"]})["\u0074\u0068\u0065\u006e"](_0x34a7e0=>{function _0xed9cc7(_0x3a3542,_0x7d4e54,_0x1b6b18,_0x1b9aae,_0x2093e7){return _0x451e(_0x1b6b18-0x284,_0x7d4e54);}function _0x181607(_0x3684dc,_0x1b59df,_0x22f229,_0x4a2ca1,_0x4963a9){return _0x451e(_0x22f229-0x31c,_0x1b59df);}if(_0x181607(0x327,0x31c,0x33d,0x325,0x34e)===_0x181607(0x382,0x37f,0x34f,0x341,0x362)){_0x429684["\u0076\u0061\u006c\u0075\u0065"]["\u006f\u0070\u0065\u006e"]();}else{getGroupInfo(selectedMember["\u0076\u0061\u006c\u0075\u0065"]["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"])['then'](_0x4364c4=>{getMemberList();hideActionMenu();});}});};_0xecc0fb=0x6+0x7;var _0xbef8bf=0x6+0x8;const canRemoveMember=_0x474102=>{let _0x14d7f9;let _0x5d408b='';function _0x477153(_0x667500,_0x5610a8,_0x37765c,_0x33d7a5,_0x1b4563){return _0x451e(_0x1b4563- -0x81,_0x5610a8);}function _0x57e417(_0x152b34,_0x2dfe80,_0x29b6a1,_0x3a2ee2,_0x41581d){return _0x451e(_0x2dfe80- -0x239,_0x29b6a1);}_0x14d7f9=0x6+0x0;groupInfo["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0073"]["\u0066\u006f\u0072\u0045\u0061\u0063\u0068"](_0x1623b9=>{function _0x404ecb(_0xc6c938,_0x4badec,_0x218541,_0x3d999e,_0x23660c){return _0x451e(_0xc6c938-0x22c,_0x3d999e);}function _0x52e75c(_0x155e3c,_0x5bc44c,_0xddb935,_0x98c456,_0x11fc0e){return _0x451e(_0xddb935- -0x69,_0x5bc44c);}if(_0x52e75c(-0x51,-0x38,-0x5a,-0x8d,-0x3d)!==_0x404ecb(0x279,0x264,0x2ab,0x256,0x26a)){if(_0x1623b9["\u0075\u0073\u0065\u0072\u0049\u0064"]==currentUser['id']){_0x5d408b=_0x1623b9["\u0072\u006f\u006c\u0065"];}}else{if(_0x312e0d["\u0063\u006f\u006e\u0066\u0069\u0072\u006d"]){_0x413d00(_0x1b1f47);}}});if(_0x474102['userId']==currentUser["\u0069\u0064"]){return![];}function _0x1ed5bc(_0x4fdf59,_0x2f7cc8,_0xcdd1b5,_0x40e0a4,_0x368579){return _0x451e(_0x40e0a4- -0xb5,_0x368579);}function _0x322aea(_0x13ec5d,_0x51d91e,_0x1d4d3b,_0x55a449,_0x3fc11f){return _0x451e(_0x55a449-0xb7,_0x51d91e);}if(_0x5d408b=="\u0031"){if(_0x57e417(-0x1c5,-0x1db,-0x1cd,-0x1fa,-0x1eb)!==_0x2f5bdc(0x9b,0xa9,0xcb,0xa4,0x6e)){_0x2f65bf["\u0065\u0072\u0072\u006f\u0072"](_0x322aea(0xff,0x12d,0x130,0x107,0xdb),_0x907798);}else{return!![];}}if(_0x5d408b=="\u0032"){if(_0x322aea(0xe3,0x126,0x139,0x111,0xdc)===_0x2f5bdc(0xc3,0x6d,0xd9,0xa0,0xa0)){return _0x474102["\u0072\u006f\u006c\u0065"]=="\u0033";}else{_0x209b2a();_0x51df44();}}function _0x2f5bdc(_0x4388ee,_0x3c64cd,_0xd06790,_0x70f017,_0x52dcb3){return _0x451e(_0x70f017-0x46,_0x3c64cd);}return![];};_0xbef8bf=0x1;let _0x0ff;const showRemoveConfirm=(_0xc6a354,_0x2138be)=>{function _0x588af9(_0x167185,_0x51025b,_0x14656a,_0x27c0fe,_0x39f90d){return _0x451e(_0x27c0fe- -0x2f1,_0x167185);}function _0x2914dd(_0x2d50b1,_0x20a1ca,_0x47ee9b,_0x380dee,_0x2b8af0){return _0x451e(_0x2d50b1-0xd0,_0x47ee9b);}uni["\u0073\u0068\u006f\u0077\u004d\u006f\u0064\u0061\u006c"]({"\u0074\u0069\u0074\u006c\u0065":'提示',"\u0063\u006f\u006e\u0074\u0065\u006e\u0074":_0x2914dd(0x106,0xf7,0xd7,0x10f,0x100)+(_0xc6a354?.["eman".split("").reverse().join("")]||"\u002d")+_0x588af9(-0x28a,-0x296,-0x2da,-0x2a2,-0x27e),"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":_0x520006=>{function _0x310024(_0x5cbb59,_0x4a33f1,_0x4d9a42,_0x508cc8,_0x4ef41d){return _0x451e(_0x5cbb59-0x2c9,_0x508cc8);}function _0x3b02b5(_0x544349,_0x3db108,_0x1333da,_0x211dd5,_0x46ed48){return _0x451e(_0x3db108-0x248,_0x211dd5);}function _0x104a81(_0x3197a7,_0x47003a,_0x3da144,_0xf107f5,_0x1b35d7){return _0x451e(_0xf107f5-0x38f,_0x3da144);}function _0x4cdd65(_0x3ef757,_0x3feac5,_0x55eca0,_0x508f6a,_0x2d6343){return _0x451e(_0x2d6343- -0x3a3,_0x3feac5);}if(_0x104a81(0x3f6,0x3c0,0x3cf,0x3d1,0x3e3)===_0x104a81(0x397,0x39f,0x3d7,0x3d1,0x40b)){if(_0x520006["\u0063\u006f\u006e\u0066\u0069\u0072\u006d"]){if(_0x104a81(0x3c8,0x3bf,0x391,0x3c4,0x3c4)!==_0x4cdd65(-0x383,-0x3a8,-0x382,-0x389,-0x36e)){return _0x214ee1['role']=="\u0033";}else{removeMember(_0x2138be);}}}else{_0x2ad3e4=_0x5c48ea["\u0072\u006f\u006c\u0065"];}}});};_0x0ff=0x9+0x3;let _0x63dd;const removeMember=_0x288a40=>{_0x56567a['imGroupMemberDelete']([{"\u0069\u0064":_0x288a40}])["\u0074\u0068\u0065\u006e"](()=>{getGroupInfo(groupInfo['value']["\u0069\u0064"])["\u0074\u0068\u0065\u006e"](_0x2c0552=>{getMemberList();});})['catch'](_0x3cf83f=>{function _0x405f57(_0xb813de,_0x2fa612,_0x30de29,_0x53cadf,_0xb565cc){return _0x451e(_0xb813de-0x6e,_0xb565cc);}function _0x310222(_0x177626,_0x3f9d51,_0x37c12b,_0x1c2253,_0x4d73b8){return _0x451e(_0x1c2253-0x2a3,_0x3f9d51);}function _0x30d3b9(_0x5c31b2,_0x37b811,_0x291346,_0x2bc5bf,_0x598436){return _0x451e(_0x5c31b2- -0x28d,_0x37b811);}function _0x317384(_0x11de71,_0x171379,_0x475787,_0x10a6a3,_0x1377a9){return _0x451e(_0x171379-0x3e4,_0x1377a9);}if(_0x310222(0x2d7,0x28d,0x2aa,0x2a6,0x28e)!==_0x310222(0x2e3,0x288,0x2e3,0x2b1,0x2a5)){uni['showToast']({"\u0074\u0069\u0074\u006c\u0065":_0x30d3b9(-0x27d,-0x2aa,-0x286,-0x264,-0x2ad),"\u0069\u0063\u006f\u006e":_0x317384(0x455,0x437,0x409,0x448,0x400)});}else{_0x27c5a8(_0x356c51['value']["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"])['then'](_0x3897ac=>{_0xdcff21();_0x31d7f5();});}});};_0x63dd=_0x31a34c(0x24a,0x221,0x237,0x251,0x20c);let _0x_0xd08;const getGroupInfo=async _0x4e0807=>{try{var _0x3da14c=0x7+0x8;const _0x18b91e=await _0x2ada9f["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u0044\u0065\u0074\u0061\u0069\u006c"]({"\u0069\u0064":_0x4e0807});_0x3da14c=0x8+0x3;groupInfo['value']=_0x18b91e;}catch(_0x5e49de){if("wGAQx".split("").reverse().join("")==="\u0078\u0051\u0041\u0047\u0077"){console["\u0065\u0072\u0072\u006f\u0072"]("\u83b7\u53d6\u7fa4\u4fe1\u606f\u5931\u8d25\u003a",_0x5e49de);}else{var _0x456499=0x8+0x2;const _0x26f574=new _0x4c9444(_0x579baa);_0x456499="ekgmcm".split("").reverse().join("");return _0x26f574['getTime']()>new _0x413020()["\u0067\u0065\u0074\u0054\u0069\u006d\u0065"]();}}};_0x_0xd08=_0x439285(0x2b8,0x2f2,0x2c4,0x28c,0x2c7);var _0xcc_0x1gb=0x5+0x5;const getCurrentUserInfo=()=>{return groupInfo["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0073"]["\u0066\u0069\u006e\u0064"](_0x4e2496=>_0x4e2496['userId']===currentUser["\u0069\u0064"]);};_0xcc_0x1gb=0x7+0x7;var _0xf_0x5b0=0x7+0x9;const isGroupOwner=()=>{function _0x48bfbb(_0x3c9fd8,_0x5d17e9,_0x43a246,_0x31efe5,_0x2e7878){return _0x451e(_0x2e7878- -0xa8,_0x3c9fd8);}function _0x46b619(_0x4ebfc7,_0x62baa8,_0x3b39ce,_0x9916a1,_0x1b9dc4){return _0x451e(_0x3b39ce- -0x2d,_0x62baa8);}if(groupInfo["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0073"]){return groupInfo["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0073"]["\u0066\u0069\u006e\u0064"](_0x403d80=>_0x403d80["\u0075\u0073\u0065\u0072\u0049\u0064"]===currentUser["\u0069\u0064"])['role']==="\u0031";}else{if(_0x48bfbb(-0x69,-0x92,-0x53,-0x50,-0x7b)===_0x46b619(-0x38,-0x14,0x0,-0x7,0xd)){return![];}else{return _0x17ef09["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0073"]["\u0066\u0069\u006e\u0064"](_0x36b877=>_0x36b877["\u0075\u0073\u0065\u0072\u0049\u0064"]===_0x21994f["\u0069\u0064"]);}}};_0xf_0x5b0=_0x3b4533(0x286,0x24f,0x293,0x270,0x248);function _0x439285(_0x3bd179,_0x6f2746,_0x3291c5,_0x1058ea,_0x1191f6){return _0x451e(_0x3bd179-0x256,_0x1191f6);}const isGroupAdmin=()=>{if(groupInfo['value']['imGroupMembers']){return groupInfo["\u0076\u0061\u006c\u0075\u0065"]['imGroupMembers']["\u0066\u0069\u006e\u0064"](_0x5ac795=>_0x5ac795["\u0075\u0073\u0065\u0072\u0049\u0064"]===currentUser['id'])["\u0072\u006f\u006c\u0065"]==="\u0032";}else{return![];}};const showQuitConfirm=()=>{function _0x4aa52f(_0x1c313a,_0x50e932,_0x1c9e43,_0x311973,_0x15db53){return _0x451e(_0x1c9e43- -0x2d3,_0x15db53);}function _0x36b647(_0x5f3e8a,_0x52b190,_0x1c618e,_0x4b4da1,_0x2836c3){return _0x451e(_0x4b4da1- -0x109,_0x1c618e);}function _0x57c592(_0x3f1f51,_0x2e1d3f,_0x19556a,_0x51090d,_0x1d27c9){return _0x451e(_0x51090d-0x127,_0x2e1d3f);}function _0x1e0a84(_0x421eec,_0x398420,_0x25c980,_0x429b12,_0x3a5e59){return _0x451e(_0x3a5e59- -0x36e,_0x25c980);}if(isGroupOwner()){uni["\u0073\u0068\u006f\u0077\u004d\u006f\u0064\u0061\u006c"]({"\u0074\u0069\u0074\u006c\u0065":'提示',"\u0063\u006f\u006e\u0074\u0065\u006e\u0074":_0x4aa52f(-0x2de,-0x27e,-0x2b1,-0x2a9,-0x2c7),'success':async _0x53fa36=>{if(_0x53fa36["\u0063\u006f\u006e\u0066\u0069\u0072\u006d"]){try{await _0x2ada9f["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u0044\u0065\u006c\u0065\u0074\u0065"]([{"\u0069\u0064":groupInfo["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u0064"]}]);uni['showToast']({'title':"\u89e3\u6563\u6210\u529f","\u0069\u0063\u006f\u006e":'none'});uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0042\u0061\u0063\u006b"]({"\u0064\u0065\u006c\u0074\u0061":0x2});}catch(_0x5c5981){if("NRHtJ".split("").reverse().join("")==="\u004a\u0074\u0048\u0052\u004e"){uni["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({'title':"\u89e3\u6563\u5931\u8d25",'icon':"\u006e\u006f\u006e\u0065"});}else{let _0x1b2dfd;const _0x577248={"\u0067\u0072\u006f\u0075\u0070\u0049\u0064":_0x2a4172['id'],"\u0075\u0073\u0065\u0072\u0049\u0064\u004c\u0069\u0073\u0074":_0x52b4b2["\u006d\u0061\u0070"](_0x9478f3=>_0x9478f3["\u0069\u0064"])};_0x1b2dfd=0x9+0x4;_0x2a4d32["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0041\u0064\u0064"](_0x124b40['baseRequest'],_0x577248)["\u0074\u0068\u0065\u006e"](()=>{_0x54ce87();_0x14f2bd["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({"\u0074\u0069\u0074\u006c\u0065":'添加成功','icon':"\u006e\u006f\u006e\u0065"});})["\u0063\u0061\u0074\u0063\u0068"](()=>{_0x28a7ae["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({"\u0074\u0069\u0074\u006c\u0065":'添加失败',"\u0069\u0063\u006f\u006e":'none'});});}}}}});}else{if(_0x57c592(0x146,0x13b,0x12f,0x158,0x152)===_0x36b647(-0x112,-0x111,-0xc7,-0xeb,-0xb9)){return![];}else{uni["\u0073\u0068\u006f\u0077\u004d\u006f\u0064\u0061\u006c"]({'title':"\u63d0\u793a","\u0063\u006f\u006e\u0074\u0065\u006e\u0074":_0x4aa52f(-0x275,-0x244,-0x262,-0x28a,-0x257),"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":_0x57b126=>{function _0x565a27(_0x2bc9d8,_0x4f257a,_0x2441e3,_0x3ee29a,_0x41c759){return _0x451e(_0x3ee29a- -0x338,_0x2bc9d8);}function _0x2755c8(_0x2b8f6e,_0x19e3b0,_0x569de9,_0x4182bf,_0x4f1aa4){return _0x451e(_0x19e3b0- -0x326,_0x2b8f6e);}function _0x2806dc(_0x3d1c2b,_0x21bb5e,_0x180e24,_0x4e9da4,_0x47a8b6){return _0x451e(_0x21bb5e- -0x263,_0x180e24);}function _0x3fb436(_0x34305b,_0x449521,_0x498447,_0x50562e,_0x5981b9){return _0x451e(_0x449521- -0xca,_0x5981b9);}if(_0x3fb436(-0x93,-0xa0,-0x8f,-0x91,-0x66)===_0x565a27(-0x363,-0x352,-0x2fe,-0x334,-0x364)){_0x1ec684();}else{if(_0x57b126["\u0063\u006f\u006e\u0066\u0069\u0072\u006d"]){const _0x1d1a53=groupInfo['value']["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0073"]["\u0066\u0069\u006e\u0064"](_0x2c31c2=>_0x2c31c2['userId']===currentUser['id']);if(_0x1d1a53){_0x56567a["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0044\u0065\u006c\u0065\u0074\u0065"]({"\u0069\u0064":_0x1d1a53['id']});}else{uni["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({'title':_0x3fb436(-0xe1,-0xbf,-0x8b,-0xcd,-0xea),"\u0069\u0063\u006f\u006e":_0x3fb436(-0x50,-0x77,-0x54,-0x90,-0x9a)});}}}}});}}};let _0x874cae;const getMemberList=async _0x4a6ced=>{let _0x38506f;const _0x2a9e45=await _0x36064b["\u0069\u006d\u0055\u0073\u0065\u0072\u004c\u0069\u0073\u0074"]();_0x38506f=0x8+0x2;_0x2a9e45['forEach'](_0x4decbf=>{if("\u0050\u0054\u0075\u0070\u004f"==="\u0050\u0054\u0075\u0070\u004f"){memberList["\u0076\u0061\u006c\u0075\u0065"][_0x4decbf["\u0069\u0064"]]=_0x4decbf;}else{_0x23f6cd(_0x46ed4f["\u0076\u0061\u006c\u0075\u0065"]["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"])['then'](_0x5e763d=>{_0x3548ba();_0x33023c();});}});memberList["\u0076\u0061\u006c\u0075\u0065"][currentUser["\u0069\u0064"]]=currentUser;};_0x874cae=0x7+0x3;const showAddMember=()=>{function _0x883b9b(_0x3b0b2a,_0x3d3fd0,_0x4ea50a,_0xd1cb2e,_0x24ed08){return _0x451e(_0x3b0b2a- -0x2e8,_0x4ea50a);}uni['navigateTo']({"\u0075\u0072\u006c":_0x883b9b(-0x2de,-0x2b2,-0x305,-0x2b8,-0x2e1),'events':{'selectedUsers':_0x2a1768=>{function _0x25cf6d(_0x4b0b2a,_0x29b3c0,_0x34b5b7,_0x21adc1,_0x5285e9){return _0x451e(_0x4b0b2a-0x22,_0x5285e9);}function _0x39a3d1(_0x10a217,_0x26dfb5,_0x50984b,_0x3e0362,_0x1da6eb){return _0x451e(_0x26dfb5- -0x47,_0x50984b);}if(_0x39a3d1(0x24,0x2b,0x22,0x19,0x60)===_0x39a3d1(-0x2,0x21,0x2c,-0xe,0x45)){return![];}else{if(_0x2a1768&&_0x2a1768["\u006c\u0065\u006e\u0067\u0074\u0068"]>(0x37727^0x37727)){addGroupMembers(_0x2a1768);}}}},"\u0073\u0075\u0063\u0063\u0065\u0073\u0073":function(_0x5c0fec){function _0x4d32d5(_0x20b2f8,_0xd31d13,_0x27a3ef,_0x2aa5a3,_0x53aa21){return _0x451e(_0x2aa5a3- -0x9e,_0x20b2f8);}function _0xba5b05(_0x31b776,_0xbfe5a0,_0x23044c,_0x3cfa1d,_0x1b8c72){return _0x451e(_0x23044c-0x11,_0x3cfa1d);}function _0x42134b(_0x34a546,_0x1044df,_0x191171,_0x4527c9,_0x34206e){return _0x451e(_0x34a546- -0x30e,_0x34206e);}function _0x5ecd45(_0x196193,_0x6e173b,_0x369bc6,_0xeb0089,_0x5e29d4){return _0x451e(_0x5e29d4-0x1ea,_0xeb0089);}function _0x19b3b5(_0x332454,_0x3265e7,_0x31d56c,_0x4efd74,_0x185bcb){return _0x451e(_0x31d56c-0x38a,_0x3265e7);}if(_0x5ecd45(0x205,0x215,0x235,0x213,0x200)===_0x5ecd45(0x22e,0x1fe,0x212,0x22b,0x202)){_0x6d948['showToast']({"\u0074\u0069\u0074\u006c\u0065":_0x5ecd45(0x220,0x1cd,0x1c4,0x20a,0x1f5),"\u0069\u0063\u006f\u006e":_0xba5b05(0x85,0x4f,0x64,0x35,0x39)});}else{_0x5c0fec['eventChannel']["\u0065\u006d\u0069\u0074"](_0x4d32d5(-0x6a,-0x83,-0x39,-0x54,-0x24),groupInfo['value']['imGroupMembers']["\u006d\u0061\u0070"](_0xc352b=>_0xc352b['userId']),groupInfo["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u0064"]);}}});};var _0x411d=0x4+0x5;const addGroupMembers=_0x5cdb29=>{let _0x2866c4;const _0x2e28cc={'groupId':groupInfo['id'],'userIdList':_0x5cdb29['map'](_0x1baf25=>_0x1baf25["\u0069\u0064"])};_0x2866c4=0x9+0x4;_0x56567a["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0041\u0064\u0064"](props["\u0062\u0061\u0073\u0065\u0052\u0065\u0071\u0075\u0065\u0073\u0074"],_0x2e28cc)["\u0074\u0068\u0065\u006e"](()=>{function _0x3b912f(_0x4d86c9,_0x1285dd,_0x34d498,_0x3d6427,_0x307d77){return _0x451e(_0x1285dd-0x3a9,_0x34d498);}function _0x20e07e(_0x4b6f80,_0x929e3a,_0x1da6f6,_0x4f748d,_0x3dd9c5){return _0x451e(_0x4b6f80- -0x3ac,_0x929e3a);}function _0x7426ad(_0x5bbca8,_0x1379f1,_0x2f37ea,_0x472ac8,_0x25383d){return _0x451e(_0x5bbca8- -0x281,_0x472ac8);}function _0x423ff8(_0xd19f13,_0x5a2e70,_0x343000,_0x4f6c6c,_0x19b8be){return _0x451e(_0xd19f13- -0xd,_0x343000);}if(_0x423ff8(0x2f,0x3a,0x50,0x4d,0x47)===_0x423ff8(0x2f,0x3f,0x4a,0xf,0x3c)){getGroupInfo();uni['showToast']({"\u0074\u0069\u0074\u006c\u0065":_0x7426ad(-0x21c,-0x232,-0x21a,-0x244,-0x241),"\u0069\u0063\u006f\u006e":_0x7426ad(-0x22e,-0x262,-0x1fc,-0x255,-0x226)});}else{_0x457a31['imGroupMemberSubmitForm']({'id':_0x97d249["\u0076\u0061\u006c\u0075\u0065"]["\u0069\u0064"],'userId':_0x260b47["\u0076\u0061\u006c\u0075\u0065"]["\u0075\u0073\u0065\u0072\u0049\u0064"],'role':"\u0031"},!![])["\u0074\u0068\u0065\u006e"](()=>{var _0x380710=0x9+0x0;let _0x266110=_0x3c7f5e();_0x380710=0x5+0x0;_0x159cea["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0053\u0075\u0062\u006d\u0069\u0074\u0046\u006f\u0072\u006d"]({'id':_0x266110["\u0069\u0064"],'userId':_0x266110["\u0075\u0073\u0065\u0072\u0049\u0064"],"\u0072\u006f\u006c\u0065":"\u0033"},!![])['then'](_0x28e386=>{_0x46fe64(_0x50ed39["\u0076\u0061\u006c\u0075\u0065"]["\u0067\u0072\u006f\u0075\u0070\u0049\u0064"])['then'](_0x42b842=>{_0x5b1ee0();_0x49649e();});});});}})["\u0063\u0061\u0074\u0063\u0068"](()=>{function _0x46b016(_0x5e47c2,_0x7d3b12,_0x2c45e3,_0x3027c4,_0x2760ec){return _0x451e(_0x2c45e3-0x2a,_0x7d3b12);}function _0x283fa0(_0x2640b3,_0x3183b5,_0x38cbf4,_0x198625,_0x5815d5){return _0x451e(_0x3183b5-0x1e0,_0x198625);}uni['showToast']({"\u0074\u0069\u0074\u006c\u0065":_0x46b016(-0x3,0x16,0x37,0x40,0x15),'icon':_0x46b016(0x42,0x49,0x7d,0x6a,0x6b)});});};function _0x31a34c(_0x513d47,_0x28207a,_0x23ab48,_0x2bb56f,_0x29634d){return _0x451e(_0x28207a-0x1ba,_0x23ab48);}_0x411d=_0x367a8a(0x1c2,0x222,0x1e9,0x1dd,0x1f4);onShow(()=>{function _0x1dd0d3(_0x1d916c,_0xac24c0,_0x4a420a,_0xd94de,_0x54d5ef){return _0x451e(_0x1d916c- -0x3a4,_0xac24c0);}function _0xb8f323(_0x2f2a2e,_0x1a4d2c,_0x345cbc,_0x5846eb,_0x3b194d){return _0x451e(_0x5846eb- -0x3aa,_0x345cbc);}const _0x25d57d=getCurrentPages();function _0x99ebff(_0x4a0cac,_0x29cde4,_0x575d20,_0x2106ef,_0x4bfc9b){return _0x451e(_0x29cde4-0x4d,_0x2106ef);}const _0x4affc7=_0x25d57d[_0x25d57d["\u006c\u0065\u006e\u0067\u0074\u0068"]-(0xab235^0xab234)];const{groupId:_0x259b7d}=_0x4affc7["\u0024\u0070\u0061\u0067\u0065"]['options'];function _0x400ddc(_0x464dfc,_0x36ec66,_0x4a4d0f,_0x16466a,_0x33c712){return _0x451e(_0x36ec66- -0x147,_0x33c712);}if(_0x259b7d){if(_0x99ebff(0x42,0x53,0x40,0x46,0x37)===_0x99ebff(0xd0,0x9e,0xb9,0xa2,0xd1)){if(_0x929885["\u0063\u006f\u006e\u0066\u0069\u0072\u006d"]){const _0x5344e1=_0x4f3de4['value']["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0073"]["\u0066\u0069\u006e\u0064"](_0x43ddd3=>_0x43ddd3['userId']===_0x15645b['id']);if(_0x5344e1){_0x50c004["\u0069\u006d\u0047\u0072\u006f\u0075\u0070\u004d\u0065\u006d\u0062\u0065\u0072\u0044\u0065\u006c\u0065\u0074\u0065"]({"\u0069\u0064":_0x5344e1['id']});}else{_0xe9d5db["\u0073\u0068\u006f\u0077\u0054\u006f\u0061\u0073\u0074"]({"\u0074\u0069\u0074\u006c\u0065":_0xb8f323(-0x399,-0x3c7,-0x3d8,-0x39f,-0x3bb),"\u0069\u0063\u006f\u006e":_0x1dd0d3(-0x351,-0x36a,-0x321,-0x34f,-0x36f)});}}}else{getGroupInfo(_0x259b7d);}}getMemberList();});const handleBack=()=>{uni["\u006e\u0061\u0076\u0069\u0067\u0061\u0074\u0065\u0042\u0061\u0063\u006b"]();};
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