<template>
    <xn-form-container
        :title="formData.id ? '编辑质量管理_任务执行_模块管理' : '增加质量管理_任务执行_模块管理'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="生产工单ID：" name="processOrderId">
                        <a-input v-model:value="formData.processOrderId" placeholder="请输入生产工单ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品编码：" name="productNumber">
                        <a-input v-model:value="formData.productNumber" placeholder="请输入产品编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品名称：" name="productName">
                        <a-input v-model:value="formData.productName" placeholder="请输入产品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品规格：" name="productSpecification">
                        <a-input v-model:value="formData.productSpecification" placeholder="请输入产品规格" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检定义模板ID：" name="modelId">
                        <a-input v-model:value="formData.modelId" placeholder="请输入质检定义模板ID" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工序名称：" name="processName">
                        <a-input v-model:value="formData.processName" placeholder="请输入工序名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检计划名称：" name="inspectionName">
                        <a-input v-model:value="formData.inspectionName" placeholder="请输入质检计划名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检项目名称：" name="projectName">
                        <a-input v-model:value="formData.projectName" placeholder="请输入质检项目名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="上控制限：" name="limitUp">
                        <a-input v-model:value="formData.limitUp" placeholder="请输入上控制限" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="下控制限：" name="limitDown">
                        <a-input v-model:value="formData.limitDown" placeholder="请输入下控制限" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="单位：" name="abbreviation">
                        <a-input v-model:value="formData.abbreviation" placeholder="请输入单位" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="判定结果：" name="judgmentResult">
                        <a-input v-model:value="formData.judgmentResult" placeholder="请输入判定结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="图片是否上传：" name="isImageUpload">
                        <a-input v-model:value="formData.isImageUpload" placeholder="请输入图片是否上传" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检测工具：" name="checkTool">
                        <a-input v-model:value="formData.checkTool" placeholder="请输入检测工具" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="显示SPC：" name="showSpc">
                        <a-input v-model:value="formData.showSpc" placeholder="请输入显示SPC" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检类型1(首检)：" name="qualityCheckTypeFirst">
                        <a-input v-model:value="formData.qualityCheckTypeFirst" placeholder="请输入质检类型1(首检)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="是否必须1：" name="isRequiredFirst">
                        <a-input v-model:value="formData.isRequiredFirst" placeholder="请输入是否必须1" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样本数量1：" name="sampleQuanityFirst">
                        <a-input v-model:value="formData.sampleQuanityFirst" placeholder="请输入样本数量1" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="触发类型1：" name="triggerTypeFirst">
                        <a-input v-model:value="formData.triggerTypeFirst" placeholder="请输入触发类型1" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="间隔时间1：" name="intervalTimeFirst">
                        <a-input v-model:value="formData.intervalTimeFirst" placeholder="请输入间隔时间1" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检类型2(巡检)：" name="qualityCheckTypePatrol">
                        <a-input v-model:value="formData.qualityCheckTypePatrol" placeholder="请输入质检类型2(巡检)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="是否必须2：" name="isRequiredPatrol">
                        <a-input v-model:value="formData.isRequiredPatrol" placeholder="请输入是否必须2" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样本数量2：" name="sampleQuanityPatrol">
                        <a-input v-model:value="formData.sampleQuanityPatrol" placeholder="请输入样本数量2" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="触发类型2：" name="triggerTypePatrol">
                        <a-input v-model:value="formData.triggerTypePatrol" placeholder="请输入触发类型2" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="间隔时间2：" name="intervalTimePatrol">
                        <a-input v-model:value="formData.intervalTimePatrol" placeholder="请输入间隔时间2" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检类型3(自检)：" name="qualityCheckTypeSelf">
                        <a-input v-model:value="formData.qualityCheckTypeSelf" placeholder="请输入质检类型3(自检)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="是否必须3：" name="isRequiredSelf">
                        <a-input v-model:value="formData.isRequiredSelf" placeholder="请输入是否必须3" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样本数量3：" name="sampleQuanitySelf">
                        <a-input v-model:value="formData.sampleQuanitySelf" placeholder="请输入样本数量3" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="触发类型3：" name="triggerTypeSelf">
                        <a-input v-model:value="formData.triggerTypeSelf" placeholder="请输入触发类型3" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="间隔时间3：" name="intervalTimeSelf">
                        <a-input v-model:value="formData.intervalTimeSelf" placeholder="请输入间隔时间3" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质检类型4(末检)：" name="qualityCheckTypeFinal">
                        <a-input v-model:value="formData.qualityCheckTypeFinal" placeholder="请输入质检类型4(末检)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="是否必须4：" name="isRequiredFinal">
                        <a-input v-model:value="formData.isRequiredFinal" placeholder="请输入是否必须4" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样本数量4：" name="sampleQuanityFinal">
                        <a-input v-model:value="formData.sampleQuanityFinal" placeholder="请输入样本数量4" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="触发类型4：" name="triggerTypeFinal">
                        <a-input v-model:value="formData.triggerTypeFinal" placeholder="请输入触发类型4" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="间隔时间4：" name="intervalTimeFinal">
                        <a-input v-model:value="formData.intervalTimeFinal" placeholder="请输入间隔时间4" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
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

<script setup name="bizQualityManagmentInspectionTaskForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizQualityManagmentInspectionTaskApi from '@/api/qms/bizQualityManagmentInspectionTaskApi'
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
            formData.value = Object.assign({}, recordData)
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
            bizQualityManagmentInspectionTaskApi
                .bizQualityManagmentInspectionTaskSubmitForm(formDataParam, formDataParam.id)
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
