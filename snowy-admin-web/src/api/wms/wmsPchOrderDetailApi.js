import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/wmspchorderdetail/` + url, ...arg)

/**
 * 采购订单明细Api接口管理器
 *
 * @author yong
 * @date  2025/04/07 19:13
 **/
export default {
	// 获取采购订单明细分页
	wmsPchOrderDetailPage(data) {
		return request('page', data, 'get')
	},
	// 提交采购订单明细表单 edit为true时为编辑，默认为新增
	wmsPchOrderDetailSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除采购订单明细
	wmsPchOrderDetailDelete(data) {
		return request('delete', data)
	},
	// 获取采购订单明细详情
	wmsPchOrderDetailDetail(data) {
		return request('detail', data, 'get')
	},
	// 通过订单id获取明细
	wmsPchOrderDetailByPchOrderId(data) {
		return request('getDetailByOrderId', data, 'get')	
	}
}
