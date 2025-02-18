import request from '@/utils/request'

export default {
    // 获取工作日志分页
    bizWorkLogPage(data) {
        return request({
            url: '/biz/worklog/page',
            method: 'GET',
            data: data
        })
    },
    // 提交工作日志表单 add为false时为编辑，默认为新增
    bizWorkLogSubmitForm(data, add = true) {
        return request({
            url: '/biz/worklog/'+ (add ? 'add' : 'edit'),
            method: 'POST',
            data: data
        })
    },
    // 删除工作日志
    bizWorkLogDelete(data) {
        return request({
            url: '/biz/worklog/delete',
            method: 'POST',
            data: data
        })
    },
    // 获取工作日志详情
    bizWorkLogDetail(data) {
        return request({
            url: '/biz/worklog/detail',
            method: 'GET',
            data: data
        })
    },
}
