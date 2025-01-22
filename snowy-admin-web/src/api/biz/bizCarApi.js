import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/car/` + url, ...arg)

/**
 * 车辆信息 Api接口管理器
 *
 * @author yjy
 * @date  2025/01/21 12:15
 **/
export default {
	// 获取车辆信息 分页
	bizCarPage(data) {
		return request('page', data, 'get')
	},
	// 提交车辆信息 表单 edit为true时为编辑，默认为新增
	bizCarSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除车辆信息 
	bizCarDelete(data) {
		return request('delete', data)
	},
	// 获取车辆信息 详情
	bizCarDetail(data) {
		return request('detail', data, 'get')
	}
}
