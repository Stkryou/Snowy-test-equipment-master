import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/aftersalesorder/` + url, ...arg)

/**
 * 售后管理-合同订单Api接口管理器
 *
 * @author yjy
 * @date  2025/02/20 18:37
 **/
export default {
	// 获取售后管理-合同订单分页
	bizAfterSalesOrderPage(data) {
		return request('page', data, 'get')
	},
	// 提交售后管理-合同订单表单 edit为true时为编辑，默认为新增
	bizAfterSalesOrderSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除售后管理-合同订单
	bizAfterSalesOrderDelete(data) {
		return request('delete', data)
	},
	// 获取售后管理-合同订单详情
	bizAfterSalesOrderDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取合同订单列表
	bizAfterSalesOrderList(data) {
		return request('list', data, 'get')
	}
}
