<template>
    <xn-form-container :title="formData.id ? '编辑报表' : '增加报表'" :width="900" v-model:open="open" :destroy-on-close="true"
        @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="分类名称：" name="categoryId">
                        <a-tree-select v-model:value="formData.categoryId" show-search style="width: 100%"
                            :dropdown-style="{ maxHeight: '400px', overflow: 'auto' }" placeholder="请选择分类名称" allow-clear
                            tree-default-expand-all :tree-data="treeData" tree-node-filter-prop="label" :field-names="{
                                children: 'children',
                                label: 'name',
                                value: 'id'
                            }">
                        </a-tree-select>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="报表名称：" name="reportName">
                        <a-input v-model:value="formData.reportName" placeholder="请输入报表名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="周期：" name="reportCycle">
                        <a-select v-model:value="formData.reportCycle" mode="multiple" placeholder="请选择周期"
                            :options="reportCycleOptions" />
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="12">
                    <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
                    </a-form-item>
                </a-col> -->
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizReportForm">
import mesReportCategoryApi from '@/api/mes/mesReportCategoryApi'
import tool from '@/utils/tool'
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizReportApi from '@/api/mes/mesReportApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
const reportCycleOptions = ref([])
const treeData = ref([])
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    getCategoryTree()
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
        if (formData.value.reportCycle) {
            formData.value.reportCycle = formData.value.reportCycle.split(',')
        }
    }
    reportCycleOptions.value = tool.dictList('STATISTICAL_PERIOD')
}
// 关闭抽屉
const onClose = () => {
    formRef.value.resetFields()
    formData.value = {}
    open.value = false
}
// 默认要校验的
const formRules = {
    categoryId: [required('请选择分类名称')],
    reportName: [required('请输入报表名称')],
    reportCycle: [required('请输入周期')],
}
// 获取部门列表
const getCategoryTree = () => {
    mesReportCategoryApi.mesReportCategoryTree().then((res) => {
        if (res) {

            treeData.value = res
            console.log('treeData.value', treeData.value)
        }
    })
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        if (formDataParam.reportCycle) {
            formDataParam.reportCycle = formDataParam.reportCycle.join(',')
        }
        bizReportApi
            .bizReportSubmitForm(formDataParam, formDataParam.id)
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
