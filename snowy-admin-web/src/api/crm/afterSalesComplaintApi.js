import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/aftersalescomplaint/` + url, ...arg)

/**
 * 客户投诉Api接口管理器
 *
 * @author yong
 * @date  2025/07/24 15:15
 **/
export default {
	// 获取客户投诉分页
	afterSalesComplaintPage(data) {
		return request('page', data, 'get')
	},
	// 提交客户投诉表单 edit为true时为编辑，默认为新增
	afterSalesComplaintSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除客户投诉
	afterSalesComplaintDelete(data) {
		return request('delete', data)
	},
	// 获取客户投诉详情
	afterSalesComplaintDetail(data) {
		return request('detail', data, 'get')
	}
}
