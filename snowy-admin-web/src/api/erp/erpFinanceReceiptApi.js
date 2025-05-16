import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpfinancereceipt/` + url, ...arg)

/**
 * ERP财务应收账款表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:28
 **/
export default {
	// 获取ERP财务应收账款表分页
	erpFinanceReceiptPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP财务应收账款表表单 edit为true时为编辑，默认为新增
	erpFinanceReceiptSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP财务应收账款表
	erpFinanceReceiptDelete(data) {
		return request('delete', data)
	},
	// 获取ERP财务应收账款表详情
	erpFinanceReceiptDetail(data) {
		return request('detail', data, 'get')
	},
	//对账
	erpFinanceReceiptCheck(data){
		return request('check', data, 'post')
	}
}
