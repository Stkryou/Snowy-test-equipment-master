import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/pchplan/` + url, ...arg)

/**
 * 采购申请Api接口管理器
 *
 * @author yong
 * @date  2025/02/25 14:47
 **/
export default {
	// 获取采购申请分页
	pchPlanPage(data) {
		return request('page', data, 'get')
	},
	// 提交采购申请表单 edit为true时为编辑，默认为新增
	pchPlanSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除采购申请
	pchPlanDelete(data) {
		return request('delete', data)
	},
	// 获取采购申请详情
	pchPlanDetail(data) {
		return request('detail', data, 'get')
	}
}
