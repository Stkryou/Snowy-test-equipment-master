import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/certificate/` + url, ...arg)

/**
 * 证件信息 Api接口管理器
 *
 * @author yong
 * @date  2025/02/28 11:03
 **/
export default {
	// 获取证件信息 分页
	bizCertificatePage(data) {
		return request('page', data, 'get')
	},
	// 提交证件信息 表单 edit为true时为编辑，默认为新增
	bizCertificateSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除证件信息
	bizCertificateDelete(data) {
		return request('delete', data)
	},
	// 获取证件信息 详情
	bizCertificateDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取证件信息列表
	bizCertificateList(data) {
		return request('list', data, 'get')
	}
}
