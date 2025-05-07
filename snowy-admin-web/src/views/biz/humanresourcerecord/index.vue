<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="姓名" name="name">
                        <a-input v-model:value="searchFormState.name" placeholder="请输入姓名" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="员工状态" name="status">
                        <a-input v-model:value="searchFormState.status" placeholder="请输入员工状态（正式、实习）" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('humanresourceRecordAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('humanresourceRecordBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchHumanresourceRecord"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record }">
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('humanresourceRecordEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['humanresourceRecordEdit', 'humanresourceRecordDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteHumanresourceRecord(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('humanresourceRecordDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="humanresourcerecord">

    import tool from '@/utils/tool'
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import humanresourceRecordApi from '@/api/biz/humanresourceRecordApi'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title: '姓名',
            dataIndex: 'name',
            align:'center'
        },
        {
            title: '性别',
            dataIndex: 'sex',
            align:'center'
        },
        {
            title: '手机号',
            dataIndex: 'phone',
            align:'center'
        },
        {
            title: '身份证号',
            dataIndex: 'idNumber',
            align:'center'
        },
        {
            title: '身份证附件',
            dataIndex: 'idCard',
            align:'center'
        },
        {
            title: '家庭住址',
            dataIndex: 'address',
            align:'center'
        },
        {
            title: '紧急联系人',
            dataIndex: 'emergencyContactPerson',
            align:'center'
        },
        {
            title: '紧急联系人关系',
            dataIndex: 'emergencyContactRelation',
            align:'center'
        },
        {
            title: '紧急联系人电话',
            dataIndex: 'emergencyContactPhoen',
            align:'center'
        },
        {
            title: '学历',
            dataIndex: 'education',
            align:'center'
        },
        {
            title: '毕业院校',
            dataIndex: 'college',
            align:'center'
        },
        {
            title: '专业',
            dataIndex: 'major',
            align:'center'
        },
        {
            title: '学历证明附件',
            dataIndex: 'degreeFile',
            align:'center'
        },
        {
            title: '简历附件',
            dataIndex: 'certificate',
            align:'center'
        },
        {
            title: '入职时间',
            dataIndex: 'startDate',
            align:'center'
        },
        {
            title: '邮箱地址',
            dataIndex: 'email',
            align:'center'
        },
        {
            title: '职位ID',
            dataIndex: 'positionId',
            align:'center'
        },
        {
            title: '直属主管',
            dataIndex: 'directorId',
            align:'center'
        },
        {
            title: '员工编号',
            dataIndex: 'empNo',
            align:'center'
        },
        {
            title: '员工类型（全职、兼职）',
            dataIndex: 'type',
            align:'center'
        },
        {
            title: '员工状态（正式、实习）',
            dataIndex: 'status',
            align:'center'
        },
        {
            title: '民族',
            dataIndex: 'nationality',
            align:'center'
        },
        {
            title: '政治面貌',
            dataIndex: 'membership',
            align:'center'
        },
        {
            title: '婚姻状况',
            dataIndex: 'marryState',
            align:'center'
        },
        {
            title: '银行卡号（工商）',
            dataIndex: 'bankCard',
            align:'center'
        },
        {
            title: '开户行',
            dataIndex: 'bankAddress',
            align:'center'
        },
        {
            title: '合同类型',
            dataIndex: 'contractType',
            align:'center'
        },
        {
            title: '合同生效时间',
            dataIndex: 'contractStartTime',
            align:'center'
        },
        {
            title: '合同结束时间',
            dataIndex: 'contractEndTime',
            align:'center'
        },
        {
            title: '离职附件证明',
            dataIndex: 'employmentSeparationCertificate',
            align:'center'
        },
        {
            title: '扩展信息',
            dataIndex: 'extJson',
            align:'center'
        },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['humanresourceRecordEdit', 'humanresourceRecordDelete'])) {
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
        return humanresourceRecordApi.humanresourceRecordPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteHumanresourceRecord = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        humanresourceRecordApi.humanresourceRecordDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchHumanresourceRecord = (params) => {
        humanresourceRecordApi.humanresourceRecordDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
