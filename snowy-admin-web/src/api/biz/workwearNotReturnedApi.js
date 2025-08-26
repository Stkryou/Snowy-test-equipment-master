import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/workwearnotreturned/` + url, ...arg)

/**
 * 工装出库未归还Api接口管理器
 *
 * @author anran
 * @date  2025/08/26 10:32
 **/
export default {
	// 获取工装出库未归还分页
	workwearNotReturnedPage(data) {
		return request('page', data, 'get')
	},
	// 提交工装出库未归还表单 edit为true时为编辑，默认为新增
	workwearNotReturnedSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工装出库未归还
	workwearNotReturnedDelete(data) {
		return request('delete', data)
	},
	// 获取工装出库未归还详情
	workwearNotReturnedDetail(data) {
		return request('detail', data, 'get')
	}
}
