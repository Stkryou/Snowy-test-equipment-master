import request from "@/utils/request";
export default {
  // 获取设备巡检点检管理分页
  equipmentInspectionTaskPage(data) {
    return request({
      url: "/equipment/equipmentinspectiontask/page",
      method: "GET",
      data: data,
    });
  },
  // 提交设备巡检点检管理表单 edit为true时为编辑，默认为新增
  equipmentInspectionTaskSubmitForm(data, edit = false) {
    return request({
      url: edit
        ? "/equipment/equipmentinspectiontask/edit"
        : "/equipment/equipmentinspectiontask/add,",
      method: "POST",
      data: data,
    });
  },
  // 删除设备巡检点检管理
  equipmentInspectionTaskDelete(data) {
    return request({
      url: "/equipment/equipmentinspectiontask/delete",
      method: "POST",
      data: data,
    });
  },
  // 获取设备巡检点检管理详情
  equipmentInspectionTaskDetail(data) {
    return request({
      url: "/equipment/equipmentinspectiontask/detail",
      method: "GET",
      data: data,
    });
  },
  // 更新任务状态
  equipmentInspectionTaskUpdateStatus(data) {
    return request({
      url: "/equipment/equipmentinspectiontask/updateStatus",
      method: "POST",
      data: data,
    });
  },
};
