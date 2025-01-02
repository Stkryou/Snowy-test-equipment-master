import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentclass/` + url, ...arg)

/**
 * 班组管理Api接口管理器
 *
 * @author wsx
 * @date  2024/12/30 18:02
 **/
export default {
	// 获取班组管理分页
	bizEquipmentClassPage(data) {
		return request('page', data, 'get')
	},
	// 提交班组管理表单 edit为true时为编辑，默认为新增
	bizEquipmentClassSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除班组管理
	bizEquipmentClassDelete(data) {
		return request('delete', data)
	},
	// 获取班组管理详情
	bizEquipmentClassDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取班组管理详情
	bizEquipmentClassList(data) {
		return request('list', data, 'get')
	}
}
