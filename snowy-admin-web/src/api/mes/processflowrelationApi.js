import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/processflowrelation/` + url, ...arg)

/**
 * 检验单明细Api接口管理器
 *
 * @author qf
 * @date  2025/03/17 10:44
 **/
export default {
	// 添加工艺流程关联
	processFlowRelationAdd(data) {
		return request('add', data)
	},
	// 获取工艺流程关联列表
	processFlowRelationList(data) {
		return request('list', data, 'get')
	}
}
