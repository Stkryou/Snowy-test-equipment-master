import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/pchplandetail/` + url, ...arg)

/**
 * 采购计划明细Api接口管理器
 *
 * @author yong
 * @date  2025/02/25 14:47
 **/
export default {
	// 获取采购计划明细分页
	pchPlanDetailPage(data) {
		return request('page', data, 'get')
	},
	// 提交采购计划明细表单 edit为true时为编辑，默认为新增
	pchPlanDetailSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除采购计划明细
	pchPlanDetailDelete(data) {
		return request('delete', data)
	},
	// 获取采购计划明细详情
	pchPlanDetailDetail(data) {
		return request('detail', data, 'get')
	}
}
