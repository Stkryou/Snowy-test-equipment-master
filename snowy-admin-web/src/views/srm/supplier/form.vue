<template>
    <xn-form-container
        :title="formData.id ? '编辑供应商信息' : '增加供应商信息'"
        :width="900"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal"
        :labelCol="{ style: { width: '100px' } }">
            <a-row :gutter="16">
                <a-col :span="12" v-if="formData.id">
                    <a-form-item label="供应商编号：" name="supplierNumber">
                        <a-input v-model:value="formData.supplierNumber" placeholder="请输入供应商编号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商名称：" name="supplierName">
                        <a-input v-model:value="formData.supplierName" placeholder="请输入供应商名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="组织机构代码：" name="orgCode">
                        <a-input v-model:value="formData.orgCode" placeholder="请输入组织机构代码" allow-clear />
                    </a-form-item>
                </a-col>
               
                <a-col :span="12">
                    <a-form-item label="供应商简称：" name="supplierAbbreviation">
                        <a-input v-model:value="formData.supplierAbbreviation" placeholder="请输入供应商简称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="企业性质：" name="firmNature">
                        <a-select v-model:value="formData.firmNature" placeholder="请选择企业性质" :options="firmNatureOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="服务范围：" name="serviceScope">
                        <a-select v-model:value="formData.serviceScope" placeholder="请选择服务范围" :options="serviceScopeOptions" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系人名称：" name="contactName">
                        <a-input v-model:value="formData.contactName" placeholder="请输入联系人名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系人性别：" name="contactSex">
                        <a-radio-group v-model:value="formData.contactSex" placeholder="请选择联系人性别">
								<a-radio :value="0">男</a-radio>
								<a-radio :value="1">女</a-radio>
						
							</a-radio-group>
                     
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系人职位：" name="contactPosition">
                        <a-input v-model:value="formData.contactPosition" placeholder="请输入联系人职位" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系人邮箱：" name="contactEmail">
                        <a-input v-model:value="formData.contactEmail" placeholder="请输入联系人邮箱" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="联系人手机号：" name="contactPhone">
                        <a-input v-model:value="formData.contactPhone" placeholder="请输入联系人手机号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="法人：" name="legalPersion">
                        <a-input v-model:value="formData.legalPersion" placeholder="请输入法人" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="法人身份证号：" name="legalPersionIdCard">
                        <a-input v-model:value="formData.legalPersionIdCard" placeholder="请输入法人身份证号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="公司创建时间：" name="firmCreateTime">
                        <a-date-picker v-model:value="formData.firmCreateTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择公司创建时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="开户行：" name="bank">
                        <a-input v-model:value="formData.bank" placeholder="请输入开户行" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="开户行账号：" name="bankAccount">
                        <a-input v-model:value="formData.bankAccount" placeholder="请输入开户行账号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="注册资金(万)：" name="registerCapital">
                        <a-input v-model:value="formData.registerCapital" placeholder="请输入注册资金(万)" allow-clear />
                    </a-form-item>
                </a-col>
             
                <a-col :span="12">
                    <a-form-item label="证件失效时间：" name="businessLicenseExpire">
                        <a-date-picker v-model:value="formData.businessLicenseExpire" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择证件失效时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="工商注册地址：" name="businessRegisterrAddress">
                        <a-input v-model:value="formData.businessRegisterrAddress" placeholder="请输入工商注册地址" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="座机：" name="landlinePhone">
                        <a-input v-model:value="formData.landlinePhone" placeholder="请输入座机" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="传真：" name="fax">
                        <a-input v-model:value="formData.fax" placeholder="请输入传真" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="所属国家：" name="country">
                        <a-input v-model:value="formData.country" placeholder="请输入所属国家" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="区域：" name="region">
                        <a-input v-model:value="formData.region" placeholder="请输入区域" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="信用等级：" name="creditRating">
                        <a-select v-model:value="formData.creditRating" placeholder="请选择信用等级" :options="creditRatingOptions" />

                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    
                    <a-form-item label="行业类别：" name="industryCategory">
                        <a-input v-model:value="formData.industryCategory" placeholder="请输入行业类别" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="营业执照：" name="businessLicense">
                        <xn-upload v-model:value="formData.businessLicense" uploadMode="image" />
                        <!-- <a-input v-model:value="formData.businessLicense" placeholder="请输入营业执照" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="公司简介：" name="firmProfile">
                        <a-textarea v-model:value="formData.firmProfile" placeholder="请输入公司简介" allow-clear  row="4"/>
                    </a-form-item>
                </a-col>
                <a-col :span="24">
                    <a-form-item label="主营业务：" name="mainBusiness">
                        <a-textarea  v-model:value="formData.mainBusiness" placeholder="请输入主营业务" allow-clear row="4"/>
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

<script setup name="srmSupplierForm">
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import { required,rules } from '@/utils/formRules'
    import srmSupplierApi from '@/api/srm/srmSupplierApi'
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)
    const firmNatureOptions = ref([])
    const serviceScopeOptions = ref([])
    const contactSexOptions = ref([])
    const creditRatingOptions = ref([])

    // 打开抽屉
    const onOpen = (record) => {
        open.value = true
        formData.value.contactSex =0
        if (record) {
            let recordData = cloneDeep(record)
            formData.value = Object.assign({}, recordData)
            formData.value.creditRating = formData.value.creditRating.toString();
        }
        firmNatureOptions.value = tool.dictList('ENTERPRISE_PROPERTY')
        serviceScopeOptions.value = tool.dictList('SERVICE_AREA')
        creditRatingOptions.value = tool.dictList('CREDIT_LEVEL')
        // contactSexOptions.value = tool.dictList('GENDER')
    }
    // 关闭抽屉
    const onClose = () => {
        formRef.value.resetFields()
        formData.value = {}
        open.value = false
    }
    // 默认要校验的
    const formRules = {
        supplierName: [required('请输入供应商名称')],
        orgCode: [required('请输入组织机构代码')],
        firmNature: [required('请选择企业性质')],
        serviceScope: [required('请选择服务范围')],
        contactName: [required('请输入联系人名称')],
        legalPersion: [required('请输入法人')],
        legalPersionIdCard: [required('请输入法人身份证号')],
        contactPhone:[{ required: false }, rules.phone],
        contactEmail:[{ required: false }, rules.email],
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            srmSupplierApi
                .srmSupplierSubmitForm(formDataParam, formDataParam.id)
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
