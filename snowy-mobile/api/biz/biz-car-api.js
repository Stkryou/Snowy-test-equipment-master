import request from "@/utils/request";

export default {
  // 获取车辆信息 分页
  bizCarPage(data) {
    return request({
      url: "/biz/car/page",
      method: "GET",
      data: data,
    });
  },
  // 提交车辆信息 表单 add为false时为编辑，默认为新增
  bizCarSubmitForm(data, add = true) {
    return request({
      url: "/biz/car/" + (add ? "add" : "edit"),
      method: "POST",
      data: data,
    });
  },
  // 删除车辆信息
  bizCarDelete(data) {
    return request({
      url: "/biz/car/delete",
      method: "POST",
      data: data,
    });
  },
  // 获取车辆信息 详情
  bizCarDetail(data) {
    return request({
      url: "/biz/car/detail",
      method: "GET",
      data: data,
    });
  },
  // 获取可借车辆列表
  bizCarValidList(data) {
    return request({
      url: "/biz/car/validList",
      method: "GET",
      data: data,
    });
  },
};
