<template>
    <xn-form-container title="选择巡检点" :width="700" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'pointStatus'">
                    <a-badge :status="record.pointStatus === 1?'success' : 'error'">{{ record.pointStatus === 1? '启用' : '关闭' }}</a-badge>
                </template>
            </template>
        </s-table>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizEquipmentPatrolInspectionPointForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentPatrolInspectionPointApi from '@/api/biz/bizEquipmentPatrolInspectionPointApi'
import bizEquipmentBasicInfoApi from '@/api/biz/bizEquipmentBasicInfoApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    }
}
// 关闭抽屉
const onClose = () => {
    formData.value = {}
    open.value = false
    // tableRef.value.clearSelection()
    selectedRowKeys.value = []
}
const tableRef = ref(null)
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const columns = [
        {
            title: '设备名称',
            dataIndex: 'equipmentName',
            align: 'center',
        },
        {
            title: '设备编号',
            dataIndex: 'equipmentNumber',
            align: 'center',
        },
        {
            title: '设备分类',
            dataIndex: 'equipmentCategoryId',
            align: 'center',
        },
        {
            title: '归属组织',
            dataIndex: 'ascription',
            align: 'center',
        },
        {
            title: '设备规格',
            dataIndex: 'equipmentSpecification',
            align: 'center',
        },
        {
            title: '设备状态',
            dataIndex: 'status',
            align: 'center',
        },
    ]
const selectedRowKeys = ref([])
const selectedRowsAll = ref([])
// 列表选择配置
const options = {
    // columns数字类型字段加入 needTotal: true 可以勾选自动算账
    alert: {
        show: true,
        clear: () => {
            selectedRowKeys.value = ref([])
        }
    },
    rowSelection: {
        selectedRowKeys: selectedRowKeys.value,
        onChange: (selectedRowKey, selectedRows) => {
            selectedRowKeys.value = selectedRowKey
            selectedRowsAll.value = selectedRows
        }
    }
}
// 验证并提交数据
const onSubmit = () => {
    console.log(selectedRowKeys.value, selectedRowsAll.value)
    if(selectedRowKeys.value.length === 0){
        tableRef.value.alert('请选择设备')
    }else{
        emit('successful', selectedRowKeys.value, selectedRowsAll.value);
        onClose()
    }
    
    // formRef.value.validate().then(() => {
    //     submitLoading.value = true
    //     const formDataParam = cloneDeep(formData.value)

    //     bizEquipmentPatrolInspectionPointApi
    //         .bizEquipmentPatrolInspectionPointSubmitForm(formDataParam, formDataParam.id)
    //         .then(() => {
    //             onClose()
    //             emit('successful')
    //         })
    //         .finally(() => {
    //             submitLoading.value = false
    //         })
    // })
}

const loadData = (parameter) => {
    return bizEquipmentBasicInfoApi.bizEquipmentBasicInfoPage(Object.assign(parameter)).then((data) => {
        return data
    })
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
