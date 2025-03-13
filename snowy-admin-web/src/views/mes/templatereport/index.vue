<template>
    <a-row :gutter="10" v-if="isTable">
        <a-col :xs="24" :sm="24" :md="24" :lg="6" :xl="6">
            <a-card :bordered="false" :loading="cardLoading">
                <a-tree v-if="treeData.length > 0" v-model:expandedKeys="defaultExpandedKeys" :tree-data="treeData"
                    :field-names="treeFieldNames" @select="treeSelect">
                    <template #title="{ id, name, parentId, children }">
                        <a-dropdown :trigger="['contextmenu']">
                            <!-- {{ id }} -->
                            <a-tooltip placement="top" title="左键选中分类，右键可新增下级分类或修改本分类名称" :color="color">
                                <span>{{ name }}</span>
                            </a-tooltip>
                            <template #overlay>
                                <a-menu
                                    @click="({ key: menuKey }) => onContextMenuClick({ id, parentId, 'key': menuKey, 'categoryName': name }, menuKey)">
                                    <a-menu-item key="1">新增下级</a-menu-item>
                                    <a-menu-item key="2" v-if="parentId != '-1'">修改</a-menu-item>
                                    <a-menu-item key="3" v-if="parentId != '-1' && !children">删除</a-menu-item>
                                </a-menu>
                            </template>

                        </a-dropdown>
                    </template>
                    <template #switcherIcon="{ switcherCls }"><down-outlined :class="switcherCls" /></template>
                </a-tree>
                <a-empty v-else :image="Empty.PRESENTED_IMAGE_SIMPLE" />
            </a-card>
        </a-col>
        <a-col :xs="24" :sm="24" :md="24" :lg="18" :xl="18">
            <a-card :bordered="false">
                <a-form ref="searchFormRef" name="advanced_search" :model="searchFormState"
                    class="ant-advanced-search-form">
                    <a-row :gutter="24">
                        <!-- <a-col :span="6">
                            <a-form-item label="分类ID" name="categoryId">
                                <a-input v-model:value="searchFormState.categoryId" placeholder="请输入分类ID" />
                            </a-form-item>
                        </a-col> -->
                        <a-col :span="6">
                            <a-form-item label="报表名称" name="reportName">
                                <a-input v-model:value="searchFormState.reportName" placeholder="请输入报表名称" />
                            </a-form-item>
                        </a-col>
                        <a-col :span="6">
                            <a-form-item label="周期" name="reportCycle">
                                <a-select v-model:value="searchFormState.reportCycle" placeholder="请选择周期"
                                    :options="reportCycleOptions" />
                            </a-form-item>
                        </a-col>
                        <a-col :span="6">
                            <a-button type="primary" @click="tableRef.refresh(true)">查询</a-button>
                            <a-button style="margin: 0 8px" @click="reset">重置</a-button>
                        </a-col>
                    </a-row>
                </a-form>
                <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
                    :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
                    <!-- <template #operator class="table-operator">
                        <a-space>
                            <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizReportAdd')">
                                <template #icon><plus-outlined /></template>
                                新增
                            </a-button>
                            <xn-batch-button v-if="hasPerm('bizReportBatchDelete')" buttonName="批量删除"
                                icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                                @batchCallBack="deleteBatchBizReport" />
                        </a-space>
                    </template> -->
                    <template #bodyCell="{ column, record }">
                        <!-- <template v-if="column.dataIndex === 'reportCycle'">
                            {{ $TOOL.dictTypeData('STATISTICAL_PERIOD', record.reportCycle) }}
                        </template> -->
                        <template v-if="column.dataIndex === 'action'">
                            <a-space>
                                <!-- <a @click="formRef.onOpen(record)" v-if="hasPerm('bizReportEdit')">编辑</a>
                                <a-divider type="vertical"
                                    v-if="hasPerm(['bizReportEdit', 'bizReportDelete'], 'and')" /> -->
                                <a @click="setData(record)">配置</a>
                                <!-- <a-divider type="vertical"
                                    v-if="hasPerm(['bizReportEdit', 'bizReportDelete'], 'and')" /> -->
                                <!-- <a-popconfirm title="确定要删除吗？" @confirm="deleteBizReport(record)">
                                    <a-button type="link" danger size="small"
                                        v-if="hasPerm('bizReportDelete')">删除</a-button>
                                </a-popconfirm> -->
                            </a-space>
                        </template>
                    </template>
                </s-table>
            </a-card>
        </a-col>
    </a-row>
    <div v-else>
        <a-card :bordered="false">
            <a-form ref="datesSearchFormRef" name="advanced_search" :model="datesSearchFormState"
                class="ant-advanced-search-form">
                <a-row :gutter="24">

                    <a-col :span="6">
                        <a-form-item label="时间" name="reportDate">
                            <a-date-picker v-model:value="datesSearchFormState.reportDate" placeholder="请选择时间"
                                style="width: 100%;" />

                        </a-form-item>
                    </a-col>
                    <a-col :span="6">
                        <a-button type="primary" @click="searchData">查询</a-button>
                        <a-button style="margin: 0 8px" @click="resetData">重置</a-button>
                        <a-button type="primary" style="margin: 0 8px" @click="handleConfirm">保存</a-button>
                        <a-button type="primary" style="margin: 0 8px" @click="isTable = true">返回</a-button>
                    </a-col>
                </a-row>
                <a-space style="margin-bottom: 16px">
                    <!-- <a-button type="primary" @click="getData">导出</a-button> -->

                </a-space>
            </a-form>
        </a-card>

        <a-card style="height:800px;margin-top: 16px;">
            <RecordLuckysheet ref="luckysheetRef" :setRecordData='setRecordData' />
        </a-card>
    </div>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <categoryForm ref="categoryFormRef" @successful="getTreeData" />
</template>

<script setup name="templatereport">

import tool from '@/utils/tool'
import RecordLuckysheet from '@/components/RecordLuckysheet/index.vue'
import { cloneDeep } from 'lodash-es'
import { message, Empty } from 'ant-design-vue'
import Form from './form.vue'
import categoryForm from './categoryForm.vue'
import { isEmpty } from 'lodash-es'
import dayjs from "dayjs"
const isTable = ref(true)
const luckysheetRef = ref()
const treeFieldNames = { children: 'children', title: 'name', key: 'id' }
import mesReportCategoryApi from '@/api/mes/mesReportCategoryApi'
import mesReportApi from '@/api/mes/mesReportApi'
const searchFormState = ref({})
const searchFormRef = ref()
const datesSearchFormState = ref({ reportDate: dayjs() })
const datesSearchFormRef = ref()
const tableRef = ref()
const formRef = ref()
const categoryFormRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const cardLoading = ref(true)
const color = ref('#f50')
const reportCycleOptions = tool.dictList('STATISTICAL_PERIOD')
const defaultExpandedKeys = ref([])
const treeData = ref([])
const setRecordData = ref({})
const columns = [
    {
        title: '序号',
        dataIndex: 'index',
        align: 'center',
        customRender: ({ index }) => {
            return index + 1
        }
    },
    {
        title: '分类名称',
        dataIndex: 'categoryName',
        align: 'center'
    },
    {
        title: '报表名称',
        dataIndex: 'reportName',
        align: 'center'
    },
    {
        title: '周期',
        dataIndex: 'reportCycle',
        align: 'center'
    },
    // {
    //     title: '扩展信息',
    //     dataIndex: 'extJson',
    //     align: 'center'
    // },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizReportEdit', 'bizReportDelete'])) {
    columns.push({
        title: '操作',
        dataIndex: 'action',
        align: 'center',
        width: '200px'
    })
}
//设置数据
const setData = (record) => {
    isTable.value = false
    let recordData = cloneDeep(record)
    setRecordData.value = recordData
    setRecordData.value.reportDate = datesSearchFormState.value.reportDate

}
const searchData = () => {
    setRecordData.value.reportDate = datesSearchFormState.value.reportDate
}
const resetData = () => {
    datesSearchFormRef.value.resetFields()
    datesSearchFormState.reportDate = dayjs()
    setRecordData.value.reportDate = datesSearchFormState.value.reportDate

}
// const 
const handleConfirm = () => {
    // 获取文件
    // luckysheetRef.value.downloadExcel().then((res) => {
    //     console.log(res,luckysheetRef.value); //这就是file文件，可以在这里传给后端
    //     // loadExcel(res)
    //     luckysheetRef.value.loadExcel(res)
    // })
    // luckysheetRef.value.saveExcel().then(res => {
    //     sessionStorage.setItem('luckysheet_data', JSON.stringify(res))
    // })
    luckysheetRef.value.saveExcel()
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
    return mesReportApi.bizReportPage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}
const getTreeData = () => {
    mesReportCategoryApi.mesReportCategoryTree().then((res) => {
        cardLoading.value = false
        if (res !== null) {
            treeData.value = res
            if (isEmpty(defaultExpandedKeys.value)) {
                // 默认展开2级
                treeData.value.forEach((item) => {
                    // 因为0的顶级
                    if (item.parentId === '0') {
                        defaultExpandedKeys.value.push(item.id)
                        // 取到下级ID
                        if (item.children) {
                            item.children.forEach((items) => {
                                defaultExpandedKeys.value.push(items.id)
                            })
                        }
                    }
                })
            }
        }
    })
        .finally(() => {
            cardLoading.value = false
        })
}
// 点击树查询
const treeSelect = (selectedKeys) => {
    console.log(selectedKeys, 'selectedKeys')
    // formRef.value.onOpen(selectedKeys[0])
    if (selectedKeys.length > 0) {
        searchFormState.value.categoryId = selectedKeys[0]
    } else {
        delete searchFormState.value.orgId
    }
    tableRef.value.refresh(true)
}
const onContextMenuClick = (treeKey, menuKey) => {
    console.log(treeKey, menuKey)
    // categoryFormRef.value.onOpen(treeKey, menuKey)
    if (menuKey === '3') {
        deleteCategory(treeKey)
    } else {
        categoryFormRef.value.onOpen(treeKey, menuKey)
    }
}
// 删除分类
const deleteCategory = (record) => {
    let id = record.id


    mesReportCategoryApi.mesReportCategoryDelete({ id }).then(() => {
        getTreeData()
    })
}
// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}
// 删除
const deleteBizReport = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    mesReportApi.bizReportDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizReport = (params) => {
    mesReportApi.bizReportDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}
onMounted(() => {
    getTreeData()
})

</script>