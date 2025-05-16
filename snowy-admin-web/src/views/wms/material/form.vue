<template>
    <xn-form-container :title="formData.id ? '编辑物料档案' : '增加物料档案'" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="24">
                <a-col :span="12" v-if="formData.id">
                    <a-form-item label="物料编码：" name="materialCode">
                        <a-input v-model:value="formData.materialCode" placeholder="请输入物料编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物料名称：" name="materialName">
                        <a-input v-model:value="formData.materialName" placeholder="请输入物料名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物料类别：" name="materialType">
                        <a-select v-model:value="formData.materialType" placeholder="请选择物料类别"
                            :options="materialTypeOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <!-- <a-form-item label="物料条码：" name="materialBarCode" v-if="formData.id">
                <a-input v-model:value="formData.materialBarCode" placeholder="请输入物料条码" allow-clear />
            </a-form-item> -->
                    <a-form-item label="规格型号：" name="materialSpecification">
                        <a-input v-model:value="formData.materialSpecification" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物料单位：" name="materialUnit">
                        <a-select v-model:value="formData.materialUnit" placeholder="请选择物料单位"
                            :options="materialUnitOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="服务范围：" name="serviceArea">
                        <a-select v-model:value="formData.serviceArea" placeholder="请选择服务范围"
                            :options="serviceAreaOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">

                    <a-form-item label="供应商级别：" name="supplierLevel">
                        <a-select v-model:value="formData.supplierLevel" placeholder="请选择供应商级别"
                            :options="supplierLevelOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="企业性质：" name="enterpriseProperty">
                        <a-select v-model:value="formData.enterpriseProperty" placeholder="请选择企业性质"
                            :options="enterprisePropertyOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="最大库存：" name="maxStock">
                        <a-input-number style="width: 100%;" :min="0" :precision="2" v-model:value="formData.maxStock"
                            placeholder="请输入最大库存" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="最小库存：" name="maxStock">
                        <a-input-number style="width: 100%;" :min="0" :precision="2" v-model:value="formData.minStock"
                            placeholder="请输入最小库存" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <!-- <a-form-item label="最近进价：" name="latestPurchasePrice">
                <a-input-number style="width: 100%;" :min="0" :precision="2"
                    v-model:value="formData.latestPurchasePrice" placeholder="请输入最近进价" allow-clear />
            </a-form-item>
            <a-form-item label="最近出价：" name="latestBid">
                <a-input-number style="width: 100%;" :min="0" :precision="2" v-model:value="formData.latestBid"
                    placeholder="请输入最近出价" allow-clear />
            </a-form-item> -->
                    <a-form-item label="备注：" name="note">
                        <a-textarea v-model:value="formData.note" placeholder="请输入备注" allow-clear row="4" />
                    </a-form-item>
                </a-col>
                <!-- <a-form-item label="扩展信息：" name="extJson">
                <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
            </a-form-item> -->
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="wmsMaterialForm">
import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import wmsMaterialApi from '@/api/wms/wmsMaterialApi'
import { message } from 'ant-design-vue'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const serviceAreaOptions = ref([])
const materialTypeOptions = ref([])
const materialUnitOptions = ref([])
const supplierLevelOptions = ref([])
const enterprisePropertyOptions = ref([])

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    }
    serviceAreaOptions.value = tool.dictList('SERVICE_AREA')
    materialTypeOptions.value = tool.dictList('MATERIAL_TYPE')
    materialUnitOptions.value = tool.dictList('MATERIAL_UNIT')
    supplierLevelOptions.value = tool.dictList('SUPPLIER_LEVEL')
    enterprisePropertyOptions.value = tool.dictList('ENTERPRISE_PROPERTY')
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
    // materialCode: [{ required: true, message: '物料编码不能为空' }],
    materialName: [{ required: true, message: '物料名称不能为空' }],
    materialType: [{ required: true, message: '物料类型不能为空' }],
    supplierLevel: [{ required: true, message: '供应商级别不能为空' }],
    enterpriseProperty: [{ required: true, message: '企业性质不能为空' }],
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        wmsMaterialApi
            .wmsMaterialSubmitForm(formDataParam, formDataParam.id)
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
