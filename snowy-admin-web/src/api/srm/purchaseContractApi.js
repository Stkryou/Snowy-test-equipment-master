import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/srm/purchasecontract/` + url, ...arg)

/**
 * 采购合同管理表Api接口管理器
 *
 * @author wsx
 * @date  2025/02/26 18:36
 **/
export default {
	// 获取采购合同管理表分页
	purchaseContractPage(data) {
		return request('page', data, 'get')
	},
	// 提交采购合同管理表表单 edit为true时为编辑，默认为新增
	purchaseContractSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除采购合同管理表
	purchaseContractDelete(data) {
		return request('delete', data)
	},
	// 获取采购合同管理表详情
	purchaseContractDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取采购合同列表
	purchaseContractList(data) {
		return request('list', data, 'get')
	}
}
