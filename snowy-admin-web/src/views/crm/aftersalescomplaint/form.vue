<template>
    <xn-form-container
        :title="formData.id ? '新增投诉' : '编辑投诉'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal" :label-col="{style: {width: '100px'}}">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="产品线：" name="productLine">
                        <a-input v-model:value="formData.productLine" placeholder="请输入产品线" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="区域：" name="region">
                        <a-input v-model:value="formData.region" placeholder="请输入区域" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品型号：" name="productInfo">
                        <a-input v-model:value="formData.productInfo" placeholder="请输入产品型号" allow-clear />
                    </a-form-item>
                </a-col>
               
                  <a-col :span="12">
                    <a-form-item label="反馈人：" name="name">
                        <a-input v-model:value="userInfo.name" allow-clear readonly/>
                    </a-form-item>
                </a-col>
                
                 <a-col :span="24">
                    <a-form-item label="问题描述：" name="content">
                        <a-textarea :rows="6" v-model:value="formData.content" placeholder="请输入问题描述" allow-clear />
                    </a-form-item>
                </a-col>
               
                
                <!-- <a-col :span="12">
                    <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
                    </a-form-item>
                </a-col> -->
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="afterSalesComplaintForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import { globalStore } from '@/store'
    import afterSalesComplaintApi from '@/api/crm/afterSalesComplaintApi'
    // 抽屉状态
    const open = ref(false)
    const store = globalStore()
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)
// 获取用户信息
	const userInfo = computed(() => {
		return store.userInfo
	})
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
        productLine:[required('请选择产品线')],
        region: [required('请选择区域')],
        productInfo: [required('请输入产品型号')],
        content: [required('请输入问题描述')],
        // name: [required('请输入跟进状况')],
        reason: [required('请输入原因')],
        correctiveAction: [required('请输入改善对策')],
        superintendent: [required('请输入负责人')],
        status: [required('请输入状态')],
        closedDate: [required('请选择关闭时间')]    
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            afterSalesComplaintApi
                .afterSalesComplaintSubmitForm(formDataParam, formDataParam.id)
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
