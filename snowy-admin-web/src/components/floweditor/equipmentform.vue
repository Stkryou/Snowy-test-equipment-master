<template>
    <xn-form-container title="设备选择" :width="1200" :visible="visible" :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" layout="layout">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="设备代码" name="equipmentNumber">
                        <a-input style="width:190px" v-model:value="formData.equipmentNumber" placeholder="请输入设备代码"
                            allow-clear @pressEnter="tableRef.refresh(true)">
                        </a-input>
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="设备名称" name="equipmentName">
                        <a-input style="width:190px" v-model:value="formData.equipmentName" placeholder="请输入设备名称"
                            allow-clear @pressEnter="tableRef.refresh(true)" />
                    </a-form-item>
                </a-col>

                <a-col :span="4">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>

            </a-row>
        </a-form>
        <!-- <a-card  :style="{ marginTop: '16px' }"> -->

        <s-table ref="tableRef" :columns="columns" :data="loadData" bordered :row-key="(record) => record.id"
            :row-selection="rowSelection">

            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'stockQty'">
                    {{ record.stockQty ? record.stockQty : 0 }}
                </template>

            </template>
        </s-table>
        <template #footer>
            <a-space>
                <a-button type="primary" @click="onSubmit" :loading="submitLoading">确认</a-button>
                <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            </a-space>

        </template>
    </xn-form-container>
</template>

<script setup name="pchPlanForm">
import { cloneDeep } from 'lodash-es'
import { message } from 'ant-design-vue';
import equipmentApi from '@/api/biz/equipmentApi'
import tool from '@/utils/tool';
// 抽屉状态
const visible = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const tableRef = ref()
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        align: 'center',
        customRender: ({ index }) => {
            return index + 1
        }
    },

    {
        title: '设备编码',
        dataIndex: 'equipmentNumber',
        align: 'center'
    },
    {
        title: '设备名称',
        dataIndex: 'equipmentName',
        align: 'center'
    },
    {
        title: '所属分类',
        dataIndex: 'equipmentCategoryName',//todo添加字段
        align: 'center'
    },
    {
        title: '规格型号',
        dataIndex: 'equipmentSpecification',
        align: 'center'
    },
    {
        title: '单位',
        dataIndex: 'equipmentUnit',
        align: 'center'
    },

]
// 打开抽屉
const onOpen = (record) => {
    visible.value = true
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    }
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}

    setTimeout(() => {
        tableRef.value.clearRefreshSelected()
        visible.value = false

    }, 0)
}


// 重置
const reset = () => {
    formRef.value.resetFields()
    formData.value = {}
    tableRef.value.clearRefreshSelected()
}


const workData = ref()
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(formData.value)
    if (searchFormParam) {
        tool.trim(searchFormParam)
    }
    return equipmentApi.equipmentPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}

const rowSelection = {
    onChange: (selectedRowKeys, selectedRows) => {
        workData.value = selectedRows;
    },
    getCheckboxProps: (record) => ({
        disabled: record.name === 'Disabled User', // Column configuration not to be checked
        name: record.rawmaterialId,
    }),
    // type: 'radio',
    // allowCancelRadio: true,
};
// 验证并提交数据
const onSubmit = () => {

    if (workData.value == undefined || workData.value.length == 0) {
        return message.error("请选择设备");
    }
    const data = workData.value.map(item => {
        return {
            itemId: item.id,
            spec: item.equipmentSpecification,
            code: item.equipmentNumber,
            name: item.equipmentName,

        }
    })
    emit("successful", data);
    console.log(data, 'workData.value')
    onClose();
    workData.value = []
}
// 抛出函数
defineExpose({
    onOpen
})
</script>
