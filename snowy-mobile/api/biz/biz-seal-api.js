import request from "@/utils/request";

export default {
  // 获取印章管理分页
  bizSealPage(data) {
    return request({
      url: "/biz/seal/page",
      method: "GET",
      data: data,
    });
  },
  // 提交印章管理表单 add为false时为编辑，默认为新增
  bizSealSubmitForm(data, add = true) {
    return request({
      url: "/biz/seal/" + (add ? "add" : "edit"),
      method: "POST",
      data: data,
    });
  },
  // 删除印章管理
  bizSealDelete(data) {
    return request({
      url: "/biz/seal/delete",
      method: "POST",
      data: data,
    });
  },
  // 获取印章管理详情
  bizSealDetail(data) {
    return request({
      url: "/biz/seal/detail",
      method: "GET",
      data: data,
    });
  },
  // 印章列表
  bizSealList(data) {
    return request({
      url: "/biz/seal/list",
      method: "GET",
      data: data,
    });
  },
};
