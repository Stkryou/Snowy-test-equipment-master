import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpsupplier/` + url, ...arg)

/**
 * EPR供应商管理表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:53
 **/
export default {
	// 获取EPR供应商管理表分页
	erpSupplierPage(data) {
		return request('page', data, 'get')
	},
	// 提交EPR供应商管理表表单 edit为true时为编辑，默认为新增
	erpSupplierSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除EPR供应商管理表
	erpSupplierDelete(data) {
		return request('delete', data)
	},
	// 获取EPR供应商管理表详情
	erpSupplierDetail(data) {
		return request('detail', data, 'get')
	}
}
