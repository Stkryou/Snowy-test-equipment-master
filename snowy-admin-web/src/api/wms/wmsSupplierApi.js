import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/wms/supplier/` + url, ...arg)

/**
 * 仓库管理-供应商Api接口管理器
 *
 * @author yong
 * @date  2025/02/21 14:04
 **/
export default {
	// 获取仓库管理-供应商分页
	wmsSupplierPage(data) {
		return request('page', data, 'get')
	},
	// 提交仓库管理-供应商表单 edit为true时为编辑，默认为新增
	wmsSupplierSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除仓库管理-供应商
	wmsSupplierDelete(data) {
		return request('delete', data)
	},
	// 获取仓库管理-供应商详情
	wmsSupplierDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取供应商列表
	wmsSupplierList(data) {
		return request('list', data, 'get')
	}
}
