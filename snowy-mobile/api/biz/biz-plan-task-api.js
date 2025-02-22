import request from '@/utils/request'

export default {
    // 获取计划任务分页
    bizPlanTaskPage(data) {
        return request({
            url: '/biz/plantask/page',
            method: 'GET',
            data: data
        })
    },
    // 提交计划任务表单 add为false时为编辑，默认为新增
    bizPlanTaskSubmitForm(data, add = true) {
        return request({
            url: '/biz/plantask/'+ (add ? 'add' : 'edit'),
            method: 'POST',
            data: data
        })
    },
    // 删除计划任务
    bizPlanTaskDelete(data) {
        return request({
            url: '/biz/plantask/delete',
            method: 'POST',
            data: data
        })
    },
    // 获取计划任务详情
    bizPlanTaskDetail(data) {
        return request({
            url: '/biz/plantask/detail',
            method: 'GET',
            data: data
        })
    },
}
