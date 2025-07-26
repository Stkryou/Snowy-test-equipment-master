import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/aftersalesreturnvisitrecord/` + url, ...arg)

/**
 * 售后管理-回访记录Api接口管理器
 *
 * @author wsx
 * @date  2025/07/24 16:35
 **/
export default {
	// 获取售后管理-回访记录分页
	bizAfterSalesReturnVisitRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交售后管理-回访记录表单 edit为true时为编辑，默认为新增
	bizAfterSalesReturnVisitRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除售后管理-回访记录
	bizAfterSalesReturnVisitRecordDelete(data) {
		return request('delete', data)
	},
	// 获取售后管理-回访记录详情
	bizAfterSalesReturnVisitRecordDetail(data) {
		return request('detail', data, 'get')
	}
}
