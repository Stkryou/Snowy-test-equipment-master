<template>
    <xn-form-container title="添加商品" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
            :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'serviceArea'">
                    {{ $TOOL.dictTypeData('SERVICE_AREA', record.serviceArea) }}
                </template>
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
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('wmsMaterialEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['wmsMaterialEdit', 'wmsMaterialDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWmsMaterial(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('wmsMaterialDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="crmBusinessForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import wmsMaterialApi from '@/api/wms/wmsMaterialApi'
import tool from '@/utils/tool'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

const searchFormState = ref({})
const searchFormRef = ref()
const tableRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }

const columns = [
    {
        title: '物料编码',
        dataIndex: 'materialCode'
    },
    {
        title: '服务范围',
        dataIndex: 'serviceArea'
    },
    {
        title: '物料类别',
        dataIndex: 'materialType'
    },
    {
        title: '物料名称',
        dataIndex: 'materialName'
    },
    {
        title: '物料条码',
        dataIndex: 'materialBarCode'
    },
    {
        title: '物料单位',
        dataIndex: 'materialUnit'
    },
    {
        title: '供应商级别',
        dataIndex: 'supplierLevel'
    },
    {
        title: '企业性质',
        dataIndex: 'enterpriseProperty'
    },
    {
        title: '规格型号',
        dataIndex: 'materialSpecification'
    }
]
const serviceAreaOptions = tool.dictList('SERVICE_AREA')
const materialTypeOptions = tool.dictList('MATERIAL_TYPE')
const enterprisePropertyOptions = tool.dictList('ENTERPRISE_PROPERTY')
const selectedRowKeys = ref([])
const selectData = ref([])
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
            selectData.value = selectedRows
        },
        // 单选
        type: 'radio'
    }
}
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(searchFormState.value)
    return wmsMaterialApi.wmsMaterialPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}


const selectIndex = ref("")
// 打开抽屉
const onOpen = (record,index) => {
    selectIndex.value = index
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
    tableRef.value.clearRefreshSelected(true)
}
// 默认要校验的
const formRules = {
}
// 验证并提交数据
const onSubmit = () => {
    console.log(selectData.value)
    emit('successful',selectData.value[0],selectIndex.value)
    
    onClose();
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
