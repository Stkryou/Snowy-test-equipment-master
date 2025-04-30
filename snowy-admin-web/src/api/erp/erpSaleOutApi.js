import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpsaleout/` + url, ...arg)

/**
 * ERP销售出库表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:47
 **/
export default {
	// 获取ERP销售出库表分页
	erpSaleOutPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP销售出库表表单 edit为true时为编辑，默认为新增
	erpSaleOutSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP销售出库表
	erpSaleOutDelete(data) {
		return request('delete', data)
	},
	// 获取ERP销售出库表详情
	erpSaleOutDetail(data) {
		return request('detail', data, 'get')
	}
}
