import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/plantask/` + url, ...arg)

/**
 * 计划任务Api接口管理器
 *
 * @author wsx
 * @date  2025/02/14 22:25
 **/
export default {
	// 获取计划任务分页
	bizPlanTaskPage(data) {
		return request('page', data, 'get')
	},
	// 提交计划任务表单 edit为true时为编辑，默认为新增
	bizPlanTaskSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除计划任务
	bizPlanTaskDelete(data) {
		return request('delete', data)
	},
	// 获取计划任务详情
	bizPlanTaskDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取计划任务汇总
	bizPlanTaskSummary(data) {
		return request('getPlanTaskSummary', data, 'get')
	}
}
