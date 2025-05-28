<template>
    <xn-form-container
        :title="formData.id ? '编辑设备-备品备件表' : '增加设备-备品备件表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="备件编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入备件编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备件名称：" name="name">
                        <a-input v-model:value="formData.name" placeholder="请输入备件名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="型号规格：" name="specification">
                        <a-input v-model:value="formData.specification" placeholder="请输入型号规格" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备件数量：" name="count">
                        <a-input v-model:value="formData.count" placeholder="请输入备件数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="单位：" name="unit">
                        <a-input v-model:value="formData.unit" placeholder="请输入单位" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="生产厂家：" name="manufacturer">
                        <a-input v-model:value="formData.manufacturer" placeholder="请输入生产厂家" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="是否为易损件：" name="isWear">
                        <!-- <a-input v-model:value="formData.isWear" placeholder="请输入是否为易损件" allow-clear />-->
						<select>

						</select>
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

<script setup name="equipmentBackPartsForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import equipmentBackPartsApi from '@/api/biz/bizEquipmentBackPartsApi'
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)

	const prefix = "BP"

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
	const handleInput = (e) => {
    	const value = e.target.value;
    	if (!formData.value.startsWith(prefix)) {
        	formData.value.number = prefix + value.replace(prefix, '');
    	}
	};
    // 默认要校验的
    const formRules = {
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            equipmentBackPartsApi
                .equipmentBackPartsSubmitForm(formDataParam, formDataParam.id)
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
