import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentstaff/` + url, ...arg)

/**
 * 设备人员信息Api接口管理器
 *
 * @author jiayi.y
 * @date  2024/12/26 17:33
 **/
export default {
	// 获取设备人员信息分页
	bizEquipmentStaffPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备人员信息表单 edit为true时为编辑，默认为新增
	bizEquipmentStaffSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备人员信息
	bizEquipmentStaffDelete(data) {
		return request('delete', data)
	},
	// 获取设备人员信息详情
	bizEquipmentStaffDetail(data) {
		return request('detail', data, 'get')
	}
}
