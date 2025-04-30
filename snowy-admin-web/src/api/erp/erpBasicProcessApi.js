import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpbasicprocess/` + url, ...arg)

/**
 * ERP基础数据生产工序表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:10
 **/
export default {
	// 获取ERP基础数据生产工序表分页
	erpBasicProcessPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP基础数据生产工序表表单 edit为true时为编辑，默认为新增
	erpBasicProcessSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP基础数据生产工序表
	erpBasicProcessDelete(data) {
		return request('delete', data)
	},
	// 获取ERP基础数据生产工序表详情
	erpBasicProcessDetail(data) {
		return request('detail', data, 'get')
	}
}
