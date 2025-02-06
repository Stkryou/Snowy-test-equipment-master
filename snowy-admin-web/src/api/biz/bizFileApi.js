import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/file/` + url, ...arg)

/**
 * OA文件Api接口管理器
 *
 * @author wsx
 * @date  2025/01/23 09:36
 **/
export default {
	// 获取OA文件分页
	bizFilePage(data) {
		return request('page', data, 'get')
	},
	// 提交OA文件表单 edit为true时为编辑，默认为新增
	bizFileSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除OA文件
	bizFileDelete(data) {
		return request('delete', data)
	},
	// 获取OA文件详情
	bizFileDetail(data) {
		return request('detail', data, 'get')
	},
	// 动态上传文件返回url
	fileUploadLocalReturnUrl(data) {
		return request('uploadDynamicReturnUrl', data, 'post')
	}
}
