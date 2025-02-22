import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/meetingroom/` + url, ...arg)

/**
 * 会议室管理Api接口管理器
 *
 * @author wsx
 * @date  2025/02/14 22:25
 **/
export default {
	// 获取会议室管理分页
	bizMeetingRoomPage(data) {
		return request('page', data, 'get')
	},
	// 提交会议室管理表单 edit为true时为编辑，默认为新增
	bizMeetingRoomSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除会议室管理
	bizMeetingRoomDelete(data) {
		return request('delete', data)
	},
	// 获取会议室管理详情
	bizMeetingRoomDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取会议室列表
	bizMeetingRoomList(data) {
		return request('queryRoomList', data, 'get')
	}
}
