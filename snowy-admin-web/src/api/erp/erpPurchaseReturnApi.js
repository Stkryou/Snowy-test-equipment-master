import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erppurchasereturn/` + url, ...arg)

/**
 * ERP采购退货表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:45
 **/
export default {
	// 获取ERP采购退货表分页
	erpPurchaseReturnPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP采购退货表表单 edit为true时为编辑，默认为新增
	erpPurchaseReturnSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP采购退货表
	erpPurchaseReturnDelete(data) {
		return request('delete', data)
	},
	// 获取ERP采购退货表详情
	erpPurchaseReturnDetail(data) {
		return request('detail', data, 'get')
	}
}
