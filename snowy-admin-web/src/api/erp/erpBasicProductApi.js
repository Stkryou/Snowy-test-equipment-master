import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpbasicproduct/` + url, ...arg)

/**
 * ERP基础数据产品表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:13
 **/
export default {
	// 获取ERP基础数据产品表分页
	erpBasicProductPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP基础数据产品表表单 edit为true时为编辑，默认为新增
	erpBasicProductSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP基础数据产品表
	erpBasicProductDelete(data) {
		return request('delete', data)
	},
	// 获取ERP基础数据产品表详情
	erpBasicProductDetail(data) {
		return request('detail', data, 'get')
	},
	//获取erp基础数据产品分类信息
	getProductCategories(data) {
		return request('getProductCategories', data, 'get')
	}
}
