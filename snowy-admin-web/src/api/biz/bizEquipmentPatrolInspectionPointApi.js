import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentpatrolinspectionpoint/` + url, ...arg)

/**
 * 设备巡检点Api接口管理器
 *
 * @author wsx
 * @date  2024/12/30 13:59
 **/
export default {
	// 获取设备巡检点分页
	bizEquipmentPatrolInspectionPointPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备巡检点表单 edit为true时为编辑，默认为新增
	bizEquipmentPatrolInspectionPointSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备巡检点
	bizEquipmentPatrolInspectionPointDelete(data) {
		return request('delete', data)
	},
	// 获取设备巡检点详情
	bizEquipmentPatrolInspectionPointDetail(data) {
		return request('detail', data, 'get')
	}
}
