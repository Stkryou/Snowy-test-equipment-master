import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/crmcustomer/` + url, ...arg)

/**
 * 客户档案Api接口管理器
 *
 * @author yjy
 * @date  2025/02/21 17:14
 **/
export default {
	// 获取客户档案分页
	bizCrmCustomerPage(data) {
		return request('page', data, 'get')
	},
	// 提交客户档案表单 edit为true时为编辑，默认为新增
	bizCrmCustomerSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除客户档案
	bizCrmCustomerDelete(data) {
		return request('delete', data)
	},
	// 获取客户档案详情
	bizCrmCustomerDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取私海客户分页
	crmCustomerPrivateSeaPage(data) {
		return request('privateSeaPage', data, 'get')
	},
	// 获取公海客户分页
	crmCustomerPublicSeaPage(data) {
		return request('publicSeaPage', data, 'get')
	},
	//客户列表
	crmCustomerList(data) {
		return request('privateSeaList', data, 'get')
	},
	// 公海领取
	crmCustomerPublicSeaReceive(data){
		return request("receivePublicSea", data)
	},
	// 放入公海
	crmCustomerPublicSeaPut(data){
		return request("putIntoPublicSea", data)
	},
	// 客户分配
	crmCustomerAssign(data){
		return request("allocation", data)
	}
}
