import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentinspectiontask/` + url, ...arg)

/**
 * 点巡检任务Api接口管理器
 *
 * @author wsx
 * @date  2024/12/30 13:59
 **/
export default {
	// 获取点巡检任务分页
	bizEquipmentInspectionTaskPage(data) {
		return request('page', data, 'get')
	},
	// 提交点巡检任务表单 edit为true时为编辑，默认为新增
	bizEquipmentInspectionTaskSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除点巡检任务
	bizEquipmentInspectionTaskDelete(data) {
		return request('delete', data)
	},
	// 获取点巡检任务详情
	bizEquipmentInspectionTaskDetail(data) {
		return request('detail', data, 'get')
	},
	// 更新任务状态
	bizEquipmentInspectionTaskUpdateStatus(data) {
		return request('updateStatus', data)
	}
}
