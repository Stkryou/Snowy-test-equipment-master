<template>
    <xn-form-container title="客户选择" :width="'85%'" :visible="visible" :destroy-on-close="true" @close="onClose">

        <a-form ref="formRef" :model="formData" layout="layout">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="客户编码" name="customerCode">
                        <a-input v-model:value="formData.customerCode" placeholder="请输入客户编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="客户名称" name="customerName">
                        <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" />
                    </a-form-item>
                </a-col>

                <a-col :span="4">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>
            </a-row>
        </a-form>

        <s-table ref="tableRef" :columns="columns" :data="loadData" bordered :row-key="(record) => record.id"
            :row-selection="rowSelection">

            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'customerType'">
                    <span>{{ record.customerType === 1 ? '企业' : record.customerType === 2 ? '个人' : '其他' }}</span>
                </template>
            </template>
        </s-table>


        <!-- </a-card> -->
        <template #footer>
            <a-space>
                <a-button type="primary" @click="onSubmit" :loading="submitLoading">确认</a-button>
                <a-button @click="onClose">关闭</a-button>
            </a-space>

        </template>
    </xn-form-container>

</template>

<script setup name="pchPlanForm">
import { cloneDeep } from 'lodash-es'
import { message } from 'ant-design-vue'
import bizCrmCustomerApi from '@/api/crm/bizCrmCustomerApi'
const formRef = ref()
// 抽屉状态
const visible = ref(false)
const emit = defineEmits({ successful: null })
const customerData = ref([])
const customerId = ref("")
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const tableRef = ref()
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1,
        align: 'center'
    },
    {
        title: '客户类型',
        dataIndex: 'customerType',
        align: 'center',
        fixed: 'left',
    },
    {
        title: '客户名称',
        dataIndex: 'customerName',
        align: 'center',
        fixed: 'left',
    },
    {
        title: '客户编号',
        dataIndex: 'customerCode',
        align: 'center',
    },
    {
        title: '联系电话',
        dataIndex: 'phone',
        align: 'center',
    },
    {
        title: '电子邮箱',
        dataIndex: 'email',
        align: 'center',
    },
    {
        title: '社会统一代码',
        dataIndex: 'organizationCode',
        align: 'center',
    },
]


// 打开抽屉
const onOpen = (record) => {
    visible.value = true
    if (record) {
        let recordData = cloneDeep(record);
        let { customerId: id, customerName } = recordData;
        if (customerId) {
            let obj = { customerId, customerName }
            customerData.value = [obj];
            customerId.value = id;
        }


        formData.value = Object.assign({}, recordData)
    }
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}

    setTimeout(() => {
        tableRef.value.clearRefreshSelected()
        visible.value = false

    }, 0)
}


// 重置
const reset = () => {
    formRef.value.resetFields()
    formData.value = {}
    tableRef.value.refresh(true)
    tableRef.value.clearRefreshSelected()
}



const loadData = (parameter) => {
    const searchFormParam = cloneDeep(formData.value)
    searchFormParam.status = 1
    return bizCrmCustomerApi.bizCrmCustomerPage(Object.assign(parameter, searchFormParam)).then((data) => {
        let { records } = data;
        if (records && customerId.value) {
            rowSelection.selectedRows = records.filter((item) => {
                return item.id == customerId.value;
            });
            //   workData.value = rowSelection.selectedRows;
            rowSelection.selectedRowKeys = rowSelection.selectedRows.map(
                (item) => item.id
            );
            console.log(" rowSelection.selectedRows ", rowSelection.selectedRows, rowSelection.selectedRowKeys)

        }

        return data
    })
}

const rowSelection = {
    onChange: (selectedRowKeys, selectedRows) => {
        customerData.value = selectedRows;
        console.log("selectedRows", selectedRows)
    },
    // getCheckboxProps: (record) => ({
    //     disabled: record.name === 'Disabled User', // Column configuration not to be checked
    //     name: record.id,
    // }),
    type: 'radio',
    // allowCancelRadio: true,
};

// 验证并提交数据
const onSubmit = () => {
    console.log(customerData.value, 'customerData.value')
    if (customerData.value == undefined || customerData.value.length == 0) {
        return message.error("请选择客户");
    }

    emit("successful", customerData.value[0]);
    onClose();
    customerData.value = []

}
// 抛出函数
defineExpose({
    onOpen
})
</script>
<style lang="less" scoped>
.pdf-class {
    width: 200px;
}
</style>
