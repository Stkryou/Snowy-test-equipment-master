import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/financepaying/` + url, ...arg)

/**
 * 采购应付款Api接口管理器
 *
 * @author yong
 * @date  2025/04/07 21:45
 **/
export default {
	// 获取采购应付款分页
	financePayingPage(data) {
		return request('page', data, 'get')
	},
	// 提交采购应付款表单 edit为true时为编辑，默认为新增
	financePayingSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除采购应付款
	financePayingDelete(data) {
		return request('delete', data)
	},
	// 获取采购应付款详情
	financePayingDetail(data) {
		return request('detail', data, 'get')
	}
}
