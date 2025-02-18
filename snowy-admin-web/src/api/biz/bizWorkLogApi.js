import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/worklog/` + url, ...arg)

/**
 * 工作日志Api接口管理器
 *
 * @author wsx
 * @date  2025/02/14 15:41
 **/
export default {
	// 获取工作日志分页
	bizWorkLogPage(data) {
		return request('page', data, 'get')
	},
	// 提交工作日志表单 edit为true时为编辑，默认为新增
	bizWorkLogSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工作日志
	bizWorkLogDelete(data) {
		return request('delete', data)
	},
	// 获取工作日志详情
	bizWorkLogDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取工作日志汇总
	bizWorkLogSummary(data){
		return request('getWorkLogSummary', data, 'get')
	}
}
