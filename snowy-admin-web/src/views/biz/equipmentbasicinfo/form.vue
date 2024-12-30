<template>
    <xn-form-container :title="formData.id ? '编辑设备信息' : '增加设备信息'" :width="1000" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="layout">
            <a-tabs v-model:activeKey="activeKey" tab-position="left">
                <a-tab-pane key="0" tab="设备属性"></a-tab-pane>
                <a-tab-pane key="1" tab="出厂信息">
                    <a-row :gutter="24">
                        <a-col :span="8">
                            <a-form-item label="设备制造商：" name="equipmentManufacturer">
                                <a-input v-model:value="formData.equipmentManufacturer" placeholder="请输入设备制造商"
                                    allow-clear />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8">
                            <a-form-item label="出厂编号：" name="outFactoryNumber">
                                <a-input v-model:value="formData.outFactoryNumber" placeholder="请输入出厂编号" allow-clear />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8">
                            <a-form-item label="出厂时间：" name="outFactoryTime">
                                <a-date-picker v-model:value="formData.outFactoryTime"
                                    value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择出厂时间"
                                    style="width: 100%" />
                            </a-form-item>
                        </a-col>

                    </a-row>
                    <a-row :gutter="24">
                        <!-- <a-col :span="8">
                            <a-form-item label="设备供应商：" name="equipmentSupplier">
                                <a-input v-model:value="formData.equipmentSupplier" placeholder="请输入设备供应商"
                                    allow-clear />
                            </a-form-item>
                        </a-col> -->
                        <a-col :span="8">
                            <a-form-item label="购买时间：" name="buyTime">
                                <a-date-picker v-model:value="formData.buyTime" value-format="YYYY-MM-DD HH:mm:ss"
                                    show-time placeholder="请选择购买时间" style="width: 100%" />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8">
                            <a-form-item label="启用时间：" name="enableTime">
                                <a-date-picker v-model:value="formData.enableTime" value-format="YYYY-MM-DD HH:mm:ss"
                                    show-time placeholder="请选择启用时间" style="width: 100%" />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8"><a-form-item label="使用年限：" name="usefulLife">
                                <a-input v-model:value="formData.usefulLife" placeholder="请输入使用年限" allow-clear />
                            </a-form-item></a-col>
                        <a-col :span="8"></a-col>
                    </a-row>
                </a-tab-pane>
                <a-tab-pane key="2" tab="设备参数">222</a-tab-pane>
                <a-tab-pane key="3" tab="设备资料">222</a-tab-pane>
            </a-tabs>

            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="设备名称：" name="equipmentName">
                        <a-input v-model:value="formData.equipmentName" placeholder="请输入设备名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="设备编号：" name="equipmentNumber">
                        <a-input v-model:value="formData.equipmentNumber" placeholder="请输入设备编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="设备分类：" name="equipmentCategoryId">
                        <a-input v-model:value="formData.equipmentCategoryId" placeholder="请输入设备分类ID" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="管理等级：" name="managementLevel">
                        <a-input v-model:value="formData.managementLevel" placeholder="请输入管理等级" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="归属组织：" name="ascription">
                        <a-input v-model:value="formData.ascription" placeholder="请输入归属组织" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="8">
                    <a-form-item label="设备规格：" name="equipmentSpecification">
                        <a-input v-model:value="formData.equipmentSpecification" placeholder="请输入设备规格" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
            <a-row :gutter="24">
                <a-col :span="8">
                    <a-form-item label="设备状态：" name="status">
                        <a-input v-model:value="formData.status" placeholder="请输入设备状态" allow-clear />
                    </a-form-item>
                </a-col>

            </a-row>
            <a-row :gutter="24">

            </a-row>
            <a-row :gutter="24">

            </a-row>














        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizEquipmentBasicInfoForm">
import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentBasicInfoApi from '@/api/biz/bizEquipmentBasicInfoApi'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const activeKey = ref(1);
// 表单数据
const formData = ref({})
const submitLoading = ref(false)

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
        bizEquipmentBasicInfoApi
            .bizEquipmentBasicInfoSubmitForm(formDataParam, formDataParam.id)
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
