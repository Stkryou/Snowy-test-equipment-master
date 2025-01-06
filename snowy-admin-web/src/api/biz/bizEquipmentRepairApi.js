import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentrepair/` + url, ...arg)

/**
 * 设备维修Api接口管理器
 *
 * @author wsx
 * @date  2025/01/03 15:44
 **/
export default {
	// 获取设备维修分页
	bizEquipmentRepairPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备维修表单 edit为true时为编辑，默认为新增
	bizEquipmentRepairSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备维修
	bizEquipmentRepairDelete(data) {
		return request('delete', data)
	},
	// 获取设备维修详情
	bizEquipmentRepairDetail(data) {
		return request('detail', data, 'get')
	}
}
