import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/mesfile/` + url, ...arg)

/**
 * 工序表Api接口管理器
 *
 * @author qf
 * @date  2025/03/04 18:26
 **/
export default {
	// 获取工序表分页
	bizMesFilePage(data) {
		return request('page', data, 'get')
	},
	// 提交工序表表单 edit为true时为编辑，默认为新增
	bizMesFileSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工序表
	bizMesFileDelete(data) {
		return request('delete', data)
	}
}
