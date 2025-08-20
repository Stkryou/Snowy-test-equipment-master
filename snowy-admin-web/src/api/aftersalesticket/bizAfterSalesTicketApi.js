import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/aftersalesticket/aftersalesticket/` + url, ...arg)

/**
 * 售后管理-合同订单Api接口管理器
 *
 * @author anran
 * @date  2025/08/12 14:54
 **/
export default {
	// 获取售后管理-合同订单分页
	bizAfterSalesTicketPage(data) {
		return request('page', data, 'get')
	},
	// 提交售后管理-合同订单表单 edit为true时为编辑，默认为新增
	bizAfterSalesTicketSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除售后管理-合同订单
	bizAfterSalesTicketDelete(data) {
		return request('delete', data)
	},
	// 获取售后管理-合同订单详情
	bizAfterSalesTicketDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取售后管理-合同数据
	bizAfterSalesTicketData(data) {
		return request('queryContractByNumber', data, 'get')
	}
}
