import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/process/` + url, ...arg)

/**
 * 工序表Api接口管理器
 *
 * @author qf
 * @date  2025/03/04 18:26
 **/
export default {
	// 获取工序表分页
	bizMesProcessPage(data) {
		return request('page', data, 'get')
	},
	// 提交工序表表单 edit为true时为编辑，默认为新增
	bizMesProcessSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工序表
	bizMesProcessDelete(data) {
		return request('delete', data)
	},
	// 获取工序表详情
	bizMesProcessDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取工序表详情
	bizMesProcessList(data) {
		return request('getProcessList', data, 'get')
	},
	// 工序列表
	bizMesProcessListAll(data) {
		return request('list', data, 'get')
	}
}
