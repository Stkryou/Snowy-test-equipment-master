import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/official/` + url, ...arg)

/**
 * 发文管理Api接口管理器
 *
 * @author anran
 * @date  2025/08/27 15:20
 **/
export default {
	// 获取发文管理分页
	bizOfficialPage(data) {
		return request('page', data, 'get')
	},
	// 提交发文管理表单 edit为true时为编辑，默认为新增
	bizOfficialSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除发文管理
	bizOfficialDelete(data) {
		return request('delete', data)
	},
	// 获取发文管理详情
	bizOfficialDetail(data) {
		return request('detail', data, 'get')
	},
	// 审批
	bizOfficialchangeStatus(data) {
		return request('changeStatus', data, 'post')
	},
}
