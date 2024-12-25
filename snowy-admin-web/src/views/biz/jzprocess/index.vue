<template>
  <!-- 工序信息 -->
  <div>
    <a-card :bordered="false" :bodyStyle="tstyle">
      <div class="table-page-search-wrapper" v-if="hasPerm('jzProcess:page')">
        <a-form layout="inline">
          <a-row :gutter="48">
            <a-col :md="8" :sm="24">
              <a-form-item label="工序名称">
                <a-input v-model="queryParam.processName" allow-clear placeholder="请输入工序名称" />
              </a-form-item>
            </a-col>
            <a-col :md="8" :sm="24">
              <a-form-item label="工序代码">
                <a-input v-model="queryParam.processCode" allow-clear placeholder="请输入工序代码" />
              </a-form-item>
            </a-col>
            <a-col :md="8" :sm="24">
              <span class="table-page-search-submitButtons">
                <a-button type="primary" @click="$refs.table.refresh(true)">查询</a-button>
                <a-button style="margin-left: 8px" @click="() => (queryParam = {})">重置</a-button>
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
        <template slot="operator" v-if="hasPerm('jzProcess:add')">
          <a-button type="primary" v-if="hasPerm('jzProcess:add')" icon="plus" @click="$refs.addForm.add()"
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
            v-if="hasPerm('jzProcess:delete')"
            @click="batchDelete"
            ><a-icon type="delete" />批量删除</a-button
          > -->
          <x-down v-if="hasPerm('jzProcess:export')" ref="batchExport" @batchExport="batchExport" />
        </template>
        <span slot="action" slot-scope="text, record">
          <a v-if="hasPerm('jzProcess:edit')" @click="$refs.editForm.edit(record)">编辑</a>
          <a-divider type="vertical" v-if="hasPerm('jzProcess:edit') & hasPerm('jzProcess:delete')" />
          <a-popconfirm
            v-if="hasPerm('jzProcess:delete')"
            placement="topRight"
            title="确认删除？"
            @confirm="() => singleDelete(record)"
          >
            <a>删除</a>
          </a-popconfirm>
        </span>
        <span slot="wcsLocation" slot-scope="text">
          {{ 'wcs_location' | dictType(text) }}
        </span>
      </s-table>
      <add-form ref="addForm" @ok="handleOk" />
      <edit-form ref="editForm" @ok="handleOk" />
    </a-card>
  </div>
  <!-- //工序信息 -->
</template>
<script>
import { STable, XDown } from '@/components'
import { jzProcessPage, jzProcessDelete, jzProcessExport } from '@/api/modular/main/jzprocess/jzProcessManage'
import addForm from './addForm.vue'
import editForm from './editForm.vue'
import { getNewDate } from '@/utils/jz-utils/utils'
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
          title: '工序代码',
          align: 'center',
          dataIndex: 'processCode',
          //sorter: true,
        },
        {
          title: '工序名称',
          align: 'center',
          dataIndex: 'processName',
          //sorter: true,
        },
        {
          title: '标准时长（秒）',
          align: 'center',
          dataIndex: 'processTime',
          //sorter: true,
        },
        {
          title: 'WCS点位',
          align: 'center',
          dataIndex: 'wcsLocation',
          //sorter: true,
          scopedSlots: { customRender: 'wcsLocation' },
        },
        {
          title: '工序描述',
          align: 'center',
          ellipsis: true,
          dataIndex: 'processDesc',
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
        return jzProcessPage(Object.assign(parameter, this.queryParam)).then((res) => {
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
      wcsLocationDictTypeDropDown: [], //wcs点位
    }
  },
  created() {
    if (this.hasPerm('jzProcess:edit') || this.hasPerm('jzProcess:delete')) {
      this.columns.push({
        title: '操作',
        width: '150px',
        dataIndex: 'action',
        fixed: 'right',
        align: 'center',
        scopedSlots: { customRender: 'action' },
      })
    }
    this.sysDictTypeDropDown()
  },
  methods: {
    /**
     * 获取字典
     */
    sysDictTypeDropDown() {
      this.wcsLocationDictTypeDropDown = this.$options.filters['dictData']('wcs_location')
      //
      //
    },
    /**
     * 单个删除
     */
    singleDelete(record) {
      const param = [{ id: record.id }]
      this.jzProcessDelete(param)
    },
    /**
     * 批量删除
     */
    batchDelete() {
      const paramIds = this.selectedRowKeys.map((d) => {
        return { id: d }
      })
      this.jzProcessDelete(paramIds)
    },
    jzProcessDelete(record) {
      jzProcessDelete(record).then((res) => {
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
      jzProcessExport(this.queryParam).then((res) => {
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
<style lang="less">
.table-operator {
  margin-bottom: 18px;
}
button {
  margin-right: 8px;
}
</style>
