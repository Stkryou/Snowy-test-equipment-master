<template>
    <xn-form-container :title="formData.id ? '编辑用车登记' : '增加用车登记'" :width="700" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal" :labelCol="{ style: { width: '120px' } }">
            <a-form-item label="选择车辆：" name="carId">
                <a-input v-if="formData.carName" v-model:value="formData.carName" allow-clear />
                <a-button v-else type="primary" @click="carFormRef.onOpen()">选择车辆</a-button>
            </a-form-item>
            <a-form-item label="用车部门：" name="orgId">
                <!-- <a-input v-model:value="formData.ordId" placeholder="请输入用车人" allow-clear /> -->
                <a-tree-select v-model:value="formData.orgId" show-search style="width: 100%" @change="getOrd"
                    :dropdown-style="{ maxHeight: '400px', overflow: 'auto' }" placeholder="请选择部门" allow-clear
                    tree-default-expand-all :tree-data="treeData" tree-node-filter-prop="label" :field-names="{
                        children: 'children',
                        label: 'name',
                        value: 'id'
                    }">
                </a-tree-select>
            </a-form-item>
            <a-form-item label="用车人：" name="carUseId">
                <!-- <a-input v-model:value="formData.carUseName" placeholder="请输入用车人" allow-clear /> -->
                <a-tree-select v-model:value="formData.carUseId" show-search style="width: 100%" @change="getOrd"
                    :dropdown-style="{ maxHeight: '400px', overflow: 'auto' }" placeholder="请选择用车人" allow-clear
                    tree-default-expand-all :tree-data="userTreeData" tree-node-filter-prop="label" :field-names="{
                        children: 'children',
                        label: 'name',
                        value: 'id'
                    }">
                </a-tree-select>
            </a-form-item>
            
            <a-form-item label="出发位置：" name="carDepartureAddress">
                <a-input v-model:value="formData.carDepartureAddress" placeholder="请输入出发位置" allow-clear />
            </a-form-item>
            <a-form-item label="用车事由：" name="carReason">
                <a-input v-model:value="formData.carReason" placeholder="请输入用车事由" allow-clear />
            </a-form-item>
            <a-form-item label="用车开始日期：" name="carBeginDate">
                <a-date-picker v-model:value="formData.carBeginDate" value-format="YYYY-MM-DD HH:mm:ss" show-time
                    placeholder="请选择用车开始日期" style="width: 100%" />
            </a-form-item>
            <a-form-item label="用车结束时间：" name="carEndTime">
                <a-date-picker v-model:value="formData.carEndTime" value-format="YYYY-MM-DD HH:mm:ss" show-time
                    placeholder="请选择用车结束时间" style="width: 100%" />
            </a-form-item>
            
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
        <carForm ref="carFormRef" @successful="onCarSuccessful" />
    </xn-form-container>
</template>

<script setup name="bizRegistrationCarForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizRegistrationCarApi from '@/api/biz/bizRegistrationCarApi'
import carForm from './carform.vue'
import bizUserApi from '@/api/biz/bizUserApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const carFormRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const treeData = ref([])
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        getOrd(formData.value.orgId)
    }
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
const onCarSuccessful = (e)=>{
    formData.value.carId = e.id;
    formData.value.carName = e.carName;
}
// 默认要校验的
const formRules = {
    carId:[{ required: true, message: '请选择车辆', trigger: 'change' }],
    orgId:[{ required: true, message: '请选择用车部门', trigger: 'change' }],
    carUseId:[{ required: true, message: '请选择用车人', trigger: 'change' }],
    carDepartureAddress:[{ required: true, message: '请输入出发位置', trigger: 'blur' }],
    carReason:[{ required: true, message: '请输入用车事由', trigger: 'blur' }],
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        bizRegistrationCarApi
            .bizRegistrationCarSubmitForm(formDataParam, formDataParam.id)
            .then(() => {
                onClose()
                emit('successful')
            })
            .finally(() => {
                submitLoading.value = false
            })
    })
}
// 获取部门列表
const getOrdList = () => {
    bizUserApi.userOrgTreeSelector().then((res) => {
        if (res) {

            treeData.value = res
            // formRules.ordId = [required(), { type: 'array', required: true, message: '请选择用车部门', trigger: 'change' }]
            // formRef.value.setFields([{ name: 'ordId', options: ordList }])
        }
    })
}
const userTreeData = ref([])

const getOrd = (e) => {
    console.log(e, 'eeee')
    bizUserApi.userSelector({ orgId: e, size: 1000, current: 1 }).then((res) => {
        if (res) {
            console.log(res, 'res')
            userTreeData.value = res.records;
        }
    })
}



getOrdList()
// 抛出函数
defineExpose({
    onOpen
})
</script>
