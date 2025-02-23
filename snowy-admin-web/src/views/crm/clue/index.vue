<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="线索名称" name="clueName">
                        <a-input v-model:value="searchFormState.clueName" placeholder="请输入线索名称" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizClueAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <a-button type="primary" style="background-color:#695ACA" @click="convertCustomer">
                        <template #icon><SendOutlined /></template>
                        转换为客户
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizClueBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizClue"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'converted'">
                    <!-- {{ record.converted ? '是' : '否' }} -->
                      <a-tag v-if="record.converted == 0" color="red">否</a-tag>
                      <a-tag v-if="record.converted == 1" color="green">是</a-tag>
                </template>
                <template v-if="column.dataIndex === 'sourceOfClues'">
                    {{ $TOOL.dictTypeData('CLUB_NAME', String(record.sourceOfClues)) }}
                </template>
                <template v-if="column.dataIndex === 'customLevel'">
                    {{ $TOOL.dictTypeData('CUSTOMER_LEVEL', String(record.customLevel)) }}
                </template>
                <template v-if="column.dataIndex === 'customerIndustry'">
                    {{ $TOOL.dictTypeData('CUSTOMER_INDUSTRY', String(record.customerIndustry)) }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizClueEdit')">修改</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizClueEdit', 'bizClueDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizClue(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizClueDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="clue">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizClueApi from '@/api/crm/bizClueApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            width: 60,
            fixed: 'left',
            align: 'center'
        },
        {
            title: '已转换',
            dataIndex: 'converted',
            align: 'center'
        },
        {
            title: '线索名称',
            dataIndex: 'clueName',
            align: 'center'
        },
        {
            title: '负责人',
            dataIndex: 'personInCharge',
            align: 'center'
        },
        {
            title: '线索来源',
            dataIndex: 'sourceOfClues',
            align: 'center'
        },
        {
            title: '客户级别',
            dataIndex: 'customLevel',
            align: 'center'
        },
        {
            title: '客户行业',
            dataIndex: 'customerIndustry',
            align: 'center'
        },
        {
            title: '联系人',
            dataIndex: 'contract',
            align: 'center'
        },
        {
            title: '联系电话',
            dataIndex: 'phone',
            align: 'center'
        },
        {
            title: '跟进日期',
            dataIndex: 'followTime',
            align: 'center'
        },
        {
            title: '地址',
            dataIndex: 'address',
            align: 'center'
        },
        {
            title: '线索描述',
            dataIndex: 'clubNotes',
            align: 'center'
        },
        {
            title: '备注',
            dataIndex: 'notes',
            align: 'center'
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizClueEdit', 'bizClueDelete'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '150px',
            fixed: 'right'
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
        return bizClueApi.bizCluePage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizClue = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizClueApi.bizClueDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizClue = (params) => {
        bizClueApi.bizClueDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
    // 转化客户
    const convertCustomer = () => {
        const params = []
        selectedRowKeys.value.forEach(item => {
            params.push({
                id: item
            })
        })

        bizClueApi.bizClueConvertCustomer(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
</script>
