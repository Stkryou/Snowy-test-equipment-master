import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/aftersalesreturnvisitplan/` + url, ...arg)

/**
 * 售后管理-回访计划Api接口管理器
 *
 * @author wsx
 * @date  2025/07/24 16:35
 **/
export default {
	// 获取售后管理-回访计划分页
	bizAfterSalesReturnVisitPlanPage(data) {
		return request('page', data, 'get')
	},
	// 提交售后管理-回访计划表单 edit为true时为编辑，默认为新增
	bizAfterSalesReturnVisitPlanSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除售后管理-回访计划
	bizAfterSalesReturnVisitPlanDelete(data) {
		return request('delete', data)
	},
	// 获取售后管理-回访计划详情
	bizAfterSalesReturnVisitPlanDetail(data) {
		return request('detail', data, 'get')
	},
	//回访计划列表
	bizAfterSalesReturnVisitPlanList(data) {
		return request('list', data, 'get')
	}
}
