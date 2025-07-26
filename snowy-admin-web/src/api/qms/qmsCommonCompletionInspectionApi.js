import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qmscommoncompletioninspection/` + url, ...arg)

/**
 * qms完工检验表Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/24 11:00
 **/
export default {
	// 获取qms完工检验表分页
	qmsCommonCompletionInspectionPage(data) {
		return request('page', data, 'get')
	},
	// 提交qms完工检验表表单 edit为true时为编辑，默认为新增
	qmsCommonCompletionInspectionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除qms完工检验表
	qmsCommonCompletionInspectionDelete(data) {
		return request('delete', data)
	},
	// 获取qms完工检验表详情
	qmsCommonCompletionInspectionDetail(data) {
		return request('detail', data, 'get')
	}
}
