import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentresult/` + url, ...arg)

/**
 * 检查结果Api接口管理器
 *
 * @author wsx
 * @date  2025/01/07 16:58
 **/
export default {
	// 获取检查结果分页
	bizEquipmentResultPage(data) {
		return request('page', data, 'get')
	},
	// 提交检查结果表单 edit为true时为编辑，默认为新增
	bizEquipmentResultSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除检查结果
	bizEquipmentResultDelete(data) {
		return request('delete', data)
	},
	// 获取检查结果详情
	bizEquipmentResultDetail(data) {
		return request('detail', data, 'get')
	},
	// 通过任务id获取检查结果详情
	bizEquipmentResultDetailByTaskId(data) {
		return request('detailbytaskId', data, 'get')
	},
	bizEquipmentResultList(data) {
		return request('list', data, 'get')
	},
	// 通过任务id获取检查点检结果详情
	bizEquipmentResultListspot(data) {
		return request('listspot', data, 'get')
	}
}
