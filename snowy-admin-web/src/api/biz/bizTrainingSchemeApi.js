import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/trainingscheme/` + url, ...arg)

/**
 * 培训计划Api接口管理器
 *
 * @author wsx
 * @date  2025/08/28 17:50
 **/
export default {
	// 获取培训计划分页
	bizTrainingSchemePage(data) {
		return request('page', data, 'get')
	},
	// 提交培训计划表单 edit为true时为编辑，默认为新增
	bizTrainingSchemeSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除培训计划
	bizTrainingSchemeDelete(data) {
		return request('delete', data)
	},
	// 获取培训计划详情
	bizTrainingSchemeDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取培训计划列表
	bizTrainingSchemeList(data) {
		return request('list', data, 'get')
	}
	
}
