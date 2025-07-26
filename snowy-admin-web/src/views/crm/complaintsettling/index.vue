<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="产品型号" name="productLine">
                        <a-input v-model:value="searchFormState.productLine" placeholder="请输入产品型号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="区域" name="region">
                        <a-input v-model:value="searchFormState.region" placeholder="请输入区域" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="产品型号" name="productInfo">
                        <a-input v-model:value="searchFormState.productInfo" placeholder="请输入产品型号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="负责人" name="superintendent">
                        <a-input v-model:value="searchFormState.superintendent" placeholder="请输入负责人" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="状态" name="status" placeholder="请选择状态">
                     <a-select v-model:value="searchFormState.status">
							<a-select-option v-for="item in statusList" :key="item.value" :value="item.value" :label="item.name">  {{
								item.name
							}}</a-select-option>
						</a-select>
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="关闭时间" name="closedDate">
                        <a-range-picker v-model:value="searchFormState.closedDate" show-time />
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
            </template>
            <template #bodyCell="{ column, record,text }">
                 <template v-if="column.dataIndex === 'status'">
						<a-tag v-if="text === 0" color="blue">待处理</a-tag>
						<a-tag v-if="text === 1" color="green">处理中</a-tag>
						<a-tag v-if="text === 2" color="cyan">已完成</a-tag>
						<a-tag v-if="text === 3" color="red">已取消</a-tag>
					</template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a-button type="link"  @click="formRef.onOpen(record)" v-if="hasPerm('complaintsettlingEdit')" :disabled="record.status === 3 || record.status === 2">处理</a-button>
                        
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="aftersalescomplaint">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import afterSalesComplaintApi from '@/api/crm/afterSalesComplaintApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const statusList = ref([
		{ name: '待处理', value: 0 },
		{ name: '处理中', value: 1 },
		{ name: '已完成', value: 2 },
		{ name: '已取消', value: 3 }
	])
    // 查询区域显示更多控制
    const advanced = ref(false)
    const toggleAdvanced = () => {
        advanced.value = !advanced.value
    }
    const columns = [
       {
            title:'序号',
            dataIndex:'index',
            align:'center',
            width:60,
            customRender:({index}) => {
                return index+1
            }
        },
		{
			title: '产品型号',
			dataIndex: 'productLine',
			align: 'center'
		},
		{
			title: '区域',
			dataIndex: 'region',
			align: 'center'
		},
		{
			title: '产品型号',
			dataIndex: 'productInfo',
			align: 'center'
		},
	
		{
			title: '负责人',
			dataIndex: 'superintendent',
			align: 'center'
		},
		{
			title: '状态',
			dataIndex: 'status',
			align: 'center'
		},
        	{
			title: '问题描述',
			dataIndex: 'content',
			align: 'center',
			ellipsis: true
		
		},
		{
			title: '跟进状况',
			dataIndex: 'followStatus',
			align: 'center',
			ellipsis: true
		},
		{
			title: '原因',
			dataIndex: 'reason',
			align: 'center',
			ellipsis: true
		},
		{
			title: '改善对策',
			dataIndex: 'correctiveAction',
			align: 'center',        
			ellipsis: true

		},
		{
			title: '关闭时间',
			dataIndex: 'closedDate',
			align: 'center'
		},
        {
			title: '反馈人',
			dataIndex: 'createUserName',
			align: 'center'
		},
        // {
        //     title: '扩展信息',            
        //     dataIndex: 'extJson',
        //     align:'center'
        // },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['complaintsettlingEdit'])) {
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
        // closedDate范围查询条件重载
        if (searchFormParam.closedDate) {
            searchFormParam.startClosedDate = searchFormParam.closedDate[0]
            searchFormParam.endClosedDate = searchFormParam.closedDate[1]
            delete searchFormParam.closedDate
        }
        return afterSalesComplaintApi.afterSalesComplaintPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteAfterSalesComplaint = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        afterSalesComplaintApi.afterSalesComplaintDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchAfterSalesComplaint = (params) => {
        afterSalesComplaintApi.afterSalesComplaintDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
