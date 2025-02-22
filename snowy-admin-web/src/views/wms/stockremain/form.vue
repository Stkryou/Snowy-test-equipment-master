<template>
    <xn-form-container
        :title="formData.id ? '编辑库存表' : '增加库存表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="物料id：" name="materialId">
                <a-input v-model:value="formData.materialId" placeholder="请输入物料id" allow-clear />
            </a-form-item>
            <a-form-item label="数量：" name="qty">
                <a-input v-model:value="formData.qty" placeholder="请输入数量" allow-clear />
            </a-form-item>
            <a-form-item label="单价：" name="price">
                <a-input v-model:value="formData.price" placeholder="请输入单价" allow-clear />
            </a-form-item>
            <a-form-item label="入库日期：" name="strInDate">
                <a-date-picker v-model:value="formData.strInDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择入库日期" style="width: 100%" />
            </a-form-item>
            <a-form-item label="入库单ID：" name="billId">
                <a-input v-model:value="formData.billId" placeholder="请输入入库单ID" allow-clear />
            </a-form-item>
            <a-form-item label="扩展信息：" name="extJson">
                <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="stockRemainForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import stockRemainApi from '@/api/wms/stockRemainApi'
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
            stockRemainApi
                .stockRemainSubmitForm(formDataParam, formDataParam.id)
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
