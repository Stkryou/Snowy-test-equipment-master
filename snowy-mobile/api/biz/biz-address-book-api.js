import request from '@/utils/request'

export default {
    // 获取外部通讯录分页
    bizAddressBookPage(data) {
        return request({
            url: '/biz/addressbook/page',
            method: 'GET',
            data: data
        })
    },
    // 提交外部通讯录表单 add为false时为编辑，默认为新增
    bizAddressBookSubmitForm(data, add = true) {
        return request({
            url: '/biz/addressbook/'+ (add ? 'add' : 'edit'),
            method: 'POST',
            data: data
        })
    },
    // 删除外部通讯录
    bizAddressBookDelete(data) {
        return request({
            url: '/biz/addressbook/delete',
            method: 'POST',
            data: data
        })
    },
    // 获取外部通讯录详情
    bizAddressBookDetail(data) {
        return request({
            url: '/biz/addressbook/detail',
            method: 'GET',
            data: data
        })
    },
}
