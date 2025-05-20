import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qualitymanagmentinspectionaction/` + url, ...arg)

/**
 * 质检任务清单Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/15 11:13
 **/
export default {
	// 获取质检任务清单分页
	qualityManagmentInspectionActionPage(data) {
		return request('page', data, 'get')
	},
	// 提交质检任务清单表单 edit为true时为编辑，默认为新增
	qualityManagmentInspectionActionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质检任务清单
	qualityManagmentInspectionActionDelete(data) {
		return request('delete', data)
	},
	// 获取质检任务清单详情
	qualityManagmentInspectionActionDetail(data) {
		return request('detail', data, 'get')
	},
	//生成质检任务清单与明细
	qulityManagmentInspectionActionGenerateTask(data) {
		return request('generate', data, 'post')
	},
	qualityManagmentInspectionActionExport(data){
		return request('export', data, 'post', {
			responseType: 'blob'
		})
	}
}
