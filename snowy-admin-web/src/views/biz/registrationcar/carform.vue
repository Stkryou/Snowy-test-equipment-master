<template>
    <xn-form-container title="选择车辆" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'index'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'carStatus'">
                    {{ record.carStatus === 1 ? '启用' : '未启用' }}
                </template>
                <template v-if="column.dataIndex === 'carUseStatus'">
                    <a-tag color="#f50" v-if="record.carUseStatus === 0">闲置</a-tag>
                    <a-tag color="#2db7f5" v-if="record.carUseStatus === 1">使用中</a-tag>
                    <a-tag color="#87d068" v-if="record.carUseStatus === 2">维修</a-tag>
                    <a-tag color="#108ee9" v-if="record.carUseStatus === 3">报废</a-tag>
                </template>
            </template>
        </s-table>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" >保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizRegistrationCarForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizCarApi from '@/api/biz/bizCarApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const tableRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
// 表单数据
const formData = ref({})
// 表格数据
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        align: 'center',
        width: '60px'
    },
    {
        title: '车辆名称',
        dataIndex: 'carName',
        align: 'center',
    },
    {
        title: '车辆类型',
        dataIndex: 'carType',
        align: 'center',
    },
    {
        title: '车辆型号',
        dataIndex: 'carModelNumber',
        align: 'center',
    },
    {
        title: '车牌',
        dataIndex: 'carLicensePlate',
        align: 'center',
    },
    {
        title: '是否启用',
        dataIndex: 'carStatus',
        align: 'center',
    },
    {
        title: '使用状态',
        dataIndex: 'carUseStatus',
        align: 'center',
    },

]
const selectedRowKeys = ref([])
const searchFormState = ref({})
const selectRows = ref([])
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
        onChange: (selectedRowKey, selectedRows) => {
            selectedRowKeys.value = selectedRowKey
            selectRows.value = selectedRows
        }
    },
    type:'radio'
}
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(searchFormState.value)
    return bizCarApi.bizCarPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    
}
// 关闭抽屉
const onClose = () => {
    formData.value = {}
    open.value = false
}

const onSubmit = ()=>{
    emit('successful', selectRows.value[0])
    open.value = false;
}



// 抛出函数
defineExpose({
    onOpen
})
</script>
