import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/bizGlglChayeReport/glglchayereportyunzhoucy/` + url, ...arg)

/**
 * 质量管理-云州茶业检验报告Api接口管理器
 *
 * @author gouyu
 * @date  2025/07/28 17:30
 **/
export default {
	// 获取质量管理-云州茶业检验报告分页
	bizGlglChayeReportYunzhouCyPage(data) {
		return request('page', data, 'get')
	},
	// 提交质量管理-云州茶业检验报告表单 edit为true时为编辑，默认为新增
	bizGlglChayeReportYunzhouCySubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质量管理-云州茶业检验报告
	bizGlglChayeReportYunzhouCyDelete(data) {
		return request('delete', data)
	},
	// 获取质量管理-云州茶业检验报告详情
	bizGlglChayeReportYunzhouCyDetail(data) {
		return request('detail', data, 'get')
	},
	// 打印
	bizGlglChayeReportYunzhouCyPrint(data){
		return request('exportpdf', data, 'get', {
			responseType:'blob'
		})
	}
}
