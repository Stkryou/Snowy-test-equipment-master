<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="用车人" name="carUseName">
                        <a-input v-model:value="searchFormState.carUseName" placeholder="请输入用车人" />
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
        >
            <template #operator class="table-operator">
                <a-space>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizRegistrationCarAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizRegistrationCarBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizRegistrationCar"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex === 'code'">{{ index+1 }}</template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <!-- <a @click="formRef.onOpen(record)" v-if="hasPerm('bizRegistrationCarEdit')">编辑</a> -->
                        <!-- <a-divider type="vertical" v-if="hasPerm(['bizRegistrationCarEdit', 'bizRegistrationCarDelete'], 'and')" /> -->
                        <a @click="returnFormRef.onOpen(record)" v-if="hasPerm('bizRegistrationCarEdit')">还车</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizRegistrationCarEdit', 'bizRegistrationCarDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizRegistrationCar(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizRegistrationCarDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <ReturnForm ref="returnFormRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="registrationcar">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import ReturnForm from './returncarform.vue'
    import bizRegistrationCarApi from '@/api/biz/bizRegistrationCarApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const returnFormRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:'60px'
        },
        {
            title: '用车人',
            dataIndex: 'carUseName',
            align:'center',
        },
        {
            title: '车辆名称',
            dataIndex: 'carName',
            align:'center',
        },
        {
            title: '出发位置',
            dataIndex: 'carDepartureAddress',
            align:'center',
        },
        {
            title: '用车事由',
            dataIndex: 'carReason',
            align:'center',
        },
        
        {
            title: '用车开始日期',
            dataIndex: 'carBeginDate',
            align:'center',
        },
        {
            title: '用车结束时间',
            dataIndex: 'carEndTime',
            align:'center',
        },
        {
            title: '停放位置',
            dataIndex: 'carPickingLocation',
            align:'center',
        }
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizRegistrationCarEdit', 'bizRegistrationCarDelete'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '200px'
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
        return bizRegistrationCarApi.bizRegistrationCarPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizRegistrationCar = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizRegistrationCarApi.bizRegistrationCarDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizRegistrationCar = (params) => {
        bizRegistrationCarApi.bizRegistrationCarDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
