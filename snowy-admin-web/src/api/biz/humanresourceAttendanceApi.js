import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/humanresourceattendance/` + url, ...arg)

/**
 * 人事管理_假勤管理Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/06 17:02
 **/
export default {
	// 获取人事管理_假勤管理分页
	humanresourceAttendanceStatistical(data) {
		return request('page', data, 'get')
	}
}
