import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/workwearin/` + url, ...arg)

/**
 * 工装入库Api接口管理器
 *
 * @author anran
 * @date  2025/08/26 10:05
 **/
export default {
	// 获取工装入库分页
	workwearInPage(data) {
		return request('page', data, 'get')
	},
	// 提交工装入库表单 edit为true时为编辑，默认为新增
	workwearInSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工装入库
	workwearInDelete(data) {
		return request('delete', data)
	},
	// 获取工装入库详情
	workwearInDetail(data) {
		return request('detail', data, 'get')
	}
}
