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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizAddressBookAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizAddressBookBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizAddressBook"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record,index }">
                <template v-if="column.dataIndex === 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'sex'">
                    {{ record.sex === 0? '男' : '女' }}
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizAddressBookEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizAddressBookEdit', 'bizAddressBookDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizAddressBook(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizAddressBookDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="addressbook">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizAddressBookApi from '@/api/biz/bizAddressBookApi'
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px'
        },
        {
            title: '名称',
            dataIndex: 'name'
        },
        {
            title: '性别',
            dataIndex: 'sex'
        },
        {
            title: '地址',
            dataIndex: 'address'
        },
        {
            title: '电话',
            dataIndex: 'phone'
        },
        {
            title: '手机号',
            dataIndex: 'mobilePhone'
        },
        {
            title: '职位',
            dataIndex: 'position'
        },
        {
            title: '工作单位',
            dataIndex: 'org'
        },
        {
            title: '身份证号',
            dataIndex: 'idCard'
        },
        {
            title: '备注',
            dataIndex: 'remark'
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizAddressBookEdit', 'bizAddressBookDelete'])) {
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
        return bizAddressBookApi.bizAddressBookPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizAddressBook = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizAddressBookApi.bizAddressBookDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizAddressBook = (params) => {
        bizAddressBookApi.bizAddressBookDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
