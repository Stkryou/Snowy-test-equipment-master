<template>
    <xn-form-container :width="'85%'" :title="formData.id ? '编辑入库单' : '增加入库单'" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="layout">

            <a-row :gutter="24">
                <a-col :span="6"> <a-form-item label="选择订单：" name="orderId">
                    <a-input v-model:value="formData.orderId" @click="wmsPchOrderFormRef.onOpen(formData)" placeholder="请选择采购订单" readonly>
                            <template #suffix>
                                <a-tooltip title="点击查看订单">
                                    <SearchOutlined style="color: rgba(0, 0, 0, 0.45)"
                                        @click="wmsPchOrderFormRef.onOpen(formData)" />
                                </a-tooltip>
                            </template>
                        </a-input>
                        <!-- <a-input v-model:value="formData.orderId" placeholder="系统自动生成单据" allow-clear readonly /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="6"> <a-form-item label="入库单据：" name="billId">
                        <a-input v-model:value="formData.billId" placeholder="系统自动生成单据" allow-clear readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="供应商：" name="supplierName">
                        <a-input v-model:value="formData.supplierName" placeholder="请选择供应商" readonly>
                            <template #suffix>
                                <a-tooltip title="点击查看供应商">
                                    <SearchOutlined style="color: rgba(0, 0, 0, 0.45)"
                                        @click="supplierFormRef.onOpen(formData)" />
                                </a-tooltip>
                            </template>
                        </a-input>

                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="单据日期：" name="billDate">
                        <a-date-picker v-model:value="formData.billDate" value-format="YYYY-MM-DD HH:mm:ss" show-time
                            placeholder="请选择单据日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="单据类型：" name="billType">
                        <a-select v-model:value="formData.billType" placeholder="请选择单据类型" :options="billTypeOptions" />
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
                            :max="100" addon-after="%" :precision="2" @blur="changePaymentAmount" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="应付金额(元)" name="paymentAmount">
                        <a-input-number v-model:value="formData.paymentAmount" style="margin: -5px 0  ;width: 100%;"
                            :min="0" :precision="2" />
                    </a-form-item>
                </a-col>
            </a-row>

        </a-form>
        <a-card title="入库明细">

            <a-table ref="tableRef" :columns="columns" :dataSource="dataSource" bordered
                :row-key="(record) => record.materialCode" :pagination="false">
                <template #bodyCell="{ column, record, index }">
                    <template v-if="column.dataIndex === 'materialCode'">
                        <a-input v-model:value="record.materialCode" readonly>
                            <template #suffix>
                                <a-tooltip title="点击查看物料/图纸信息">
                                    <SearchOutlined style="color: rgba(0, 0, 0, 0.45)"
                                        @click="editRawMaterialId(index)" />
                                </a-tooltip>
                            </template>
                        </a-input>

                    </template>


                    <template v-if="column.dataIndex === 'qty'">
                        <a-input-number v-model:value="record.qty" style="margin: -5px 0  ;width: 100%;" :min="0"
                            :precision="0" @blur="changePrice" />
                    </template>
                    <template v-if="column.dataIndex === 'materialUnit'">
                        {{ $TOOL.dictTypeData('MATERIAL_UNIT', record.materialUnit) }}
                    </template>
                    <template v-if="column.dataIndex === 'price'">
                        <a-input-number v-model:value="record.price" style="margin: -5px 0  ;width: 100%;" :min="0"
                            :precision="2" @blur="changePrice" />
                    </template>
                    <template v-if="column.dataIndex === 'action'">
                        <a-space>
                            <a-popconfirm title="确定要删除吗？" @confirm="deleteMaterial(index)">
                                <DeleteOutlined />
                            </a-popconfirm>

                        </a-space>
                    </template>
                </template>
            </a-table>
            <a-space>
                <a-button type="text" @click="addRow">
                    <template #icon><plus-circle-outlined /></template>
                    添加一行</a-button>
            </a-space>
        </a-card>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
    <supplierForm ref="supplierFormRef" @successful="getSupplier" />
    <baseMaterialForm ref="baseMaterialFormRef" @successful="getBaseMaterial" />
    <wmsPchOrderlform ref="wmsPchOrderFormRef" @successful="getPchOrder"/>
</template>

<script setup name="wmsWarehouseReceiptForm">
import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import supplierForm from './supplierform.vue'
import baseMaterialForm from "./basematerialform.vue"
import wmsPchOrderlform from './wmsPchOrderlform.vue'
import wmsWarehouseReceiptApi from '@/api/wms/wmsWarehouseReceiptApi'
import wmsPchOrderDetailApi from '@/api/wms/wmsPchOrderDetailApi'
import dayjs from 'dayjs'
import { message } from 'ant-design-vue'
const dataSource = ref([])
const currentTime = dayjs().format('YYYY-MM-DD HH:mm:ss');
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const supplierFormRef = ref()
const baseMaterialFormRef = ref()
const wmsPchOrderFormRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const billTypeOptions = ref([])
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1,
        align: 'center'
    },
    {
        title: '物料编码',
        dataIndex: 'materialCode',
        align: 'center'
    },
    {
        title: '物料名称',
        dataIndex: 'materialName',
        align: 'center'
    },
    {
        title: '规格型号',
        dataIndex: 'materialSpecification',
        align: 'center'
    },
    {
        title: '单位',
        dataIndex: 'materialUnit',
        align: 'center'
    },
    {
        title: '数量',
        dataIndex: 'qty',
        align: 'center'
    },
    {
        title: '单价(元)',
        dataIndex: 'price',
        align: 'center'
    },
    {
        title: '金额(元)',
        dataIndex: 'amount',
        align: 'center',
        customRender: ({ text, record }) => {
            let money = 0;
            let recordData = cloneDeep(record);
            if (recordData.qty && recordData.price) {
                money = Math.round(recordData.qty * recordData.price * 100) / 100
            }
            return money
        }
    },
    {
        title: '操作',
        dataIndex: 'action',
        align: 'center'
    }
]
// 打开抽屉
const onOpen = (record) => {
    open.value = true

    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        getDetail(record.id)
    } else {
        formData.value.billDate = currentTime
        formData.value.rate = 100
    }
    billTypeOptions.value = tool.dictList('BILL_TYPE')
}
const getDetail = (billId) => {
    wmsWarehouseReceiptApi.wmsWarehouseReceiptGetListByBillIdl(({ billId })).then((res) => {
        dataSource.value = cloneDeep(res)

        console.log("res", res, dataSource.value)
        changeTotalPrice(dataSource.value)

    })
}
//删除
const deleteMaterial = (key) => {
    dataSource.value.splice(key, 1)
    changeTotalPrice();
    changePaymentAmount();

}
// 添加一行
const addRow = () => {
    let row = {
        materialId: '',
        qty: '',
        price: '',
        rate: '',
        amount: '',

    }

    dataSource.value.push(row)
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
    // billId: [required('请选择单据日期')],
    billDate: [required('请选择单据日期')],
    supplierName: [required('请选择供应商')],
    billType: [required('请选择单据类型')],
    paymentAmount: [required('请输入应付金额')]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {

        const formDataParam = cloneDeep(formData.value)

        let isCompleted = dataSource.value.every((item) => {
            return item.materialCode && item.qty && item.price
        })
        console.log("dataSource", dataSource)
        if (!isCompleted) {
            return message.error("物料、物料单价、物料数量不能为空")
        }

        // const data = cloneDeep(dataSource.value).map((item) => {
        //     let { materialId, qty, price, billId } = item
        //     let obj = {
        //         materialId: materialId,
        //         qty,
        //         price,
        //         billId

        //     }
        //     return obj

        // })
        formDataParam.details = dataSource.value
        submitLoading.value = true
        wmsWarehouseReceiptApi
            .wmsWarehouseReceiptSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}
// 获取订单
const getPchOrder = (val)=>{
    formData.value.orderId = val.id;
    formData.value.billId = val.billId;
    formData.value.supplierName = val.supplierName;
    formData.value.supplierId = val.supplierId;
    wmsPchOrderDetails({ orderId: val.id })
}

// 获取订单明细
// 获取明细
const wmsPchOrderDetails = (id) => {
    wmsPchOrderDetailApi.wmsPchOrderDetailByPchOrderId(id).then((data) => {
        dataSource.value = data;
        dataSource.value.forEach((item)=>{
            item.orderDetailId = item.id;
        })
        changeTotalPrice();
        changePaymentAmount();
    })
}
//获取供应商信息
const getSupplier = (val) => {
    console.log("val", val)
    formData.value.supplierId = val.id;
    formData.value.supplierName = val.supplierName;
    if (formData.value.supplierName) {
        formRef.value.clearValidate("supplierName")

    }
}
//选择物料
const editRawMaterialId = (index) => {
    baseMaterialFormRef.value.onOpen(true)
}
const getBaseMaterial = (val) => {

    let arr = []
    // 过滤数组重复数据
    val.forEach(item => {
        if (!dataSource.value.some(i => i.materialCode === item.materialCode)) {
            arr.push(item)
        }
    })
    dataSource.value.splice(dataSource.value.length - 1, arr.length, ...arr)

}
//更改总价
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
//更改应付款
const changePaymentAmount = () => {
    const sum = formData.value.totalPrice * formData.value.rate / 100
    formData.value.paymentAmount = sum.toFixed(2)
}
const changePrice = () => {
    changeTotalPrice()
    changePaymentAmount()
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
