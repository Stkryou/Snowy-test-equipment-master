import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/glglinspectionreport/` + url, ...arg)

/**
 * 质量管理-顶古山检验报告Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/29 15:02
 **/
export default {
	// 获取质量管理-顶古山检验报告分页
	qmsGlglInspectionReportPage(data) {
		return request('page', data, 'get')
	},
	// 提交质量管理-顶古山检验报告表单 edit为true时为编辑，默认为新增
	qmsGlglInspectionReportSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质量管理-顶古山检验报告
	qmsGlglInspectionReportDelete(data) {
		return request('delete', data)
	},
	// 获取质量管理-顶古山检验报告详情
	qmsGlglInspectionReportDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取质量管理-顶古山检验报告打印
	qmsGlglInspectionReportExportPdf(data) {
		return request('exportpdf', data, 'get', {
			responseType: 'blob'
		})
	},
}
