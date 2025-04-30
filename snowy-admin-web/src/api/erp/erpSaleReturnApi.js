import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpsalereturn/` + url, ...arg)

/**
 * ERP销售退货表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:48
 **/
export default {
	// 获取ERP销售退货表分页
	erpSaleReturnPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP销售退货表表单 edit为true时为编辑，默认为新增
	erpSaleReturnSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP销售退货表
	erpSaleReturnDelete(data) {
		return request('delete', data)
	},
	// 获取ERP销售退货表详情
	erpSaleReturnDetail(data) {
		return request('detail', data, 'get')
	}
}
