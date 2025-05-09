<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP采购申请表' : '增加ERP采购申请表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="采购申请编号：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入采购申请编号" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="申请人：" name="requisition">
                        <a-input v-model:value="formData.requisition" placeholder="请输入申请人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="申请日期：" name="requisitionDate">
                        <a-date-picker v-model:value="formData.requisitionDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择申请日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="到货需求日期：" name="requiedArrivalDate">
                        <a-date-picker v-model:value="formData.requiedArrivalDate" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择到货需求日期" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="需求来源：" name="requiredSource">
                        <a-input v-model:value="formData.requiredSource" placeholder="请输入需求来源" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="入库仓库：" name="inWarehouse">
                        <a-input v-model:value="formData.inWarehouse" placeholder="请输入入库仓库" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="到货地址：" name="address">
                        <a-input v-model:value="formData.address" placeholder="请输入到货地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="到货具体地址：" name="addressDetail">
                        <a-input v-model:value="formData.addressDetail" placeholder="请输入到货具体地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="采购价格总额（含税）：" name="purchaseTotalPrice">
                        <a-input v-model:value="formData.purchaseTotalPrice" placeholder="请输入采购价格总额（含税）" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="备注：" name="remark">
                        <a-input v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="erpPurchaseRequisitionForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpPurchaseRequisitionApi from '@/api/erp/erpPurchaseRequisitionApi'
	//编码前缀
	const prefix = "CGSQ"
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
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
            erpPurchaseRequisitionApi
                .erpPurchaseRequisitionSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
	const handleInput = (e) => {
		const value = e.target.value;
    	if (!value.startsWith(prefix)) {
        	formData.value.number = prefix + value.replace(prefix, '');
    	}
	}
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
