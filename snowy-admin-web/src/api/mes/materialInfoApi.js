import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/materialinfo/` + url, ...arg)

/**
 * 物料信息Api接口管理器
 *
 * @author yong
 * @date  2025/01/02 11:15
 **/
export default {
	// 获取物料信息分页
	materialInfoPage(data) {
		return request('page', data, 'get')
	},
	// 提交物料信息表单 edit为true时为编辑，默认为新增
	materialInfoSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除物料信息
	materialInfoDelete(data) {
		return request('delete', data)
	},
	// 获取物料信息详情
	materialInfoDetail(data) {
		return request('detail', data, 'get')
	},
	// 获取物料信息列表
	materialInfoList(data){
		return request("list",data,'get')
	}
}
