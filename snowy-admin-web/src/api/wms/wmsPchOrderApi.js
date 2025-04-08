import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/wmspchorder/` + url, ...arg)

/**
 * 采购订单Api接口管理器
 *
 * @author yong
 * @date  2025/04/07 19:13
 **/
export default {
	// 获取采购订单分页
	wmsPchOrderPage(data) {
		return request('page', data, 'get')
	},
	// 提交采购订单表单 edit为true时为编辑，默认为新增
	wmsPchOrderSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除采购订单
	wmsPchOrderDelete(data) {
		return request('delete', data)
	},
	// 获取采购订单详情
	wmsPchOrderDetail(data) {
		return request('detail', data, 'get')
	}
}
