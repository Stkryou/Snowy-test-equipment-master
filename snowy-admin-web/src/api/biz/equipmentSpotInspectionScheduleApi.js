import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentspotinspectionschedule/` + url, ...arg)

/**
 * 设备点检计划表Api接口管理器
 *
 * @author anran
 * @date  2025/08/30 13:53
 **/
export default {
	// 获取设备点检计划表分页
	equipmentSpotInspectionSchedulePage(data) {
		return request('page', data, 'get')
	},
	// 提交设备点检计划表表单 edit为true时为编辑，默认为新增
	equipmentSpotInspectionScheduleSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备点检计划表
	equipmentSpotInspectionScheduleDelete(data) {
		return request('delete', data)
	},
	// 获取设备点检计划表详情
	equipmentSpotInspectionScheduleDetail(data) {
		return request('detail', data, 'get')
	}
}
