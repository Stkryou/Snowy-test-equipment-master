import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/officesuppliesreceive/` + url, ...arg)

/**
 * 办公用品领用Api接口管理器
 *
 * @author wsx
 * @date  2025/01/24 14:50
 **/
export default {
	// 获取办公用品领用分页
	bizOfficeSuppliesReceivePage(data) {
		return request('page', data, 'get')
	},
	// 提交办公用品领用表单 edit为true时为编辑，默认为新增
	bizOfficeSuppliesReceiveSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除办公用品领用
	bizOfficeSuppliesReceiveDelete(data) {
		return request('delete', data)
	},
	// 获取办公用品领用详情
	bizOfficeSuppliesReceiveDetail(data) {
		return request('detail', data, 'get')
	}
}
