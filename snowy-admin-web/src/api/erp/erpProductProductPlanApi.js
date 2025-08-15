import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpproductproductplan/` + url, ...arg)

/**
 * ERP生产管理成产计划表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:38
 **/
export default {
	// 获取ERP生产管理成产计划表分页
	erpProductProductPlanPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP生产管理成产计划表表单 edit为true时为编辑，默认为新增
	erpProductProductPlanSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP生产管理成产计划表
	erpProductProductPlanDelete(data) {
		return request('delete', data)
	},
	// 获取ERP生产管理成产计划表详情
	erpProductProductPlanDetail(data) {
		return request('detail', data, 'get')
	},
	// 生产计划执行
	actionProductPlan(data) {
		return request('action', data, 'post')
	},
	existProductOrder(data){
		return request('exist', data, 'get')
	},
	// 导入成品检验
	qualityManagementInspectionDefModelParse(data) {
		return request('parse', data, 'post', { responseType: 'blob' })
	},
	// 下载成品检验导入模版
	getQmsModTemplate(data) {
		return request('getErpInspectionTemplate', data, 'get', { responseType: 'blob' })
	},
}
