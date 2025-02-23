import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/clue/` + url, ...arg)

/**
 * 客户线索管理Api接口管理器
 *
 * @author yjy
 * @date  2025/02/21 17:16
 **/
export default {
	// 获取客户线索管理分页
	bizCluePage(data) {
		return request('page', data, 'get')
	},
	// 提交客户线索管理表单 edit为true时为编辑，默认为新增
	bizClueSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除客户线索管理
	bizClueDelete(data) {
		return request('delete', data)
	},
	// 获取客户线索管理详情
	bizClueDetail(data) {
		return request('detail', data, 'get')
	},
	// 转化客户
	bizClueConvertCustomer(data){
		return request('convertCustomer', data)
	}
}
