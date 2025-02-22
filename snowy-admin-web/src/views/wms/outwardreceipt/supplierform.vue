<template>
    <xn-form-container title="供应商选择" :width="'85%'" :visible="visible" :destroy-on-close="true" @close="onClose">

        <a-form ref="formRef" :model="formData" layout="layout">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="供应商编码" name="supplierCode">
                        <a-input v-model:value="formData.supplierCode" placeholder="请输入供应商编码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="供应商名称" name="supplierName">
                        <a-input v-model:value="formData.supplierName" placeholder="请输入供应商名称" />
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
import tool from "@/utils/tool";
import { cloneDeep } from 'lodash-es'
import { message } from 'ant-design-vue'
import wmsSupplierApi from '@/api/wms/wmsSupplierApi'
const formRef = ref()
// 抽屉状态
const visible = ref(false)
const emit = defineEmits({ successful: null })
const supplierData = ref([])
const supplierId = ref("")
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
        title: '供应商编码',
        dataIndex: 'supplierCode',
        align: 'center'
    },
    {
        title: '供应商名称',
        dataIndex: 'supplierName',
        align: 'center'
    },
    {
        title: '手机号码',
        dataIndex: 'supplierSmartphone',
        align: 'center'
    },
    {
        title: '联系人',
        dataIndex: 'supplierContact',
        align: 'center'
    },
    {
        title: '统一社会信用代码',
        dataIndex: 'supplierUsci',
        align: 'center'
    },
    {
        title: '联系地址',
        dataIndex: 'supplierAddress',
        align: 'center'
    },

]


// 打开抽屉
const onOpen = (record) => {
    visible.value = true
    console.log("record", record)
    if (record) {
        let recordData = cloneDeep(record);
        let { supplierId: id, supplierName } = recordData;
        let obj = { supplierId, supplierName }
        supplierData.value = [obj];
        supplierId.value = id;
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
    searchFormParam.enabled = true
    return wmsSupplierApi.wmsSupplierPage(Object.assign(parameter, searchFormParam)).then((data) => {
        let { records } = data;
        console.log("records", records, supplierId.value)
        if (records && supplierId.value) {
            rowSelection.selectedRows = records.filter((item) => {
                return item.id == supplierId.value;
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
        supplierData.value = selectedRows;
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
    console.log(supplierData.value, 'supplierData.value')
    if (supplierData.value == undefined || supplierData.value.length == 0) {
        return message.error("请选择供应商");
    }

    emit("successful", supplierData.value[0]);
    onClose();
    supplierData.value = []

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
