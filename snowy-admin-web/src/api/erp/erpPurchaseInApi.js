import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erppurchasein/` + url, ...arg)

/**
 * ERP采购入库表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:41
 **/
export default {
	// 获取ERP采购入库表分页
	erpPurchaseInPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP采购入库表表单 edit为true时为编辑，默认为新增
	erpPurchaseInSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP采购入库表
	erpPurchaseInDelete(data) {
		return request('delete', data)
	},
	// 获取ERP采购入库表详情
	erpPurchaseInDetail(data) {
		return request('detail', data, 'get')
	}
}
