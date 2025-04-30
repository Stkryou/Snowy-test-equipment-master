import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erppurchaserequisition/` + url, ...arg)

/**
 * ERP采购申请表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:43
 **/
export default {
	// 获取ERP采购申请表分页
	erpPurchaseRequisitionPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP采购申请表表单 edit为true时为编辑，默认为新增
	erpPurchaseRequisitionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP采购申请表
	erpPurchaseRequisitionDelete(data) {
		return request('delete', data)
	},
	// 获取ERP采购申请表详情
	erpPurchaseRequisitionDetail(data) {
		return request('detail', data, 'get')
	}
}
