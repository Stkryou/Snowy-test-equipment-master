import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpfinancereconcilication/` + url, ...arg)

/**
 * ERP财务对账表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:30
 **/
export default {
	// 获取ERP财务对账表分页
	erpFinanceReconcilicationPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP财务对账表表单 edit为true时为编辑，默认为新增
	erpFinanceReconcilicationSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP财务对账表
	erpFinanceReconcilicationDelete(data) {
		return request('delete', data)
	},
	// 获取ERP财务对账表详情
	erpFinanceReconcilicationDetail(data) {
		return request('detail', data, 'get')
	}
}
