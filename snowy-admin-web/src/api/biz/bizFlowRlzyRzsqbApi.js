import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/flowrlzyrzsqb/` + url, ...arg)

/**
 * 工作流-人力资源-入职申请表Api接口管理器
 *
 * @author zhangp
 * @date  2025/06/24 11:27
 **/
export default {
	// 获取工作流-人力资源-入职申请表分页
	bizFlowRlzyRzsqbPage(data) {
		return request('page', data, 'get')
	},
	// 提交工作流-人力资源-入职申请表表单 edit为true时为编辑，默认为新增
	bizFlowRlzyRzsqbSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工作流-人力资源-入职申请表
	bizFlowRlzyRzsqbDelete(data) {
		return request('delete', data)
	},
	// 获取工作流-人力资源-入职申请表详情
	bizFlowRlzyRzsqbDetail(data) {
		return request('detail', data, 'get')
	},
	// 导出入职申请表
	rzsqbExport(data) {
		return request('export', data, 'get', {
			responseType: 'blob'
		})
	},
}
