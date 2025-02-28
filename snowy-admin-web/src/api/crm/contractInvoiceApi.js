import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/contractinvoice/` + url, ...arg)

/**
 * 合同发票Api接口管理器
 *
 * @author wsx
 * @date  2025/02/26 17:32
 **/
export default {
	// 获取合同发票分页
	contractInvoicePage(data) {
		return request('page', data, 'get')
	},
	// 提交合同发票表单 edit为true时为编辑，默认为新增
	contractInvoiceSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除合同发票
	contractInvoiceDelete(data) {
		return request('delete', data)
	},
	// 获取合同发票详情
	contractInvoiceDetail(data) {
		return request('detail', data, 'get')
	}
}
