import request from '@/utils/request'
export default {
  // 获取IM-群组成员分页
  imGroupMemberPage(data) {
    return request({
      url: '/im/member/page',
      method: 'GET',
      data: data
    })
  },
  // 提交IM-群组成员表单 edit为true时为编辑，默认为新增
  imGroupMemberSubmitForm(data, edit = false) {
    return request({
      url: `/im/member/${edit ? 'edit' : 'add'}`,
      method: 'POST',
      data: data
    })
  },
  // 删除IM-群组成员
  imGroupMemberDelete(data) {
    return request({
      url: '/im/member/delete',
      method: 'POST',
      data: data
    })
  },
  // 在群组中禁言某个用户
  imGroupMemberMute(data) {
    return request({
      url: '/im/member/silence',
      method: 'POST',
      data: data
    })
  },
  // 在群组中解除禁言某个用户
  imGroupMemberUnMute(data) {
    return request({
      url: '/im/member/cancelSilence',
      method: 'POST',
      data: data
    })
  },
  //获取当前用户被禁言的群组
  imGroupMemberMuteList(data) {
    return request({
      url: '/im/member/getSilenceGroup',
      method: 'GET',
      data: data
    })
  }
}