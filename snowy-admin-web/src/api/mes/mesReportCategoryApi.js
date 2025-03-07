import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/reportcategory/` + url, ...arg)

/**
 * 报表分类Api接口管理器
 *
 * @author yong
 * @date  2025/03/06 22:09
 **/
export default {
	// 获取报表分类分页
	mesReportCategoryPage(data) {
		return request('page', data, 'get')
	},
	// 提交报表分类表单 edit为true时为编辑，默认为新增
	mesReportCategorySubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除报表分类
	mesReportCategoryDelete(data) {
		return request('delete', data)
	},
	// 获取报表分类详情
	mesReportCategoryDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取报表分类树
	mesReportCategoryTree(data) {
		return request('tree', data, 'get')
	}
}
