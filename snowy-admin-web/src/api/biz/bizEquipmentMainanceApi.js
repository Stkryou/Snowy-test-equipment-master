import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentmaintenance/` + url, ...arg)

/**
 * 设备保养Api接口管理器
 *
 * @author wsx
 * @date  2025/01/08 18:18
 **/
export default {
	// 获取设备保养分页
	bizEquipmentMaintenanceContentsPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备保养表单 edit为true时为编辑，默认为新增
	bizEquipmentMaintenanceContentsSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备保养
	bizEquipmentMaintenanceContentsDelete(data) {
		return request('delete', data)
	},
	// 获取设备保养详情
	bizEquipmentMaintenanceContentsDetail(data) {
		return request('detail', data, 'get')
	}
}
