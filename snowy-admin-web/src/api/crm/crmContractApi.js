import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/crmcontract/` + url, ...arg)

/**
 * CRM合同管理Api接口管理器
 *
 * @author wsx
 * @date  2025/02/22 19:32
 **/
export default {
	// 获取CRM合同管理分页
	crmContractPage(data) {
		return request('page', data, 'get')
	},
	// 提交CRM合同管理表单 edit为true时为编辑，默认为新增
	crmContractSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除CRM合同管理
	crmContractDelete(data) {
		return request('delete', data)
	},
	// 获取CRM合同管理详情
	crmContractDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取crm合同管理列表
	crmContractList(data) {
		return request('list', data, 'get')
	},
	crmContractListName(data) {
		return request('listName', data, 'get')
	},
}
