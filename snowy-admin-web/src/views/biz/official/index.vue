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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizOfficialAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizOfficialBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizOfficial"
                    />
                </a-space>
            </template>
            
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'image'">
					<div v-if="record.image">
						<a-image :src="record.image" style="width: 30px; height: 30px" />
					</div>
					<span v-else>未上传</span>
				</template>
                <template v-if="column.dataIndex === 'currentState'">
					<span v-if="record.currentState === '1'">行政负责人审批中</span>
					<span v-if="record.currentState === '2'">总经理审批中</span>
					<span v-if="record.currentState === '3'">审批完结</span>
				</template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizOfficialEdit') && userInfo.positionName != '总经理' && userInfo.positionName != '行政负责人'"> 编辑</a>
                        <a @click="detailRef.onOpen(record.id)" v-if="hasPerm('bizOfficialEdit') && (userInfo.positionName == '总经理' || userInfo.positionName == '行政负责人')">审批</a>
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizOfficial(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizOfficialDelete') && userInfo.positionName != '总经理' && userInfo.positionName != '行政负责人'">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <detail ref="detailRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="official">
    import Form from './form.vue'
    import bizOfficialApi from '@/api/biz/bizOfficialApi'
    import { globalStore } from '@/store'
    import Detail from './detail.vue'
    const detailRef = ref()
    const store = globalStore()
    const userInfo = computed(() => {
		if (store.userInfo) {
			return store.userInfo
		} else {
			return {
				positionName: ''
			}
		}
	})
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '标题',            
            dataIndex: 'title',
            align:'center'
        },
        {
            title: '封面图',            
            dataIndex: 'image',
            align:'center'
        },
        {
            title: '审批进度',            
            dataIndex: 'currentState',
            align:'center'
        },
        {
            title: '备注',            
            dataIndex: 'remark',
            align:'center'
        },
        {
            title: '创建人',            
            dataIndex: 'userName',
            align:'center'
        },
        {
            title: '创建时间',            
            dataIndex: 'createTime',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizOfficialEdit', 'bizOfficialDelete'])) {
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
        return bizOfficialApi.bizOfficialPage(parameter).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizOfficial = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizOfficialApi.bizOfficialDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizOfficial = (params) => {
        bizOfficialApi.bizOfficialDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
