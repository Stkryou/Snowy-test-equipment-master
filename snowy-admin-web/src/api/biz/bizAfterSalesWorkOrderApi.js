import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/aftersalesworkorder/` + url, ...arg)

/**
 * 售后管理-工单Api接口管理器
 *
 * @author yjy
 * @date  2025/02/20 18:46
 **/
export default {
	// 获取售后管理-工单分页
	bizAfterSalesWorkOrderPage(data) {
		return request('page', data, 'get')
	},
	// 提交售后管理-工单表单 edit为true时为编辑，默认为新增
	bizAfterSalesWorkOrderSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除售后管理-工单
	bizAfterSalesWorkOrderDelete(data) {
		return request('delete', data)
	},
	// 获取售后管理-工单详情
	bizAfterSalesWorkOrderDetail(data) {
		return request('detail', data, 'get')
	}
}
