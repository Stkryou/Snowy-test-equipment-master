<template>
  <!-- 产品工艺 -->
  <div>
    <a-card :bordered="false" :bodyStyle="tstyle">
      <div class="table-page-search-wrapper" v-if="hasPerm('jzProductProcess:page')">
        <a-form layout="inline">
          <a-row :gutter="48">
            <a-col :md="8" :sm="24">
              <a-form-item label="产品代码">
                <a-input v-model="queryParam.productCode" allow-clear placeholder="请输入产品代码" />
              </a-form-item>
            </a-col>
            <a-col :md="8" :sm="24">
              <a-form-item label="产品名称">
                <a-input v-model="queryParam.productName" allow-clear placeholder="请输入产品名称" />
              </a-form-item>
            </a-col>
            <template v-if="advanced">
              <a-col :md="8" :sm="24">
                <a-form-item label="工艺流程">
                  <a-input v-model="queryParam.flowName" allow-clear placeholder="请输入工艺流程名称" />
                </a-form-item>
              </a-col>
            </template>
            <a-col :md="8" :sm="24">
              <span class="table-page-search-submitButtons">
                <a-button type="primary" @click="$refs.table.refresh(true)">查询</a-button>
                <a-button style="margin-left: 8px" @click="() => (queryParam = {})">重置</a-button>
                <a @click="toggleAdvanced" style="margin-left: 8px">
                  {{ advanced ? '收起' : '展开' }}
                  <a-icon :type="advanced ? 'up' : 'down'" />
                </a>
              </span>
            </a-col>
          </a-row>
        </a-form>
      </div>
    </a-card>
    <a-card :bordered="false">
      <s-table
        ref="table"
        :columns="columns"
        :data="loadData"
        :alert="options.alert"
        :rowKey="(record) => record.id"
        :rowSelection="options.rowSelection"
        :bordered="true"
      >
        <template slot="operator" v-if="hasPerm('jzProductProcess:add')">
          <a-button type="primary" v-if="hasPerm('jzProductProcess:add')" icon="plus" @click="$refs.addForm.add()"
            >新增</a-button
          >
          <a-popconfirm
            v-if="hasPerm('jzComplete:delete')"
            placement="topRight"
            title="确认删除？"
            @confirm="() => batchDelete()"
          >
            <a-button type="danger" :disabled="selectedRowKeys.length < 1" v-if="hasPerm('jzProduct:delete')"
              ><a-icon type="delete" />批量删除</a-button
            >
          </a-popconfirm>
          <!-- <a-button
            type="danger"
            :disabled="selectedRowKeys.length < 1"
            v-if="hasPerm('jzProductProcess:delete')"
            @click="batchDelete"
            ><a-icon type="delete" />批量删除</a-button
          > -->
          <x-down v-if="hasPerm('jzProductProcess:export')" ref="batchExport" @batchExport="batchExport" />
        </template>
        <span slot="action" slot-scope="text, record">
          <a v-if="hasPerm('jzProductProcess:edit')" @click="$refs.editForm.edit(record)">编辑</a>
          <a-divider type="vertical" v-if="hasPerm('jzProductProcess:edit') & hasPerm('jzProductProcess:delete')" />
          <a-popconfirm
            v-if="hasPerm('jzProductProcess:delete')"
            placement="topRight"
            title="确认删除？"
            @confirm="() => singleDelete(record)"
          >
            <a>删除</a>
          </a-popconfirm>
        </span>
      </s-table>
      <add-form ref="addForm" @ok="handleOk" />
      <edit-form ref="editForm" @ok="handleOk" />
    </a-card>
  </div>
  <!-- //产品工艺 -->
</template>
<script>
import { STable, XDown } from '@/components'
import {
  jzProductProcessPage,
  jzProductProcessDelete,
  jzProductProcessExport,
} from '@/api/modular/main/jzproductprocess/jzProductProcessManage'
import addForm from './addForm.vue'
import editForm from './editForm.vue'
import { getNewDate, showImagePreview } from '@/utils/jz-utils/utils'
export default {
  components: {
    STable,
    addForm,
    editForm,
    XDown,
  },
  data() {
    return {
      // 高级搜索 展开/关闭
      advanced: false,
      // 查询参数
      queryParam: {},
      // 表头
      columns: [
        {
          title: '序号',
          dataIndex: 'index',
          key: 'index',
          align: 'center',
          width: 50,
          customRender: (text, record, index) => `${index + 1}`,
        },
        {
          title: '产品代码',
          align: 'center',
          dataIndex: 'productCode',
          //sorter: true,
        },
        {
          title: '产品名称',
          align: 'center',
          dataIndex: 'name',
          //sorter: true,
        },
        {
          title: '产品描述',
          align: 'center',
          ellipsis: true,
          dataIndex: 'description',
        },
        {
          title: '工艺流程',
          align: 'center',
          dataIndex: 'flowName',
          //sorter: true,
        },
        {
          title: '备注',
          align: 'center',
          ellipsis: true,
          dataIndex: 'comment',
        },
        {
          title: '创建人',
          align: 'center',
          ellipsis: true,
          dataIndex: 'createUserName',
        },
        {
          title: '创建时间',
          align: 'center',
          ellipsis: true,
          dataIndex: 'createTime',
          customRender: (text) => {
            if (text) {
              let newDate = getNewDate(text)
              return `${newDate}`
            }
          },
          //sorter: true,
        },
      ],
      tstyle: { 'padding-bottom': '0px', 'margin-bottom': '10px' },
      // 加载数据方法 必须为 Promise 对象
      loadData: (parameter) => {
        return jzProductProcessPage(Object.assign(parameter, this.queryParam)).then((res) => {
          return res.data
        })
      },
      selectedRowKeys: [],
      selectedRows: [],
      options: {
        alert: {
          show: true,
          clear: () => {
            this.selectedRowKeys = []
          },
        },
        rowSelection: {
          selectedRowKeys: this.selectedRowKeys,
          onChange: this.onSelectChange,
        },
      },
    }
  },
  created() {
    if (this.hasPerm('jzProductProcess:edit') || this.hasPerm('jzProductProcess:delete')) {
      this.columns.push({
        title: '操作',
        width: '150px',
        dataIndex: 'action',
        align: 'center',
        fixed: 'right',
        scopedSlots: { customRender: 'action' },
      })
    }
  },
  methods: {
    /**
     * 单个删除
     */
    singleDelete(record) {
      const param = [{ id: record.id }]
      this.jzProductProcessDelete(param)
    },
    /**
     * 批量删除
     */
    batchDelete() {
      const paramIds = this.selectedRowKeys.map((d) => {
        return { id: d }
      })
      this.jzProductProcessDelete(paramIds)
    },
    jzProductProcessDelete(record) {
      jzProductProcessDelete(record).then((res) => {
        if (res.success) {
          this.$message.success('删除成功')
          this.$refs.table.clearRefreshSelected()
        } else {
          this.$message.error('删除失败') // + res.message
        }
      })
    },
    toggleAdvanced() {
      this.advanced = !this.advanced
    },
    /**
     * 批量导出
     */
    batchExport() {
      // const paramIds = this.selectedRowKeys.map((d) => {
      //   return { id: d }
      // })
      jzProductProcessExport(this.queryParam).then((res) => {
        this.$refs.batchExport.downloadfile(res)
      })
    },
    handleOk() {
      this.$refs.table.refresh()
    },
    onSelectChange(selectedRowKeys, selectedRows) {
      this.selectedRowKeys = selectedRowKeys
      this.selectedRows = selectedRows
    },
  },
}
</script>
<style lang="less" >
.table-operator {
  margin-bottom: 18px;
}
button {
  margin-right: 8px;
}
.no-show {
  display: none;
}
</style>
