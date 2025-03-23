<template>
    <xn-form-container title="物料选择" :width="1200" :visible="visible" :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" layout="layout">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="物料代码：" name="materialCode">
                        <a-input style="width:190px" v-model:value="formData.materialCode" placeholder="请输入物料代码"
                            allow-clear @pressEnter="tableRef.refresh(true)">
                        </a-input>
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="物料名称：" name="materialName">
                        <a-input style="width:190px" v-model:value="formData.materialName" placeholder="请输入物料名称"
                            allow-clear @pressEnter="tableRef.refresh(true)" />
                    </a-form-item>
                </a-col>

                <a-col :span="4">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                </a-col>
                <!-- <a-col :span="2">
                    <a-button><router-link to="/biz/baserawmaterial">新建物料</router-link></a-button>
                </a-col> -->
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
                <!-- <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('pchPlanEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['pchPlanEdit', 'pchPlanDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deletePchPlan(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('pchPlanDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template> -->
            </template>
        </s-table>
        <!-- </a-card> -->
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
import materialInfoApi from '@/api/biz/materialInfoApi'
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
        title: '物料代码',
        dataIndex: 'materialCode',
        align: 'center'
    },
    {
        title: '物料名称',
        dataIndex: 'materialName',
        align: 'center'
    },
    {
        title: '所属分类',
        dataIndex: 'categoryName',
        align: 'center'
    },
    {
        title: '规格型号',
        dataIndex: 'materialSpec',
        align: 'center'
    },
    {
        title: '单位',
        dataIndex: 'materialUnit',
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

// 获取工单列表
// const workList = ()=>{
//     workorderApi.workorderList().then(res=>{
//         //console.log(res,'res')
//         dataSource.value = res;
//     })
// }
// workList()
const workData = ref()
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(formData.value)
    if (searchFormParam) {
        tool.trim(searchFormParam)
    }
    searchFormParam.enabled = 1
    return materialInfoApi.materialInfoPage(Object.assign(parameter, searchFormParam)).then((data) => {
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
    console.log(workData.value, 'workData.value')
    if (workData.value == undefined || workData.value.length == 0) {
        return message.error("请选择物料");
    }

    const data = workData.value.map(item => {
        return {
            itemId: item.id,
            spec: item.materialSpec,
            code: item.materialCode,
            name: item.materialName,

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
