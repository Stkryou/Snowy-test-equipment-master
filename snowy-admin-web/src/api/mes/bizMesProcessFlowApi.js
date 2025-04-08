import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/processflow/` + url, ...arg)

/**
 * 工艺流程表Api接口管理器
 *
 * @author qf
 * @date  2025/03/05 10:44
 **/
export default {
	// 获取工艺流程表分页
	bizMesProcessFlowPage(data) {
		return request('page', data, 'get')
	},
	// 提交工艺流程表表单 edit为true时为编辑，默认为新增
	bizMesProcessFlowSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工艺流程表
	bizMesProcessFlowDelete(data) {
		return request('delete', data)
	},
	// 获取工艺流程表详情
	bizMesProcessFlowDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取工艺流程表列表
	bizMesProcessFlowList(data) {
		return request('list', data, 'get')
	}
}
