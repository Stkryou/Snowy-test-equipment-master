import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/srm/supplier/` + url, ...arg)

/**
 * 供应商信息Api接口管理器
 *
 * @author qf
 * @date  2025/02/23 11:40
 **/
export default {
	// 获取供应商信息分页
	srmSupplierPage(data) {
		return request('page', data, 'get')
	},
	// 提交供应商信息表单 edit为true时为编辑，默认为新增
	srmSupplierSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除供应商信息
	srmSupplierDelete(data) {
		return request('delete', data)
	},
	// 获取供应商信息详情
	srmSupplierDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取供应商信息列表
	srmSupplierList(data) {
		return request('list', data, 'get')
	}
}
