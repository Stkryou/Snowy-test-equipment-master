import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/project/` + url, ...arg)

/**
 * 项目信息表Api接口管理器
 *
 * @author yong
 * @date  2025/02/26 09:43
 **/
export default {
	// 获取项目信息表分页
	oaProjectPage(data) {
		return request('page', data, 'get')
	},
	// 提交项目信息表表单 edit为true时为编辑，默认为新增
	oaProjectSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除项目信息表
	oaProjectDelete(data) {
		return request('delete', data)
	},
	// 获取项目信息表详情
	oaProjectDetail(data) {
		return request('detail', data, 'get')
	}
}
