import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/report/` + url, ...arg)

/**
 * 通知公告Api接口管理器
 *
 * @author wangsiin
 * @date  2024/07/11 14:46
 **/
export default {
    // 获取大屏
    bizReportBigScreen(data) {
        return request('bigScreen', data, 'get')
    }
}
