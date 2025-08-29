import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/traininguserrecord/` + url, ...arg)

/**
 * 用户培训记录Api接口管理器
 *
 * @author wsx
 * @date  2025/08/28 17:50
 **/
export default {
	// 获取用户培训记录分页
	bizTrainingUserRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交用户培训记录表单 edit为true时为编辑，默认为新增
	bizTrainingUserRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除用户培训记录
	bizTrainingUserRecordDelete(data) {
		return request('delete', data)
	},
	// 获取用户培训记录详情
	bizTrainingUserRecordDetail(data) {
		return request('detail', data, 'get')
	}
}
