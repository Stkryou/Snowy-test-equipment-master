import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qualitymanagmentinspectionproductorder/` + url, ...arg)

/**
 * 质检产品工单Api接口管理器
 *
 * @author zhangp
 * @date  2025/03/26 14:35
 **/
export default {
	// 获取质检产品工单分页
	qualityManagmentInspectionProductOrderPage(data) {
		return request('page', data, 'get')
	},
	// 提交质检产品工单表单 edit为true时为编辑，默认为新增
	qualityManagmentInspectionProductOrderSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质检产品工单
	qualityManagmentInspectionProductOrderDelete(data) {
		return request('delete', data)
	},
	// 获取质检产品工单详情
	qualityManagmentInspectionProductOrderDetail(data) {
		return request('detail', data, 'get')
	},
	//模板定义解析_质检定义_模版
	qualityManagementInspectionDefModelParse(data) {
		return request('parse', data, 'post')
	},
	//下载导入模版
	getQmsModTemplate(data) {
		return request('getQmsModTemplate', data, 'get', { responseType: 'blob' })
	}
}
