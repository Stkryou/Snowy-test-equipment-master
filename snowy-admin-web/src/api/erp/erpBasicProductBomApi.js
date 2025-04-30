import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpbasicproductbom/` + url, ...arg)

/**
 * ERP基础数据产品BOM表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:16
 **/
export default {
	// 获取ERP基础数据产品BOM表分页
	erpBasicProductBomPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP基础数据产品BOM表表单 edit为true时为编辑，默认为新增
	erpBasicProductBomSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP基础数据产品BOM表
	erpBasicProductBomDelete(data) {
		return request('delete', data)
	},
	// 获取ERP基础数据产品BOM表详情
	erpBasicProductBomDetail(data) {
		return request('detail', data, 'get')
	}
}
