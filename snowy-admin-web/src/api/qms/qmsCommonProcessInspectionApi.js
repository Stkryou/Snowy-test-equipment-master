import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qmscommonprocessinspection/` + url, ...arg)

/**
 * qms过程巡检Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/24 10:58
 **/
export default {
	// 获取qms过程巡检分页
	qmsCommonProcessInspectionPage(data) {
		return request('page', data, 'get')
	},
	// 提交qms过程巡检表单 edit为true时为编辑，默认为新增
	qmsCommonProcessInspectionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除qms过程巡检
	qmsCommonProcessInspectionDelete(data) {
		return request('delete', data)
	},
	// 获取qms过程巡检详情
	qmsCommonProcessInspectionDetail(data) {
		return request('detail', data, 'get')
	}
}
