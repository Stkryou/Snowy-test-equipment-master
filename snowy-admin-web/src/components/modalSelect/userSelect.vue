<template>
  <xn-form-container title="用户选择" :width="1000" :visible="visible" :destroy-on-close="true" @close="onClose">
    <a-form ref="formRef" :model="searchFormState">
      <a-row :gutter="24">
        <!-- <a-col :span="9">
                      <a-form-item label="姓名：" name="name">
                          <a-input v-model:value="searchFormState.name" placeholder="请输入姓名" allow-clear>
                          </a-input>
                      </a-form-item>
                  </a-col> -->
        <a-col :span="9">
          <a-form-item label="关键字：" name="searchKey">
            <a-input v-model:value="searchFormState.searchKey" placeholder="请输入关键字" allow-clear />
          </a-form-item>
        </a-col>
        <a-col :span="6">
          <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
          <a-button style="margin: 0 8px" @click="reset">重置</a-button>
        </a-col>
      </a-row>
    </a-form>

    <s-table ref="tableRef" :columns="columns" :data="loadData" bordered rowKeyColumn="account"
      :row-selection="rowSelection">
      <template #bodyCell="{ column, record }">

      </template>
    </s-table>
    <template #footer>
      <a-button style="margin-right: 8px" type="primary" @click="onSubmit" :loading="submitLoading">确认</a-button>
      <a-button @click="onClose">关闭</a-button>
    </template>
  </xn-form-container>
</template>

<script setup name="userSelect">
import { cloneDeep } from "lodash-es";
import { message } from "ant-design-vue";
import { required } from "@/utils/formRules";
import bizUserApi from "@/api/biz/bizUserApi";
// 抽屉状态
const visible = ref(false);
const emit = defineEmits({ successful: null });
const formRef = ref();
const workData = ref([]);
// 表单数据
const searchFormState = ref({});
const personCode = ref("");
const submitLoading = ref(false);
const tableRef = ref();
const columns = [
  {
    title: "序号",
    dataIndex: "index",
    customRender: ({ index }) => index + 1,
    align: "center",
  },
  {
    title: "账号",
    dataIndex: "account",
    ellipsis: true,
    align: "center",
  },
  {
    title: "姓名",
    dataIndex: "name",
    align: "center",
  },
  {
    title: "性别",
    dataIndex: "gender",
    width: "50px",
    align: "center",
  },
  {
    title: "手机",
    dataIndex: "phone",
    ellipsis: true,
    align: "center",
  },
];
// 打开抽屉
const onOpen = (record) => {
  visible.value = true;
  if (record) {
    let recordData = cloneDeep(record);
    let { code, name, phone, userId } = recordData;
    let obj = { code, name, phone, userId }
    workData.value = [obj];
    personCode.value = recordData.code;
  }
};
// 关闭抽屉
const onClose = () => {
  formRef.value.resetFields();
  visible.value = false;
  tableRef.value.clearSelected();
  workData.value = [];
};

// 重置
const reset = () => {
  formRef.value.resetFields();
  tableRef.value.refresh(true);
};


const loadData = (parameter) => {
  const searchFormParam = cloneDeep(searchFormState.value);
  searchFormParam.status = 1;
  return bizUserApi.userPage(Object.assign(parameter, searchFormParam)).then((data) => {
    let { records } = data;
    if (records && personCode.value) {
      rowSelection.selectedRows = records.filter((item) => {
        return item.account == personCode.value;
      });
      //   workData.value = rowSelection.selectedRows;
      rowSelection.selectedRowKeys = rowSelection.selectedRows.map(
        (item) => item.account
      );

    }

    return data;
  });
};

const rowSelection = {
  onChange: (selectedRowKeys, selectedRows) => {
    workData.value = selectedRows;
  },
  getCheckboxProps: (record) => ({
    disabled: record.name === "Disabled User", // Column configuration not to be checked
    name: record.billId,
  }),
  type: "radio",
  // allowCancelRadio: true,
};
// 验证并提交数据
const onSubmit = () => {
  if (workData.value.length === 0) {
    message.error("请选择用户");
    return;
  }
  emit("successful", workData.value[0]);
  onClose();
};
// 抛出函数
defineExpose({
  onOpen,
});
</script>
