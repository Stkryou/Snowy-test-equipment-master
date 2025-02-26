import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/deliveryplan/` + url, ...arg)

/**
 * 交货计划Api接口管理器
 *
 * @author yjy
 * @date  2025/02/26 11:10
 **/
export default {
	// 获取交货计划分页
	bizDeliveryPlanPage(data) {
		return request('page', data, 'get')
	},
	// 提交交货计划表单 edit为true时为编辑，默认为新增
	bizDeliveryPlanSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除交货计划
	bizDeliveryPlanDelete(data) {
		return request('delete', data)
	},
	// 获取交货计划详情
	bizDeliveryPlanDetail(data) {
		return request('detail', data, 'get')
	}
}
