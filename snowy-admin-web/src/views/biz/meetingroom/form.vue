<template>
    <xn-form-container
        :title="formData.id ? '编辑会议室管理' : '增加会议室管理'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal" :label-col="{style:{width:'120px'}}">
            <a-form-item label="会议室名称：" name="mtName">
                <a-input v-model:value="formData.mtName" placeholder="请输入会议室名称" allow-clear />
            </a-form-item>
            <a-form-item label="会议室容纳人数：" name="mtPeoplenum">
                <a-input v-model:value="formData.mtPeoplenum" placeholder="请输入会议室容纳人数" allow-clear />
            </a-form-item>
            <a-form-item label="会议室地址：" name="mtAddress">
                <a-input v-model:value="formData.mtAddress" placeholder="请输入会议室地址" allow-clear />
            </a-form-item>
            <a-form-item label="会议室设备：" name="mtFacility">
                <a-input v-model:value="formData.mtFacility" placeholder="请输入会议室设备" allow-clear />
            </a-form-item>
            <a-form-item label="会议室描述：" name="mtDes">
                <a-input v-model:value="formData.mtDes" placeholder="请输入会议室描述" allow-clear />
            </a-form-item>
            <a-form-item label="会议室状态：" name="mtStatus">
                <a-switch v-model:checked="formData.mtStatus" />
                <!-- <a-input v-model:value="formData.mtStatus" placeholder="请输入会议室状态(0;未启用 1:启用)" allow-clear /> -->
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizMeetingRoomForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizMeetingRoomApi from '@/api/biz/bizMeetingRoomApi'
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
            formData.value = Object.assign({}, recordData);
            formData.value.mtStatus = recordData.mtStatus === 1 ? true : false;
        }else{
            formData.value.mtStatus = true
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
        mtName:[{ required, message: '请输入会议室名称', trigger: 'blur' }],
        mtPeoplenum:[{ required, message: '请输入会议室容纳人数', trigger: 'blur' }],
        mtAddress:[{ required, message: '请输入会议室地址', trigger: 'blur' }]
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            formDataParam.mtStatus = formDataParam.mtStatus ? 1 : 0;
            bizMeetingRoomApi
                .bizMeetingRoomSubmitForm(formDataParam, formDataParam.id)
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
