import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qualitymanagementinspectiondefmodeldgsdf/` + url, ...arg)

/**
 * 质量管理-顶古山淀粉检验报告Api接口管理器
 *
 * @author zhangp
 * @date  2025/06/03 15:29
 **/
export default {
	// 获取质量管理-顶古山淀粉检验报告分页
	qualityManagementInspectionDefModelDgsdfPage(data) {
		return request('page', data, 'get')
	},
	// 提交质量管理-顶古山淀粉检验报告表单 edit为true时为编辑，默认为新增
	qualityManagementInspectionDefModelDgsdfSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质量管理-顶古山淀粉检验报告
	qualityManagementInspectionDefModelDgsdfDelete(data) {
		return request('delete', data)
	},
	// 获取质量管理-顶古山淀粉检验报告详情
	qualityManagementInspectionDefModelDgsdfDetail(data) {
		return request('detail', data, 'get')
	},
	//打印
	qualityManagementInspectionDefModelDgsdfPrint(data){
		return request('exportpdf', data, 'get', {
			responseType:'blob'
		})
	}
}
