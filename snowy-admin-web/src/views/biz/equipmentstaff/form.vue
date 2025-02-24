<template>
    <xn-form-container :title="formData.id ? '编辑设备人员信息' : '增加设备人员信息'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <!-- <a-form-item label="基本信息ID：" name="equipmentInfoId">
                <a-input v-model:value="formData.equipmentInfoId" placeholder="请输入基本信息ID" allow-clear />
            </a-form-item> -->
            <a-form-item label="人员账号" name="account" :labelCol="{ style: { width: '80px' } }">
                <a-input v-model:value="formData.account" readonly placeholder="请选择人员账号" allow-clear>
                    <template #suffix>
                        <a-tooltip title="点击查看人员账号">
                            <SearchOutlined style="color: rgba(0, 0, 0, 0.45)" @click="userRef.onOpen(formData)" />
                        </a-tooltip>
                    </template>
                </a-input>
            </a-form-item>

            <a-form-item label="人员姓名" name="staffName" :labelCol="{ style: { width: '80px' } }">
                <a-input v-model:value="formData.staffName" placeholder="人员姓名" allow-clear readonly />
            </a-form-item>
            <a-form-item label="联系电话" name="staffPhone" :labelCol="{ style: { width: '80px' } }">
                <a-input v-model:value="formData.staffPhone" placeholder="请输入联系电话" allow-clear readonly />
            </a-form-item>
            <a-form-item label="职位" name="position" :labelCol="{ style: { width: '80px' } }">
                <a-select v-model:value="formData.position" placeholder="请选择职位">
                    <a-select-option v-for="item in personPositionList" :key="item.dictValue" :value="item.dictValue">{{
                        item.name
                    }}</a-select-option>
                </a-select>
            </a-form-item>
            <a-form-item label="设备" name="equipmentInfoIds" :labelCol="{ style: { width: '80px' } }">
                <a-select v-model:value="formData.equipmentInfoIds" placeholder="请选择设备" show-search
                    optionFilterProp="label" mode="multiple">
                    <a-select-option v-for=" item in equipmentInfoList" :label="item.equipmentName" :key="item.id"
                        :value="item.id">{{
                            item.equipmentName
                        }}</a-select-option>
                </a-select>
            </a-form-item>
            <!-- <a-form-item label="证书地址：" name="certificateUrl" :labelCol="{ style: { width: '80px' } }">
                <a-input v-model:value="formData.certificateUrl" placeholder="请输入证书地址" allow-clear />
            </a-form-item> -->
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
import tool from '@/utils/tool'
import { required } from '@/utils/formRules'
import bizEquipmentStaffApi from '@/api/biz/bizEquipmentStaffApi'
import bizEquipmentBasicInfoApi from '@/api/biz/bizEquipmentBasicInfoApi'
import userForm from '@/components/modalSelect/userSelect.vue'

// 抽屉状态
const open = ref(false)
const userRef = ref()
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const equipmentInfoList = ref([]);// 设备列表
const personPositionList = tool.dictTypeList('PERSONNEL_POSITION');// 人员职位
// 打开抽屉
const onOpen = async (record) => {
    getEquipmentList()
    open.value = true
    if (record) {
        // let recordData = await getEquipmentStaffDetail(record.id)
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        if (recordData.position || recordData.position === 0) {
            formData.value.position = recordData.position.toString()
        }
        formData.value.equipmentInfoIds = recordData.equipmentIds
        console.log(recordData)
    }
}
const getEquipmentList = () => {
    bizEquipmentBasicInfoApi.bizEquipmentBasicInfList({}).then(res => {
        equipmentInfoList.value = res

    }
    )
}
const getEquipmentStaffDetail = (id) => {
    return bizEquipmentStaffApi.bizEquipmentStaffDetail({ id })
}
getEquipmentList();
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
    account: [required('请选择人员账号')],
    staffName: [required('请输入人员姓名')],

}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        if (formDataParam.position === 0 || formDataParam.position) {
            formDataParam.position = Number(formDataParam.position)
        }
        formDataParam.staffPhone = formDataParam.staffPhone ? formDataParam.staffPhone.trim() : ''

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
    formData.value.staffPhone = val.phone;
    formData.value.staffId = val.id;
    formData.value.account = val.account;
    if (formData.value.account) {
        formRef.value.clearValidate("account")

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
