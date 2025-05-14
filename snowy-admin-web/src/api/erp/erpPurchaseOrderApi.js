import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erppurchaseorder/` + url, ...arg)

/**
 * ERP采购订单表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:42
 **/
export default {
	// 获取ERP采购订单表分页
	erpPurchaseOrderPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP采购订单表表单 edit为true时为编辑，默认为新增
	erpPurchaseOrderSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP采购订单表
	erpPurchaseOrderDelete(data) {
		return request('delete', data)
	},
	// 获取ERP采购订单表详情
	erpPurchaseOrderDetail(data) {
		return request('detail', data, 'get')
	},
	//采购订单确认
	erpPurchaseOrderConform(data){
		return request('conform', data, 'post')
	}
}
