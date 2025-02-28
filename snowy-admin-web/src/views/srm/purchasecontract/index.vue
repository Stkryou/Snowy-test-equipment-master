<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="合同名称" name="contractName">
                        <a-input v-model:value="searchFormState.contractName" placeholder="请输入合同名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="合同编号" name="contractNo">
                        <a-input v-model:value="searchFormState.contractNo" placeholder="请输入合同编号" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('purchaseContractAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('purchaseContractBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchPurchaseContract"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('purchaseContractEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['purchaseContractEdit', 'purchaseContractDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deletePurchaseContract(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('purchaseContractDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="purchasecontract">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import purchaseContractApi from '@/api/srm/purchaseContractApi'
    import dayjs from 'dayjs'
    import tool from '@/utils/tool'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px',
            customRender: ({index}) => index + 1
        },
        {
            title: '合同名称',
            align:'center',
            dataIndex: 'contractName',
            width:100
        },
        {
            title: '合同编号',
            align:'center',
            dataIndex: 'contractNo',
            width:200
        },
        {
            title: '合同金额（元）',
            align:'center',
            dataIndex: 'amount',
            width:120
        },
        {
            title: '税率(%)',
            align:'center',
            dataIndex: 'taxRate',
            width:100
        },
        {
            title: '收支方向',
            align:'center',
            dataIndex: 'direction',
            customRender: ({text}) => {
                if(text === 1){
                    return '收入'
                }else if(text === 2){
                    return '支出'
                }else{
                    return '其他'
                }
            },
            width:100
        },
        {
            title: '责任人',
            align:'center',
            dataIndex: 'responsibleUserName',
            width:100
        },
        {
            title: '结算方式',
            align:'center',
            dataIndex: 'paymentMethod',
            customRender: ({text}) => {
                return  tool.dictTypeData('PAYMENT_METHOD', String(text)) 
            },
            width:100
        },
        {
            title: '重要性',
            align:'center',
            dataIndex: 'priority',
            customRender: ({text}) => {
                return  tool.dictTypeData('PRIORITY', String(text)) 
            },
            width:100
        },
        {
            title: '合同类型',
            align:'center',
            dataIndex: 'contractType',
            customRender: ({text}) => {
                return  tool.dictTypeData('SRM_CONTRACT_TYPE', String(text)) 
            },
            width:100
        },
        {
            title: '合同签订日期',
            align:'center',
            dataIndex: 'signDate',
            customRender:({text})=> text ? dayjs(text).format('YYYY-MM-DD') : '',
            width:120
        },
        {
            title: '开始日期',
            align:'center',
            dataIndex: 'startDate',
            customRender:({text})=> text ? dayjs(text).format('YYYY-MM-DD') : '',
            width:120
        },
        {
            title: '结束日期',
            align:'center',
            dataIndex: 'endDate',
            customRender:({text})=> text ? dayjs(text).format('YYYY-MM-DD') : '',
            width:120
        },
        {
            title: '合同状态',
            align:'center',
            dataIndex: 'status',
            customRender: ({text}) => {
                return  tool.dictTypeData('CONTRACT_STATUS', String(text)) 
            },
            width:100
        },
        {
            title: '合同附件',
            align:'center',
            dataIndex: 'attachment'
        },
        {
            title: '合同主要内容',
            align:'center',
            dataIndex: 'notes',
            width:200,
            ellipsis: true
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['purchaseContractEdit', 'purchaseContractDelete'])) {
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
        return purchaseContractApi.purchaseContractPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deletePurchaseContract = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        purchaseContractApi.purchaseContractDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchPurchaseContract = (params) => {
        purchaseContractApi.purchaseContractDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
