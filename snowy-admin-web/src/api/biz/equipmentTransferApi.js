import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/equipmenttransfer/` + url, ...arg)

/**
 * 设备管理-调拨与迁移Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/10 14:06
 **/
export default {
	// 获取设备管理-调拨与迁移分页
	equipmentTransferPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备管理-调拨与迁移表单 edit为true时为编辑，默认为新增
	equipmentTransferSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备管理-调拨与迁移
	equipmentTransferDelete(data) {
		return request('delete', data)
	},
	// 获取设备管理-调拨与迁移详情
	equipmentTransferDetail(data) {
		return request('detail', data, 'get')
	}
}
