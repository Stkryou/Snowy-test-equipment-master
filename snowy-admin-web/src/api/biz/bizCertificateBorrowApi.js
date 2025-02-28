import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/certificateborrow/` + url, ...arg)

/**
 * 证书借用Api接口管理器
 *
 * @author yong
 * @date  2025/02/28 11:36
 **/
export default {
	// 获取证书借用分页
	bizCertificateBorrowPage(data) {
		return request('page', data, 'get')
	},
	// 提交证书借用表单 edit为true时为编辑，默认为新增
	bizCertificateBorrowSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除证书借用
	bizCertificateBorrowDelete(data) {
		return request('delete', data)
	},
	// 获取证书借用详情
	bizCertificateBorrowDetail(data) {
		return request('detail', data, 'get')
	}
}
