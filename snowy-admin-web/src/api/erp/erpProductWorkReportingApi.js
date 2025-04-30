import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpproductworkreporting/` + url, ...arg)

/**
 * ERP生产管理生产报工表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:39
 **/
export default {
	// 获取ERP生产管理生产报工表分页
	erpProductWorkReportingPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP生产管理生产报工表表单 edit为true时为编辑，默认为新增
	erpProductWorkReportingSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP生产管理生产报工表
	erpProductWorkReportingDelete(data) {
		return request('delete', data)
	},
	// 获取ERP生产管理生产报工表详情
	erpProductWorkReportingDetail(data) {
		return request('detail', data, 'get')
	}
}
