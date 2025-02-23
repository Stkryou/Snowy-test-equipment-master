<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="客户类型" name="customerType">
                        <!-- <a-input v-model:value="searchFormState.customerType" placeholder="请输入客户类型" /> -->
                        <a-select v-model:value="searchFormState.customerType" placeholder="请选择客户类型">
                            <a-select-option :value="1">企业</a-select-option>
                            <a-select-option :value="2">个人</a-select-option>
                            <a-select-option :value="3">其他</a-select-option>
                        </a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="客户名称" name="customerName">
                        <a-input v-model:value="searchFormState.customerName" placeholder="请输入客户名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="客户编号" name="customerCode">
                        <a-input v-model:value="searchFormState.customerCode" placeholder="请输入客户编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                    <a-button style="margin: 0 8px" @click="reset">重置</a-button>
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
            :scroll="{x:'1200px'}"
        >
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizCrmCustomerAdd_')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <a-button type="primary" @click="receiveCustomer" v-if="hasPerm('bizCrmCustomeReceive')" style="background-color: #d9534f">
                        <template #icon><BookOutlined /></template>
                        领取
                    </a-button>
                    <a-button type="primary" @click="assignCustomer" v-if="hasPerm('allocation')" style="background-color: #695ACA">
                        <template #icon><DeploymentUnitOutlined /></template>
                        分配
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizCrmCustomerBatchDelete_')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizCrmCustomer"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex ==='status'">
                    <a-tag :color="record.status === 1? 'green' :'red'">{{ record.status === 1 ? '正常' : '停用' }}</a-tag>
                </template>
                <template v-if="column.dataIndex === 'isItTransaction'">
                    <a-tag :color="record.isItTransaction === 1? 'green' :'red'">{{ record.isItTransaction === 1 ? '是' : '否' }}</a-tag>
                </template>
                <template v-if="column.dataIndex === 'customerType'">
                    <span>{{ record.customerType === 1 ? '企业' : record.customerType === 2 ? '个人' : '其他' }}</span>
                </template>
                <template v-if="column.dataIndex === 'logo'">
                    <a-image v-if="record.logo" :src="record.logo" width="50" height="50" />
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizCrmCustomerEdit_')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizCrmCustomerEdit_', 'bizCrmCustomerDelete_'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizCrmCustomer(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizCrmCustomerDelete_')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <userForm ref="userFormRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="crmcustomer">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizCrmCustomerApi from '@/api/crm/bizCrmCustomerApi'
    import {message} from 'ant-design-vue'
    import userForm from './userform.vue'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const userFormRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            width:80,
            fixed: 'left',
            align:'center',
        },
        {
            title: '客户类型',
            dataIndex: 'customerType',
            width:80,
            align:'center',
            fixed: 'left',
        },
        {
            title: '客户名称',
            dataIndex: 'customerName',
            align:'center',
            width:200,
            fixed: 'left',
        },
        {
            title: '客户编号',
            dataIndex: 'customerCode',
            width:120,
            align:'center',
        },
        {
            title: '联系电话',
            dataIndex: 'phone',
            width:120,
            align:'center',
        },
        {
            title: '电子邮箱',
            dataIndex: 'email',
            width:120,
            align:'center',
        },
        {
            title: '地址',
            dataIndex: 'address',
            width:120,
            align:'center',
        },
        {
            title: 'LOGO',
            dataIndex: 'logo',
            width:120,
            align:'center',
        },
        {
            title: '简介',
            dataIndex: 'synopsis',
            width:120,
            align:'center',
        },
        {
            title: '官网',
            dataIndex: 'officealWebsite',
            width:120,
            align:'center',
        },
        {
            title: '客户简称',
            dataIndex: 'abbreviation',
            width:80,
            align:'center',
        },
        {
            title: '英文名',
            dataIndex: 'englishName',
            width:120,
            align:'center',
        },
        {
            title: '联系人1',
            dataIndex: 'contacts1',
            width:120,
            align:'center',
        },
        {
            title: '联系人1电话',
            dataIndex: 'phone1',
            width:120,
            align:'center',
        },
        {
            title: '联系人1邮箱',
            dataIndex: 'email1',
            width:120,
            align:'center',
        },
        {
            title: '联系人2',
            dataIndex: 'contacts2',
            width:120,
            align:'center',
        },
        {
            title: '联系人2电话',
            dataIndex: 'phone2',
            width:120,
            align:'center',
        },
        {
            title: '联系人2邮箱',
            dataIndex: '联系人2邮箱',
            width:120,
            align:'center',
        },
        {
            title: '社会统一代码',
            dataIndex: 'organizationCode',
            width:120,
            align:'center',
        },
        {
            title: '状态',
            dataIndex: 'status',
            width:120,
            align:'center',
        },
        {
            title: '备注',
            dataIndex: 'notes',
            width:120,
            align:'center',
        },
        {
            title: '负责人',
            dataIndex: 'personInCharge',
            width:120,
            align:'center',
        },
        {
            title: '是否成交',
            dataIndex: 'isItTransaction',
            width:120,
            align:'center',
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizCrmCustomerEdit_', 'bizCrmCustomerDelete_'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '150px',
            fixed: 'right',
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
        return bizCrmCustomerApi.crmCustomerPublicSeaPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizCrmCustomer = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizCrmCustomerApi.bizCrmCustomerDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizCrmCustomer = (params) => {
        bizCrmCustomerApi.bizCrmCustomerDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
    // 公海领取
    const receiveCustomer = () => {
        if(selectedRowKeys.value.length === 0){
            message.error('请选择要领取的客户')
        }else{
            const params = []
            selectedRowKeys.value.forEach(item => {
                params.push({
                    id: item
                })
            })
            bizCrmCustomerApi.crmCustomerPublicSeaReceive(params).then(() => {
                message.success('领取成功')
                tableRef.value.refresh(true)
            })
        }
    }

    // 分配
    const assignCustomer = () => {
        if(selectedRowKeys.value.length === 0){
            message.error('请选择要分配的客户')
        }else{
            const params = []
            selectedRowKeys.value.forEach(item => {
                params.push({
                    id: item
                })
            })
            userFormRef.value.onOpen(params)
            
        }
    }
</script>
