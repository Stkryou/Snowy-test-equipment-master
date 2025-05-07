import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/humanresourcerecord/` + url, ...arg)

/**
 * 人事管理_人事档案Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/06 14:25
 **/
export default {
	// 获取人事管理_人事档案分页
	humanresourceRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交人事管理_人事档案表单 edit为true时为编辑，默认为新增
	humanresourceRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除人事管理_人事档案
	humanresourceRecordDelete(data) {
		return request('delete', data)
	},
	// 获取人事管理_人事档案详情
	humanresourceRecordDetail(data) {
		return request('detail', data, 'get')
	}
}
