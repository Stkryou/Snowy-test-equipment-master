<template>
    <a-card :bordered="false">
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizSealAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizSealBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizSeal"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'sealTypr'">
							{{ $TOOL.dictTypeData('FLW_SEAL_TYPE', record.sealTypr) }}
						</template>
                <template v-if="column.dataIndex === 'sealUserStatus'">
                    {{ record.sealUserStatus == false ? '禁用' : '启用' }}
                </template>
                <template v-if="column.dataIndex === 'borrowStatus'">
                    {{ record.borrowStatus == false ? '未借用' : '已借用' }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizSealEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizSealEdit', 'bizSealDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizSeal(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizSealDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="seal">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizSealApi from '@/api/biz/bizSealApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '序号',
            dataIndex: 'code',
            align: 'center',
            width: 80,
        },
        {
            title: '印章名称',
            dataIndex: 'sealName',
            align: 'center'
        },
        {
            title: '印章类型',
            dataIndex: 'sealTypr',
            align: 'center'
        },
        {
            title: '印章管理人',
            dataIndex: 'sealManager',
            align: 'center'
        },
        {
            title: '印章状态',
            dataIndex: 'sealUserStatus',
            align: 'center'
        },
        {
            title: '借用状态',
            dataIndex: 'borrowStatus',
            align: 'center'
        },
        {
            title: '备注',
            dataIndex: 'remark',
            align: 'center'
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizSealEdit', 'bizSealDelete'])) {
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
        return bizSealApi.bizSealPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizSeal = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizSealApi.bizSealDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizSeal = (params) => {
        bizSealApi.bizSealDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
