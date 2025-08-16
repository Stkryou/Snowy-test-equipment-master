import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/erp/erpincomingmaterialinspection/` + url, ...arg)

/**
 * 来料检验良率Api接口管理器
 *
 * @author anran
 * @date  2025/08/16 12:10
 **/
export default {
	// 获取来料检验良率分页
	bizErpIncomingMaterialInspectionPage(data) {
		return request('page', data, 'get')
	},
	// 提交来料检验良率表单 edit为true时为编辑，默认为新增
	bizErpIncomingMaterialInspectionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除来料检验良率
	bizErpIncomingMaterialInspectionDelete(data) {
		return request('delete', data)
	},
	// 获取来料检验良率详情
	bizErpIncomingMaterialInspectionDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取来料检验良率详情
	getAllIdByNumber(data) {
		return request('getAllIdByNumber', data, 'get')
	},
	// 获取来料检验良率详情
	getAllIdByInspection(data) {
		return request('getAllIdByInspection', data, 'get')
	},
}
