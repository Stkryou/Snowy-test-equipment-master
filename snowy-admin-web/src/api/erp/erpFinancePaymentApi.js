import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpfinancepayment/` + url, ...arg)

/**
 * ERP财务应付账款表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:23
 **/
export default {
	// 获取ERP财务应付账款表分页
	erpFinancePaymentPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP财务应付账款表表单 edit为true时为编辑，默认为新增
	erpFinancePaymentSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP财务应付账款表
	erpFinancePaymentDelete(data) {
		return request('delete', data)
	},
	// 获取ERP财务应付账款表详情
	erpFinancePaymentDetail(data) {
		return request('detail', data, 'get')
	},
	//应付账单对账
	erpFinancePaymentCheck(data){
		return request('check', data, 'post')
	}
}
