import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpconcretetesting/` + url, ...arg)

/**
 * ERP混凝土检验记录Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/11 18:22
 **/
export default {
	// 获取ERP混凝土检验记录分页
	erpConcreteTestingPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP混凝土检验记录表单 edit为true时为编辑，默认为新增
	erpConcreteTestingSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP混凝土检验记录
	erpConcreteTestingDelete(data) {
		return request('delete', data)
	},
	// 获取ERP混凝土检验记录详情
	erpConcreteTestingDetail(data) {
		return request('detail', data, 'get')
	}
}
