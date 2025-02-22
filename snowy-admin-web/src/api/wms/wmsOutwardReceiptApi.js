import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/outwardreceipt/` + url, ...arg)
const detailRequest = (url, ...arg) => baseRequest(`/wms/outwardreceiptdetail/` + url, ...arg)

/**
 * 仓库管理-出库单Api接口管理器
 *
 * @author qf
 * @date  2025/02/22 09:35
 **/
export default {
	// 获取仓库管理-出库单分页
	wmsOutwardReceiptPage(data) {
		return request('page', data, 'get')
	},
	// 提交仓库管理-出库单表单 edit为true时为编辑，默认为新增
	wmsOutwardReceiptSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除仓库管理-出库单
	wmsOutwardReceiptDelete(data) {
		return request('delete', data)
	},
	// 获取仓库管理-出库单详情
	wmsOutwardReceiptDetail(data) {
		return request('detail', data, 'get')
	},
	// 根据出库单id获取出库单明细详情
	wmsOutwardReceiptGetListByBillIdl(data) {
		return detailRequest('getListByBillId', data, 'get')
	},
	// 出库单审核
	wmsOutwardReceiptAudit(data) {
		return request('audit', data, 'get')
	}
}
