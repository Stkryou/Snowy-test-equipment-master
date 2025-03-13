import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/reportrecord/` + url, ...arg)

/**
 * 报表记录Api接口管理器
 *
 * @author yong
 * @date  2025/03/12 09:47
 **/
export default {
	// 获取报表记录分页
	bizReportRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交报表记录表单 edit为true时为编辑，默认为新增
	bizReportRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除报表记录
	bizReportRecordDelete(data) {
		return request('delete', data)
	},
	// 获取报表记录详情
	bizReportRecordDetail(data) {
		return request('detail', data, 'get')
	},
	// 根据日期获取报表记录详情
	bizReportGetRecordByDate(data) {
		return request('getRecordByDate', data, 'get')
	},
	// 根据日期获取报表记录详情
	bizReportGetRecordAddOrUpdate(data) {
		return request('addOrUpdate', data)
	}
}
