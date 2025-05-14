import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/flowquotationform/` + url, ...arg)

/**
 * 工作流-ERP管理-报价单审批流程Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/12 16:54
 **/
export default {
	// 获取工作流-ERP管理-报价单审批流程分页
	flowQuotationformPage(data) {
		return request('page', data, 'get')
	},
	// 提交工作流-ERP管理-报价单审批流程表单 edit为true时为编辑，默认为新增
	flowQuotationformSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工作流-ERP管理-报价单审批流程
	flowQuotationformDelete(data) {
		return request('delete', data)
	},
	// 获取工作流-ERP管理-报价单审批流程详情
	flowQuotationformDetail(data) {
		return request('detail', data, 'get')
	}
}
