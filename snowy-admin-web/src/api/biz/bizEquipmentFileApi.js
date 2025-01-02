import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentfile/` + url, ...arg)

/**
 * 设备文件Api接口管理器
 *
 * @author wsx
 * @date  2025/01/02 17:40
 **/
export default {
	// 获取设备文件分页
	bizEquipmentFilePage(data) {
		return request('page', data, 'get')
	},
	// 提交设备文件表单 edit为true时为编辑，默认为新增
	bizEquipmentFileSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备文件
	bizEquipmentFileDelete(data) {
		return request('delete', data)
	},
	// 获取设备文件详情
	bizEquipmentFileDetail(data) {
		return request('detail', data, 'get')
	}
}
