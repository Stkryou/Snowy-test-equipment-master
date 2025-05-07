<template>
    <xn-form-container :width="'60%'" title="打印" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <div id="printMe">
            <div class="title flex-x">
                <img src="/public/img/logo.png" class="logo-img" />
                <div class="title-center">
                    <h3 class="color1">四川天基云联科技有限公司</h3>
                    <div class="flex-x flex-gap color2">
                        <p>地址：您的联系地址</p>
                        <p>电话：您的电话号码</p>
                        <p>传真：您的传真号码</p>
                    </div>
                </div>
                <div class="title-right">
                    <div class="color1">入库单</div>
                    <div class="color2">{{ formData.billId }}</div>
                </div>
            </div>

            <a-form ref="formRef" :model="formData" :rules="formRules" layout="layout" class="color2">

                <a-row :gutter="24">
                    <a-col :span="12">
                        <a-form-item label="单位名称" name="supplierName">
                            {{ formData.supplierName }}
                            <!-- <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" /> -->
                        </a-form-item>
                    </a-col>
                    <a-col :span="12">
                        <a-form-item label="单据类型" name="customerCode">
                            {{ formData.billType ? $TOOL.dictTypeData('BILL_TYPE', formData.billType) : "" }}

                            <!-- <a-input v-model:value="formData.customerCode" placeholder="请输入客户代码" /> -->
                        </a-form-item>
                    </a-col>
                </a-row>
                <a-row :gutter="24">
                    <a-col :span="12">
                        <a-form-item label="单据日期" name="customerName">
                            {{ formData.createTime }}
                            <!-- <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" /> -->
                        </a-form-item>
                    </a-col>
                    <a-col :span="12">
                        <a-form-item label="自己设置" name="customerCode">
                            <!-- <a-input v-model:value="formData.customerCode" placeholder="请输入客户代码" /> -->
                        </a-form-item>
                    </a-col>
                </a-row>
            </a-form>
            <a-table ref="tableRef" :columns="columns" :dataSource="dataSource" bordered
                :row-key="(record) => record.materialCode" :pagination="false">
                <template #bodyCell="{ column, record, index }">
                </template>
            </a-table>
            <a-row :gutter="24" style="margin-top:10px;">
                <a-col :span="6">
                    <a-form-item label="制单人">
                        <span>{{ formData.createUserName }}</span>
                        <!-- <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="审核人">
                        <span>{{ formData.auditUserName }}</span>
                        <!-- <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="金额（大写）：">
                        <!-- <a-input v-model:value="formData.customerName" placeholder="零圆整（0.00元）" /> -->
                        <span>{{ tool.numToCny(formData.totalPrice) }}（{{ formData.totalPrice.toFixed(2) }}元）</span>
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="单据附注">
                        <!-- <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" /> -->
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="送货单位及经办人（签章）">
                        <!-- <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" /> -->
                    </a-form-item>
                </a-col>

                <a-col :span="8">
                    <a-form-item label="主管/复核">
                        <!-- <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="收货单位及经办人（签章）">
                        <!-- <a-input v-model:value="formData.customerName" placeholder="请输入客户名称" /> -->
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="12">
                    <a-form-item label="白联：存根 红联：收货方 黄联：仓库"></a-form-item>
                </a-col>
            </a-row>
        </div>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" v-print="'#printMe'">打印</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="wmsWarehouseReceiptForm">
import tool from '@/utils/tool'
import vPrint from 'vue3-print-nb'
import { cloneDeep } from 'lodash-es'
import { globalStore } from '@/store'
import wmsWarehouseReceiptApi from '@/api/wms/wmsWarehouseReceiptApi'
import dayjs from 'dayjs'
const dataSource = ref([])
const currentTime = dayjs().format('YYYY-MM-DD HH:mm:ss');
const store = globalStore()
// 获取用户信息
const userInfo = computed(() => {
    return store.userInfo
})
console.log(userInfo)
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const supplierFormRef = ref()
const baseMaterialFormRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const billTypeOptions = ref([])
const columns = [
    {
        title: 'ID',
        dataIndex: 'index',
        customRender: ({ index }) => index + 1,
        align: 'center'
    },
    {
        title: '编码',
        dataIndex: 'materialCode',
        align: 'center'
    },
    {
        title: '品名',
        dataIndex: 'materialName',
        align: 'center'
    },
    {
        title: '规格',
        dataIndex: 'materialSpecification',
        align: 'center',
        width: '200px'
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
        title: '单价',
        dataIndex: 'price',
        align: 'center'
    },
    {
        title: '金额',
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
        title: '订单号码',
        dataIndex: 'action',
        align: 'center'
    },
    {
        title: '备注',
        dataIndex: 'notes',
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

// 抛出函数
defineExpose({
    onOpen
})
</script>
<style lang="less" scoped>
.flex-x {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.logo-img {
    width: 60px;
}

.title-center {
    text-align: center;
}

.flex-gap {
    column-gap: 10px;
}

.title-right {
    text-align: right;
}

.title {
    margin-bottom: 1px solid #333333;
}

:deep(.ant-form-item) {
    margin-bottom: 4px !important;
}

.color1 {
    color: #333333;
}

.color2 {
    color: #8f8f8f;
}
</style>
