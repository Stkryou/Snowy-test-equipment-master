<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="关联合同" name="contractName">
                        <a-input v-model:value="searchFormState.contractName" placeholder="请输入关联合同" />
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
            :scroll="{x:1200}"
        >
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('purchaseContractChangeAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('purchaseContractChangeBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchPurchaseContractChange"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('purchaseContractChangeEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['purchaseContractChangeEdit', 'purchaseContractChangeDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deletePurchaseContractChange(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('purchaseContractChangeDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="purchasecontractchange">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import purchaseContractChangeApi from '@/api/srm/purchaseContractChangeApi'
    import tool from '@/utils/tool'
    import dayjs from 'dayjs'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            align:'center',
            dataIndex:'code',
            width:60,
            customRender: ({text, index}) => {
                return index + 1
            }
        },
        {
            title: '合同名称',
            align:'center',
            dataIndex: 'contractName',
            width:100
        },
        {
            title: '变更标题',
            align:'center',
            dataIndex: 'changeTitle',
            width:100
        },
        {
            title: '变更类别',
            align:'center',
            dataIndex: 'changeType',
            customRender: ({text}) => {
                return  tool.dictTypeData('SRM_CONTRACT_TYPE', String(text)) 
            },
            width:100
        },
        {
            title: '变更原因',
            align:'center',
            dataIndex: 'changeReason',
            customRender: ({text}) => {
                return  tool.dictTypeData('CHANGE_REASON', String(text)) 
            },
            width:100
        },
        {
            title: '变更时间',
            align:'center',
            dataIndex: 'changeDate',
            customRender: ({text}) => {
                return text ? dayjs(text).format('YYYY-MM-DD') : ''
            },
            width:100

        },
        {
            title: '批准人',
            align:'center',
            dataIndex: 'approverName',
            width:100
        },
        {
            title: '变更依据',
            align:'center',
            dataIndex: 'basis',
            ellipsis: true,
            width:200
        },
        {
            title: '变更说明',
            align:'center',
            dataIndex: 'description',
            ellipsis: true,
            width:200
        },
        {
            title: '变更影响',
            align:'center',
            dataIndex: 'impact',
            ellipsis: true,
            width:200
        },
        {
            title: '备注',
            align:'center',
            dataIndex: 'notes',
            ellipsis: true,
            width:200
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['purchaseContractChangeEdit', 'purchaseContractChangeDelete'])) {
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
        return purchaseContractChangeApi.purchaseContractChangePage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deletePurchaseContractChange = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        purchaseContractChangeApi.purchaseContractChangeDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchPurchaseContractChange = (params) => {
        purchaseContractChangeApi.purchaseContractChangeDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
