<template>
    <xn-form-container :title="formData.id ? '编辑采购合同' : '增加采购合同'" :width="800" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="合同名称：" name="contractName">
                        <a-input v-model:value="formData.contractName" placeholder="请输入合同名称（必填）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同编号：" name="contractNo">
                        <a-input v-model:value="formData.contractNo" placeholder="自动生成合同编号" readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同金额：" name="amount">
                        <a-input-number v-model:value="formData.amount" style="width:100%" placeholder="请输入合同金额"
                            addon-after="元" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="税率：" name="taxRate">
                        <a-input v-model:value="formData.taxRate" placeholder="请输入税率" addon-after="%" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="收支方向：" name="direction">
                        <!-- <a-input v-model:value="formData.direction" placeholder="请输入收支方向（收入类/支出类/其他）" allow-clear /> -->
                        <a-radio-group v-model:value="formData.direction">
                            <a-radio :value="1">收入类</a-radio>
                            <a-radio :value="2">支出类</a-radio>
                            <a-radio :value="3">其他</a-radio>
                        </a-radio-group>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="责任人：" name="responsibleUser">
                        <!-- <a-input v-model:value="formData.responsibleUser" placeholder="请输入责任人（选人控件）" allow-clear /> -->
                        <a-select v-model:value="formData.responsibleUser" placeholder="请输入项目负责人" >
                            <a-select-option v-for="item in userList" :key="item.id" :value="item.id">{{ item.name }}</a-select-option>
                         </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结算方式：" name="paymentMethod">
                        <a-select v-model:value="formData.paymentMethod" :options="paymentMethodList"
                            placeholder="请选择结算方式" />
                        <!-- <a-input v-model:value="formData.paymentMethod" placeholder="请输入结算方式（字典项）" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="重要性：" name="priority">
                        <a-select v-model:value="formData.priority" :options="priorityList" placeholder="请选择重要性" />
                        <!-- <a-input v-model:value="formData.priority" placeholder="请输入重要性（字典项）" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同类型：" name="contractType">
                        <a-select v-model:value="formData.contractType" :options="contractTypeList"
                            placeholder="请选择合同类型" />
                        <!-- <a-input v-model:value="formData.contractType" placeholder="请输入合同类型（字典项）" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同签订日期：" name="signDate">
                        <a-date-picker v-model:value="formData.signDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择合同签订日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="开始日期：" name="startDate">
                        <a-date-picker v-model:value="formData.startDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择开始日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="结束日期：" name="endDate">
                        <a-date-picker v-model:value="formData.endDate" value-format="YYYY-MM-DD HH:mm:ss"
                            placeholder="请选择结束日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同状态：" name="status">
                        <a-select v-model:value="formData.status" :options="statusList" placeholder="请选择合同状态" />
                        <!-- <a-input v-model:value="formData.status" placeholder="请输入合同状态（字典项）" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合同附件：" name="attachment">
                        <a-upload v-model:file-list="formData.attachment" :custom-request="customRequestLocal"
                            :show-upload-list="{ showDownloadIcon: true, showRemoveIcon: true }">
                            <a-button>
                                <upload-outlined></upload-outlined>
                                选择文件
                            </a-button>
                            <template #removeIcon>
                                <DeleteOutlined @click="handleClick" />
                            </template>
                        </a-upload>
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="合同主要内容：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入合同主要内容（多行文本框）" allow-clear />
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

<script setup name="purchaseContractForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import purchaseContractApi from '@/api/srm/purchaseContractApi'
import fileApi from '@/api/dev/fileApi'
import tool from '@/utils/tool'
import bizUserApi from '@/api/biz/bizUserApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
// 获取结算方式字典
const paymentMethodList = tool.dictList('PAYMENT_METHOD')
// 获取重要性字典
const priorityList = tool.dictList('PRIORITY')
// 获取合同类型字典
const contractTypeList = tool.dictList('SRM_CONTRACT_TYPE')
// 获取合同状态字典
const statusList = tool.dictList('CONTRACT_STATUS')
// 获取用户列表
const userList = ref([])

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    }
    getUserList();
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
        purchaseContractApi
            .purchaseContractSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}

// 获取用户列表
const getUserList = () => {
    bizUserApi.userSelector().then((res) => {
        userList.value = res.records;
    })
}

const uploadLoading = ref(false)
// 上传本地文件
const customRequestLocal = (data) => {

    uploadLoading.value = true
    const fileData = new FormData()
    fileData.append('file', data.file)
    fileApi
        .fileUploadDynamicReturnUrl(fileData)
        .then((res) => {
            data.onSuccess(res, data.file)

        }).catch((err) => {
            data.onError(err, err, data.file)
        })
        .finally(() => {
            uploadLoading.value = false
        })
}

// 抛出函数
defineExpose({
    onOpen
})
</script>
