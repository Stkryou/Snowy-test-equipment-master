import request from "@/utils/request";
export default {
  // 获取设备巡检点分页
  equipmentPatrolInspectionPointPage(data) {
    return request({
      url: "/equipment/equipmentpatrolinspectionpoint/page",
      method: "GET",
      data: data,
    });
  },
  // 获取保养计划分页
  equipmentMaintenancePage(data) {  	  
    return request({
      url: "/equipment/equipmentresult/page",
      method: "GET",
      data: data,
    });
  },
};
