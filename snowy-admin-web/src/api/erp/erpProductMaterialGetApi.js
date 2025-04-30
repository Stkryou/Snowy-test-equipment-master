import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpproductmaterialget/` + url, ...arg)

/**
 * ERP生产管理生产领料表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/29 16:54
 **/
export default {
	// 获取ERP生产管理生产领料表分页
	erpProductMaterialGetPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP生产管理生产领料表表单 edit为true时为编辑，默认为新增
	erpProductMaterialGetSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP生产管理生产领料表
	erpProductMaterialGetDelete(data) {
		return request('delete', data)
	},
	// 获取ERP生产管理生产领料表详情
	erpProductMaterialGetDetail(data) {
		return request('detail', data, 'get')
	}
}
