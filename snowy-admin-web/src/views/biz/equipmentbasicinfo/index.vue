<template>
    <a-card :bordered="false">
        <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState" class="ant-advanced-search-form">
            <a-row :gutter="24">
                <a-col :span="6">
                    <a-form-item label="设备名称" name="equipmentName">
                        <a-input v-model:value="searchFormState.equipmentName" placeholder="请输入设备名称" />
                    </a-form-item>
                </a-col>
                <a-col :span="6">
                    <a-form-item label="设备编号" name="equipmentNumber">
                        <a-input v-model:value="searchFormState.equipmentNumber" placeholder="请输入设备编号" />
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
                    <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizEquipmentBasicInfoAdd')">
                        <template #icon><plus-outlined /></template>
                        新增
                    </a-button>
                    <xn-batch-button
                        v-if="hasPerm('bizEquipmentBasicInfoBatchDelete')"
                        buttonName="批量删除"
                        icon="DeleteOutlined"
                        :selectedRowKeys="selectedRowKeys"
                        @batchCallBack="deleteBatchBizEquipmentBasicInfo"
                    />
                </a-space>
            </template>
            <template #bodyCell="{ column, record ,index}">
                <template v-if="column.dataIndex == 'code'">{{index+1}}</template>
                <template v-if="column.dataIndex === 'status'">{{record.status === 1 ? '在用' : '闲置'}}</template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a @click="formRef.onOpen(record)" v-if="hasPerm('bizEquipmentBasicInfoEdit')">编辑</a>
                        <a-divider type="vertical" v-if="hasPerm(['bizEquipmentBasicInfoEdit', 'bizEquipmentBasicInfoDelete'], 'and')" />
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizEquipmentBasicInfo(record)">
                            <a-button type="link" danger size="small" v-if="hasPerm('bizEquipmentBasicInfoDelete')">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </s-table>
    </a-card>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
</template>

<script setup name="equipmentbasicinfo">
    import { cloneDeep } from 'lodash-es'
    import Form from './form.vue'
    import bizEquipmentBasicInfoApi from '@/api/biz/bizEquipmentBasicInfoApi'
    import dayjs from 'dayjs'
    const searchFormState = ref({})
    const searchFormRef = ref()
    const tableRef = ref()
    const formRef = ref()
    const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
    const columns = [
        {
            title:'序号',
            dataIndex:'code',
            align:'center',
            width:80
        },
        {
            title: '设备名称',
            dataIndex: 'equipmentName',
            align: 'center',
        },
        {
            title: '设备编号',
            dataIndex: 'equipmentNumber',
            align: 'center',
        },
        {
            title: '设备分类',
            dataIndex: 'equipmentCategoryName',
            align: 'center',
        },
        // {
        //     title: '管理等级',
        //     dataIndex: 'managementLevel',
        //     align: 'center',
        // },
        {
            title: '归属组织',
            dataIndex: 'ascription',
            align: 'center',
        },
        {
            title: '设备规格',
            dataIndex: 'equipmentSpecification',
            align: 'center',
        },
        {
            title: '设备状态',
            dataIndex: 'status',
            align: 'center',
        },
        {
            title: '设备制造商',
            dataIndex: 'equipmentManufacturer',
            align: 'center',
        },
        // {
        //     title: '出厂编号',
        //     dataIndex: 'outFactoryNumber'
        // },
        // {
        //     title: '出厂时间',
        //     dataIndex: 'outFactoryTime',
        //     align: 'center',
        // },
        {
            title: '设备供应商',
            dataIndex: 'equipmentSupplier',
            align: 'center',
        },
        {
            title: '购买时间',
            dataIndex: 'buyTime',
            align: 'center',
            customRender: ({text}) => {
                return text ? dayjs(text).format('YYYY-MM-DD') : ''
            }
        },
        {
            title: '启用时间',
            dataIndex: 'enableTime',
            align: 'center',
            customRender: ({text}) => {
                return text ? dayjs(text).format('YYYY-MM-DD') : ''
            }
        },
        {
            title: '使用年限(年)',
            dataIndex: 'usefulLife',
            align: 'center',
        },
        // {
        //     title: '扩展信息',
        //     dataIndex: 'extJson'
        // },
    ]
    // 操作栏通过权限判断是否显示
    if (hasPerm(['bizEquipmentBasicInfoEdit', 'bizEquipmentBasicInfoDelete'])) {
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
        return bizEquipmentBasicInfoApi.bizEquipmentBasicInfoPage(Object.assign(parameter, searchFormParam)).then((data) => {
            return data
        })
    }
    // 重置
    const reset = () => {
        searchFormRef.value.resetFields()
        tableRef.value.refresh(true)
    }
    // 删除
    const deleteBizEquipmentBasicInfo = (record) => {
        let params = [
            {
                id: record.id
            }
        ]
        bizEquipmentBasicInfoApi.bizEquipmentBasicInfoDelete(params).then(() => {
            tableRef.value.refresh(true)
        })
    }
    // 批量删除
    const deleteBatchBizEquipmentBasicInfo = (params) => {
        bizEquipmentBasicInfoApi.bizEquipmentBasicInfoDelete(params).then(() => {
            tableRef.value.clearRefreshSelected()
        })
    }
</script>
