import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/workwearout/` + url, ...arg)

/**
 * 工装出库Api接口管理器
 *
 * @author anran
 * @date  2025/08/26 10:29
 **/
export default {
	// 获取工装出库分页
	workwearOutPage(data) {
		return request('page', data, 'get')
	},
	// 提交工装出库表单 edit为true时为编辑，默认为新增
	workwearOutSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除工装出库
	workwearOutDelete(data) {
		return request('delete', data)
	},
	// 获取工装出库详情
	workwearOutDetail(data) {
		return request('detail', data, 'get')
	},
	//获取工装出库数量统计
	getWorkwearNameAndCount(data) {
		return request('getWorkwearNameAndCount', data, 'get')
	},
	// 获取月度出库数量统计
	getWorkwearNameAndCountByMonth(data) {
		return request('getWorkwearNameAndCountByMonth', data, 'get')
	},
	//获取工装出库报表
	getWorkwearOutCollectionParam(data){
		return request('getWorkwearOutCollectionParam', data, 'get')
	}
}
