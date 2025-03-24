import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentbasicinfo/` + url, ...arg)

/**
 *设备信息Api接口管理器
 *
 * @author wsx
 * @date  2025/02/26 09:43
 **/
export default {
	// 获取设备信息分页
	equipmentPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备信息表单 edit为true时为编辑，默认为新增
	equipmentSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备信息
	equipmentDelete(data) {
		return request('delete', data)
	},
	// 获取设备信息详情
	equipmentDetail(data) {
		return request('detail', data, 'get')
	}
}
