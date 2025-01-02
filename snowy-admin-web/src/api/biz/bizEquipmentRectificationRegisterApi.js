import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentrectificationregister/` + url, ...arg)

/**
 * 整改登记Api接口管理器
 *
 * @author wsx
 * @date  2024/12/31 16:07
 **/
export default {
	// 获取整改登记分页
	bizEquipmentRectificationRegisterPage(data) {
		return request('page', data, 'get')
	},
	// 提交整改登记表单 edit为true时为编辑，默认为新增
	bizEquipmentRectificationRegisterSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除整改登记
	bizEquipmentRectificationRegisterDelete(data) {
		return request('delete', data)
	},
	// 获取整改登记详情
	bizEquipmentRectificationRegisterDetail(data) {
		return request('detail', data, 'get')
	}
}
