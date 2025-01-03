import request from '@/utils/request'

export default {
    // 获取设备维修分页
    bizEquipmentRepairPage(data) {
        return request({
            url: '/equipment/equipmentrepair/page',
            method: 'GET',
            data: data
        })
    },
    // 提交设备维修表单 add为false时为编辑，默认为新增
    bizEquipmentRepairSubmitForm(data, add = true) {
        return request({
            url: '/equipment/equipmentrepair/'+ (add ? 'add' : 'edit'),
            method: 'POST',
            data: data
        })
    },
    // 删除设备维修
    bizEquipmentRepairDelete(data) {
        return request({
            url: '/equipment/equipmentrepair/delete',
            method: 'POST',
            data: data
        })
    },
    // 获取设备维修详情
    bizEquipmentRepairDetail(data) {
        return request({
            url: '/equipment/equipmentrepair/detail',
            method: 'GET',
            data: data
        })
    },
}
