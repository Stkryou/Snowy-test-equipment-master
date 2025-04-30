import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpfinancepaymentvoucher/` + url, ...arg)

/**
 * ERP财务付款单Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:25
 **/
export default {
	// 获取ERP财务付款单分页
	erpFinancePaymentVoucherPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP财务付款单表单 edit为true时为编辑，默认为新增
	erpFinancePaymentVoucherSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP财务付款单
	erpFinancePaymentVoucherDelete(data) {
		return request('delete', data)
	},
	// 获取ERP财务付款单详情
	erpFinancePaymentVoucherDetail(data) {
		return request('detail', data, 'get')
	}
}
