<template>
    <xn-form-container :title="formData.id ? '编辑设备信息' : '增加设备信息'" :width="1100" v-model:open="open"
        :destroy-on-close="true" @close="onClose">
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
            :labelCol="{ style: { width: '100px' } }">
            <a-tabs v-model:activeKey="activeKey" tab-position="top">
                <a-tab-pane :key="0" tab="设备属性">
                    <a-row :gutter="24">
                        <a-col :span="8">
                            <a-form-item label="设备编号：" name="equipmentNumber">
                                <a-input v-model:value="formData.equipmentNumber" placeholder="设备编号自动生成" disabled
                                    allow-clear />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8">
                            <a-form-item label="设备名称：" name="equipmentName">
                                <a-input v-model:value="formData.equipmentName" placeholder="请输入设备名称" allow-clear />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8">
                            <a-form-item label="设备分类：" name="equipmentCategoryId">
                                <!-- <a-input v-model:value="formData.equipmentCategoryId" placeholder="请输入设备分类"
                                    allow-clear /> -->
                                <a-select v-model:value="formData.equipmentCategoryId" placeholder="请选择设备分类"
                                    :options="categoryData" allow-clear />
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
                                <a-input v-model:value="formData.equipmentSpecification" placeholder="请输入设备规格"
                                    allow-clear />
                            </a-form-item>
                        </a-col>
                    </a-row>
                    <a-row :gutter="24">
                        <a-col :span="8">
                            <a-form-item label="设备状态：" name="status">
                                <!-- <a-input v-model:value="formData.status" placeholder="请输入设备状态" allow-clear /> -->
                                <a-select v-model:value="formData.status" placeholder="请选择设备状态">
                                    <a-select-option value="1">在用</a-select-option>
                                    <a-select-option value="2">闲置</a-select-option>
                                </a-select>
                            </a-form-item>
                        </a-col>
                        <a-col :span="8" v-if="!formData.id">
                            <a-form-item label="设备制造商：" name="equipmentManufacturer">
                                <a-input v-model:value="formData.equipmentManufacturer" placeholder="请输入设备制造商"
                                    allow-clear />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8" v-if="!formData.id">
                            <a-form-item label="使用年限：" name="usefulLife">
                                <a-input v-model:value="formData.usefulLife" placeholder="请输入使用年限" allow-clear />
                            </a-form-item>
                        </a-col>
                    </a-row>
                    <a-row :gutter="24">
                        <a-col :span="8">
                            <a-form-item label="出厂时间：" name="outFactoryTime">
                                <a-date-picker v-model:value="formData.outFactoryTime"
                                    value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择出厂时间"
                                    style="width: 100%" />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8">
                            <a-form-item label="设备供应商：" name="equipmentSupplier">
                                <a-input v-model:value="formData.equipmentSupplier" placeholder="请输入设备制造商"
                                    allow-clear />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8">
                            <a-form-item label="购买时间：" name="buyTime">
                                <a-date-picker v-model:value="formData.buyTime" value-format="YYYY-MM-DD HH:mm:ss"
                                    show-time placeholder="请选择购买时间" style="width: 100%" />
                            </a-form-item>
                        </a-col>

                    </a-row>
                    <a-row :gutter="24">
                        <a-col :span="8">
                            <a-form-item label="启用时间：" name="enableTime">
                                <a-date-picker v-model:value="formData.enableTime" value-format="YYYY-MM-DD HH:mm:ss"
                                    show-time placeholder="请选择启用时间" style="width: 100%" />
                            </a-form-item>
                        </a-col>
                    </a-row>
                </a-tab-pane>
                <a-tab-pane :key="1" tab="出厂信息" v-if="formData.id">
                    <a-row :gutter="24">
                        <a-col :span="8">
                            <a-form-item label="设备制造商：" name="equipmentManufacturer">
                                <a-input v-model:value="formData.equipmentManufacturer" placeholder="请输入设备制造商"
                                    allow-clear />
                            </a-form-item>
                        </a-col>
                        <a-col :span="8"><a-form-item label="使用年限：" name="usefulLife">
                                <a-input v-model:value="formData.usefulLife" placeholder="请输入使用年限" allow-clear />
                            </a-form-item></a-col>
                        <a-col :span="8">
                            <a-form-item label="出厂时间：" name="outFactoryTime">
                                <a-date-picker v-model:value="formData.outFactoryTime"
                                    value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择出厂时间"
                                    style="width: 100%" />
                            </a-form-item>
                        </a-col>

                    </a-row>
                    <a-row :gutter="24">
                        <a-col :span="8">
                            <a-form-item label="设备供应商：" name="equipmentSupplier">
                                <a-input v-model:value="formData.equipmentSupplier" placeholder="请输入设备制造商"
                                    allow-clear />
                            </a-form-item>
                        </a-col>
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
                    </a-row>
                </a-tab-pane>
                <a-tab-pane :key="2" tab="设备参数" v-if="formData.id">
                    <equipmentparameter @change="changeParameter" :equipmentInfoId="formData.id" />
                </a-tab-pane>
                <a-tab-pane :key="3" tab="设备文件" v-if="formData.id">
                    <equipmentfile :equipmentInfoId="formData.id" />
                </a-tab-pane>
                <a-tab-pane :key="4" tab="保养项目" v-if="formData.id">
                    <mainanceform :equipmentInfoId="formData.id" />
                </a-tab-pane>
            </a-tabs>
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
import bizEquipmentCategoryApi from '@/api/biz/bizEquipmentCategoryApi'
import bizEquipmentParameterApi from '@/api/biz/bizEquipmentParameterApi'
import equipmentparameter from '../equipmentparameter/index.vue'
import equipmentfile from './equipmentfile/index.vue'
import mainanceform from './mainanceform.vue'
// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()
const activeKey = ref(0);
const props = defineProps({
    paramsRecord: {
        type: Array,
        default: () => []
    }
})
// 表单数据
const formData = ref({
    equipmentName: '',
    equipmentCategoryId: '',
    managementLevel: '',
    equipmentManufacturer: '',
    usefulLife: '',
    outFactoryTime: '',
    buyTime: '',
    enableTime: '',
    equipmentSupplier: ''
})
const submitLoading = ref(false)
const categoryData = ref([])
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
    equipmentName: [{ required: true, message: '请输入设备名称', trigger: 'blur' }],
    equipmentCategoryId: [{ required: true, message: '请选择设备分类', trigger: 'blur' }],
    managementLevel: [{ required: true, message: '请输入管理等级', trigger: 'blur' }],
    ascription: [{ required: true, message: '请输入归属组织', trigger: 'blur' }],
    equipmentSpecification: [{ required: true, message: '请输入设备规格', trigger: 'blur' }],
    status: [{ required: true, message: '请输入设备状态', trigger: 'blur' }],
    equipmentManufacturer: [{ required: true, message: '请输入设备制造商', trigger: 'blur' }],
    usefulLife: [{ required: true, message: '请输入使用年限', trigger: 'blur' }],
    outFactoryTime: [{ required: true, message: '请选择出厂时间', trigger: 'blur' }],
    buyTime: [{ required: true, message: '请选择购买时间', trigger: 'blur' }],
    enableTime: [{ required: true, message: '请选择启用时间', trigger: 'blur' }],
    equipmentSupplier: [{ required: true, message: '请输入设备供应商', trigger: 'blur' }]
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

// 获取设备分类列表
const getEquipmentCategoryList = () => {
    bizEquipmentCategoryApi.bizEquipmentCategoryList().then(res => {
        console.log(res, 'res')
        const categoryList = res.map(item => {
            return {
                label: item.categoryName,
                value: item.id
            }
        })
        // formRules.equipmentCategoryId = [required(), { type: 'array', required: true, message: '请选择设备分类' }]
        // setTimeout(()=>{
        //     formRef.value.setFieldsValue({
        //     equipmentCategoryId: categoryList
        // })
        // },1000)
        // formData.value.equipmentCategoryId = categoryList[0].value
        categoryData.value = categoryList

    })
}
const changeParameter = (data) => {
    console.log(data, 'data')
    formData.value.bizEquipmentParameterList = data.records;
}
onMounted(() => {
    getEquipmentCategoryList()
})
// 抛出函数
defineExpose({
    onOpen
})
</script>
