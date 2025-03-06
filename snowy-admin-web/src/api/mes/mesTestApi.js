import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/mes/mestest/` + url, ...arg)

/**
 * mesTest管理Api接口管理器
 *
 * @author yjy
 * @date  2025/02/21 17:16
 **/
export default {
    // 保存mes报表
    mesTestAdd(data) {
        return request('add', data,'post',{
			responseType: 'jsondata'
		})
    },
    // 获取客户档案详情
	mesTestDetail(data) {
		return request('detail', data, 'get')
	},
   
}
