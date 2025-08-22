import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qmscommoniqcinspection/` + url, ...arg)

/**
 * qms-IQC检验Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/25 09:35
 **/
export default {
	// 获取qms-IQC检验分页
	qmsCommonIqcInspectionPage(data) {
		return request('page', data, 'get')
	},
	// 提交qms-IQC检验表单 edit为true时为编辑，默认为新增
	qmsCommonIqcInspectionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除qms-IQC检验
	qmsCommonIqcInspectionDelete(data) {
		return request('delete', data)
	},
	// 获取qms-IQC检验详情
	qmsCommonIqcInspectionDetail(data) {
		return request('detail', data, 'get')
	},
	getInspectionAndItem(data) {
		return request('getInspectionAndItem', data, 'get')
	}
}
