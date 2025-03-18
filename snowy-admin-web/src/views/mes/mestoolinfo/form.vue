<template>
    <xn-form-container :title="formData.id ? '编辑工装台账' : '增加工装台账'" :width="900" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">

                <a-col :span="12">
                    <a-form-item label="工装编码：" name="toolCode">
                        <a-input v-model:value="formData.toolCode" placeholder="系统自动生成工装编码" readonly />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工装名称：" name="toolName">
                        <a-input v-model:value="formData.toolName" placeholder="请输入工装名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工具类型" name="categoryId">
                        <a-select v-model:value="formData.categoryId" placeholder="请选择分类">
                            <a-select-option v-for="item in mesToolList" :key="item.id" :value="item.id">{{
                                item.categoryName
                                }}</a-select-option>
                        </a-select>
                        <!-- <a-input v-model:value="formData.categoryId" placeholder="请输入分类ID" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格型号：" name="toolSpec">
                        <a-input v-model:value="formData.toolSpec" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="12">
                    <a-form-item label="单位：" name="toolUnit">
                        <a-input v-model:value="formData.toolUnit" placeholder="请输入单位" allow-clear />
                    </a-form-item>
                </a-col> -->
                <a-col :span="12">
                    <a-form-item label="单位：" name="toolUnit">
                        <a-select v-model:value="formData.toolUnit" placeholder="请选择单位" :options="categoryOptions">
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-form-item label="是否启用：" name="enabled">
                    <a-radio-group v-model:value="formData.enabled" name="enabled">
                        <a-radio :value="1">是</a-radio>
                        <a-radio :value="0">否</a-radio>
                    </a-radio-group>
                </a-form-item>
                <a-col :span="12">
                    <a-form-item label="备注：" name="notes">
                        <a-textarea v-model:value="formData.notes" placeholder="请输入备注" allow-clear :row="4" />
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="12">
                    <a-form-item label="排序码：" name="sortCode">
                        <a-input v-model:value="formData.sortCode" placeholder="请输入排序码" allow-clear />
                    </a-form-item>
                </a-col> -->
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

<script setup name="mesToolInfoForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import mesToolInfoApi from '@/api/biz/mesToolInfoApi'
import bizMesToolCategoryApi from '@/api/biz/bizMesToolCategoryApi'
import tool from '@/utils/tool'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const mesToolList = ref([])
const formRef = ref()
const categoryOptions = tool.dictList('MATERIAL_UNIT')//单位字典
// 表单数据
const formData = ref({})
const submitLoading = ref(false)
//获取工装类型列表
const getMesToolList = () => {
    bizMesToolCategoryApi.bizMesToolCategoryList().then((res) => {
        mesToolList.value = res
    })
}
// 打开抽屉
const onOpen = (record) => {
    open.value = true
    getMesToolList();
    if (record) {
        let recordData = cloneDeep(record)
        formData.value = Object.assign({}, recordData)
    } else {
        formData.value.enabled = 1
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
    // toolCode: [required('请输入工装编码')],
    toolName: [required('请输入工装名称')],
    categoryId: [required('请输入分类ID')],
    toolSpec: [required('请输入规格型号')],
    toolUnit: [required('请输入单位')],
    enabled: [required('请选择是否启用')],
}
// 验证并提交数据
const onSubmit = () => {
    formRef.value.validate().then(() => {
        submitLoading.value = true
        const formDataParam = cloneDeep(formData.value)
        mesToolInfoApi
            .mesToolInfoSubmitForm(formDataParam, formDataParam.id)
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
