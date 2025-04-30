import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpstockin/` + url, ...arg)

/**
 * ERP其他入库单表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:51
 **/
export default {
	// 获取ERP其他入库单表分页
	erpStockInPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP其他入库单表表单 edit为true时为编辑，默认为新增
	erpStockInSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP其他入库单表
	erpStockInDelete(data) {
		return request('delete', data)
	},
	// 获取ERP其他入库单表详情
	erpStockInDetail(data) {
		return request('detail', data, 'get')
	}
}
