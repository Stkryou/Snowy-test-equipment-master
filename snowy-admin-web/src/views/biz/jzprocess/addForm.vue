<template>
  <!-- 新增工序 -->
  <a-modal
    title="新增工序"
    :width="900"
    :visible="visible"
    :confirmLoading="confirmLoading"
    @ok="handleSubmit"
    destroyOnClose
    @cancel="handleCancel"
  >
    <a-spin :spinning="confirmLoading">
      <a-form :form="form">
        <a-form-item label="工序名称" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback>
          <a-input
            placeholder="请输入工序名称"
            v-decorator="['processName', { rules: [{ required: true, message: '请输入工序名称！' }] }]"
          />
        </a-form-item>
        <!-- <a-form-item label="工序编码" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback>
          <a-input placeholder="请输入工序编码"
            v-decorator="['processCode', { rules: [{ required: true, message: '请输入工序编码！' }] }]" />
        </a-form-item> -->
        <a-form-item label="标准时长（秒）" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback>
          <a-input
            placeholder="请输入标准时长（秒）"
            v-enter-number
            v-decorator="['processTime', { rules: [{ required: true }, { validator: this.commentRule }] }]"
          />
        </a-form-item>
        <a-form-item label="WCS点位" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback>
          <a-select
            placeholder="请选择WCS点位"
            v-decorator="['wcsLocation', { rules: [{ required: true, message: '请选择WCS点位！' }] }]"
            option-filter-prop="children"
            :filter-option="filterOption"
            show-search
          >
            <a-select-option v-for="(item, index) in wcsLocationDictTypeDropDown" :key="index" :value="item.code">
              {{ item.name }}
            </a-select-option>
          </a-select>
        </a-form-item>
        <a-form-item label="工序描述" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback>
          <a-textarea
            placeholder="请输入备注"
            v-decorator="['processDesc', { rules: [{ required: false }] }]"
            :auto-size="{ minRows: 3, maxRows: 5 }"
          />
        </a-form-item>
        <a-form-item label="备注" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback>
          <a-textarea
            placeholder="请输入备注"
            v-decorator="['comment', { rules: [{ required: false }] }]"
            :auto-size="{ minRows: 3, maxRows: 5 }"
          />
        </a-form-item>
      </a-form>
    </a-spin>
  </a-modal>
  <!-- //新增工序 -->
</template>
<script>
import { jzProcessAdd } from '@/api/modular/main/jzprocess/jzProcessManage'
import { dataRule, filterOption } from '@/utils/jz-utils/utils'
export default {
  data() {
    return {
      labelCol: {
        xs: { span: 24 },
        sm: { span: 5 },
      },
      wrapperCol: {
        xs: { span: 24 },
        sm: { span: 15 },
      },
      visible: false,
      confirmLoading: false,
      form: this.$form.createForm(this),
      wcsLocationDictTypeDropDown: [], //wcs点位
    }
  },
  methods: {
    filterOption,
    // 初始化方法
    add(record) {
      this.visible = true
    },
    /**
     * 提交表单
     */
    handleSubmit() {
      const {
        form: { validateFields },
      } = this
      this.confirmLoading = true
      validateFields((errors, values) => {
        if (!errors) {
          for (const key in values) {
            if (typeof values[key] === 'object' && values[key] != null) {
              values[key] = JSON.stringify(values[key])
            }
          }
          jzProcessAdd(values)
            .then((res) => {
              if (res.success) {
                this.$message.success('新增成功')
                this.confirmLoading = false
                this.$emit('ok', values)
                this.handleCancel()
              } else {
                this.$message.error(res.message) // + res.message
              }
            })
            .finally((res) => {
              this.confirmLoading = false
            })
        } else {
          this.confirmLoading = false
        }
      })
    },
    handleCancel() {
      this.form.resetFields()
      this.visible = false
      this.confirmLoading = false
    },
    commentRule(rule, value, callback) {
      dataRule(rule, value, callback)
    },
    /**
     * 获取字典
     */
    sysDictTypeDropDown() {
      this.wcsLocationDictTypeDropDown = this.$options.filters['dictData']('wcs_location')
      //
      //
    },
  },
  created() {
    // this.confirmLoading = false
    this.sysDictTypeDropDown()
  },
}
</script>
