import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/officesuppliesadd/` + url, ...arg)

/**
 * 办公用品入库Api接口管理器
 *
 * @author wsx
 * @date  2025/01/24 14:51
 **/
export default {
	// 获取办公用品入库分页
	bizOfficeSuppliesAddPage(data) {
		return request('page', data, 'get')
	},
	// 提交办公用品入库表单 edit为true时为编辑，默认为新增
	bizOfficeSuppliesAddSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除办公用品入库
	bizOfficeSuppliesAddDelete(data) {
		return request('delete', data)
	},
	// 获取办公用品入库详情
	bizOfficeSuppliesAddDetail(data) {
		return request('detail', data, 'get')
	}
}
