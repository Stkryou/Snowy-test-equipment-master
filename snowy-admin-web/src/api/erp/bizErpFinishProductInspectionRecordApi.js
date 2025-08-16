import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpfinishproductinspectionrecord/` + url, ...arg)

/**
 * 成品检验记录Api接口管理器
 *
 * @author anran
 * @date  2025/08/15 15:40
 **/
export default {
	// 获取成品检验记录分页
	bizErpFinishProductInspectionRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交成品检验记录表单 edit为true时为编辑，默认为新增
	bizErpFinishProductInspectionRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除成品检验记录
	bizErpFinishProductInspectionRecordDelete(data) {
		return request('delete', data)
	},
	// 获取成品检验记录详情
	bizErpFinishProductInspectionRecordDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取成品检验记录详情
	getAllIdByProductOrderNumber(data) {
		return request('getAllIdByProductOrderNumber', data, 'get')
	},
	// 获取成品检验记录详情
	getAllIdByProduct(data) {
		return request('getAllIdByProduct', data, 'get')
	}
}
