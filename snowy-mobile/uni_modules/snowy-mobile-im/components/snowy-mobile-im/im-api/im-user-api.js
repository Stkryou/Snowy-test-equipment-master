import request from '@/utils/request'
export default {
	// 获取用户分页列表
	imUserList(data) {
		return request({
			url: '/im/user/list',
			method: 'GET',
			data: data
		})
	}
}