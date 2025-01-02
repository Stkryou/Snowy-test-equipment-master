import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentcategory/` + url, ...arg)

/**
 * 设备分类Api接口管理器
 *
 * @author jiayi.y
 * @date  2024/12/26 17:31
 **/
export default {
	// 获取设备分类分页
	bizEquipmentCategoryPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备分类表单 edit为true时为编辑，默认为新增
	bizEquipmentCategorySubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备分类
	bizEquipmentCategoryDelete(data) {
		return request('delete', data)
	},
	// 获取设备分类详情
	bizEquipmentCategoryDetail(data) {
		return request('detail', data, 'get')
	},
	//  获取设备分类列表
	bizEquipmentCategoryList(data) {
		return request('list', data, 'get')
	}
}
