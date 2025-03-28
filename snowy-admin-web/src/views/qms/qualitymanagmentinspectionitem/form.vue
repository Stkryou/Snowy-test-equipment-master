<template>
    <xn-form-container
        :title="formData.id ? '编辑质检明细小项表' : '增加质检明细小项表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-row :gutter="16">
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
                    <a-form-item label="是否显示SPC：" name="showSpc">
                        <a-input v-model:value="formData.showSpc" placeholder="请输入是否显示SPC" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="模板ID：" name="modelId">
                        <a-input v-model:value="formData.modelId" placeholder="请输入模板ID" allow-clear />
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

<script setup name="qualityManagmentInspectionItemForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import qualityManagmentInspectionItemApi from '@/api/qms/qualityManagmentInspectionItemApi'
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
            qualityManagmentInspectionItemApi
                .qualityManagmentInspectionItemSubmitForm(formDataParam, formDataParam.id)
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
