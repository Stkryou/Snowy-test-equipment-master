import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentspotinspectiontask/` + url, ...arg)

/**
 * 点检任务Api接口管理器
 *
 * @author anran
 * @date  2025/08/30 15:02
 **/
export default {
	// 获取点检任务分页
	equipmentSpotInspectionTaskPage(data) {
		return request('page', data, 'get')
	},
	// 提交点检任务表单 edit为true时为编辑，默认为新增
	equipmentSpotInspectionTaskSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除点检任务
	equipmentSpotInspectionTaskDelete(data) {
		return request('delete', data)
	},
	// 获取点检任务详情
	equipmentSpotInspectionTaskDetail(data) {
		return request('detail', data, 'get')
	},
	// 更新点检任务详情
	equipmentSpotInspectionTaskupdateStatus(data) {
		return request('updateStatus', data, 'get')
	}
}
