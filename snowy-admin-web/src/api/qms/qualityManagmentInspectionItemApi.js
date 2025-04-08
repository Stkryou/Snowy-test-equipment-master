import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qualitymanagmentinspectionitem/` + url, ...arg)

/**
 * 质检明细小项表Api接口管理器
 *
 * @author zhangp
 * @date  2025/03/25 14:03
 **/
export default {
	// 获取质检明细小项表分页
	qualityManagmentInspectionItemPage(data) {
		return request('page', data, 'get')
	},
	// 提交质检明细小项表表单 edit为true时为编辑，默认为新增
	qualityManagmentInspectionItemSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质检明细小项表
	qualityManagmentInspectionItemDelete(data) {
		return request('delete', data)
	},
	// 获取质检明细小项表详情
	qualityManagmentInspectionItemDetail(data) {
		return request('detail', data, 'get')
	},
	//重复导入质检明细确认
	qualityManagmentDuplicateImport(data){
		return request('duplicateImport', data, 'post')
	}
}
