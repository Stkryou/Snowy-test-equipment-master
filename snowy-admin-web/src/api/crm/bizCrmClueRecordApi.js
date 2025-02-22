import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/cluerecord/` + url, ...arg)

/**
 * 线索跟进记录Api接口管理器
 *
 * @author wsx
 * @date  2025/02/22 17:28
 **/
export default {
	// 获取线索跟进记录分页
	bizCrmClueRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交线索跟进记录表单 edit为true时为编辑，默认为新增
	bizCrmClueRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除线索跟进记录
	bizCrmClueRecordDelete(data) {
		return request('delete', data)
	},
	// 获取线索跟进记录详情
	bizCrmClueRecordDetail(data) {
		return request('detail', data, 'get')
	}
}
