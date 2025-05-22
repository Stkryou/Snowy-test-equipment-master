import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpfinancequotation/` + url, ...arg)

/**
 * ERP财务报价单表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:26
 **/
export default {
	// 获取ERP财务报价单表分页
	erpFinanceQuotationPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP财务报价单表表单 edit为true时为编辑，默认为新增
	erpFinanceQuotationSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP财务报价单表
	erpFinanceQuotationDelete(data) {
		return request('delete', data)
	},
	// 获取ERP财务报价单表详情
	erpFinanceQuotationDetail(data) {
		return request('detail', data, 'get')
	},
	//获取ERP报价单列表
	erpFinanceQuotationList(){
		return request('list', '', 'get')
	},
	//流程下推-报价单生成销售订单
	erpFinanceQuotationPushDown(data){
		return request('pushDown', data, 'post')
	},
	//是否已经下推
	erpFinanceQuotationExistProDuctOrder(data){
		return request('existProductOrder', data, 'post')
	}
}
