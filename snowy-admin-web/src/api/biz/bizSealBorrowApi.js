import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/sealborrow/` + url, ...arg)

/**
 * 印章借用Api接口管理器
 *
 * @author wsx
 * @date  2025/01/24 14:41
 **/
export default {
	// 获取印章借用分页
	bizSealBorrowPage(data) {
		return request('page', data, 'get')
	},
	// 提交印章借用表单 edit为true时为编辑，默认为新增
	bizSealBorrowSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除印章借用
	bizSealBorrowDelete(data) {
		return request('delete', data)
	},
	// 获取印章借用详情
	bizSealBorrowDetail(data) {
		return request('detail', data, 'get')
	}
}
