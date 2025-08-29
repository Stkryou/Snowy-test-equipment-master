import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/oacompany/` + url, ...arg)

/**
 * 考勤记录配置Api接口管理器
 *
 * @author qf
 * @date  2025/08/28 14:06
 **/
export default {
	// 获取考勤记录配置分页
	bizattendancesettingPage(data) {
		return request('page', data, 'get')
	},
	// 提交考勤记录配置表单 edit为true时为编辑，默认为新增
	bizattendancesettingSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除考勤记录配置
	bizattendancesettingDelete(data) {
		return request('delete', data)
	},
	// 获取考勤记录配置详情
	bizattendancesettingDetail(data) {
		return request('detail', data, 'get')
	}
}
