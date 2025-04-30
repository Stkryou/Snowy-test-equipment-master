import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpfinanceinvoice/` + url, ...arg)

/**
 * ERP财务发票表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:21
 **/
export default {
	// 获取ERP财务发票表分页
	erpFinanceInvoicePage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP财务发票表表单 edit为true时为编辑，默认为新增
	erpFinanceInvoiceSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP财务发票表
	erpFinanceInvoiceDelete(data) {
		return request('delete', data)
	},
	// 获取ERP财务发票表详情
	erpFinanceInvoiceDetail(data) {
		return request('detail', data, 'get')
	}
}
