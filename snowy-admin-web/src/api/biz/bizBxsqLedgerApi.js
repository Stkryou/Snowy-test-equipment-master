import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/bxsqledger/` + url, ...arg)

/**
 * 报销台账Api接口管理器
 *
 * @author anran
 * @date  2025/08/28 10:53
 **/
export default {
	// 获取报销台账分页
	bizBxsqLedgerPage(data) {
		return request('page', data, 'get')
	},
	// 提交报销台账表单 edit为true时为编辑，默认为新增
	bizBxsqLedgerSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除报销台账
	bizBxsqLedgerDelete(data) {
		return request('delete', data)
	},
	// 获取报销台账详情
	bizBxsqLedgerDetail(data) {
		return request('detail', data, 'get')
	}
}
