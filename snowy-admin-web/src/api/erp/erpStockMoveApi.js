import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpstockmove/` + url, ...arg)

/**
 * ERP库存调拨单表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:52
 **/
export default {
	// 获取ERP库存调拨单表分页
	erpStockMovePage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP库存调拨单表表单 edit为true时为编辑，默认为新增
	erpStockMoveSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP库存调拨单表
	erpStockMoveDelete(data) {
		return request('delete', data)
	},
	// 获取ERP库存调拨单表详情
	erpStockMoveDetail(data) {
		return request('detail', data, 'get')
	}
}
