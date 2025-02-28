import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/equipment/report/` + url, ...arg)

/**
 * 检查结果Api接口管理器
 *
 * @author wsx
 * @date  2025/01/07 16:58
 **/
export default {
	// 获取首页报表数据
	getHomeReportData(data) {
		return request('homePage',data,'get')
	}
	
	
}
