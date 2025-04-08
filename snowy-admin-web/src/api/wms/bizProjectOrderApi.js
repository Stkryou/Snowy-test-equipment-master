import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/projectorder/` + url, ...arg)

/**
 * 销售订单Api接口管理器
 *
 * @author wsx
 * @date  2025/04/07 19:27
 **/
export default {
	// 获取销售订单分页
	bizProjectOrderPage(data) {
		return request('page', data, 'get')
	},
	// 提交销售订单表单 edit为true时为编辑，默认为新增
	bizProjectOrderSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除销售订单
	bizProjectOrderDelete(data) {
		return request('delete', data)
	},
	// 获取销售订单详情
	bizProjectOrderDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取销售订单详情
	bizProjectOrderAudit(data) {
		return request('audit', data)
	}
}
