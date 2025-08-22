import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/equipmentresult`+ url, ...arg)

/**
 * 设备维修Api接口管理器
 *
 * @author wsx
 * @date  2025/02/14 15:41
 **/
export default {
    // 提交设备维修结果
    submitEquipmentResult(data) {
        return request('add', data)
    }
}
