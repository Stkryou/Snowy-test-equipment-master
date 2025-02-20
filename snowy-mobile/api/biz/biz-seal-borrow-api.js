import request from "@/utils/request";

export default {
  // 获取印章借用分页
  bizSealBorrowPage(data) {
    return request({
      url: "/biz/sealborrow/page",
      method: "GET",
      data: data,
    });
  },
  // 提交印章借用表单 add为false时为编辑，默认为新增
  bizSealBorrowSubmitForm(data, add = true) {
    return request({
      url: "/biz/sealborrow/" + (add ? "add" : "edit"),
      method: "POST",
      data: data,
    });
  },
  // 删除印章借用
  bizSealBorrowDelete(data) {
    return request({
      url: "/biz/sealborrow/delete",
      method: "POST",
      data: data,
    });
  },
  // 获取印章借用详情
  bizSealBorrowDetail(data) {
    return request({
      url: "/biz/sealborrow/detail",
      method: "GET",
      data: data,
    });
  },

};
