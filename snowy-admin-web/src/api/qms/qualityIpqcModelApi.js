import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/qms/qualityipqcmodel/` + url, ...arg)

/**
 * 质检IPQC模版表Api接口管理器
 *
 * @author zhangp
 * @date  2025/05/24 10:00
 **/
export default {
	// 获取质检IPQC模版表分页
	qualityIpqcModelPage(data) {
		return request('page', data, 'get')
	},
	// 提交质检IPQC模版表表单 edit为true时为编辑，默认为新增
	qualityIpqcModelSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除质检IPQC模版表
	qualityIpqcModelDelete(data) {
		return request('delete', data)
	},
	// 获取质检IPQC模版表详情
	qualityIpqcModelDetail(data) {
		return request('detail', data, 'get')
	},
	//获取模版列表
	qualityIpqsModelList(){
		return request('list', '' , 'get')
	}
}
