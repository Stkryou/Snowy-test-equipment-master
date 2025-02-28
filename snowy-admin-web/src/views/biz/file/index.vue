<template>
    <a-row :gutter="10">
        <a-col :xs="24" :sm="24" :md="24" :lg="4" :xl="4">
            <a-card :bordered="false" :loading="cardLoading">
                <a-tree v-if="treeData.length > 0" v-model:expandedKeys="defaultExpandedKeys" :tree-data="treeData"
                    :field-names="treeFieldNames" @select="treeSelect">
                    <template #title="{ id, name, parentId, levelNumber }">
                        <a-dropdown :trigger="['contextmenu']">
                            <!-- {{ parentId }} -->
                            <a-tooltip placement="top" title="左键选中分类，右键可新增下级分类或修改本分类名称" :color="color">
                                <span>{{ levelNumber }}&nbsp;&nbsp;{{ name }}</span>
                            </a-tooltip>
                            <template #overlay>
                                <a-menu
                                    @click="({ key: menuKey }) => onContextMenuClick({ id, parentId, 'key': menuKey, 'categoryName': name }, menuKey)">
                                    <a-menu-item key="1">新增下级</a-menu-item>
                                    <a-menu-item key="2" v-if="parentId != '0'">修改</a-menu-item>
                                    <a-menu-item key="3" v-if="parentId != '0'">删除</a-menu-item>
                                </a-menu>
                            </template>

                        </a-dropdown>
                    </template>
                    <template #switcherIcon="{ switcherCls }"><down-outlined :class="switcherCls" /></template>
                </a-tree>
                <a-empty v-else :image="Empty.PRESENTED_IMAGE_SIMPLE" />
            </a-card>
        </a-col>
        <a-col :xs="24" :sm="24" :md="24" :lg="20" :xl="20">
            <a-card :bordered="false" style="margin-bottom: 10px">
                <s-table ref="tableRef" :columns="columns" :data="loadData" :alert="options.alert.show" bordered
                    :row-key="(record) => record.id" :tool-config="toolConfig" :row-selection="options.rowSelection">
                    <template #operator class="table-operator">
                        <a-space>
                            <!-- <a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('bizFileAdd')">
                                <template #icon><plus-outlined /></template>
            新增
            </a-button> -->
                            <a-upload v-model:file-list="formData.carAnnex" :custom-request="customRequestLocal"
                                :show-upload-list="false">
                                <a-button v-if="hasPerm('bizFileAdd')">
                                    <upload-outlined></upload-outlined>
                                    上传文件
                                </a-button>
                                <!-- <template #downloadIcon>download</template>
                                <template #removeIcon>
                                    <DeleteOutlined @click="handleClick" />
                                </template> -->
                            </a-upload>
                            <a-upload :custom-request="customRequestLocal" directory :show-upload-list="false">
                                <a-button v-if="hasPerm('bizFilesAdd')">
                                    <upload-outlined></upload-outlined>
                                    上传文件夹
                                </a-button>
                            </a-upload>
                            <xn-batch-button v-if="hasPerm('bizFileBatchDelete')" buttonName="批量删除"
                                icon="DeleteOutlined" :selectedRowKeys="selectedRowKeys"
                                @batchCallBack="deleteBatchBizFile" />
                        </a-space>
                    </template>
                    <template #bodyCell="{ column, record }">
                        <template v-if="column.dataIndex === 'thumbnail'">
                            <a-image :src="record.thumbnail" :style="{ width: '60px' }" />
                        </template>
                        <template v-if="column.dataIndex === 'action'">
                            <a-space>
                                <a :href="record.downloadPath" @click="downloadFile(record.downloadPath)"
                                    target="_blank" v-if="hasPerm('bizFileDownload')">下载</a>
                                <a-divider type="vertical" v-if="hasPerm(['bizFileEdit', 'bizFileDelete'], 'and')" />
                                <a-popconfirm title="确定要删除吗？" @confirm="deleteBizFile(record)">
                                    <a-button type="link" danger size="small"
                                        v-if="hasPerm('bizFileDelete')">删除</a-button>
                                </a-popconfirm>
                            </a-space>
                        </template>
                    </template>
                </s-table>
            </a-card>
        </a-col>
    </a-row>
    <Form ref="formRef" @successful="tableRef.refresh(true)" />
    <cayegoryForm ref="categoryFormRef" @successful="getTreeData" />
</template>

<script setup name="file">
import { cloneDeep, isEmpty } from 'lodash-es'
import { message, Empty } from 'ant-design-vue'
import Form from './form.vue'
import cayegoryForm from './categoryform.vue'
import bizFileApi from '@/api/biz/bizFileApi'
import bizFileCategoryApi from '@/api/biz/bizFileCategoryApi'
import { DownOutlined } from '@ant-design/icons-vue';
import tool from '@/utils/tool'
const tableRef = ref()
const formRef = ref()
const categoryFormRef = ref()
const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
const cardLoading = ref(true)
const defaultExpandedKeys = ref([])
const treeData = ref([])
const treeFieldNames = { children: 'children', title: 'name', key: 'id' }
// 获取主题色
const color = ref('#f50')

const columns = [
    // {
    //     title: '分类Id',
    //     dataIndex: 'categoryId'
    // },
    {
        title: '文件名称',
        dataIndex: 'name'
    },
    {
        title: '文件分类',
        dataIndex: 'categoryName'

    },
    {
        title: '文件后缀',
        dataIndex: 'suffix'
    },
    {
        title: '文件大小kb',
        dataIndex: 'sizeKb'
    },
    {
        title: '文件大小（格式化后）',
        dataIndex: 'sizeInfo'
    },
    // {
    //     title: '文件的对象名（唯一名称）',
    //     dataIndex: 'objName'
    // },
    // {
    //     title: '文件存储路径',
    //     dataIndex: 'storagePath'
    // },
    // {
    //     title: '文件下载路径',
    //     dataIndex: 'downloadPath'
    // },
    {
        title: '图片缩略图',
        dataIndex: 'thumbnail'
    },
    // {
    //     title: '扩展信息',
    //     dataIndex: 'extJson'
    // },
]
// 操作栏通过权限判断是否显示
if (hasPerm(['bizFileEdit', 'bizFileDelete'])) {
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
const searchFormState = ref({})
const loadData = (parameter) => {
    const searchFormParam = cloneDeep(searchFormState.value)
    return bizFileApi.bizFilePage(Object.assign(parameter, searchFormParam)).then((data) => {
        return data
    })
}

// 下载文件
const downloadFile = (url) => {
    // bizFileApi.downloadFile(url)
}

const getTreeData = () => {
    bizFileCategoryApi.bizFileCategoryTree().then((res) => {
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
const uploadLoading = ref(false)
const formData = ref({})
// 上传本地文件
const customRequestLocal = (data) => {

    uploadLoading.value = true
    const fileData = new FormData()
    fileData.append('file', data.file)
    fileData.append("categoryId", searchFormState.value.categoryId)

    bizFileApi
        .fileUploadLocalReturnUrl(fileData)
        .then((res) => {
            tableRef.value.refresh(true)
            data.onSuccess(res, data.file)

        }).catch((err) => {
            data.onError(err, err, data.file)
        })
        .finally(() => {
            uploadLoading.value = false
        })
}

// 重置
const reset = () => {
    searchFormRef.value.resetFields()
    tableRef.value.refresh(true)
}

// 删除分类
const deleteCategory = (record) => {
    let params =
    {
        id: record.id
    }

    bizFileCategoryApi.bizFileCategoryDelete(params).then(() => {
        getTreeData()
    })
}
// 删除
const deleteBizFile = (record) => {
    let params = [
        {
            id: record.id
        }
    ]
    bizFileApi.bizFileDelete(params).then(() => {
        tableRef.value.refresh(true)
    })
}
// 批量删除
const deleteBatchBizFile = (params) => {
    bizFileApi.bizFileDelete(params).then(() => {
        tableRef.value.clearRefreshSelected()
    })
}

onMounted(() => {
    getTreeData()
})
</script>
