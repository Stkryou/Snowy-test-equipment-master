import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/systemmanagement/` + url, ...arg)

/**
 * 制度管理Api接口管理器
 *
 * @author anran
 * @date  2025/08/28 14:54
 **/
export default {
	// 获取制度管理分页
	bizSystemManagementPage(data) {
		return request('page', data, 'get')
	},
	// 提交制度管理表单 edit为true时为编辑，默认为新增
	bizSystemManagementSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除制度管理
	bizSystemManagementDelete(data) {
		return request('delete', data)
	},
	// 获取制度管理详情
	bizSystemManagementDetail(data) {
		return request('detail', data, 'get')
	},
	// 审批
	bizOfficialchangeStatus(data) {
		return request('changeStatus', data, 'post')
	},
}
