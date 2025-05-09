<template>
    <xn-form-container
        :title="formData.id ? '编辑外部通讯录' : '增加外部通讯录'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="名称：" name="name">
                <a-input v-model:value="formData.name" placeholder="请输入名称" allow-clear />
            </a-form-item>
            <a-form-item label="性别：" name="sex">
                <!-- <a-input v-model:value="formData.sex" placeholder="请输入性别" allow-clear /> -->
                <a-radio-group v-model:value="formData.sex">
                    <a-radio name="sex" :value="0">男</a-radio>
                    <a-radio name="sex" :value="1">女</a-radio>
                </a-radio-group>
            </a-form-item>
            <a-form-item label="地址：" name="address">
                <a-input v-model:value="formData.address" placeholder="请输入地址" allow-clear />
            </a-form-item>
            <a-form-item label="电话：" name="phone">
                <a-input v-model:value="formData.phone" placeholder="请输入电话" allow-clear />
            </a-form-item>
            <a-form-item label="手机号：" name="mobilePhone">
                <a-input v-model:value="formData.mobilePhone" placeholder="请输入手机号" allow-clear/>
            </a-form-item>
            <a-form-item label="职位：" name="position">
                <a-input v-model:value="formData.position" placeholder="请输入职位" allow-clear />
            </a-form-item>
            <a-form-item label="工作单位：" name="org">
                <a-input v-model:value="formData.org" placeholder="请输入工作单位" allow-clear />
            </a-form-item>
            <a-form-item label="身份证号：" name="idCard">
                <a-input v-model:value="formData.idCard" placeholder="请输入身份证号" allow-clear />
            </a-form-item>
            <a-form-item label="备注：" name="remark">
                <a-textarea v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizAddressBookForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizAddressBookApi from '@/api/biz/bizAddressBookApi'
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
	 // 手机号验证规则
	 const validateMobilePhone = (rule, value, callback) => {
        if (!value) {
            return callback(new Error('请输入手机号'))
        }
        // 手机号正则表达式
        const reg = /^1[3-9]\d{9}$/
        if (reg.test(value)) {
            callback()
        } else {
            callback(new Error('请输入正确的手机号格式'))
        }
    }
    // 默认要校验的
    const formRules = {
        name:[{required,message:'请输入姓名',trigger:'blur'}],
        sex:[{required,message:'请选择性别',trigger:'blur'}],
        mobilePhone:[{required,message:'请输入手机号',trigger:'blur'},
			{ validator: validateMobilePhone, trigger: 'blur' }
		],
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            bizAddressBookApi
                .bizAddressBookSubmitForm(formDataParam, formDataParam.id)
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
