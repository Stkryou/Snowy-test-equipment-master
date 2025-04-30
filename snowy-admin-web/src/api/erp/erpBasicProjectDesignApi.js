import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpbasicprojectdesign/` + url, ...arg)

/**
 * ERP基础数据方案设计表Api接口管理器
 *
 * @author zhangp
 * @date  2025/04/28 17:18
 **/
export default {
	// 获取ERP基础数据方案设计表分页
	erpBasicProjectDesignPage(data) {
		return request('page', data, 'get')
	},
	// 提交ERP基础数据方案设计表表单 edit为true时为编辑，默认为新增
	erpBasicProjectDesignSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除ERP基础数据方案设计表
	erpBasicProjectDesignDelete(data) {
		return request('delete', data)
	},
	// 获取ERP基础数据方案设计表详情
	erpBasicProjectDesignDetail(data) {
		return request('detail', data, 'get')
	}
}
