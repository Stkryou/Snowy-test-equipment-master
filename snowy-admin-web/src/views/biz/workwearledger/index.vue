<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
			<a-row :gutter="24">
				<a-col :span="6">
					<a-form-item label="工装编码" name="number">
						<a-input v-model:value="searchFormState.number" placeholder="请输入工装编码" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="工装名称" name="name">
						<a-input v-model:value="searchFormState.name" placeholder="请输入工装名称" />
					</a-form-item>
				</a-col>
				<a-col :span="6">
					<a-form-item label="尺码规格" name="specification">
						<a-input v-model:value="searchFormState.specification" placeholder="请输入尺码规格" />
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
                    <a-button type="primary" @click="handleExport()" v-if="hasPerm('workwearLedgerOutducts')">
						<template #icon> <download-outlined /></template>
						导出
					</a-button>
					<a-button type="primary" @click="handleImport" v-if="hasPerm('workwearLedgerInducts')">
						<template #icon><import-outlined /></template>
						导入
					</a-button>
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('workwearLedgerAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('workwearLedgerBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchWorkwearLedger"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('workwearLedgerEdit')">编辑</a>
                        <a  @click="handlePush(record)" v-if="hasPerm('workwearLedgerImport')"> 入库 </a>
						<a  @click="handlePop(record)" v-if="hasPerm('workwearLedgerExport')"> 出库 </a>
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteWorkwearLedger(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('workwearLedgerDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <!-- 导入组件 -->
	<backpartimport ref="importRef" @importSuccess="tableRef.refresh(true)" />
	<backpartexport ref="exportRef" @importSuccess="tableRef.refresh(true)" />
    <backpartpush ref="pushRef" @importSuccess="tableRef.refresh(true)" />
	<backpartpop ref="popRef" @importSuccess="tableRef.refresh(true)" />
</template>

<script setup name="workwearledger">
    import backpartpush from './components/backpartpush.vue'
	import backpartpop from './components/backpartpop.vue'
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import workwearLedgerApi from '@/api/biz/workwearLedgerApi'
    import backpartimport from './components/backpartimport.vue'
    import backpartexport from './components/backpartexport.vue'
    
    const importRef = ref()
    const searchFormState = ref({})
	const exportRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const pushRef = ref()
	const popRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '工装编码',            
            dataIndex: 'number',
            align:'center'
        },
        {
            title: '工装名称',            
            dataIndex: 'name',
            align:'center'
        },
        {
            title: '尺码规格',            
            dataIndex: 'specification',
            align:'center'
        },
        {
            title: '工装数量',            
            dataIndex: 'count',
            align:'center'
        },
        {
            title: '单位',            
            dataIndex: 'unit',
            align:'center'
        },
        {
            title: '生产厂家',            
            dataIndex: 'manufacturer',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['workwearLedgerEdit', 'workwearLedgerDelete','workwearLedgerImport','workwearLedgerExport'])) {
        columns.push({
            title: '操作',
            dataIndex: 'action',
            align: 'center',
            width: '170px'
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
        return workwearLedgerApi.workwearLedgerPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteWorkwearLedger = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        workwearLedgerApi.workwearLedgerDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchWorkwearLedger = (params) => {
        workwearLedgerApi.workwearLedgerDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
    	// 导入操作
	const handleImport = () => {
		importRef.value.onOpen()
	}
	//导出操作
	const handleExport = () => {
		// 获取搜索表单中的具体字段
		// const { number, name, specification } = cloneDeep(searchFormState.value)

		// 合并搜索表单参数和表格参数
		const exportParams = {
			// number,
			// name,
			// specification,
			...searchFormState.value,
			size: tableRef.value?.pagination?.pageSize || 10,
			current: tableRef.value?.pagination?.current || 1
		}

		// 传递给导出组件
		exportRef.value.onOpen(exportParams)
	}
    //入库操作
	const handlePush = (record) =>{
		pushRef.value.onOpen(record)
	}
	//出库操作
	const handlePop = (record) =>{
		popRef.value.onOpen(record)
	}
</script>
