import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpproductmaterialreturn/` + url, ...arg)

/**
 * ERP生产管理生产退料表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:36
 **/
export default {
	// 获取ERP生产管理生产退料表分页
	erpProductMaterialReturnPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP生产管理生产退料表表单 edit为true时为编辑，默认为新增
	erpProductMaterialReturnSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP生产管理生产退料表
	erpProductMaterialReturnDelete(data) {
		return request('delete', data)
	},
	// 获取ERP生产管理生产退料表详情
	erpProductMaterialReturnDetail(data) {
		return request('detail', data, 'get')
	}
}
