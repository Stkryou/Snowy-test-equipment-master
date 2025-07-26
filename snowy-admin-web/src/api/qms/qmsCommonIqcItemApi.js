import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qmscommoniqcitem/` + url, ...arg)

/**
 * qms-IQC质检明细Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/25 09:38
 **/
export default {
	// 获取qms-IQC质检明细分页
	qmsCommonIqcItemPage(data) {
		return request('page', data, 'get')
	},
	// 提交qms-IQC质检明细表单 edit为true时为编辑，默认为新增
	qmsCommonIqcItemSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除qms-IQC质检明细
	qmsCommonIqcItemDelete(data) {
		return request('delete', data)
	},
	// 获取qms-IQC质检明细详情
	qmsCommonIqcItemDetail(data) {
		return request('detail', data, 'get')
	}
}
