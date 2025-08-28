import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/workwearoutrecord/` + url, ...arg)

/**
 * 工装出库报表Api接口管理器
 *
 * @author anran
 * @date  2025/08/26 10:31
 **/
export default {
	// 获取工装出库报表分页
	workwearOutRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交工装出库报表表单 edit为true时为编辑，默认为新增
	workwearOutRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工装出库报表
	workwearOutRecordDelete(data) {
		return request('delete', data)
	},
	// 获取工装出库报表详情
	workwearOutRecordDetail(data) {
		return request('detail', data, 'get')
	}
}
