import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentinspection/` + url, ...arg)

/**
 * 设备巡检点检管理Api接口管理器
 *
 * @author jiayi.yu
 * @date  2024/12/30 13:55
 **/
export default {
	// 获取设备巡检点检管理分页
	bizEquipmentInspectionPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备巡检点检管理表单 edit为true时为编辑，默认为新增
	bizEquipmentInspectionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备巡检点检管理
	bizEquipmentInspectionDelete(data) {
		return request('delete', data)
	},
	// 获取设备巡检点检管理详情
	bizEquipmentInspectionDetail(data) {
		return request('detail', data, 'get')
	}
}
