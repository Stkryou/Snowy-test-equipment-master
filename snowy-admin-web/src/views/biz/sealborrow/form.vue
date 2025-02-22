<template>
    <xn-form-container
        :title="formData.id ? '归还印章借用' : '增加印章借用'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <a-form-item label="印章：" name="sealId" >
                <!-- <a-input v-model:value="formData.sealId" placeholder="请输入印章ID" allow-clear /> -->
                <!-- <a-input v-model:value="formData.sealId" readonly placeholder="请输入印章ID" allow-clear>
                    <template #suffix>
                        <a-tooltip title="点击选择印章">
                            <SearchOutlined style="color: rgba(0, 0, 0, 0.45)" @click="userRef.onOpen(formData)" />
                        </a-tooltip>
                    </template>
                </a-input> -->
                <a-select v-model:value="formData.sealId" placeholder="请选择印章">
                    <a-select-option v-for="item in sealList" :key="item.id" :value="item.id">{{item.sealName}}</a-select-option>
                </a-select>
            </a-form-item>
            <a-form-item label="借用人：" name="borrowId">
                <!-- <a-input v-model:value="formData.borrowId" placeholder="请输入借用人ID" allow-clear /> -->
                 <a-select v-model:value="formData.borrowId" placeholder="请选择借用人">
                    <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{item.name}}</a-select-option>
                </a-select>
            </a-form-item>
            <a-form-item label="借用时间：" name="borrowTime" v-if="!formData.id">
                <a-date-picker v-model:value="formData.borrowTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择借用时间" style="width: 100%" />
            </a-form-item>
            <a-form-item label="归还时间：" name="returnTime" v-if="formData.id">
                <a-date-picker v-model:value="formData.returnTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择归还时间" style="width: 100%" />
            </a-form-item>
            <a-form-item label="备注：" name="remark">
                <a-input v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizSealBorrowForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizSealBorrowApi from '@/api/biz/bizSealBorrowApi'
    import bizSealApi from '@/api/biz/bizSealApi'
    import bizUserApi from '@/api/biz/bizUserApi'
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
        sealId:[{ required, message: '请选择印章', trigger: 'blur' }],
        borrowId:[{required,message:'请选择借用人',trigger:'blur'}],
        borrowTime:[{required,message:'请选择借用时间',trigger:'blur'}],
        returnTime:[{required,message:'请选择归还时间',trigger:'blur'}]
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            bizSealBorrowApi
                .bizSealBorrowSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }

    const sealList = ref([])
    const getSealList = () => {
        bizSealApi.bizSealList().then(res=>{
            console.log(res)
            sealList.value = res;
        })
    }

    // 获取人员
    const userList = ref([])
    const getUserList = () => {
        bizUserApi.userSelector().then(res => {
            userList.value = res.records;
            console.log(res)
        })
    }
    getSealList();
    getUserList();
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
