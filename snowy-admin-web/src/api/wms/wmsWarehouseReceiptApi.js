import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/warehousereceipt/` + url, ...arg)
const detailRequest = (url, ...arg) => baseRequest(`/wms/warehousereceiptdetail/` + url, ...arg)

/**
 * 仓库管理-入库单Api接口管理器
 *
 * @author qf
 * @date  2025/02/22 09:33
 **/
export default {
	// 获取仓库管理-入库单分页
	wmsWarehouseReceiptPage(data) {
		return request('page', data, 'get')
	},
	// 提交仓库管理-入库单表单 edit为true时为编辑，默认为新增
	wmsWarehouseReceiptSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除仓库管理-入库单
	wmsWarehouseReceiptDelete(data) {
		return request('delete', data)
	},
	// 获取仓库管理-入库单详情
	wmsWarehouseReceiptDetail(data) {
		return request('detail', data, 'get')
	},
	// 通过入库单id获取入库单明细表详情
	wmsWarehouseReceiptGetListByBillIdl(data) {
		return detailRequest('getListByBillId', data, 'get')
	},
	// 入库单审核
	wmsWarehouseReceiptAudit(data) {
		return request('audit', data, 'get')
	}
	//
}
