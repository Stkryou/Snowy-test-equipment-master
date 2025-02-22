import request from '@/utils/request'

export default {
    // 获取用车登记分页
    bizRegistrationCarPage(data) {
        return request({
            url: '/biz/registrationcar/page',
            method: 'GET',
            data: data
        })
    },
    // 提交用车登记表单 add为false时为编辑，默认为新增
    bizRegistrationCarSubmitForm(data, add = true) {
        return request({
            url: '/biz/registrationcar/'+ (add ? 'add' : 'edit'),
            method: 'POST',
            data: data
        })
    },
    // 删除用车登记
    bizRegistrationCarDelete(data) {
        return request({
            url: '/biz/registrationcar/delete',
            method: 'POST',
            data: data
        })
    },
    // 获取用车登记详情
    bizRegistrationCarDetail(data) {
        return request({
            url: '/biz/registrationcar/detail',
            method: 'GET',
            data: data
        })
    },
}
