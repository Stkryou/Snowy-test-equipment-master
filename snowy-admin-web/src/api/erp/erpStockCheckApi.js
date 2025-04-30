import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpstockcheck/` + url, ...arg)

/**
 * ERP库存盘点表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:49
 **/
export default {
	// 获取ERP库存盘点表分页
	erpStockCheckPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP库存盘点表表单 edit为true时为编辑，默认为新增
	erpStockCheckSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP库存盘点表
	erpStockCheckDelete(data) {
		return request('delete', data)
	},
	// 获取ERP库存盘点表详情
	erpStockCheckDetail(data) {
		return request('detail', data, 'get')
	}
}
