<template>
    <xn-form-container title="顾客满意度调查表" :width="1000" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :label-col="{ style: { width: '100px' } }">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="顾客名称" name="customerId">
                        <a-select v-model:value="formData.customerId" placeholder="请选择客户">
                            <a-select-option v-for="item in custermersList" :key="item.id" :value="item.id">
                                {{ item.customerName }}
                            </a-select-option>
                        </a-select>
                        <!-- <a-input v-model:value="formData.planId" placeholder="请输入顾客名称" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="客户城市" name="city">
                        <a-input v-model:value="formData.city" placeholder="请输入客户城市" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系人：" name="contact">
                        <a-input v-model:value="formData.contact" placeholder="请输入联系人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系方式：" name="contactType">
                        <a-input v-model:value="formData.contactType" placeholder="请输入联系方式" allow-clear />
                    </a-form-item>
                </a-col>

                <a-col :span="24">
                    <a-form-item label="产品情况说明" name="productAsk">
                        <a-input v-model:value="formData.productAsk" placeholder="请输入购买产品情况说明（包括名称、型号、规格等）"
                            allow-clear />
                    </a-form-item>
                </a-col>

                <!-- <a-table style="width:100%" :columns="columns" :dataSource="dataSource" :row-key="record => record.id" :pagination="false" :bordered="false" :size="middle">
                    <template #bodyCell="{ column, record }">
                        <template v-if="['assessmentResult', 'assessmentSuggestion'].includes(column.dataIndex)">
                            <a-input v-model:value="record[column.dataIndex]"  allow-clear />
                        </template>
</template>
</a-table> -->
                <a-table style="width:100%" bordered :columns="columns" :data-source="dataSource"
                    :row-key="(record) => record.itemKey">
                    <!-- 自定义列内容 -->
                    <template #bodyCell="{ column, record }">
                        <template v-if="['score'].includes(column.dataIndex)">
                            <a-input v-model:value="record[column.dataIndex]" allow-clear @change="handleScoreChange" />
                        </template>
                        <template v-if="['ask'].includes(column.dataIndex)">
                            <a-textarea v-model:value="record[column.dataIndex]" allow-clear />
                        </template>
                    </template>
                    <!-- 自定义表格页脚 -->
                    <template #footer>
                        <div class="table-footer">
                            <a-form-item label="合计得分" :label-col="{ span: 6 }" :wrapper-col="{ span: 18 }">
                                <a-input v-model:value="formData.totalScore" placeholder="请输入合计得分" />
                            </a-form-item>
                            <a-form-item label="评价结果" :label-col="{ span: 6 }" :wrapper-col="{ span: 18 }">
                                <a-radio-group v-model:value="formData.evaluationResult" style="width: 100%">
                                    <a-row>
                                        <a-col :span="6">
                                            <a-radio :value="0">很满意 100-90分</a-radio>
                                        </a-col>
                                        <a-col :span="6">
                                            <a-radio :value="1">满意 89-80分</a-radio>
                                        </a-col>
                                        <a-col :span="6">
                                            <a-radio :value="2">不太满意 79-60分</a-radio>
                                        </a-col>
                                        <a-col :span="6">
                                            <a-radio :value="3">不满意 59-0分</a-radio>
                                        </a-col>
                                    </a-row>
                                </a-radio-group>
                                <!-- <a-textarea v-model:value="formData.evaluationResult" placeholder="请输入评价结果" /> -->
                            </a-form-item>
                        </div>
                    </template>
                </a-table>
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizAfterSalesReturnVisitRecordForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizAfterSalesReturnVisitRecordApi from '@/api/biz/bizAfterSalesReturnVisitRecordApi'
import bizAfterSalesReturnVisitPlanApi from '@/api/biz/bizAfterSalesReturnVisitPlanApi'
import bizAfterSalesCustomersApi from '@/api/biz/bizAfterSalesCustomersApi'
import bizAfterSalesCustomerRecordApi from '@/api/biz/bizAfterSalesCustomerRecordApi'
import dayjs from 'dayjs'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({
    totalScore: 0,
    evaluationResult: ''
})
const submitLoading = ref(false)
// const dataSource = ref([{
//     assessmentItem: '产品质量',
//     assessmentContent: '包装评价（10分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '外观评价（10分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '性能评价（10分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '说明书内容（10分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '市场接受度（5分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '价格竞争力（5分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentItem: '服务',
//     assessmentContent: '业务员的仪容及整体表现（3分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '本司送货人员的配合度（3分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '本司话务员的工作表现（3分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '服务的及时性评价（3分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '本司跟单联络员的整体表现（3分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '服务的有效性评价（3分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '本司处理客户投诉之态度、效率评价（12分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentItem: '有害物质',
//     assessmentContent: '产品有害物质是否符合要求（10分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentItem: '交付',
//     assessmentContent: '交付及时性的评价（5分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentContent: '交付可靠性的评价（5分）',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentItem: '合计得分',
//     assessmentResult: '',
//     assessmentSuggestion: ''
// },
// {
//     assessmentItem: '评价结果'
// }

// ])
// const columns = [
//     {
//         title: '评估项目',
//         dataIndex: 'assessmentItem',
//         align: 'center',
//         rowSpan: 4
//     },
//     {
//         title: '评估内容',
//         dataIndex: 'assessmentContent',
//         align: 'center'
//     },
//     {
//         title: '客户评分',
//         dataIndex: 'assessmentResult',
//         align: 'center'
//     },
//     {
//         title: '评估建议',
//         dataIndex: 'assessmentSuggestion',
//         align: 'center'
//     }
// ]


const columns = [
    {
        title: "项目",
        dataIndex: "projectName",
        key: "projectName",
    },
    {
        title: "满意程度",
        dataIndex: "satisfaction",
        key: "satisfaction",
        width: "20%",
    },
    {
        title: "客户评分",
        dataIndex: "score",
        key: "score",
        width: "10%",
        scopedSlots: { customRender: "score" },
    },
    {
        title: "建议和要求",
        dataIndex: "ask",
        key: "ask",
        width: "50%",
        scopedSlots: { customRender: "ask" },
    },
]

const dataSource = ref([
    
    {
        projectName: "产品",
        satisfaction: "包装评价（10分）",
        score: "",
        ask: "",
    },
    {
        projectName: "产品",
        satisfaction: "外观评价（10分）",
        score: "",
        ask: "",
    },
    {
        projectName: "产品",
        satisfaction: "性能评价（10分）",
        score: "",
        ask: "",
    },
    {
        projectName: "产品",
        satisfaction: "说明书内容（10分）",
        score: "",
        ask: "",
    },
    {
        projectName: "产品",
        satisfaction: "市场接受度（5分）",
        score: "",
        ask: "",
    },
    {
        projectName: "产品",
        satisfaction: "价格竞争力（5分）",
        score: "",
        ask: "",
    },
    {
        projectName: "服务",
        satisfaction: "业务员的仪容及整体表现（3分）",
        score: "",
        ask: "",
    },
    {
        projectName: "服务",
        satisfaction: "本司送货人员的配合度（3分）",
        score: "",
        ask: "",
    },
    {
        projectName: "服务",
        satisfaction: "本司话务员的工作表现（3分）",
        score: "",
        ask: "",
    },
    {
        projectName: "服务",
        satisfaction: "服务的及时性评价（3分）",
        score: "",
        ask: "",
    },
    {
        projectName: "服务",
        satisfaction: "本司跟单联络员的整体表现（3分）",
        score: "",
        ask: "",
    },
    {
        projectName: "服务",
        satisfaction: "服务的有效性评价（3分）",
        score: "",
        ask: "",
    },
    {
        projectName: "服务",
        satisfaction: "本司处理客户投诉之态度.效率评价（12分）",
        score: "",
        ask: "",
    },
    {
        projectName: "服务",
        satisfaction: "产品有害物质是否符合要求（10分）",
        score: "",
        ask: "",
    },
    {
        projectName: "交易",
        satisfaction: "交付及时性的评价（5分）",
        score: "",
        ask: "",
    },
    {
        projectName: "交易",
        satisfaction: "交付可靠性的评价（5分）",
        score: "",
        ask: "",
    },
])


// 打开抽屉
const onOpen = (record) => {
    open.value = true
    getReturnVisitPlanList()
    console.log('record', record)
    getCustomersList();
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({},formData.value, recordData)
        getDetailData(record.id)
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
        dataSource.value.forEach((item,index)=>{
            item.sort = index+1;
        })
        formDataParam.bizAfterSalesCustomerRecordDetailList = dataSource.value
        bizAfterSalesCustomerRecordApi
            .bizAfterSalesCustomerRecordSubmitForm(formDataParam)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}
const planList = ref([])
//获取回访计划列表
const getReturnVisitPlanList = () => {
    bizAfterSalesReturnVisitPlanApi.bizAfterSalesReturnVisitPlanList().then(res => {
        planList.value = res;
    })
}

const handleScoreChange = () => {
    formData.value.totalScore = 0
    dataSource.value.forEach(item => {
        if (item.score) {
            formData.value.totalScore += parseFloat(item.score)
        }
    })
    if (formData.value.totalScore >= 90 && formData.value.totalScore <= 100) {
        formData.value.evaluationResult = 0
    } else if (formData.value.totalScore >= 80 && formData.value.totalScore < 90) {
        formData.value.evaluationResult = 1
    } else if (formData.value.totalScore >= 60 && formData.value.totalScore < 80) {
        formData.value.evaluationResult = 2
    } else if (formData.value.totalScore >= 0 && formData.value.totalScore < 60) {
        formData.value.evaluationResult = 3
    }
}

//获取客户列表
const custermersList = ref([])
const getCustomersList = () => {
    bizAfterSalesCustomersApi.bizAfterSalesCustomersList().then(res => {
        custermersList.value = res || []
    })
}

//获取详情
const detailData = ref([])
const getDetailData = (id) => {
    console.log(id,'id')
    bizAfterSalesCustomerRecordApi.bizAfterSalesCustomerRecordDetail({visitId:id}).then(res => {
        console.log(res,'res')
        detailData.value = res || []
        if (detailData.value.bizAfterSalesCustomerRecordDetailList) {
            dataSource.value = detailData.value.bizAfterSalesCustomerRecordDetailList
        }
        handleScoreChange();
        formData.value = Object.assign({},formData.value, detailData.value)
    })
}

// 抛出函数
defineExpose({
    onOpen
})
</script>

<style scoped lang="less">
.table-footer {
    padding: 16px;
    background-color: #f0f2f5;
}
</style>
