import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/smaterial/` + url, ...arg)

/**
 * 物料档案Api接口管理器
 *
 * @author qf
 * @date  2025/02/21 16:24
 **/
export default {
	// 获取物料档案分页
	wmsMaterialPage(data) {
		return request('page', data, 'get')
	},
	// 提交物料档案表单 edit为true时为编辑，默认为新增
	wmsMaterialSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除物料档案
	wmsMaterialDelete(data) {
		return request('delete', data)
	},
	// 获取物料档案详情
	wmsMaterialDetail(data) {
		return request('detail', data, 'get')
	}
}
