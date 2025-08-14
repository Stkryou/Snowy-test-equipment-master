import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/flowrlzylzsqb/` + url, ...arg)

/**
 * 工作流-人力资源-离职申请表Api接口管理器
 *
 * @author zhangp
 * @date  2025/06/24 11:30
 **/
export default {
	// 获取工作流-人力资源-离职申请表分页
	bizFlowRlzyLzsqbPage(data) {
		return request('page', data, 'get')
	},
	// 提交工作流-人力资源-离职申请表表单 edit为true时为编辑，默认为新增
	bizFlowRlzyLzsqbSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工作流-人力资源-离职申请表
	bizFlowRlzyLzsqbDelete(data) {
		return request('delete', data)
	},
	// 获取工作流-人力资源-离职申请表详情
	bizFlowRlzyLzsqbDetail(data) {
		return request('detail', data, 'get')
	},
	lzsqbExport(data) {
		return request('export', data, 'get', {
			responseType: 'blob'
		})
	},
}
