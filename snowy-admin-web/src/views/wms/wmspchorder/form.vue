<template>
    <xn-form-container :title="formData.id ? '编辑采购订单' : '增加采购订单'" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :label-col="{ style: { 'width': '100px' } }">
            <a-row :gutter="16">
                <a-col :span="8">
                    <a-form-item label="订单编号：" name="billId">
                        <a-input v-model:value="formData.billId" placeholder="自动生成订单编号" readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="供应商：" name="supplierName">
                        <a-input v-model:value="formData.supplierName" @click="supplierFormRef.onOpen(formData)"  placeholder="请选择供应商" readonly>
                            <template #suffix>
                                <a-tooltip title="点击查看供应商">
                                    <SearchOutlined style="color: rgba(0, 0, 0, 0.45)"
                                        @click="supplierFormRef.onOpen(formData)" />
                                </a-tooltip>
                            </template>
                        </a-input>
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="12">
                    <a-form-item label="合同ID：" name="concartId">
                        <a-input v-model:value="formData.concartId" placeholder="请输入合同ID" allow-clear />
                    </a-form-item>
                </a-col> -->
                <a-col :span="8">
                    <a-form-item label="订单名称：" name="orderName">
                        <a-input v-model:value="formData.orderName" placeholder="请输入订单名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="合同签订日期：" name="signDate">
                        <a-date-picker v-model:value="formData.signDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择合同签订日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="交付日期：" name="deliveryDate">
                        <a-date-picker v-model:value="formData.deliveryDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择交付日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="采购负责人：" name="procurementManager">
                        <a-select v-model:value="formData.procurementManager" placeholder="请选择采购负责人" show-search
                            optionFilterProp="label">
                            <a-select-option v-for="item in userInfoList" :value="item.id"
                                :label="item.name">{{ item.name }}</a-select-option>


                        </a-select>
                        <!-- <a-input v-model:value="formData.procurementManager" placeholder="请输入采购负责人" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="12">
                    <a-form-item label="是否审核：" name="status">
                        <a-switch v-model:checked="formData.status" />
                    </a-form-item>
                </a-col> -->
                <a-col :span="24">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>

            </a-row>
        </a-form>
        <a-card title="采购明细">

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
</template>

<script setup name="wmsPchOrderForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import wmsPchOrderApi from '@/api/wms/wmsPchOrderApi'
import wmsPchOrderDetailApi from '@/api/wms/wmsPchOrderDetailApi'
import supplierForm from './supplierform.vue'
import baseMaterialForm from "./basematerialform.vue"
import bizUserApi from '@/api/biz/bizUserApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const tableRef = ref()
const userInfoList = ref([])
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const supplierFormRef = ref()
const baseMaterialFormRef = ref()
const dataSource = ref([])
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1,
        width: 80,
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

//删除
const deleteMaterial = (key) => {
    dataSource.value.splice(key, 1)
    changeTotalPrice();
    changePaymentAmount();

}

// 获取明细
const wmsPchOrderDetails = (id) => {
    wmsPchOrderDetailApi.wmsPchOrderDetailByPchOrderId(id).then((data) => {
        dataSource.value = data;
        // formData.value = data;
        // dataSource.value = data.details;
        // changeTotalPrice();
        // changePaymentAmount();
    })
}

const getUsers = () => {
    bizUserApi.userSelector().then((res) => {
        userInfoList.value = res.records
    })
}
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    getUsers();
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        // formData.value.status  = formData.value.status? true : false;
        wmsPchOrderDetails({ orderId: formData.value.id })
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
    supplierName:[{required:true,message:'请选择供应商', trigger:['blur', 'change']}],
    orderName:[{required:true,message:'请输入订单名称', trigger:['blur', 'change']}],
    signDate:[{required:true,message:'请选择合同签订日期', trigger:['blur', 'change']}],
    deliveryDate:[{required:true,message:'请选择交付日期', trigger:['blur', 'change']}],
    procurementManager:[{required:true,message:'请选择采购负责人', trigger:['blur', 'change']}]
}

// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        formDataParam.status = 0;
        if (dataSource.value) {
            formDataParam.details = dataSource.value;
        }
        wmsPchOrderApi
            .wmsPchOrderSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

//获取供应商信息
const getSupplier = (val) => {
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
