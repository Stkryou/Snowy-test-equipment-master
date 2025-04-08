import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/financecollection/` + url, ...arg)

/**
 * 采购应付款Api接口管理器
 *
 * @author wsx
 * @date  2025/04/07 21:24
 **/
export default {
	// 获取采购应付款分页
	bizFinanceCollectionPage(data) {
		return request('page', data, 'get')
	},
	// 提交采购应付款表单 edit为true时为编辑，默认为新增
	bizFinanceCollectionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除采购应付款
	bizFinanceCollectionDelete(data) {
		return request('delete', data)
	},
	// 获取采购应付款详情
	bizFinanceCollectionDetail(data) {
		return request('detail', data, 'get')
	}
}
