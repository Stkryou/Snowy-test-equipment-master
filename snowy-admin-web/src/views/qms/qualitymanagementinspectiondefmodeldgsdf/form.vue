<template>
    <xn-form-container
        :title="formData.id ? '编辑质量管理-顶古山淀粉检验报告' : '增加质量管理-顶古山淀粉检验报告'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="样品编码：" name="sampleNumber">
                        <a-input v-model:value="formData.sampleNumber" placeholder="请输入样品编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检测结论：" name="jcJl">
                        <a-input v-model:value="formData.jcJl" placeholder="请输入检测结论" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="PH值检验方法：" name="phJyff">
                        <a-input v-model:value="formData.phJyff" placeholder="请输入PH值检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="白度蓝光反射率检验方法：" name="bdlgfslJyff">
                        <a-input v-model:value="formData.bdlgfslJyff" placeholder="请输入白度蓝光反射率检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="细度检验方法：" name="xdJyff">
                        <a-input v-model:value="formData.xdJyff" placeholder="请输入细度检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="斑点检验方法：" name="bdJyff">
                        <a-input v-model:value="formData.bdJyff" placeholder="请输入斑点检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="灰分检验方法：" name="hfJyff">
                        <a-input v-model:value="formData.hfJyff" placeholder="请输入灰分检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="水分检验方法：" name="sfJyff">
                        <a-input v-model:value="formData.sfJyff" placeholder="请输入水分检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="杂质检验方法：" name="zzJyff">
                        <a-input v-model:value="formData.zzJyff" placeholder="请输入杂质检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="气味检验方法：" name="qwJyff">
                        <a-input v-model:value="formData.qwJyff" placeholder="请输入气味检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="滋味检验方法：" name="zwJyff">
                        <a-input v-model:value="formData.zwJyff" placeholder="请输入滋味检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="色泽和形态检验方法：" name="szxtJyff">
                        <a-input v-model:value="formData.szxtJyff" placeholder="请输入色泽和形态检验方法" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="PH值判定：" name="phPd">
                        <a-input v-model:value="formData.phPd" placeholder="请输入PH值判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="白度蓝光反射率判定：" name="bdlgfslPd">
                        <a-input v-model:value="formData.bdlgfslPd" placeholder="请输入白度蓝光反射率判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="细度判定：" name="xdPd">
                        <a-input v-model:value="formData.xdPd" placeholder="请输入细度判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="斑点判定：" name="bdPd">
                        <a-input v-model:value="formData.bdPd" placeholder="请输入斑点判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="灰分判定：" name="hfPd">
                        <a-input v-model:value="formData.hfPd" placeholder="请输入灰分判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="水分判定：" name="sfPd">
                        <a-input v-model:value="formData.sfPd" placeholder="请输入水分判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="杂质判定：" name="zzPd">
                        <a-input v-model:value="formData.zzPd" placeholder="请输入杂质判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="气味判定：" name="qwPd">
                        <a-input v-model:value="formData.qwPd" placeholder="请输入气味判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="滋味判定：" name="zwPd">
                        <a-input v-model:value="formData.zwPd" placeholder="请输入滋味判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="色泽和形态判定：" name="szxtPd">
                        <a-input v-model:value="formData.szxtPd" placeholder="请输入色泽和形态判定" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="PH值检测结果：" name="phJg">
                        <a-input v-model:value="formData.phJg" placeholder="请输入PH值检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="白度蓝光反射率检测结果：" name="bdlgfslJg">
                        <a-input v-model:value="formData.bdlgfslJg" placeholder="请输入白度蓝光反射率检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="细度检测结果：" name="xdJg">
                        <a-input v-model:value="formData.xdJg" placeholder="请输入细度检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="斑点检测结果：" name="bdJg">
                        <a-input v-model:value="formData.bdJg" placeholder="请输入斑点检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="灰分检测结果：" name="hfJg">
                        <a-input v-model:value="formData.hfJg" placeholder="请输入灰分检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="水分检测结果：" name="sfJg">
                        <a-input v-model:value="formData.sfJg" placeholder="请输入水分检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="杂质检测结果：" name="zzJg">
                        <a-input v-model:value="formData.zzJg" placeholder="请输入杂质检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="气味检测结果：" name="qwJg">
                        <a-input v-model:value="formData.qwJg" placeholder="请输入气味检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="滋味检测结果：" name="zwJg">
                        <a-input v-model:value="formData.zwJg" placeholder="请输入滋味检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="色泽和形态检测结果：" name="szxtJcjg">
                        <a-input v-model:value="formData.szxtJcjg" placeholder="请输入色泽和形态检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检测结论：" name="testSummary">
                        <a-input v-model:value="formData.testSummary" placeholder="请输入检测结论" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检测结果：" name="testingResult">
                        <a-input v-model:value="formData.testingResult" placeholder="请输入检测结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验方式：" name="inspectionMethod">
                        <a-input v-model:value="formData.inspectionMethod" placeholder="请输入检验方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验员级别：" name="inspectorLevel">
                        <a-input v-model:value="formData.inspectorLevel" placeholder="请输入检验员级别" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品类别：" name="productType">
                        <a-input v-model:value="formData.productType" placeholder="请输入产品类别" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产许可证号：" name="productionLicenseNumber">
                        <a-input v-model:value="formData.productionLicenseNumber" placeholder="请输入生产许可证号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="本批总产量：" name="ultimateProduction">
                        <a-input v-model:value="formData.ultimateProduction" placeholder="请输入本批总产量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样品来源：" name="sampleSource">
                        <a-input v-model:value="formData.sampleSource" placeholder="请输入样品来源" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="加工工艺：" name="processingTechnic">
                        <a-input v-model:value="formData.processingTechnic" placeholder="请输入加工工艺" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="抽样检验日期：" name="dateOfSurvey">
                        <a-date-picker v-model:value="formData.dateOfSurvey" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择抽样检验日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="批次/生产日期：" name="productionDate">
                        <a-date-picker v-model:value="formData.productionDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择批次/生产日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验项目：" name="inspectionItem">
                        <a-input v-model:value="formData.inspectionItem" placeholder="请输入检验项目" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验员证号：" name="inspectorId">
                        <a-input v-model:value="formData.inspectorId" placeholder="请输入检验员证号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验员：" name="inspector">
                        <a-input v-model:value="formData.inspector" placeholder="请输入检验员" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产地址：" name="productionAddress">
                        <a-input v-model:value="formData.productionAddress" placeholder="请输入生产地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产商：" name="producer">
                        <a-input v-model:value="formData.producer" placeholder="请输入生产商" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样品数量：" name="sampleQuantity">
                        <a-input v-model:value="formData.sampleQuantity" placeholder="请输入样品数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验标准：" name="inspectionStandard">
                        <a-input v-model:value="formData.inspectionStandard" placeholder="请输入检验标准" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="质量等级：" name="qualityGrade">
                        <a-input v-model:value="formData.qualityGrade" placeholder="请输入质量等级" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="配料：" name="dosing">
                        <a-input v-model:value="formData.dosing" placeholder="请输入配料" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样品名称：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入样品名称" allow-clear />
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

<script setup name="qualityManagementInspectionDefModelDgsdfForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import qualityManagementInspectionDefModelDgsdfApi from '@/api/qms/qualityManagementInspectionDefModelDgsdfApi'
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
            qualityManagementInspectionDefModelDgsdfApi
                .qualityManagementInspectionDefModelDgsdfSubmitForm(formDataParam, formDataParam.id)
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
