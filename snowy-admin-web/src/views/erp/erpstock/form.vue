<template>
    <xn-form-container
        :title="formData.id ? '编辑ERP产品库存表' : '增加ERP产品库存表'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="仓库编码：" name="number">
                        <a-input v-model:value="formData.number" placeholder="请输入仓库编码" allow-clear @input="handleInput"/>
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="仓库名称：" name="warehousrName">
                        <a-input v-model:value="formData.warehousrName" placeholder="请输入仓库名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="仓库地址：" name="address">
                        <a-input v-model:value="formData.address" placeholder="请输入仓库地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="具体地址：" name="addressDetail">
                        <a-input v-model:value="formData.addressDetail" placeholder="请输入具体地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="仓库状态：" name="state">
                        <a-input v-model:value="formData.state" placeholder="请输入仓库状态" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="仓库性质：" name="warehousrType">
                        <a-input v-model:value="formData.warehousrType" placeholder="请输入仓库性质" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="仓库主管：" name="warehouseAgent">
                        <a-input v-model:value="formData.warehouseAgent" placeholder="请输入仓库主管" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="仓库容量/立方：" name="warehousrSize">
                        <a-input v-model:value="formData.warehousrSize" placeholder="请输入仓库容量/立方" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系电话：" name="phone">
                        <a-input v-model:value="formData.phone" placeholder="请输入联系电话" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="总入库数：" name="totalInCount">
                        <a-input v-model:value="formData.totalInCount" placeholder="请输入总入库数" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="总出库数：" name="totalOutCount">
                        <a-input v-model:value="formData.totalOutCount" placeholder="请输入总出库数" allow-clear />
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

<script setup name="erpStockForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import erpStockApi from '@/api/erp/erpStockApi'
	//编码前缀
	const prefix = "CK"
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
            erpStockApi
                .erpStockSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
	const handleInput = (e) =>{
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
