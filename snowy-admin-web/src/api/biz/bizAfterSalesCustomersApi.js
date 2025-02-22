import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/aftersalescustomers/` + url, ...arg)

/**
 * 售后管理-客户信息Api接口管理器
 *
 * @author yjy
 * @date  2025/02/20 18:36
 **/
export default {
	// 获取售后管理-客户信息分页
	bizAfterSalesCustomersPage(data) {
		return request('page', data, 'get')
	},
	// 提交售后管理-客户信息表单 edit为true时为编辑，默认为新增
	bizAfterSalesCustomersSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除售后管理-客户信息
	bizAfterSalesCustomersDelete(data) {
		return request('delete', data)
	},
	// 获取售后管理-客户信息详情
	bizAfterSalesCustomersDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取客户列表
	bizAfterSalesCustomersList(data){
		return request('list', data, 'get')
	}
}
