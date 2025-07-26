<template>
    <xn-form-container
        title="投诉处理"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal" :label-col="{style: {width: '100px'}}">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="产品线：" name="productLine">
                        <a-input v-model:value="formData.productLine" placeholder="请输入产品线" allow-clear  readonly/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="区域：" name="region">
                        <a-input v-model:value="formData.region" placeholder="请输入区域" allow-clear  readonly/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="产品型号：" name="productInfo">
                        <a-input v-model:value="formData.productInfo" placeholder="请输入产品型号" allow-clear  readonly/>
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="12">
                    <a-form-item label="反馈人：" name="createUserName">
                        <a-input v-model:value="formData.createUserName" allow-clear readonly/>
                    </a-form-item>
                </a-col> -->
                
                <a-col :span="12">
                    <a-form-item label="负责人：" name="superintendent">
                        <a-input v-model:value="formData.superintendent" placeholder="请输入负责人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="状态：" name="status">
                     <a-select v-model:value="formData.status">
							<a-select-option v-for="item in statusList" :key="item.value" :value="item.value" :label="item.name">  {{
								item.name
							}}</a-select-option>
						</a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="关闭时间：" name="closedDate">
                        <a-date-picker v-model:value="formData.closedDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择关闭时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="问题描述：" name="content">
                        <a-textarea :rows="4" v-model:value="formData.content" placeholder="请输入问题描述" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="跟进状况：" name="followStatus">
                        <a-textarea  :rows="4" v-model:value="formData.followStatus" placeholder="请输入跟进状况" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="原因：" name="reason">
                        <a-textarea  rows="4" v-model:value="formData.reason" placeholder="请输入原因" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="改善对策：" name="correctiveAction">
                        <a-textarea  rows="4" v-model:value="formData.correctiveAction" placeholder="请输入改善对策" allow-clear />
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
    import afterSalesComplaintApi from '@/api/crm/afterSalesComplaintApi'
     const statusList = ref([
		{ name: '待处理', value: 0 },
		{ name: '处理中', value: 1 },
		{ name: '已完成', value: 2 },
		{ name: '已取消', value: 3 }
	])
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
        followStatus: [required('请输入跟进状况')],
        reason: [required('请输入原因')],
        correctiveAction: [required('请输入改善对策')],
        superintendent: [required('请输入负责人')],
        status: [required('请选择状态')],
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
