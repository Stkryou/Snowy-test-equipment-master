import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/glglinspectionrstandard/` + url, ...arg)

/**
 * 质量管理-检测报告Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/29 15:35
 **/
export default {
	// 获取质量管理-检测报告分页
	glglInspectionstandardReportPage(data) {
		return request('page', data, 'get')
	},
	// 提交质量管理-检测报告表单 edit为true时为编辑，默认为新增
	glglInspectionstandardReportSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质量管理-检测报告
	glglInspectionstandardReportDelete(data) {
		return request('delete', data)
	},
	// 获取质量管理-检测报告详情
	glglInspectionstandardReportDetail(data) {
		return request('detail', data, 'get')
	}
}
