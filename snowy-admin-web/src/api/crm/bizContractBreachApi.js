import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/contractbreach/` + url, ...arg)

/**
 * 合同违约Api接口管理器
 *
 * @author yjy
 * @date  2025/02/26 11:11
 **/
export default {
	// 获取合同违约分页
	bizContractBreachPage(data) {
		return request('page', data, 'get')
	},
	// 提交合同违约表单 edit为true时为编辑，默认为新增
	bizContractBreachSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除合同违约
	bizContractBreachDelete(data) {
		return request('delete', data)
	},
	// 获取合同违约详情
	bizContractBreachDetail(data) {
		return request('detail', data, 'get')
	}
}
