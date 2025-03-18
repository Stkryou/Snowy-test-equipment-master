<template>
    <xn-form-container :title="formData.id ? '编辑工序' : '增加工序'" :width="700" v-model:open="open" :destroy-on-close="true"
        @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="工序编码：" name="processCode">
                        <a-input v-model:value="formData.processCode" placeholder="系统自动生成" allow-clear readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工序名称：" name="processName">
                        <a-input v-model:value="formData.processName" placeholder="请输入工序名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="工序描述" name="processDesc">
                        <a-input v-model:value="formData.processDesc" placeholder="请输入作工序描述" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="是否启用：" name="enabled">
                        <a-radio-group v-model:value="formData.enabled" name="enabled">
                            <a-radio :value="true">是</a-radio>
                            <a-radio :value="false">否</a-radio>
                        </a-radio-group>
                    </a-form-item>
                    <!-- <a-form-item label="1：启用   0：停用：" name="enabled">
                        <a-input v-model:value="formData.enabled" placeholder="请输入1：启用   0：停用" allow-clear />
                    </a-form-item> -->
                </a-col>
                <a-col :span="12">
                    <a-form-item label="是否工序检：" name="processCheck">
                        <a-radio-group v-model:value="formData.processCheck" name="enabled">
                            <a-radio :value="true">是</a-radio>
                            <a-radio :value="false">否</a-radio>
                        </a-radio-group>
                    </a-form-item>

                    <!-- <a-form-item label="1：启用   0：停用：" name="enabled">
                        <a-input v-model:value="formData.enabled" placeholder="请输入1：启用   0：停用" allow-clear />
                    </a-form-item> -->
                </a-col>
                <a-col :span="24">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear :row='4' />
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

<script setup name="bizMesProcessForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizMesProcessApi from '@/api/biz/bizMesProcessApi'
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
    formData.value.enabled = true
    formData.value.processCheck = true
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
    processName: [{ required, message: '请输入工序名称', trigger: 'blur' }],
    enabled: [{ required, message: '请选择是否启用', trigger: 'blur' }],
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizMesProcessApi
            .bizMesProcessSubmitForm(formDataParam, formDataParam.id)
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
