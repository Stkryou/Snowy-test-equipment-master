import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qualityipqcaction/` + url, ...arg)

/**
 * 质检IPQC执行Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/23 16:33
 **/
export default {
	// 获取质检IPQC执行分页
	qualityIpqcActionPage(data) {
		return request('page', data, 'get')
	},
	// 提交质检IPQC执行表单 edit为true时为编辑，默认为新增
	qualityIpqcActionSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质检IPQC执行
	qualityIpqcActionDelete(data) {
		return request('delete', data)
	},
	// 获取质检IPQC执行详情
	qualityIpqcActionDetail(data) {
		return request('detail', data, 'get')
	}
}
