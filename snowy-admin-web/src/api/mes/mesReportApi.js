import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/report/` + url, ...arg)

/**
 * 报表Api接口管理器
 *
 * @author qf
 * @date  2025/03/06 21:53
 **/
export default {
	// 获取报表分页
	bizReportPage(data) {
		return request('page', data, 'get')
	},
	// 提交报表表单 edit为true时为编辑，默认为新增
	bizReportSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除报表
	bizReportDelete(data) {
		return request('delete', data)
	},
	// 获取报表详情
	bizReportDetail(data) {
		return request('detail', data, 'get')
	},
	bizReportUpdateContent(data) {
		return request('updateContent', data)
	}
}
