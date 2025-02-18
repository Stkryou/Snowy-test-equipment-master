import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/addressbook/` + url, ...arg)

/**
 * 外部通讯录Api接口管理器
 *
 * @author wsx
 * @date  2025/02/13 10:36
 **/
export default {
	// 获取外部通讯录分页
	bizAddressBookPage(data) {
		return request('page', data, 'get')
	},
	// 提交外部通讯录表单 edit为true时为编辑，默认为新增
	bizAddressBookSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除外部通讯录
	bizAddressBookDelete(data) {
		return request('delete', data)
	},
	// 获取外部通讯录详情
	bizAddressBookDetail(data) {
		return request('detail', data, 'get')
	}
}
