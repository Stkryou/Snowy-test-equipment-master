import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/crmbusinessfollowrecord/` + url, ...arg)

/**
 * 商机跟进记录Api接口管理器
 *
 * @author wsx
 * @date  2025/02/23 14:09
 **/
export default {
	// 获取商机跟进记录分页
	bizCrmBusinessFollowRecordPage(data) {
		return request('page', data, 'get')
	},
	// 提交商机跟进记录表单 edit为true时为编辑，默认为新增
	bizCrmBusinessFollowRecordSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除商机跟进记录
	bizCrmBusinessFollowRecordDelete(data) {
		return request('delete', data)
	},
	// 获取商机跟进记录详情
	bizCrmBusinessFollowRecordDetail(data) {
		return request('detail', data, 'get')
	}
}
