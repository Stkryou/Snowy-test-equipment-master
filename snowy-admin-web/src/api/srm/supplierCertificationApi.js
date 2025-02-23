import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/srm/suppliercertification/` + url, ...arg)

/**
 * 供应商资质Api接口管理器
 *
 * @author yong
 * @date  2025/02/23 09:55
 **/
export default {
	// 获取供应商资质分页
	supplierCertificationPage(data) {
		return request('page', data, 'get')
	},
	// 提交供应商资质表单 edit为true时为编辑，默认为新增
	supplierCertificationSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除供应商资质
	supplierCertificationDelete(data) {
		return request('delete', data)
	},
	// 获取供应商资质详情
	supplierCertificationDetail(data) {
		return request('detail', data, 'get')
	}
}
