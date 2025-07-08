import request from '@/utils/request'
export default {
	// 提交IM-群组表单 edit为true时为编辑，默认为新增
	imGroupSubmitForm(data,edit = false) {
		return request({
			url: `/im/group/${edit ? 'edit' : 'add'}`,
			method: 'POST',
			data: data
		})
	},
	// 删除IM-群组
	imGroupDelete(data) {
		return request({
			url: '/im/group/delete',
			method: 'POST',
			data: data
		})
	},
	// 获取IM-群组详情
	imGroupDetail(data) {
		return request({
			url: '/im/group/detail',
			method: 'GET',
			data: data
		})
	},
	// 获取当前用户的群组
	imGroupListByUser(data) {
		return request({
			url: '/im/group/listByUser',
			method: 'GET',
			data: data
		})
	},
	// 上传群组头像
	imGroupUploadAvatar(data) {
		return request({
			url: '/im/group/uploadAvatar',
			method: 'GET',
			data: data
		})
	}
}