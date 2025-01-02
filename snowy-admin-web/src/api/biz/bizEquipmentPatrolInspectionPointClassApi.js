import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentpatrolinspectionpointclass/` + url, ...arg)

/**
 * 班组管理Api接口管理器
 *
 * @author wsx
 * @date  2024/12/30 17:57
 **/
export default {
	// 获取班组管理分页
	bizEquipmentPatrolInspectionPointClassPage(data) {
		return request('page', data, 'get')
	},
	// 提交班组管理表单 edit为true时为编辑，默认为新增
	bizEquipmentPatrolInspectionPointClassSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除班组管理
	bizEquipmentPatrolInspectionPointClassDelete(data) {
		return request('delete', data)
	},
	// 获取班组管理详情
	bizEquipmentPatrolInspectionPointClassDetail(data) {
		return request('detail', data, 'get')
	}
}
