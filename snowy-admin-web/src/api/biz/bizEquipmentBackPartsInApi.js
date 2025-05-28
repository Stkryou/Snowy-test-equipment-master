import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentbackpartsin/` + url, ...arg)

/**
 * 设备-备品备件入库表Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/27 18:01
 **/
export default {
	// 获取设备-备品备件入库表分页
	equipmentBackPartsInPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备-备品备件入库表表单 edit为true时为编辑，默认为新增
	equipmentBackPartsInSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备-备品备件入库表
	equipmentBackPartsInDelete(data) {
		return request('delete', data)
	},
	// 获取设备-备品备件入库表详情
	equipmentBackPartsInDetail(data) {
		return request('detail', data, 'get')
	},
	//入库台账导出
	equipmentBackPartsInExport(data){
		return request('export', data, 'get')
	},
	//入库记录导入
	equipmentBackPartsInImport(data){
		return request('import', data, 'post')
	}
}
