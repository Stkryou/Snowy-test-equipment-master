import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/processflowdetail/` + url, ...arg)

/**
 * 工艺流程表Api接口管理器
 *
 * @author qf
 * @date  2025/03/05 10:44
 **/
export default {
    // 保存或更新工艺流程明细
    saveOrUpdate(data) {
        return request('saveOrUpdateFlowDetail', data)
    },
    // 根据工艺流程明细获取esop
    getEsop(data) {
        return request('getEsopByProcessDetailId', data,'get')
    }
}
