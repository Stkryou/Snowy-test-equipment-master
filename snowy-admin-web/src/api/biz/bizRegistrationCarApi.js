import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/registrationcar/` + url, ...arg)

/**
 * 用车登记Api接口管理器
 *
 * @author yjy
 * @date  2025/01/21 15:49
 **/
export default {
	// 获取用车登记分页
	bizRegistrationCarPage(data) {
		return request('page', data, 'get')
	},
	// 提交用车登记表单 edit为true时为编辑，默认为新增
	bizRegistrationCarSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除用车登记
	bizRegistrationCarDelete(data) {
		return request('delete', data)
	},
	// 获取用车登记详情
	bizRegistrationCarDetail(data) {
		return request('detail', data, 'get')
	}
}
