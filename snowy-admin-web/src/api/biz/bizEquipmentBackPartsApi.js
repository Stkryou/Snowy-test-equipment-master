import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentbackparts/` + url, ...arg)

/**
 * 设备-备品备件表Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/27 16:56
 **/
export default {
	// 获取设备-备品备件表分页
	equipmentBackPartsPage(data) {
		return request('page', data, 'get')
	},
	// 提交设备-备品备件表表单 edit为true时为编辑，默认为新增
	equipmentBackPartsSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除设备-备品备件表
	equipmentBackPartsDelete(data) {
		return request('delete', data)
	},
	// 获取设备-备品备件表详情
	equipmentBackPartsDetail(data) {
		return request('detail', data, 'get')
	},
	//获取导入模版
	getBackPartsTemplate(data){
		return request('downBackPartTemplate',data ,'get' , {
			responseType: 'blob'
		})
	},
	//台账导出
	equipmentBackPartsExport(data){
		return request('export', data, 'get', {
			responseType: "blob"
		})
	},
	//备品备件表导入
	equipmentBackPartsImport(data){
		return request('import', data, 'post')
	},
	//入库
	equipmentBackPartsPush(data){
		return request('push', data, 'post')
	},
	//出库
	equipmentBackPartsPop(data){
		return request('pop', data, 'post')
	}

}
