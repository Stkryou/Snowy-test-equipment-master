import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/stockremain/` + url, ...arg)

/**
 * 库存表Api接口管理器
 *
 * @author yong
 * @date  2025/02/22 20:48
 **/
export default {
	// 获取库存表分页
	stockRemainPage(data) {
		return request('page', data, 'get')
	},
	// 提交库存表表单 edit为true时为编辑，默认为新增
	stockRemainSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除库存表
	stockRemainDelete(data) {
		return request('delete', data)
	},
	// 获取库存表详情
	stockRemainDetail(data) {
		return request('detail', data, 'get')
	}
}
