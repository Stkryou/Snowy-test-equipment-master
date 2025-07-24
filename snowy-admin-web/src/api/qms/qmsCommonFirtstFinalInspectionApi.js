import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qmscommonfirtstfinalinspection/` + url, ...arg)

/**
 * qms首末检验表Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/24 10:55
 **/
export default {
	// 获取qms首末检验表分页
	qmsCommonFirtstFinalInspectionPage(data) {
		return request('page', data, 'get')
	},
	// 提交qms首末检验表表单 edit为true时为编辑，默认为新增
	qmsCommonFirtstFinalInspectionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除qms首末检验表
	qmsCommonFirtstFinalInspectionDelete(data) {
		return request('delete', data)
	},
	// 获取qms首末检验表详情
	qmsCommonFirtstFinalInspectionDetail(data) {
		return request('detail', data, 'get')
	}
}
