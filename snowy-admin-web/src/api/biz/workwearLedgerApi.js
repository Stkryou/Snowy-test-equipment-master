import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/workwearledger/` + url, ...arg)

/**
 * 工装台账Api接口管理器
 *
 * @author anran
 * @date  2025/08/26 09:22
 **/
export default {
	// 获取工装台账分页
	workwearLedgerPage(data) {
		return request('page', data, 'get')
	},
	// 提交工装台账表单 edit为true时为编辑，默认为新增
	workwearLedgerSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工装台账
	workwearLedgerDelete(data) {
		return request('delete', data)
	},
	// 获取工装台账详情
	workwearLedgerDetail(data) {
		return request('detail', data, 'get')
	},
	// 入库
	workwearLedgerPush(data) {
		return request('push', data, 'post')
	},
	// 出库
	workwearLedgerPop(data) {
		return request('pop', data, 'post')
	},
	// 导出
	workwearLedgerExport(data) {
		return request('export', data, 'get',{
			responseType: "blob"
		})
	},
	// 导入
	workwearLedgerImport(data) {
		return request('import', data, 'post')
	},
	// 导入模板
	workwearLedgerDownWorkWearTemplate(data) {
		return request('downWorkWearTemplate', data, 'get', {
			responseType: 'blob'
		})
	},
}
