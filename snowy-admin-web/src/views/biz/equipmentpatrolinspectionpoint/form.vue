<template>
    <xn-form-container :title="formData.id ? '编辑设备巡检点' : '增加设备巡检点'" :width="1200" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-tabs v-model:activeKey="activeKey">
            <a-tab-pane key="1" tab="基础信息">
                <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
                    <a-form-item label="巡检点编号：" name="patrolInspectionPointNumber">
                        <!-- <a-input v-model:value="formData.patrolInspectionPointNumber" placeholder="请输入巡检点编号" allow-clear /> -->
                        <a-input-search v-model:value="formData.patrolInspectionPointNumber" placeholder="请选择巡检点编号"
                            enter-button @search="formPatorRef.onOpen(formData)" />
                    </a-form-item>
                    <a-form-item label="巡检点名称：" name="patrolInspectionPointName">
                        <a-input v-model:value="formData.patrolInspectionPointName" placeholder="请输入巡检点名称"
                            allow-clear />
                    </a-form-item>
                    <a-form-item label="巡检点状态：" name="pointStatus">
                        <!-- <a-input v-model:value="formData.pointStatus" placeholder="请输入巡检点状态" allow-clear /> -->
                        <a-switch v-model:checked="formData.pointStatus" />
                    </a-form-item>
                </a-form>
            </a-tab-pane>
            <a-tab-pane key="2" tab="巡检项目" force-render>
                <!-- <snowy-form-design /> -->
                <a-button type="primary" @click="addPatrolItem" style="margin-bottom: 16px">
                    <template #icon><plus-outlined /></template>
                    新增巡检
                </a-button>
                <a-table :columns="columns" :data-source="formData.pointDetailAddParamList" :pagination="false">
                    <template #bodyCell="{ column, record, index }">
                        <template v-if="column.dataIndex === 'itemName'">
                            <a-input v-model:value="record.itemName" placeholder="请输入巡检项目"></a-input>
                        </template>
                        <template v-if="column.dataIndex === 'inspectionWay'">
                            <a-input v-model:value="record.inspectionWay" placeholder="请输入巡检方式"></a-input>
                        </template>
                        <template v-if="column.dataIndex === 'inspectionTool'">
                            <a-input v-model:value="record.inspectionTool" placeholder="请输入巡检工具"></a-input>
                        </template>
                        <template v-if="column.dataIndex === 'isMustInspection'">
                            <a-switch v-model:checked="record.isMustInspection" />
                        </template>
                        <template v-if="column.dataIndex === 'operation'">
                            <a-button type="link"
                                @click="() => { formData.pointDetailAddParamList.splice(index, 1) }">删除</a-button>
                        </template>
                    </template>
                </a-table>
            </a-tab-pane>
        </a-tabs>

        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
        <FormPatrol ref="formPatorRef" @successful="onSuccessful" />
    </xn-form-container>
</template>

<script setup name="bizEquipmentPatrolInspectionPointForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentPatrolInspectionPointApi from '@/api/biz/bizEquipmentPatrolInspectionPointApi'
import FormPatrol from './formPatrol.vue'
import  {message} from 'ant-design-vue'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const activeKey = ref('1')
const dataSource = ref([])
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const formPatorRef = ref()
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        formData.value.pointStatus = formData.value.pointStatus ? true : false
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
    patrolInspectionPointNumber: [{ required: true, message: '请输入巡检点编号', trigger: 'blur,change' }],
    patrolInspectionPointName: [{ required: true, message: '请输入巡检点名称', trigger: 'blur,change' }],
    pointStatus: [{ required: true, message: '请选择巡检点状态', trigger: 'blur,change' }]
}
const columns = [
    {
        title: '巡检项目',
        dataIndex: 'itemName',
        editable: true,
        editableTrigger: 'click',
        align: 'center'
    },
    {
        title: '巡检方式',
        dataIndex: 'inspectionWay',
        editable: true,
        editableTrigger: 'click',
        align: 'center'
    },
    {
        title: '巡检工具',
        dataIndex: 'inspectionTool',
        editable: true,
        editableTrigger: 'click',
        align: 'center'
    },
    {
        title: '是否必检',
        dataIndex: 'isMustInspection'
    },
    {
        title: '操作',
        dataIndex: 'operation',
        width: 100,
        align: 'center'
    }
]
const addPatrolItem = () => {
    formData.value.pointDetailAddParamList = formData.value.pointDetailAddParamList || []
    formData.value.pointDetailAddParamList.push({
        itemName: '',
        inspectionWay: '',
        inspectionTool: '',
        isMustInspection: true,
        operation: true
    })
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        formDataParam.pointStatus = formDataParam.pointStatus ? 1 : 0

        // formDataParam.pointDetailAddParamList = arr;   
        console.log(formDataParam)
        if (!formDataParam.pointDetailAddParamList) {
            message.error('请至少选择一项巡检项目')
            submitLoading.value = false
        } else {
            formDataParam.pointDetailAddParamList.forEach((item) => {
                item.isMustInspection = item.isMustInspection ? 1 : 0
                delete item.operation
            })
            bizEquipmentPatrolInspectionPointApi
                .bizEquipmentPatrolInspectionPointSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        }

    })
}

// 回显数据
const onSuccessful = (data, list) => {
    formData.value.equipmentIdList = data;
    let arr = []
    list.forEach((item) => {
        arr.push(item.equipmentNumber)
    })
    formData.value.patrolInspectionPointNumber = arr.join(',')
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
