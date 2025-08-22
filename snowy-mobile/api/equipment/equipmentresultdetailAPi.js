import request from "@/utils/request";
export default {
  // 获取设备巡检点分页
  equipmentPatrolInspectionPointPage(data) {
    return request({
      url: "/equipment/equipmentresultdetail/page",
      method: "GET",
      data: data,
    });
  },
  // 提交设备巡检点检管理表单 edit为true时为编辑，默认为新增
  equipmentResultDetailSubmitForm(data, edit = false) {
    return request({
      url: edit
        ? "/equipment/equipmentinspectiontask/edit"
        : "/equipment/equipmentinspectiontask/add",
      method: "POST",
      data: data,
    });
  },
  // 获取设备巡检点检管理详情
  equipmentResultDetailDet(data) {
    return request({
      url: "/equipment/equipmentinspectiontask/detail",
      method: "GET",
      data: data,
    });
  },
  // 获取设备巡检点检管理详情
  equipmentResultDetailList(data) {
    return request({
      url: "/equipment/equipmentresultdetail/list",
      method: "GET",
      data: data,
    });
  },
  // 提交检查结果详情
  equipmentResultDetailSubmit(data) {
    return request({
      url: "/equipment/equipmentresultdetail/submit",
      method: "POST",
      data: data,
    });
  },
      // 提交设备维修结果
  submitEquipmentResult(data) {
    return request({
      url: "/equipment/equipmentresult/edit",
      method: "POST",
      data: data,
    });
  },
};
