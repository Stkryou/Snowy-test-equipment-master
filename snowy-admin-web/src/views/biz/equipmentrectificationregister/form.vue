<template>
    <xn-form-container
        :title="formData.id ? '编辑整改登记' : '增加整改登记'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<a-form-item label="整改标题：" name="title">
                <a-input v-model:value="formData.title" placeholder="请输入标题名称" allow-clear />
            </a-form-item>
            <a-form-item label="点检结果：" name="equipmentResultId">
                <a-textarea v-model:value="formData.equipmentResultId" placeholder="请输入点检结果" allow-clear />
            </a-form-item>
			<a-form-item label="整改等级：" name="level">
  				<a-select v-model:value="formData.level">
    			<a-select-option value="紧急">紧急</a-select-option>
    			<a-select-option value="优先">优先</a-select-option>
				<a-select-option value="常规">常规</a-select-option>
  				</a-select>
			</a-form-item>
			<a-form-item label="整改点类型：" name="type">
  				<a-select v-model:value="formData.type">
    			<a-select-option value="设备点">设备点</a-select-option>
    			<a-select-option value="非设备点">非设备点</a-select-option>
  				</a-select>
			</a-form-item>
			<a-form-item label="整改状态：" name="rectificationStatus">
                <a-radio-group v-model:value="formData.rectificationStatus">
                    <a-radio :value="0">待整改</a-radio>
                    <a-radio :value="1">已整改</a-radio>
                </a-radio-group>
                <!-- <a-input v-model:value="formData.rectificationStatus" placeholder="请输入整改状态(0:待整改 1;已整改 )" allow-clear /> -->
            </a-form-item>
            <!-- <a-form-item label="扩展信息：" name="extJson">
                <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
            </a-form-item> -->
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizEquipmentRectificationRegisterForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizEquipmentRectificationRegisterApi from '@/api/biz/bizEquipmentRectificationRegisterApi'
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
        equipmentResultId:[{required:true,message:'请输入点检结果',trigger:'blur,trigger'}],
        rectificationStatus:[{required:true,message:'请选择整改状态',trigger:'blur,trigger'}]
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            bizEquipmentRectificationRegisterApi
                .bizEquipmentRectificationRegisterSubmitForm(formDataParam, formDataParam.id)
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
