<template>
    <xn-form-container title="保养" :width="800" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <div class="text-right form-title">
            <a-button type="primary" @click="save">保存</a-button>
            <a-button @click="addrow">添加一行</a-button>
        </div>
        <a-table :columns="columns" :dataSource="formData.bizEquipmentResultDetailList">
            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'pointDetailName'">
                    <a-input v-model:value="record[column.dataIndex]" />
                </template>
                <template v-if="column.dataIndex === 'pointDetailResult'">
                    <a-select style="width: 100%" v-model:value="record[column.dataIndex]"
                        :options="[{ label: '异常', value: 0 }, { label: '正常', value: 1 }]"></a-select>
                </template>
                <template v-if="column.dataIndex === 'pointDetailValue'">
                    <a-textarea v-model:value="record[column.dataIndex]" :autosize="{ minRows: 1, maxRows: 5 }" />
                </template>
            </template>
        </a-table>

    </xn-form-container>
</template>

<script setup name="bizEquipmentInspectionTaskForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
import bizEquipmentResultDetailApi from '@/api/biz/bizEquipmentResultDetailApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
    },
    {
        title: '保养项目',
        dataIndex: 'pointDetailName',
        align: 'center',
    },
    {
        title: '保养结果',
        dataIndex: 'pointDetailResult',
        align: 'center',
    },
    {
        title: '保养记录',
        dataIndex: 'pointDetailValue',
        align: 'center',
    },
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
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
}
// 获取检查结果列表
// const getResultList = () => {
//     bizEquipmentResultDetailApi.bizEquipmentResultDetailList({ pointId: formData.value.id }).then(res => {
//         formData.value.resultList = res
//     })
// }

// 添加一行
const addrow = () => {
    formData.value.bizEquipmentResultDetailList.push({
        pointDetailName: '',
        pointDetailResult: 1,
        pointDetailValue: '',
        id:'',
        resultId:formData.value.bizEquipmentResultDetailList[0].resultId
    })
}

// 验证并提交数据
const save = () => {
    submitLoading.value = true
    bizEquipmentResultDetailApi.bizEquipmentResultDetailSubmit(formData.value.bizEquipmentResultDetailList).then(res => {
        onClose()
        emit('successful')
    }).finally(() => {
        submitLoading.value = false
    })
    // formRef.value.validate().then(() => {
    //     submitLoading.value = true
    //     const formDataParam = cloneDeep(formData.value)
    //     bizEquipmentInspectionTaskApi
    //         .bizEquipmentInspectionTaskSubmitForm(formDataParam, formDataParam.id)
    //         .then(() => {
    //             onClose()
    //             emit('successful')
    //         })
    //         .finally(() => {
    //             submitLoading.value = false
    //         })
    // })
}
// 抛出函数
defineExpose({
    onOpen
})
</script>

<style lang="less" scoped>
.form-title {
    margin-bottom: 20px;
}

.text-right {
    text-align: right;

}
</style>
