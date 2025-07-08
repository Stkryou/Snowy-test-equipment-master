import request from '@/utils/request'
export default {
	// 通过当前用户查询跟所有用户的聊天记录
	queryChatRecord(data) {
		return request({
			url: '/im/message/queryChatRecord',
			method: 'GET',
			data: data
		})
	},
	// 查询当前用户和指定用户的聊天记录
	queryChatRecordWithUser(data) {
		return request({
			url: '/im/message/queryChatRecordWithUser',
			method: 'GET',
			data: data
		})
	},
	// 将消息设置为已读
	setMessageRead(data) {
		return request({
			url: '/im/message/setRead',
			method: 'POST',
			data: data
		})
	},
	// 撤回消息
	recallMessage(data) {
		return request({
			url: '/im/message/recall',
			method: 'POST',
			data: data
		})
	}
}