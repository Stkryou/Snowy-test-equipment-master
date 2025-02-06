import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/filecategory/` + url, ...arg)

/**
 * 文件分类 Api接口管理器
 *
 * @author wsx
 * @date  2025/01/23 09:36
 **/
export default {
	// 获取文件分类 分页
	bizFileCategoryPage(data) {
		return request('page', data, 'get')
	},
	// 提交文件分类 表单 edit为true时为编辑，默认为新增
	bizFileCategorySubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除文件分类 
	bizFileCategoryDelete(data) {
		return request('delete', data)
	},
	// 获取文件分类 详情
	bizFileCategoryDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取文件分类树
	bizFileCategoryTree(data) {
		return request('tree', data, 'get')
	}
}
