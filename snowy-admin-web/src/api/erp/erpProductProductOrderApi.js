import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpproductproductorder/` + url, ...arg)

/**
 * EPR生产管理生产工单表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:37
 **/
export default {
	// 获取EPR生产管理生产工单表分页
	erpProductProductOrderPage(data) {
		return request('page', data, 'get')
	},
	// 提交EPR生产管理生产工单表表单 edit为true时为编辑，默认为新增
	erpProductProductOrderSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除EPR生产管理生产工单表
	erpProductProductOrderDelete(data) {
		return request('delete', data)
	},
	// 获取EPR生产管理生产工单表详情
	erpProductProductOrderDetail(data) {
		return request('detail', data, 'get')
	}
}
