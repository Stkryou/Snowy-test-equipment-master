import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentinspectionschedule/` + url, ...arg)

/**
 * 设备计划表Api接口管理器
 *
 * @author wsx
 * @date  2024/12/31 10:02
 **/
export default {
	// 获取设备计划表分页
	bizEquipmentInspectionSchedulePage(data) {
		return request('page', data, 'get')
	},
	// 提交设备计划表表单 edit为true时为编辑，默认为新增
	bizEquipmentInspectionScheduleSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备计划表
	bizEquipmentInspectionScheduleDelete(data) {
		return request('delete', data)
	},
	// 获取设备计划表详情
	bizEquipmentInspectionScheduleDetail(data) {
		return request('detail', data, 'get')
	}
}
