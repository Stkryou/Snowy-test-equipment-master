import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qualitymanagmentinspectionproductorder/` + url, ...arg)
/**
 * 质量管理_质检定义_模版Api接口管理器
 *
 * @author liyp
 * @date  2025/03/24 15:43
 **/
export default {
	// 获取质量管理_质检定义_模版分页
	qualityManagementInspectionDefModelPage(data) {
		return request('page', data, 'get')
	},
	// 提交质量管理_质检定义_模版表单 edit为true时为编辑，默认为新增
	qualityManagementInspectionDefModelSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质量管理_质检定义_模版
	qualityManagementInspectionDefModelDelete(data) {
		return request('delete', data)
	},
	// 获取质量管理_质检定义_模版详情
	qualityManagementInspectionDefModelDetail(data) {
		return request('detail', data, 'get')
	},
	//模板定义解析_质检定义_模版
	qualityManagementInspectionDefModelParse(data) {
		return request('parse', data, 'post')
	},
	//下载导入模版
	getQmsModTemplate(data) {
		return request('getQmsModTemplate', data, 'get', { responseType: 'blob' })
	},
	//导出模版
	exportModel(data) {
		return request('exportModel', data, 'get', { responseType: 'blob' })
	}
}
