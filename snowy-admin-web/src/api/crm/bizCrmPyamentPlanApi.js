import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/crmpyamentplan/` + url, ...arg)

/**
 * 收款计划Api接口管理器
 *
 * @author yjy
 * @date  2025/02/26 11:09
 **/
export default {
	// 获取收款计划分页
	bizCrmPyamentPlanPage(data) {
		return request('page', data, 'get')
	},
	// 提交收款计划表单 edit为true时为编辑，默认为新增
	bizCrmPyamentPlanSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除收款计划
	bizCrmPyamentPlanDelete(data) {
		return request('delete', data)
	},
	// 获取收款计划详情
	bizCrmPyamentPlanDetail(data) {
		return request('detail', data, 'get')
	}
}
