import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qualitymanagmentinspectiontask/` + url, ...arg)

/**
 * 质量管理_任务执行_模块管理Api接口管理器
 *
 * @author zhangp
 * @date  2025/03/26 14:51
 **/
export default {
	// 获取质量管理_任务执行_模块管理分页
	bizQualityManagmentInspectionTaskPage(data) {
		return request('page', data, 'get')
	},
	// 提交质量管理_任务执行_模块管理表单 edit为true时为编辑，默认为新增
	bizQualityManagmentInspectionTaskSubmitForm(data) {
		return request('edit', data, 'post')
	},
	// 删除质量管理_任务执行_模块管理
	bizQualityManagmentInspectionTaskDelete(data) {
		return request('delete', data)
	},
	// 获取质量管理_任务执行_模块管理详情
	bizQualityManagmentInspectionTaskDetail(data) {
		return request('detail', data, 'get')
	},
	//批量生成任务
	// qualitymanagmentInspectionTaskGenerate(data) {
	// 	return request('generate', data, 'post')
	// }
	getAllProcessNames(data) {
		return request('allProcessName', data, 'get')
	}
}
