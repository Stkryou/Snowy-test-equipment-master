<template>
    <xn-form-container title="巡检明细" :width="800" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <a-table :columns="columns" :dataSource="formData.bizEquipmentResultDetailList" :scroll="{x:'800'}">
            <template #bodyCell="{ column, record, index,text }">
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'pointDetailResult'">
                    <a-tag :color="text==1?'green':'red'">{{text==1?'正常':'异常' }}</a-tag>

                </template>
                <!-- <template v-if="column.dataIndex === 'pointDetailResult'">
                    <a-select style="width: 100%" v-model:value="record[column.dataIndex]"
                        :options="[{ label: '异常', value: 0 }, { label: '正常', value: 1 }]"></a-select>
                </template>
                <template v-if="column.dataIndex === 'pointDetailValue'">
                    <a-textarea v-model:value="record[column.dataIndex]" :autosize="{ minRows: 1, maxRows: 5 }" />
                </template> -->
            </template>
        </a-table>

    </xn-form-container>
</template>

<script setup name="bizEquipmentInspectionTaskForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
import bizEquipmentResultDetailApi from '@/api/biz/bizEquipmentResultDetailApi'
import color from '@/utils/color'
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
        title: '巡检名称',
        dataIndex: 'pointDetailName',
        align: 'center',
    },
    
    // {
    //     title: '巡检人',
    //     dataIndex: 'userName',
    //     align: 'center',
    // },
    {
        title: '巡检结果',
        dataIndex: 'pointDetailResult',
        align: 'center',
    },
    {
        title: '巡检记录',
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
