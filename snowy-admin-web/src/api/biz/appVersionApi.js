import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/appversion/` + url, ...arg)

/**
 * APP版本表Api接口管理器
 *
 * @author yong
 * @date  2024/10/04 14:12
 **/
export default {
	// 获取APP版本表分页
	appVersionPage(data) {
		return request('page', data, 'get')
	},
	// 提交APP版本表表单 edit为true时为编辑，默认为新增
	appVersionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除APP版本表
	appVersionDelete(data) {
		return request('delete', data)
	},
	// 获取APP版本表详情
	appVersionDetail(data) {
		return request('detail', data, 'get')
	},

	// 获取APP版本表记录
	appVersionGetOne(data){
		return request('getOne', data, 'get')
	}
}
