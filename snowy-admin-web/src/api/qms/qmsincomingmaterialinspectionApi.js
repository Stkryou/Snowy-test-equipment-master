import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qmsincomingmaterialinspection/` + url, ...arg)

/**
 * 成品检验记录Api接口管理器
 *
 * @author anran
 * @date  2025/08/15 15:40
 **/
export default {
 
  // 通过工单获取检验记录

  getAllIdByInspection(data) {
    return request('getAllIdByInspection', data, 'get')
  }
}
