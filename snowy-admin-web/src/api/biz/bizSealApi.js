import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/seal/` + url, ...arg)

/**
 * 印章管理Api接口管理器
 *
 * @author wsx
 * @date  2025/01/24 14:38
 **/
export default {
	// 获取印章管理分页
	bizSealPage(data) {
		return request('page', data, 'get')
	},
	// 提交印章管理表单 edit为true时为编辑，默认为新增
	bizSealSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除印章管理
	bizSealDelete(data) {
		return request('delete', data)
	},
	// 获取印章管理详情
	bizSealDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取印章列表
	bizSealList(data){
		return request('list', data, 'get')
	}
}
