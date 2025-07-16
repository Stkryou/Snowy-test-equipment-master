<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP混凝土检验记录' : '增加ERP混凝土检验记录'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="取样日期：" name="samplingDate">
                        <a-date-picker v-model:value="formData.samplingDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择取样日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工程名称：" name="projectName">
                        <a-input v-model:value="formData.projectName" placeholder="请输入工程名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结构部位：" name="component">
                        <a-input v-model:value="formData.component" placeholder="请输入结构部位" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="施工方式：" name="constructionMethod">
                        <a-input v-model:value="formData.constructionMethod" placeholder="请输入施工方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="强度等级：" name="strengthGrade">
                        <a-input v-model:value="formData.strengthGrade" placeholder="请输入强度等级" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产线：" name="productionLine">
                        <a-input v-model:value="formData.productionLine" placeholder="请输入生产线" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="组数：" name="numberOfSamples">
                        <a-input v-model:value="formData.numberOfSamples" placeholder="请输入组数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="设计坍落度(mm)：" name="designedSlumpMm">
                        <a-input v-model:value="formData.designedSlumpMm" placeholder="请输入设计坍落度(mm)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实测坍落度(mm)：" name="measuredSlumpMm">
                        <a-input v-model:value="formData.measuredSlumpMm" placeholder="请输入实测坍落度(mm)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="和易性：" name="workability">
                        <a-input v-model:value="formData.workability" placeholder="请输入和易性" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="龄期(d)：" name="curingAgeDays">
                        <a-input v-model:value="formData.curingAgeDays" placeholder="请输入龄期(d)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="单个强度(MPa)：" name="individualStrengthMpa">
                        <a-input v-model:value="formData.individualStrengthMpa" placeholder="请输入单个强度(MPa)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="代表值(MPa)：" name="representativeStrengthMpa">
                        <a-input v-model:value="formData.representativeStrengthMpa" placeholder="请输入代表值(MPa)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="实验人：" name="testedBy">
                        <a-input v-model:value="formData.testedBy" placeholder="请输入实验人" allow-clear />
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

<script setup name="erpConcreteTestingForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpConcreteTestingApi from '@/api/erp/erpConcreteTestingApi'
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
            erpConcreteTestingApi
                .erpConcreteTestingSubmitForm(formDataParam, formDataParam.id)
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
