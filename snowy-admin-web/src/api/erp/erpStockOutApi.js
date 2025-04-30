import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpstockout/` + url, ...arg)

/**
 * ERP其他出库单表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:52
 **/
export default {
	// 获取ERP其他出库单表分页
	erpStockOutPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP其他出库单表表单 edit为true时为编辑，默认为新增
	erpStockOutSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP其他出库单表
	erpStockOutDelete(data) {
		return request('delete', data)
	},
	// 获取ERP其他出库单表详情
	erpStockOutDetail(data) {
		return request('detail', data, 'get')
	}
}
