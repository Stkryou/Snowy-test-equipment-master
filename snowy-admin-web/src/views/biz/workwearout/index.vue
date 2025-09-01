<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="出库单编码" name="number">
						<a-input v-model:value="searchFormState.number" placeholder="请输入出库单编码" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="出库人姓名" name="outClerkName">
						<a-input v-model:value="searchFormState.outClerkName" placeholder="请输入出库人姓名" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('workwearOutAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('workwearOutBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchWorkwearOut"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('workwearOutEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['workwearOutEdit', 'workwearOutDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWorkwearOut(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('workwearOutDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
                <template v-if="column.dataIndex === 'outTarget'">
					{{ outTargetMap[record.outTarget] || record.outTarget }}
				</template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="workwearout">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import workwearOutApi from '@/api/biz/workwearOutApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const outTargetMap = {
    'hidden_trouble': '隐患排除',
    'inspection_repair': '检维修',
    'maintenance': '保养',
    'normal_use': '正常使用',
    'other': '其他用途'
    }
    const columns = [
        {
            title: '出库单编码',            
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '出库目的',            
            dataIndex: 'outTarget',
            align:'center'
        },
        {
            title: '出库数量',            
            dataIndex: 'outCount',
            align:'center'
        },
        {
            title:'出库时间',
            dataIndex:"createTime",
            align:'center'
        },
        {
            title: '单位',            
            dataIndex: 'unit',
            align:'center'
        },
        {
            title: '出库人姓名',            
            dataIndex: 'outClerkName',
            align:'center'
        },
        {
            title: '备注',            
            dataIndex: 'remark',
            align:'center'
        },
        {
            title: '扩展信息',            
            dataIndex: 'extJson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['workwearOutEdit', 'workwearOutDelete'])) {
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
        if (searchFormParam) {
            tool.trim(searchFormParam)
        }
        return workwearOutApi.workwearOutPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteWorkwearOut = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        workwearOutApi.workwearOutDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchWorkwearOut = (params) => {
        workwearOutApi.workwearOutDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
