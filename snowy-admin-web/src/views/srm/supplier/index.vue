<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="供应商名称" name="supplierName">
                        <a-input v-model:value="searchFormState.supplierName" placeholder="请输入供应商名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="组织机构代码" name="orgCode">
                        <a-input v-model:value="searchFormState.orgCode" placeholder="请输入组织机构代码" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="供应商编号" name="supplierNumber">
                        <a-input v-model:value="searchFormState.supplierNumber" placeholder="请输入供应商编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="供应商简称" name="supplierAbbreviation">
                        <a-input v-model:value="searchFormState.supplierAbbreviation" placeholder="请输入供应商简称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="法人" name="legalPersion">
                        <a-input v-model:value="searchFormState.legalPersion" placeholder="请输入法人" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="法人身份证号" name="legalPersionIdCard">
                        <a-input v-model:value="searchFormState.legalPersionIdCard" placeholder="请输入法人身份证号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                    <a @click="toggleAdvanced" style="margin-left: 8px">
                        {{ advanced ? '收起' : '展开' }}
                        <component :is="advanced ? 'up-outlined' : 'down-outlined'"/>
                    </a>
                </a-col>
            </a-row>
        </a-form>
        <s-table
            ref="tableRef"
            :columns="columns"
            :data="loadData"
            :alert="options.alert.show"
            bordered
            :row-key="(record) => record.id"
            :tool-config="toolConfig"
            :row-selection="options.rowSelection"
        >
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('srmSupplierAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('srmSupplierBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchSrmSupplier"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'firmNature'">
                    {{ $TOOL.dictTypeData('ENTERPRISE_PROPERTY', record.firmNature) }}
                </template>
                <template v-if="column.dataIndex === 'serviceScope'">
                    {{ $TOOL.dictTypeData('SERVICE_AREA', record.serviceScope) }}
                </template>
                <template v-if="column.dataIndex === 'contactSex'">
                    {{ $TOOL.dictTypeData('GENDER', record.contactSex) }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('srmSupplierEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['srmSupplierEdit', 'srmSupplierDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteSrmSupplier(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('srmSupplierDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="supplier">
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import srmSupplierApi from '@/api/srm/srmSupplierApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    // 查询区域显示更多控制
    const advanced = ref(false)
    const toggleAdvanced = () => {
        advanced.value = !advanced.value
    }
    const columns = [
        {
            title: '供应商名称',
            dataIndex: 'supplierName'
        },
        {
            title: '组织机构代码',
            dataIndex: 'orgCode'
        },
        {
            title: '供应商编号',
            dataIndex: 'supplierNumber'
        },
        {
            title: '供应商简称',
            dataIndex: 'supplierAbbreviation'
        },
        {
            title: '企业性质',
            dataIndex: 'firmNature'
        },
        {
            title: '服务范围',
            dataIndex: 'serviceScope'
        },
        {
            title: '联系人名称',
            dataIndex: 'contactName'
        },
        {
            title: '联系人性别(0:男 1:女)',
            dataIndex: 'contactSex'
        },
        {
            title: '联系人职位',
            dataIndex: 'contactPosition'
        },
        {
            title: '联系人邮箱',
            dataIndex: 'contactEmail'
        },
        {
            title: '联系人手机号',
            dataIndex: 'contactPhone'
        },
        {
            title: '法人',
            dataIndex: 'legalPersion'
        },
        {
            title: '法人身份证号',
            dataIndex: 'legalPersionIdCard'
        },
        {
            title: '公司创建时间',
            dataIndex: 'firmCreateTime'
        },
        {
            title: '开户行',
            dataIndex: 'bank'
        },
        {
            title: '开户行账号',
            dataIndex: 'bankAccount'
        },
        {
            title: '注册资金(万)',
            dataIndex: 'registerCapital'
        },
        {
            title: '营业执照',
            dataIndex: 'businessLicense'
        },
        {
            title: '证件失效时间',
            dataIndex: 'businessLicenseExpire'
        },
        {
            title: '工商注册地址',
            dataIndex: 'businessRegisterrAddress'
        },
        {
            title: '座机',
            dataIndex: 'landlinePhone'
        },
        {
            title: '传真',
            dataIndex: 'fax'
        },
        {
            title: '所属国家',
            dataIndex: 'country'
        },
        {
            title: '区域',
            dataIndex: 'region'
        },
        {
            title: '信用等级',
            dataIndex: 'creditRating'
        },
        {
            title: '行业类别',
            dataIndex: 'industryCategory'
        },
        {
            title: '公司简介',
            dataIndex: 'firmProfile'
        },
        {
            title: '主营业务',
            dataIndex: 'mainBusiness'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['srmSupplierEdit', 'srmSupplierDelete'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '150px'
        })
    }
    const selectedRowKeys = ref([])
    // 列表选择配置
    const options = {
        // columns数字类型字段加入 needTotal: true 可以勾选自动算账
        alert: {
            show: true,
            clear: () => {
                selectedRowKeys.value = ref([])
            }
        },
        rowSelection: {
            onChange: (selectedRowKey, selectedRows) => {
                selectedRowKeys.value = selectedRowKey
            }
        }
    }
    const loadData = (parameter) => {
        const searchFormParam = cloneDeep(searchFormState.value)
        return srmSupplierApi.srmSupplierPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteSrmSupplier = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        srmSupplierApi.srmSupplierDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchSrmSupplier = (params) => {
        srmSupplierApi.srmSupplierDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
