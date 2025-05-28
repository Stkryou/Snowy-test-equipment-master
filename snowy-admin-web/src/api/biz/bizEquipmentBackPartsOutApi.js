import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentbackpartsout/` + url, ...arg)

/**
 * 设备-备品备件出库表Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/27 18:05
 **/
export default {
	// 获取设备-备品备件出库表分页
	equipmentBackPartsOutPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备-备品备件出库表表单 edit为true时为编辑，默认为新增
	equipmentBackPartsOutSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备-备品备件出库表
	equipmentBackPartsOutDelete(data) {
		return request('delete', data)
	},
	// 获取设备-备品备件出库表详情
	equipmentBackPartsOutDetail(data) {
		return request('detail', data, 'get')
	},
	//出库记录台账导出
	equipmentBackPartsOutExport(data){
		return request('export', data, 'get')
	},
	//出库记录导入
	equipmentBackPartsOutImport(data){
		return request('import', data, 'post')
	}
}
