import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/officesupplies/` + url, ...arg)

/**
 * 办公用品Api接口管理器
 *
 * @author wsx
 * @date  2025/01/24 14:50
 **/
export default {
	// 获取办公用品分页
	bizOfficeSuppliesPage(data) {
		return request('page', data, 'get')
	},
	// 提交办公用品表单 edit为true时为编辑，默认为新增
	bizOfficeSuppliesSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除办公用品
	bizOfficeSuppliesDelete(data) {
		return request('delete', data)
	},
	// 获取办公用品详情
	bizOfficeSuppliesDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取办公用品列表
	bizOfficeSuppliesList(data) {
		return request('list', data, 'get')
	}
}
