import request from "@/utils/request";
export default {
  // 获取设备维修管理分页
  equipmentRepairPage(data) {
    return request({
      url: "/equipment/equipmentrepair/page",
      method: "GET",
      data: data,
    });
  },
  // 提交设备维修管理表单 edit为true时为编辑，默认为新增
  equipmentRepairSubmitForm(data, edit = false) {
    return request({
      url: edit
        ? "/equipment/equipmentrepair/edit"
        : "/equipment/equipmentrepair/add,",
      method: "POST",
      data: data,
    });
  },
  // 删除设备维修管理
  equipmentRepairDelete(data) {
    return request({
      url: "/equipment/equipmentrepair/delete",
      method: "POST",
      data: data,
    });
  },
  // 获取设备维修管理详情
  equipmentRepairDetail(data) {
    return request({
      url: "/equipment/equipmentrepair/detail",
      method: "GET",
      data: data,
    });
  },
  // 更新设备维修状态
  equipmentRepairUpdateStatus(data) {
    return request({
      url: "/equipment/equipmentrepair/updateStatus",
      method: "POST",
      data: data,
    });
  },


};
