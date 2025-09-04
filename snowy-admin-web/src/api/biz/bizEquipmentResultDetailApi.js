import { baseRequest } from '@/utils/request'
import bizDictApi from './bizDictApi'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentresultdetail/` + url, ...arg)

/**
 * 检查结果详情Api接口管理器
 *
 * @author wsx
 * @date  2025/01/07 14:52
 **/
export default {
	// 获取检查结果详情分页
	bizEquipmentResultDetailPage(data) {
		return request('page', data, 'get')
	},
	// 提交检查结果详情表单 edit为true时为编辑，默认为新增
	bizEquipmentResultDetailSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除检查结果详情
	bizEquipmentResultDetailDelete(data) {
		return request('delete', data)
	},
	// 获取检查结果详情详情
	bizEquipmentResultDetailDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取检查结果详情列表
	bizEquipmentResultDetailList(data) {
		return request('list', data, 'get')
	},
	// 提交检查结果详情
	bizEquipmentResultDetailSubmit(data){
		return request('submit', data)
	},
	//提交点检检查结果详情
	bizEquipmentResultDetailSubmitspot(data){
		return request('submitspot', data)
	},
}
