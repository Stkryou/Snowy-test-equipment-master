import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpsaleorder/` + url, ...arg)

/**
 * ERP销售订单表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:46
 **/
export default {
	// 获取ERP销售订单表分页
	erpSaleOrderPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP销售订单表表单 edit为true时为编辑，默认为新增
	erpSaleOrderSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP销售订单表
	erpSaleOrderDelete(data) {
		return request('delete', data)
	},
	// 获取ERP销售订单表详情
	erpSaleOrderDetail(data) {
		return request('detail', data, 'get')
	},
	//销售订单确认
	erpSaleOrderConform(data) {
		return request('conform', data, 'post')
	},
	//销售定单下推-生成计划
	erpSaleOrderPushDownPlan(data) {
		return request('pushDownSCJH', data, 'post')
	}
}
