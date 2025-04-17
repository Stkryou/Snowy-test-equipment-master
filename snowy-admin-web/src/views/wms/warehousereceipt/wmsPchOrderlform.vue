<template>
    <xn-form-container title="采购订单选择" :width="'85%'" :visible="visible" :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" layout="layout">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="订单编号" name="billId">
                        <a-input v-model:value="formData.billId" placeholder="请输入订单编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="订单名称" name="orderName">
                        <a-input v-model:value="formData.orderName" placeholder="请输入订单名称" />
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
                <!-- <a-col :span="2">
                    <a-button><router-link to="/biz/baserawmaterial">新建物料</router-link></a-button>
                </a-col> -->
            </a-row>
        </a-form>

        <s-table ref="tableRef" :columns="columns" :data="loadData" bordered :row-key="(record) => record.id"
            :row-selection="rowSelection">

            <template #bodyCell="{ column, record, index }">
                <!-- <template v-if="column.dataIndex === 'serviceArea'">
                    {{ $TOOL.dictTypeData('SERVICE_AREA', record.serviceArea) }}
                </template> -->
                <template v-if="column.dataIndex === 'materialType'">
                    {{ $TOOL.dictTypeData('MATERIAL_TYPE', record.materialType) }}
                </template>
                <template v-if="column.dataIndex === 'materialUnit'">
                    {{ $TOOL.dictTypeData('MATERIAL_UNIT', record.materialUnit) }}
                </template>
                <template v-if="column.dataIndex === 'supplierLevel'">
                    {{ $TOOL.dictTypeData('SUPPLIER_LEVEL', record.supplierLevel) }}
                </template>
                <template v-if="column.dataIndex === 'enterpriseProperty'">
                    {{ $TOOL.dictTypeData('ENTERPRISE_PROPERTY', record.enterpriseProperty) }}
                </template>
                <template v-if="column.dataIndex==='status'">
                    {{record.status==1?'是':'否'}}
                </template>

            </template>
        </s-table>
        <template #footer>
            <a-space>
                <a-button type="primary" @click="onSubmit" :loading="submitLoading">确认</a-button>
                <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            </a-space>

        </template>
    </xn-form-container>
</template>

<script setup name="pchPlanForm">
import { cloneDeep } from 'lodash-es'
import { message } from 'ant-design-vue';
import wmsMaterialApi from '@/api/wms/wmsMaterialApi'
import wmsPchOrderApi from '@/api/wms/wmsPchOrderApi'
// 抽屉状态
const visible = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const tableRef = ref()
const columns = [
{
        title: '序号',
        dataIndex: 'code',
        align: 'center',
        width: '80px',
        customRender: ({ index }) => index + 1
    },
    {
        title: '订单编号',
        dataIndex: 'billId',
        align: 'center'
    },
    {
        title: '供应商名称',
        dataIndex: 'supplierName',
        align: 'center'
    },
    {
        title: '订单名称',
        dataIndex: 'orderName',
        align: 'center'
    },
    {
        title: '合同签订日期',
        dataIndex: 'signDate',
        align: 'center'
    },
    {
        title: '交付日期',
        dataIndex: 'deliveryDate',
        align: 'center'
    },
    {
        title: '采购负责人',
        dataIndex: 'procurementManagerName',
        align: 'center'
    },
    {
        title: '是否审核',
        dataIndex: 'status',
        align: 'center'
    },
    {
        title: '备注',
        dataIndex: 'notes',
        align: 'center'
    },

]
// 打开抽屉
const onOpen = (record) => {
    visible.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    }
}

const loadData = (parameter) => {
    const searchFormParam = cloneDeep(formData.value)
    searchFormParam.status = 1;
    searchFormParam.filter = true;
    // if (searchFormParam) {
    //     tool.trim(searchFormParam)
    // }
    // // signDate范围查询条件重载
    // if (searchFormParam.signDate) {
    //     searchFormParam.startSignDate = searchFormParam.signDate[0]
    //     searchFormParam.endSignDate = searchFormParam.signDate[1]
    //     delete searchFormParam.signDate
    // }
    // // deliveryDate范围查询条件重载
    // if (searchFormParam.deliveryDate) {
    //     searchFormParam.startDeliveryDate = searchFormParam.deliveryDate[0]
    //     searchFormParam.endDeliveryDate = searchFormParam.deliveryDate[1]
    //     delete searchFormParam.deliveryDate
    // }
    return wmsPchOrderApi.wmsPchOrderPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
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
    tableRef.value.clearRefreshSelected()
}

// 获取工单列表
// const workList = ()=>{
//     workorderApi.workorderList().then(res=>{
//         //console.log(res,'res')
//         dataSource.value = res;
//     })
// }
// workList()
const materialData = ref()
// const loadData = (parameter) => {
//     const searchFormParam = cloneDeep(formData.value)

//     return wmsMaterialApi.wmsMaterialPage(Object.assign(parameter, searchFormParam)).then((data) => {
//         return data
//     })
// }

const rowSelection = {
    onChange: (selectedRowKeys, selectedRows) => {
        materialData.value = selectedRows;
    },
    getCheckboxProps: (record) => ({
        disabled: record.name === 'Disabled User', // Column configuration not to be checked
        name: record.id,
    }),
    // type: 'radio',
    // allowCancelRadio: true,
};
// 验证并提交数据
const onSubmit = () => {
    // console.log(materialData.value, 'materialData.value')
    // if (materialData.value == undefined || materialData.value.length == 0) {
    //     return message.error("请选择供应商");
    // }
    // materialData.value.forEach((item) => item.materialId = item.id)
    emit("successful", materialData.value[0]);
    onClose();
    materialData.value = []
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
