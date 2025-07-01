import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentsensorinfo/` + url, ...arg)

/**
 * 设备管理-传感器Api接口管理器
 *
 * @author zhangp
 * @date  2025/06/24 09:22
 **/
export default {
	// 获取设备管理-传感器分页
	bizEquipmentSensorInfoPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备管理-传感器表单 edit为true时为编辑，默认为新增
	bizEquipmentSensorInfoSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备管理-传感器
	bizEquipmentSensorInfoDelete(data) {
		return request('delete', data)
	},
	// 获取设备管理-传感器详情
	bizEquipmentSensorInfoDetail(data) {
		return request('detail', data, 'get')
	}
}
