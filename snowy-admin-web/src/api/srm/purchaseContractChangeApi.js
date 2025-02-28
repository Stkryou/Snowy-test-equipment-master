import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/srm/purchasecontractchange/` + url, ...arg)

/**
 * 采购合同变更管理表Api接口管理器
 *
 * @author wsx
 * @date  2025/02/26 18:36
 **/
export default {
	// 获取采购合同变更管理表分页
	purchaseContractChangePage(data) {
		return request('page', data, 'get')
	},
	// 提交采购合同变更管理表表单 edit为true时为编辑，默认为新增
	purchaseContractChangeSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除采购合同变更管理表
	purchaseContractChangeDelete(data) {
		return request('delete', data)
	},
	// 获取采购合同变更管理表详情
	purchaseContractChangeDetail(data) {
		return request('detail', data, 'get')
	}
}
