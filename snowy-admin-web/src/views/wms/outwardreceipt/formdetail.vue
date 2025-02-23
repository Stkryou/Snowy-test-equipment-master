<template>
    <xn-form-container :width="'85%'" :title="'出库单明细'" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="layout">

            <a-row :gutter="24">
                <a-col :span="6"> <a-form-item label="入库单据：" name="billId">
                        <a-input v-model:value="formData.billId" placeholder="系统自动生成单据" allow-clear readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="客户：" name="customerName">
                        <a-input v-model:value="formData.customerName" placeholder="请选择客户" readonly>

                        </a-input>

                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="单据日期：" name="billDate">
                        <a-date-picker v-model:value="formData.billDate" value-format="YYYY-MM-DD HH:mm:ss" show-time
                            placeholder="请选择单据日期" style="width: 100%" readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="单据类型：" name="billType">
                        <a-select v-model:value="formData.billType" placeholder="请选择单据类型" :options="billTypeOptions"
                            readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="总金额(元)" name="totalPrice">
                        <a-input-number v-model:value="formData.totalPrice" style="margin: -5px 0  ;width: 100%;"
                            readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="折扣率" name="rate">
                        <a-input-number v-model:value="formData.rate" style="margin: -5px 0  ;width: 100%;" :min="0"
                            addon-after="%" :precision="2" readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="应付金额(元)" name="receivAmount">
                        <a-input-number v-model:value="formData.receivAmount" style="margin: -5px 0  ;width: 100%;"
                            readonly />
                    </a-form-item>
                </a-col>
            </a-row>

        </a-form>
        <a-card title="出库明细">

            <a-table ref="tableRef" :columns="columns" :dataSource="dataSource" bordered
                :row-key="(record) => record.materialCode" :pagination="false">
                <template #bodyCell="{ column, record, index }">
                    <template v-if="column.dataIndex === 'materialUnit'">
                        {{ $TOOL.dictTypeData('MATERIAL_UNIT', record.materialUnit) }}
                    </template>
                </template>
            </a-table>

        </a-card>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <!-- <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button> -->
        </template>
    </xn-form-container>

</template>

<script setup name="wmsWarehouseReceiptForm">
import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import wmsOutwardReceiptApi from '@/api/wms/wmsOutwardReceiptApi'
import  dayjs from 'dayjs'

const dataSource = ref([])
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()

// 表单数据
const formData = ref({})
const billTypeOptions = ref([])
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1
    },
    {
        title: '物料编码',
        dataIndex: 'materialCode'
    },
    {
        title: '物料名称',
        dataIndex: 'materialName'
    },
    {
        title: '规格型号',
        dataIndex: 'materialSpecification'
    },
    {
        title: '入库日期',
        dataIndex: 'strInDate',
        align: 'center',
        customRender: ({ text, record }) => {
          let  newDate = dayjs(text).format('YYYY-MM-DD HH:mm:ss')
            return newDate
        }
    },
    {
        title: '单位',
        dataIndex: 'materialUnit'
    },
    {
        title: '数量',
        dataIndex: 'qty'
    },
    {
        title: '单价(元)',
        dataIndex: 'price'
    },
    {
        title: '金额(元)',
        dataIndex: 'amount',
        customRender: ({ text, record }) => {
            let money = 0;
            let recordData = cloneDeep(record);
            if (recordData.qty && recordData.price) {
                money = Math.round(recordData.qty * recordData.price * 100) / 100
            }
            return money
        }
    },
    // {
    //     title: '折扣率',
    //     dataIndex: 'rate'
    // },
    // {
    //     title: '应付金额',
    //     dataIndex: 'extJson'
    // },
    // {
    //     title: '操作',
    //     dataIndex: 'action',
    //     align: 'center'
    // }
]
// 打开抽屉
const onOpen = (record) => {
    open.value = true

    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        getDetail(record.id)
    }
    billTypeOptions.value = tool.dictList('BILL_TYPE')
}
const getDetail = (billId) => {
    wmsOutwardReceiptApi.wmsOutwardReceiptGetListByBillIdl(({ billId })).then((res) => {
        dataSource.value = cloneDeep(res)
        console.log("res", res, dataSource.value)
        changeTotalPrice(dataSource.value)
    })
}

// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
    dataSource.value = []
}
// 默认要校验的
const formRules = {

}



const changeTotalPrice = () => {
    let sum = 0;
    console.log('sum', dataSource.value)

    sum = dataSource.value?.filter((item) => item.qty && item.price)?.reduce((a, c) => {
        let total = 0
        if (c.qty && c.price) {
            total = a + c.qty * c.price
        }
        return total
    }, 0)
    // dataSource.value.map((item) => {
    //     if (item.qty && item.price) {
    //         sum += item.qty * item.price
    //     }
    // })
    console.log('sum', sum)
    formData.value.totalPrice = sum
}

// 抛出函数
defineExpose({
    onOpen
})
</script>
