<template>
    <xn-form-container
        :title="formData.id ? '编辑成品检验记录' : '增加成品检验记录'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="送检日期：" name="submissionDate">
                        <a-date-picker v-model:value="formData.submissionDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择送检日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品编码：" name="productCode">
                        <a-input v-model:value="formData.productCode" placeholder="请输入产品编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品名称：" name="productName">
                        <a-input v-model:value="formData.productName" placeholder="请输入产品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格型号：" name="specificationsMouduels">
                        <a-input v-model:value="formData.specificationsMouduels" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="订单数量：" name="orderQuantity">
                        <a-input v-model:value="formData.orderQuantity" placeholder="请输入订单数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="送检数量：" name="quantityInspection">
                        <a-input v-model:value="formData.quantityInspection" placeholder="请输入送检数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验方式：" name="inspectionMethod">
                        <a-input v-model:value="formData.inspectionMethod" placeholder="请输入检验方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验单号：" name="inspectionOrderNumber">
                        <a-input v-model:value="formData.inspectionOrderNumber" placeholder="请输入检验单号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="抽检数：" name="inspectionNumber">
                        <a-input v-model:value="formData.inspectionNumber" placeholder="请输入抽检数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验项目：" name="inspectionItem">
                        <a-input v-model:value="formData.inspectionItem" placeholder="请输入检验项目" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="不良原因：" name="defectCause">
                        <a-input v-model:value="formData.defectCause" placeholder="请输入不良原因" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="不良数：" name="defectQuantity">
                        <a-input v-model:value="formData.defectQuantity" placeholder="请输入不良数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="判定：" name="decide">
                        <a-select
							v-model:value="formData.decide"
							placeholder="请选择判定"
							:options="decideOptions"
							allow-clear
						/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="处理结论：" name="processingConclusion">
                        <a-select
							v-model:value="formData.processingConclusion"
							placeholder="请选择处理结论"
							:options="conclusionOptions"
							allow-clear
						/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验值：" name="testValue">
                        <a-input v-model:value="formData.testValue" placeholder="请输入检验值" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验设备：" name="inspectionEquipment">
                        <a-input v-model:value="formData.inspectionEquipment" placeholder="请输入检验设备" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验完成日期：" name="completionDate">
                        <a-date-picker v-model:value="formData.completionDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择检验完成日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验员：" name="inspector">
                        <a-input v-model:value="formData.inspector" placeholder="请输入检验员" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备注：" name="remark">
                        <a-input v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>  
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizErpFinishProductInspectionRecordForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizErpFinishProductInspectionRecordApi from '@/api/erp/bizErpFinishProductInspectionRecordApi'
    import tool from '@/utils/tool'
	
    const conclusionOptions = tool.dictTypeList('处理结论').map((item) => {
        return {
            value: item['dictValue'],
            label: item['name']
        }
    })
    const decideOptions = tool.dictTypeList('结论').map((item) => {
        return {
            value: item['dictValue'],
            label: item['name']
        }
    })
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)

    // 打开抽屉
    const onOpen = (record) => {
        open.value = true
       
        if (record) {
            let recordData = cloneDeep(record)
            let data = Object.assign({}, recordData)
            formData.value.productOrderNumber = data.id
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
            bizErpFinishProductInspectionRecordApi
                .bizErpFinishProductInspectionRecordSubmitForm(formDataParam, formDataParam.id)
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
