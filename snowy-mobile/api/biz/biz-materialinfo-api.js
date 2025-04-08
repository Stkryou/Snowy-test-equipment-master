import request from "@/utils/request";

export default {
	// 物料列表
	materialInfoList(data){
		return request({
			url:'/biz/materialinfo/page',
			method: "GET",
			data: data,
		})
	},
	// 获取工艺流程列表
	processflowList(data){
		return request({
			url:'/mes/processflow/list',
			method:'GET',
			data:data
		})
	},
	// 获取工艺流程明细表列表
	processflowdetailList(data){
		return request({
			url:'/mes/processflowdetail/list',
			method:'GET',
			data:data
		})
	},
	// 获取ESOP
	EsopByProcessDetailId(data){
		return request({
			url:'/mes/processflowdetail/getEsopByProcessDetailId',
			method:'GET',
			data:data
		})
	}
}