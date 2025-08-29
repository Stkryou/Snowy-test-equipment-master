import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/oaattendance/` + url, ...arg)

/**
 * 考勤记录Api接口管理器
 *
 * @author qf
 * @date  2025/08/28 14:06
 **/
export default {
	// 获取考勤记录分页
	bizOaAttendanceRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交考勤记录表单 edit为true时为编辑，默认为新增
	bizOaAttendanceRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除考勤记录
	bizOaAttendanceRecordDelete(data) {
		return request('delete', data)
	},
	// 获取考勤记录详情
	bizOaAttendanceRecordDetail(data) {
		return request('detail', data, 'get')
	}
}
