import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/srm/flowpurchaserequestform/` + url, ...arg)

/**
 * 采购需求申请表Api接口管理器
 *
 * @author yjy
 * @date  2025/02/27 10:21
 **/
export default {
	// 获取采购需求申请表分页
	flowPurchaserequestformPage(data) {
		return request('page', data, 'get')
	},
	// 提交采购需求申请表表单 edit为true时为编辑，默认为新增
	flowPurchaserequestformSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除采购需求申请表
	flowPurchaserequestformDelete(data) {
		return request('delete', data)
	},
	// 获取采购需求申请表详情
	flowPurchaserequestformDetail(data) {
		return request('detail', data, 'get')
	}
}
