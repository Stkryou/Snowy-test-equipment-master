import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/srm/bigscreen/` + url, ...arg)

/**
 * 采购合同管理表Api接口管理器
 *
 * @author wsx
 * @date  2025/02/26 18:36
 **/
export default {
	bigScreenGetData(data){
		return request('getdata', data, 'get')
	}
}
