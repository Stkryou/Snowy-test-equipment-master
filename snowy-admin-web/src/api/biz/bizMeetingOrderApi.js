import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/meetingorder/` + url, ...arg)

/**
 * 会议预约管理Api接口管理器
 *
 * @author wsx
 * @date  2025/02/14 22:25
 **/
export default {
	// 获取会议预约管理分页
	bizMeetingOrderPage(data) {
		return request('page', data, 'get')
	},
	// 提交会议预约管理表单 edit为true时为编辑，默认为新增
	bizMeetingOrderSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除会议预约管理
	bizMeetingOrderDelete(data) {
		return request('delete', data)
	},
	// 获取会议预约管理详情
	bizMeetingOrderDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取我的会议列表
	bizMeetingRoomGetList(data){
		return request("getList",data,'get')
	}
}
