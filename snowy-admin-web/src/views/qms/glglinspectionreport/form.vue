<template>
    <xn-form-container
        :title="formData.id ? '编辑质量管理-顶古山检验报告' : '增加质量管理-顶古山检验报告'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
				<a-col :span="12">
                    <a-form-item label="样品编号" name="sampleNumber">
                        <a-input v-model:value="formData.sampleNumber" placeholder="请输入样品编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验结论：" name="conclusion">
                        <a-input v-model:value="formData.conclusion" placeholder="请输入检验结论" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="丝径备注：" name="sjBz">
                        <a-input v-model:value="formData.sjBz" placeholder="请输入丝径备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="丝径判断：" name="sjPd">
                        <a-input v-model:value="formData.sjPd" placeholder="请输入丝径判断" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="丝径结果：" name="sjJg">
                        <a-input v-model:value="formData.sjJg" placeholder="请输入丝径结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="断条备注：" name="dtBz">
                        <a-input v-model:value="formData.dtBz" placeholder="请输入断条备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="断条判断：" name="dtPd">
                        <a-input v-model:value="formData.dtPd" placeholder="请输入断条判断" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="断条结果：" name="dtJg">
                        <a-input v-model:value="formData.dtJg" placeholder="请输入断条结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="水分备注：" name="sfBz">
                        <a-input v-model:value="formData.sfBz" placeholder="请输入水分备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="水分判断：" name="sfPd">
                        <a-input v-model:value="formData.sfPd" placeholder="请输入水分判断" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="水分结果：" name="sfJg">
                        <a-input v-model:value="formData.sfJg" placeholder="请输入水分结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="杂质备注：" name="zzBz">
                        <a-input v-model:value="formData.zzBz" placeholder="请输入杂质备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="杂质判断：" name="zzPd">
                        <a-input v-model:value="formData.zzPd" placeholder="请输入杂质判断" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="杂质结果：" name="zzJg">
                        <a-input v-model:value="formData.zzJg" placeholder="请输入杂质结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="气味备注：" name="qwBz">
                        <a-input v-model:value="formData.qwBz" placeholder="请输入气味备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="气味判断：" name="qwPd">
                        <a-input v-model:value="formData.qwPd" placeholder="请输入气味判断" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="气味结果：" name="qwJg">
                        <a-input v-model:value="formData.qwJg" placeholder="请输入气味结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="色泽备注：" name="szBz">
                        <a-input v-model:value="formData.szBz" placeholder="请输入色泽备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="色泽判断：" name="szPd">
                        <a-input v-model:value="formData.szPd" placeholder="请输入色泽判断" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="色泽结果：" name="szJg">
                        <a-input v-model:value="formData.szJg" placeholder="请输入色泽结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="形态备注：" name="xtBz">
                        <a-input v-model:value="formData.xtBz" placeholder="请输入形态备注" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="形态判断：" name="xtPd">
                        <a-input v-model:value="formData.xtPd" placeholder="请输入形态判断" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="形态结果：" name="xtOutcome">
                        <a-input v-model:value="formData.xtOutcome" placeholder="请输入形态结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结果：" name="testResults">
                        <a-input v-model:value="formData.testResults" placeholder="请输入结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检测项目：" name="testItems">
                        <a-input v-model:value="formData.testItems" placeholder="请输入检测项目" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验方式：" name="inspectionMethod">
                        <a-input v-model:value="formData.inspectionMethod" placeholder="请输入检验方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验员证号：" name="inspectorId">
                        <a-input v-model:value="formData.inspectorId" placeholder="请输入检验员证号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验员级别：" name="inspectorLevel">
                        <a-input v-model:value="formData.inspectorLevel" placeholder="请输入检验员级别" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验人：" name="username">
                        <a-input v-model:value="formData.username" placeholder="请输入检验人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品类别：" name="productCategory">
                        <a-input v-model:value="formData.productCategory" placeholder="请输入产品类别" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产地址：" name="productionAddress">
                        <a-input v-model:value="formData.productionAddress" placeholder="请输入生产地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产许可证：" name="productionLicenseNumber">
                        <a-input v-model:value="formData.productionLicenseNumber" placeholder="请输入生产许可证" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产商：" name="manufacturers">
                        <a-input v-model:value="formData.manufacturers" placeholder="请输入生产商" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="批次产量：" name="batchYield">
                        <a-input v-model:value="formData.batchYield" placeholder="请输入批次产量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样品数量：" name="samplesNumber">
                        <a-input v-model:value="formData.samplesNumber" placeholder="请输入样品数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样品来源：" name="source">
                        <a-input v-model:value="formData.source" placeholder="请输入样品来源" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验标准：" name="inspectionStandards">
                        <a-input v-model:value="formData.inspectionStandards" placeholder="请输入检验标准" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="加工工艺：" name="process">
                        <a-input v-model:value="formData.process" placeholder="请输入加工工艺" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物料：" name="material">
                        <a-input v-model:value="formData.material" placeholder="请输入物料" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="样品名称：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入样品名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产日期：" name="productionDate">
                        <a-date-picker v-model:value="formData.productionDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择生产日期" style="width: 100%" />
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

<script setup name="qmsGlglInspectionReportForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import qmsGlglInspectionReportApi from '@/api/qms/qmsGlglInspectionReportApi'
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
            qmsGlglInspectionReportApi
                .qmsGlglInspectionReportSubmitForm(formDataParam, formDataParam.id)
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
