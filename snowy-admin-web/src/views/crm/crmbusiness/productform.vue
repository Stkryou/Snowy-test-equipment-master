<template>
    <xn-form-container title="商机产品维护" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="10">
                    <a-form-item label="客户名称：" name="customerName">
                        <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" disabled />
                    </a-form-item>
                </a-col>
                <a-col :span="14">
                    <a-form-item label="商机名称：" name="businessName">
                        <a-input v-model:value="formData.businessName" placeholder="请输入商机名称" disabled />
                    </a-form-item>
                </a-col>

            </a-row>
            <a-row :gutter="24">
                <a-col :span="10">
                    <a-form-item label="商机状态：" name="businessStatus">
                        <!-- <a-input v-model:value="formData.businessStatus"
                            placeholder="请输入商机状态(0：需求确认 1:方案确认 2:价格确认  3:赢单 4:输单)" allow-clear /> -->
                        <a-select v-model:value="formData.businessStatus" placeholder="请选择商机状态" disabled>
                            <a-select-option :value="0">需求确认</a-select-option>
                            <a-select-option :value="1">方案确认</a-select-option>
                            <a-select-option :value="2">价格确认</a-select-option>
                            <a-select-option :value="3">赢单</a-select-option>
                            <a-select-option :value="4">输单</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="14">
                    <a-form-item label="下次跟进时间：" name="nextFollowUpTime">
                        <a-date-picker v-model:value="formData.nextFollowUpTime" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择下次跟进时间" style="width: 100%" disabled />
                    </a-form-item>
                </a-col>
            </a-row>
        </a-form>
        <a-divider>商机产品清单</a-divider>
        <a-space style="margin-bottom: 16px">
            <a-button type="primary" @click="addRow">
                <template #icon><plus-outlined /></template>
                添加
            </a-button>
            <xn-batch-button buttonName="批量删除" icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                @batchCallBack="deleteBatchBizCrmClueRecord" />
        </a-space>
        <a-table ref="tableRef" :columns="columns" :data-source="tableData" bordered :row-key="(record) => record.id"
            :row-selection="options.rowSelection">
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'goodsName'">
                    <a-button v-if="!record.goodsName" type="primary" shape="circle" size="small" @click="shopFormRef.onOpen(record,index)">
                        <template #icon>
                            <SearchOutlined />
                        </template>
                    </a-button>
                    <template v-else>
                        <!-- <a-input v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear /> -->
                         {{ record.goodsName }}
                    </template>
                </template>
                <template v-if="column.dataIndex === 'materialUnit'">
                    <span v-if="record.materialUnit">{{ $TOOL.dictTypeData('MATERIAL_UNIT', record.materialUnit) }}</span>
                </template>
                <template v-if="['standardUnitPrice', 'sellPrice', 'goodsNum'].includes(column.dataIndex)">
                    <a-input v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear />
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizCrmClueRecord(index)">
                            <a-button type="link" danger size="small">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </a-table>
        <shopForm ref="shopFormRef" @successful="onShopFormSuccessful" />
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="crmBusinessForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import crmBusinessApi from '@/api/crm/crmBusinessApi'
import crmBusinessGoodsApi from '@/api/crm/crmBusinessGoodsApi'
import shopForm from './shopform.vue'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const shopFormRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

// 表格数据
const tableData = ref([])
const pagination = ref({
    current: 1,
    size: 10
})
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
        }
    }
}
const columns = [
    {
        title: '产品名称',
        dataIndex: 'goodsName',
        align:'center'
    },
    {
        title: '产品编号',
        dataIndex: 'goodsNumber',
         align:'center'
    },
    {
        title: '规格型号',
        dataIndex: 'specification',
         align:'center'
    },
    {
        title: '商品单位',
        dataIndex: 'goodsUnit',
         align:'center'
    },
    {
        title: '标准单价',
        dataIndex: 'standardUnitPrice',
         align:'center'
    },
    {
        title: '售价',
        dataIndex: 'sellPrice',
         align:'center'
    },
    {
        title: '数量',
        dataIndex: 'goodsNum',
         align:'center'
    },
    {
        title: '操作',
        dataIndex: 'action',
        align: 'center',
        width: '60px'
    }
]

const loadData = (parameter) => {
    const params = {
        ...parameter,
        bussinessId: formData.value.id
    }
    crmBusinessGoodsApi.crmBusinessGoodsPage(params).then((data) => {
        tableData.value = data.records;
    })
}


const addRow = () => {
    tableData.value.push({
        goodsName: '',
        goodsNumber: '',
        specification: '',
        goodsId: '',
        goodsUnit: '',
        standardUnitPrice: '',
        sellPrice: '',
        goodsNum: '',
    })

}

const onShopFormSuccessful = (records,index)=>{
    console.log(records,index)
    tableData.value[index].goodsName = records.materialName
    tableData.value[index].goodsNumber = records.materialCode
    tableData.value[index].specification = records.materialSpecification
    tableData.value[index].goodsId = records.id
    tableData.value[index].goodsUnit = records.materialUnit
    console.log(tableData.value,tableData.value[index])
}

const deleteBizCrmClueRecord = (index) => {
    tableData.value.splice(index, 1)
}

const deleteBatchBizCrmClueRecord = (record) => {
    console.log(record)
}

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        loadData(pagination.value)
    }

}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        tableData.value.forEach(item => {
            item.businessId = formDataParam.id
        })
        crmBusinessGoodsApi
            .crmBusinessGoodsSubmitForm(tableData.value)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
