import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentparameter/` + url, ...arg)

/**
 * 设备参数Api接口管理器
 *
 * @author jiayi.y
 * @date  2024/12/26 17:32
 **/
export default {
	// 获取设备参数分页
	bizEquipmentParameterPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备参数表单 edit为true时为编辑，默认为新增
	bizEquipmentParameterSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备参数
	bizEquipmentParameterDelete(data) {
		return request('delete', data)
	},
	// 获取设备参数详情
	bizEquipmentParameterDetail(data) {
		return request('detail', data, 'get')
	}
}
