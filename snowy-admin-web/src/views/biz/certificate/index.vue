<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="证件拥有者" name="certificateOwnerName">
                        <a-input v-model:value="searchFormState.certificateOwnerName" placeholder="请输入证件拥有者" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="证件名称" name="certificateName">
                        <a-input v-model:value="searchFormState.certificateName" placeholder="请输入证件名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="证件类型" name="certificateType">
                        <a-select v-model:value="searchFormState.certificateType" placeholder="请选择证件类型" :options="cardList" />
                        <!-- <a-input v-model:value="searchFormState.certificateType" placeholder="请输入证件类型" /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="发证单位" name="issueUnit">
                        <a-input v-model:value="searchFormState.issueUnit" placeholder="请输入发证单位" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="证书编号" name="certificateNumber">
                        <a-input v-model:value="searchFormState.certificateNumber" placeholder="请输入证书编号" />
                    </a-form-item>
                </a-col>
                <a-col :span="6" v-show="advanced">
                    <a-form-item label="状态" name="certificateStatus">
                        <a-select v-model:value="searchFormState.certificateStatus" placeholder="请选择状态" :options="[{label: '空闲', value: false}, {label: '非空闲', value: true}]" />
                        <!-- <a-input v-model:value="searchFormState.certificateStatus" placeholder="请输入0：空闲  1：非空闲" /> -->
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizCertificateAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizCertificateBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizCertificate"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizCertificateEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizCertificateEdit', 'bizCertificateDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizCertificate(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizCertificateDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="certificate">
 
    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizCertificateApi from '@/api/biz/bizCertificateApi'
    import dayjs from 'dayjs'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const cardList = tool.dictList('CARD_TYPE')
    // 查询区域显示更多控制
    const advanced = ref(false)
    const toggleAdvanced = () => {
        advanced.value = !advanced.value
    }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            customRender: ({ index}) => {
                return index + 1
            },
            width:'60px'
        },
        {
            title: '证件拥有者',            
            dataIndex: 'certificateOwnerName',
            align:'center'
        },
        {
            title: '证件名称',            
            dataIndex: 'certificateName',
            align:'center'
        },
        {
            title: '证件类型',            
            dataIndex: 'certificateType',
            align:'center',
            customRender: ({text}) => { 
                return tool.dictTypeData('CARD_TYPE', text)
            }
        },
        {
            title: '发证单位',            
            dataIndex: 'issueUnit',
            align:'center'
        },
        {
            title: '证书编号',            
            dataIndex: 'certificateNumber',
            align:'center'
        },
        {
            title: '发证日期',            
            dataIndex: 'certificateRegistrationDate',
            align:'center',
            customRender: ({text}) => {
                return text ? dayjs(text).format('YYYY-MM-DD') : ''
            }
        },
        {
            title: '状态',            
            dataIndex: 'certificateStatus',
            align:'center',
            customRender: ({text}) => {
                return text === false ? '空闲' : '非空闲'
            }
        },
        {
            title: '备注',            
            dataIndex: 'notes',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizCertificateEdit', 'bizCertificateDelete'])) {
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
    //      if (searchFormParam) {
    //     tool.trim(searchFormParam)
    //    }
        return bizCertificateApi.bizCertificatePage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizCertificate = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizCertificateApi.bizCertificateDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizCertificate = (params) => {
        bizCertificateApi.bizCertificateDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
