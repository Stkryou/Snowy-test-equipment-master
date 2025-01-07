<template>
    <xn-form-container
        title="巡检执行"
        :width="800"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <div class="form-title">计划名称：{{ formData.scheduleName }}</div>
        <a-table :columns="columns" :dataSource="formData.pointList" bordered>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'operation'">
                    <a-button type="link" @click="taskRef.onOpen(record)">巡检</a-button>
                </template>
            </template>
        </a-table>
        <taskForm ref="taskRef"/>
    </xn-form-container>
</template>

<script setup name="bizEquipmentInspectionTaskForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
    import taskForm from './taskform.vue'
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    const taskRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)

    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
        },
        {
            title:'节点名称',
            dataIndex:'patrolInspectionPointName',
            align:'center',
        },
        {
            title:'巡检人',
            dataIndex:'inspector',
            align:'center',
        },
        {
            title:'巡检时间',
            dataIndex:'inspectionTime',
            align:'center',
        },
        {
            title:'巡检结果',
            dataIndex:'inspectionResult',
            align:'center',
        },
        // {
        //     title:'巡检方式',
        //     dataIndex:'inspectionMethod',
        //     align:'center',
        // },
        {
            title:'操作',
            dataIndex:'operation',
            align:'center'
        }
    ]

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
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            bizEquipmentInspectionTaskApi
                .bizEquipmentInspectionTaskSubmitForm(formDataParam, formDataParam.id)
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

<style lang="less" scoped>
.form-title{
    margin-bottom:20px;
}
</style>
