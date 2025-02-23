import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/crmbusiness/` + url, ...arg)

/**
 * 商机管理Api接口管理器
 *
 * @author wsx
 * @date  2025/02/22 19:32
 **/
export default {
	// 获取商机管理分页
	crmBusinessPage(data) {
		return request('page', data, 'get')
	},
	// 提交商机管理表单 edit为true时为编辑，默认为新增
	crmBusinessSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除商机管理
	crmBusinessDelete(data) {
		return request('delete', data)
	},
	// 获取商机管理详情
	crmBusinessDetail(data) {
		return request('detail', data, 'get')
	},
	// 创建合同
	crmBusinessCreateContract(data) {
		return request('createContract', data)
	},
}
