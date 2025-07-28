<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="检验日期" name="jyrq">
                        <a-range-picker v-model:value="searchFormState.jyrq" value-format="YYYY-MM-DD HH:mm:ss" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="生产日期" name="scrq">
                        <a-range-picker v-model:value="searchFormState.scrq" value-format="YYYY-MM-DD HH:mm:ss" show-time />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="质量等级" name="zldj">
                        <a-input v-model:value="searchFormState.zldj" placeholder="请输入质量等级" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="产品名称" name="cpmc">
                        <a-input v-model:value="searchFormState.cpmc" placeholder="请输入产品名称" />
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
                <a-space>
					<a-button type="primary" @click="glglinFlwSend()">
						<template #icon><plus-outlined /></template>
						发起质量检测申请流程
					</a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizGlglChayeReportYunzhouCyBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizGlglChayeReportYunzhouCy"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizGlglChayeReportYunzhouCyEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizGlglChayeReportYunzhouCyEdit', 'bizGlglChayeReportYunzhouCyDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizGlglChayeReportYunzhouCy(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizGlglChayeReportYunzhouCyDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
	<startProcess ref="startProcessRef" @successful="tableRef ? tableRef.refresh() : undefined" />
</template>

<script setup name="glglchayereportyunzhoucy">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizGlglChayeReportYunzhouCyApi from '@/api/bizGlglChayeReport/bizGlglChayeReportYunzhouCyApi'
	import processMyApi from '@/api/flw/processMyApi'
	import startProcess from '@/views/flw/task/newTask/startProcess.vue'
	import {message} from "ant-design-vue";
	import {ref} from "vue";

	//发起流程
	const isLoading = ref(false)
	const FLOW_NAME = '云州茶业出厂检验表'
	const myModelList = ref([])
	const startProcessRef = ref()

	const glglinFlwSend = async (record) => {
		try {
			isLoading.value = true
			const data = await processMyApi.processMyModelList()
			myModelList.value = data

			// 检查返回数据有效性
			if (!myModelList.value || !Array.isArray(myModelList.value)) {
				message.error({
					content: '获取流程模型列表失败，请检查系统配置',
					duration: 3
				})
				return
			}

			// 获取报价单审批流程
			const flow = myModelList.value.find((item) => item.name === FLOW_NAME)

			if (!flow) {
				message.warning({
					content: `未找到"${FLOW_NAME}"流程配置，请联系管理员进行配置`,
					duration: 4
				})
				return
			}
			startProcessRef.value.onOpen(flow.id, 'NEW')
		} catch (error) {
			message.error({
				content: '系统异常，获取流程模型失败，请稍后重试',
				duration: 3
			})
		} finally {
			isLoading.value = false
		}
	}

    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    // 查询区域显示更多控制
    const advanced = ref(false)
    const toggleAdvanced = () => {
        advanced.value = !advanced.value
    }
    const columns = [

		{
			title: '产品名称',
			dataIndex: 'cpmc',
			align:'center'
		},
		{
			title: '产品批号',
			dataIndex: 'cpph',
			align:'center'
		},
		{
            title: '检验日期',
            dataIndex: 'jyrq',
            align:'center'
        },
        {
            title: '生产日期',
            dataIndex: 'scrq',
            align:'center'
        },
        {
            title: '质量等级',
            dataIndex: 'zldj',
            align:'center'
        },
        {
            title: '批量（KG）',
            dataIndex: 'pl',
            align:'center'
        },

		{
			title: '检验结果',
			dataIndex: 'jyjl',
			align:'center'
		},
        {
            title: '扩展信息',
            dataIndex: 'extJson',
            align:'center'
        },
		{
			title: '备注',
			dataIndex: 'bz',
			align:'center'
		},
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizGlglChayeReportYunzhouCyEdit', 'bizGlglChayeReportYunzhouCyDelete'])) {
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
        // jyrq范围查询条件重载
        if (searchFormParam.jyrq) {
            searchFormParam.startJyrq = searchFormParam.jyrq[0]
            searchFormParam.endJyrq = searchFormParam.jyrq[1]
            delete searchFormParam.jyrq
        }
        // scrq范围查询条件重载
        if (searchFormParam.scrq) {
            searchFormParam.startScrq = searchFormParam.scrq[0]
            searchFormParam.endScrq = searchFormParam.scrq[1]
            delete searchFormParam.scrq
        }
        return bizGlglChayeReportYunzhouCyApi.bizGlglChayeReportYunzhouCyPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizGlglChayeReportYunzhouCy = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizGlglChayeReportYunzhouCyApi.bizGlglChayeReportYunzhouCyDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizGlglChayeReportYunzhouCy = (params) => {
        bizGlglChayeReportYunzhouCyApi.bizGlglChayeReportYunzhouCyDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
