import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpcustom/` + url, ...arg)

/**
 * ERP客户表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:19
 **/
export default {
	// 获取ERP客户表分页
	erpCustomPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP客户表表单 edit为true时为编辑，默认为新增
	erpCustomSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP客户表
	erpCustomDelete(data) {
		return request('delete', data)
	},
	// 获取ERP客户表详情
	erpCustomDetail(data) {
		return request('detail', data, 'get')
	}
}
