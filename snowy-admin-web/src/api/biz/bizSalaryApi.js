import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/salary/` + url, ...arg)

/**
 * 工资表Api接口管理器
 *
 * @author wsx
 * @date  2025/02/26 17:23
 **/
export default {
	// 获取工资表分页
	bizSalaryPage(data) {
		return request('page', data, 'get')
	},
	// 提交工资表表单 edit为true时为编辑，默认为新增
	bizSalarySubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工资表
	bizSalaryDelete(data) {
		return request('delete', data)
	},
	// 获取工资表详情
	bizSalaryDetail(data) {
		return request('detail', data, 'get')
	}
}
