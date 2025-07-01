import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/humanresourceattendancerecord/` + url, ...arg)

/**
 * 人事管理-考勤记录表Api接口管理器
 *
 * @author zhangp
 * @date  2025/06/05 08:51
 **/
export default {
	// 获取人事管理-考勤记录表分页
	humanresourceAttendanceRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交人事管理-考勤记录表表单 edit为true时为编辑，默认为新增
	humanresourceAttendanceRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除人事管理-考勤记录表
	humanresourceAttendanceRecordDelete(data) {
		return request('delete', data)
	},
	// 获取人事管理-考勤记录表详情
	humanresourceAttendanceRecordDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取人事管理-个人数据详情
	humanresourceAttendanceRecordLate(data) {
		return request('person', data, 'get')
	},
	// 获取人事管理-月度考勤数据详情
	humanresourceAttendanceRecordTestmonth(data) {
		return request('month', data, 'get')
	},
	// 获取人事管理-全部迟到数据详情
	humanresourceAttendanceRecordLateperson(data) {
		return request('late', data, 'get')
	},
	// 获取人事管理-单日考勤数据详情
	humanresourceAttendanceRecordTestday(data) {
		return request('day', data, 'get')
	},
	//考勤事件导出
	attendanceExport(data) {
		return request('export', data, 'get', {
			responseType: 'blob'
		})
	}
}
