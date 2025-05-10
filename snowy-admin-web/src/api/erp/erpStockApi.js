import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpstock/` + url, ...arg)

/**
 * ERP产品库存表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:49
 **/
export default {
	// 获取ERP产品库存表分页
	erpStockPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP产品库存表表单 edit为true时为编辑，默认为新增
	erpStockSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP产品库存表
	erpStockDelete(data) {
		return request('delete', data)
	},
	// 获取ERP产品库存表详情
	erpStockDetail(data) {
		return request('detail', data, 'get')
	},
	//获取ERP仓库列表
	erpStockList(){
		return request('list', '', 'get')
	}
}
