<template>
    <xn-form-container
        title="巡检执行"
        :width="800"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <div class="form-title">计划名称：{{ formData.scheduleName }}</div>
        <a-table ref="tableRef" :columns="columns" :dataSource="pointList" bordered>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'pointResult'">
                    <span v-if="record.pointResult === 0">正常</span>
                    <span v-if="record.pointResult >0">异常项:{{ record.pointResult }}项</span>
                </template>
                <template v-if="column.dataIndex === 'operation'">
                    <a-button type="link" @click="taskRef.onOpen(record)">巡检</a-button>
                </template>
            </template>
        </a-table>
        <taskForm ref="taskRef" @successful="getResultList(formData.id)"/>
    </xn-form-container>
</template>

<script setup name="bizEquipmentInspectionTaskForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
    import taskForm from './taskform.vue'
    import bizEquipmentResultApi from '@/api/biz/bizEquipmentResultApi'
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    const taskRef = ref()
    const tableRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)
    const pointList = ref([])
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
        },
        {
            title:'节点名称',
            dataIndex:'pointName',
            align:'center',
        },
        {
            title:'巡检人',
            dataIndex:'userName',
            align:'center',
        },
        {
            title:'巡检时间',
            dataIndex:'inspectionTime',
            align:'center',
        },
        {
            title:'巡检结果',
            dataIndex:'pointResult',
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
            console.log(formData.value)
            if(formData.value.id){
                				console.log('准备调用 getResultList，taskRef:', taskRef.value)

                getResultList(formData.value.id)
            }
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
    // 通过任务获取设备点
    const getResultList = (value) => {
        bizEquipmentResultApi.bizEquipmentResultList({taskId:value}).then(res=>{
            console.log(res,'res')
            pointList.value = res;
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
