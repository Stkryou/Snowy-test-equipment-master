import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/crm/crmbusinessgoods/` + url, ...arg)

/**
 * 商机产品Api接口管理器
 *
 * @author wsx
 * @date  2025/02/22 17:59
 **/
export default {
	// 获取商机产品分页
	crmBusinessGoodsPage(data) {
		return request('page', data, 'get')
	},
	// 提交商机产品表单 edit为true时为编辑，默认为新增
	crmBusinessGoodsSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除商机产品
	crmBusinessGoodsDelete(data) {
		return request('delete', data)
	},
	// 获取商机产品详情
	crmBusinessGoodsDetail(data) {
		return request('detail', data, 'get')
	}
}
