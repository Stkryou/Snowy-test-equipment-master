import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qmscommondefetiveitem/` + url, ...arg)

/**
 * qms首末检不良明细表Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/24 10:57
 **/
export default {
	// 获取qms首末检不良明细表分页
	qmsCommonDefetiveItemPage(data) {
		return request('page', data, 'get')
	},
	// 提交qms首末检不良明细表表单 edit为true时为编辑，默认为新增
	qmsCommonDefetiveItemSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除qms首末检不良明细表
	qmsCommonDefetiveItemDelete(data) {
		return request('delete', data)
	},
	// 获取qms首末检不良明细表详情
	qmsCommonDefetiveItemDetail(data) {
		return request('detail', data, 'get')
	}
}
