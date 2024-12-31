<template>
    <xn-form-container :title="formData.id ? '编辑设备人员信息' : '增加设备人员信息'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
            <!-- <a-form-item label="基本信息ID：" name="equipmentInfoId">
                <a-input v-model:value="formData.equipmentInfoId" placeholder="请输入基本信息ID" allow-clear />
            </a-form-item> -->
            <a-input v-model:value="formData.staffId" readonly placeholder="请选择人员编号" allow-clear>
                <template #suffix>
                    <a-tooltip title="点击查看人员编号">
                        <SearchOutlined style="color: rgba(0, 0, 0, 0.45)" @click="userRef.onOpen(formData)" />
                    </a-tooltip>
                </template>
            </a-input>
            <a-form-item label="人员姓名" name="staffName">
                <a-input v-model:value="formData.staffName" placeholder="人员姓名" allow-clear readonly />
            </a-form-item>
            <a-form-item label="联系电话" name="staffPhone">
                <a-input v-model:value="formData.staffPhone" placeholder="请输入联系电话" allow-clear readonly />
            </a-form-item>
            <a-form-item label="职位" name="position">
                <a-select v-model:value="formData.position" placeholder="请选择职位">
                    <a-select-option v-for="item in personPositionList" :key="item.value" :value="item.value">{{
                        item.label
                    }}</a-select-option>
                </a-select>
            </a-form-item>
            <a-form-item label="证书地址：" name="certificateUrl">
                <a-input v-model:value="formData.certificateUrl" placeholder="请输入证书地址" allow-clear readonly />
            </a-form-item>

            <a-form-item label="扩展信息：" name="extJson">
                <a-textarea v-model:value="formData.extJson" placeholder="请输入请输入备注" allow-clear />
            </a-form-item>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
    <userForm ref="userRef" @successful="getUser" />
</template>

<script setup name="bizEquipmentStaffForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentStaffApi from '@/api/biz/bizEquipmentStaffApi'
import userForm from '@/components/modalSelect/userSelect.vue'
const personPositionList = tool.dictTypeList('PERSONNEL_POSITION')
// 抽屉状态
const open = ref(false)
const userRef = ref()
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
    staffId: [required('请输入人员编号')],
    staffName: [required('请输入人员姓名')]
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizEquipmentStaffApi
            .bizEquipmentStaffSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}
const getUser = (val) => {
    formData.value.staffName = val.name;
    formData.value.staffPhone = val.phone;
    formData.value.staffId = val.id;
    if (formData.value.staffId) {
        formRef.value.clearValidate("staffId")

    }
    if (formData.value.staffName) {
        formRef.value.clearValidate("staffName")

    }
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
