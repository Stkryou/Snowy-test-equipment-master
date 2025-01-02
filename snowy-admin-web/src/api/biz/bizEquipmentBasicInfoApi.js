import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentbasicinfo/` + url, ...arg)

/**
 * 设备信息Api接口管理器
 *
 * @author jiayi.y
 * @date  2024/12/26 17:31
 **/
export default {
	// 获取设备信息分页
	bizEquipmentBasicInfoPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备信息表单 edit为true时为编辑，默认为新增
	bizEquipmentBasicInfoSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备信息
	bizEquipmentBasicInfoDelete(data) {
		return request('delete', data)
	},
	// 获取设备信息详情
	bizEquipmentBasicInfoDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取设备信息列表
	bizEquipmentBasicInfList(data) {
		return request('list', data, 'get')
	}
}
