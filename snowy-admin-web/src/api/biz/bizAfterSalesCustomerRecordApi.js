import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/aftersalescustomerrecord/` + url, ...arg)

/**
 * 售后客户满意度调查表Api接口管理器
 *
 * @author wsx
 * @date  2025/07/25 15:08
 **/
export default {
	// 获取售后客户满意度调查表分页
	bizAfterSalesCustomerRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交售后客户满意度调查表表单 edit为true时为编辑，默认为新增
	bizAfterSalesCustomerRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除售后客户满意度调查表
	bizAfterSalesCustomerRecordDelete(data) {
		return request('delete', data)
	},
	// 获取售后客户满意度调查表详情
	bizAfterSalesCustomerRecordDetail(data) {
		return request('detail', data, 'get')
	}
}
