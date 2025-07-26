import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qmscommonregistrationdetails/` + url, ...arg)

/**
 * qms检验登记明细表Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/24 11:01
 **/
export default {
	// 获取qms检验登记明细表分页
	qmsCommonRegistrationDetailsPage(data) {
		return request('page', data, 'get')
	},
	// 提交qms检验登记明细表表单 edit为true时为编辑，默认为新增
	qmsCommonRegistrationDetailsSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除qms检验登记明细表
	qmsCommonRegistrationDetailsDelete(data) {
		return request('delete', data)
	},
	// 获取qms检验登记明细表详情
	qmsCommonRegistrationDetailsDetail(data) {
		return request('detail', data, 'get')
	}
}
