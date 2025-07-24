import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qmscommoninspectionitem/` + url, ...arg)

/**
 * qms检验项目Api接口管理器
 *
 * @author zhangp
 * @date  2025/07/24 10:59
 **/
export default {
	// 获取qms检验项目分页
	qmsCommonInspectionItemPage(data) {
		return request('page', data, 'get')
	},
	// 提交qms检验项目表单 edit为true时为编辑，默认为新增
	qmsCommonInspectionItemSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除qms检验项目
	qmsCommonInspectionItemDelete(data) {
		return request('delete', data)
	},
	// 获取qms检验项目详情
	qmsCommonInspectionItemDetail(data) {
		return request('detail', data, 'get')
	}
}
