import { baseRequest } from '@/utils/request'
import materialInfoApi from './materialInfoApi'

const request = (url, ...arg) => baseRequest(`/biz/materialcategory/` + url, ...arg)

/**
 * 物料类型Api接口管理器
 *
 * @author yong
 * @date  2025/01/02 11:09
 **/
export default {
	// 获取物料类型分页
	materialCategoryPage(data) {
		return request('page', data, 'get')
	},
	// 提交物料类型表单 edit为true时为编辑，默认为新增
	materialCategorySubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除物料类型
	materialCategoryDelete(data) {
		return request('delete', data)
	},
	// 获取物料类型详情
	materialCategoryDetail(data) {
		return request('detail', data, 'get')
	},
	materialCategoryTree(data){
		return request('tree', data, 'get')
	}
}
