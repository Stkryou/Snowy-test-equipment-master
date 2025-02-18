import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/contract/` + url, ...arg)

/**
 * 合同管理Api接口管理器
 *
 * @author wsx
 * @date  2025/02/12 15:12
 **/
export default {
	// 获取合同管理分页
	bizContractPage(data) {
		return request('page', data, 'get')
	},
	// 提交合同管理表单 edit为true时为编辑，默认为新增
	bizContractSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除合同管理
	bizContractDelete(data) {
		return request('delete', data)
	},
	// 获取合同管理详情
	bizContractDetail(data) {
		return request('detail', data, 'get')
	}
}
