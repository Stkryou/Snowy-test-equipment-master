<template>
  <!-- 编辑工序 -->
  <a-modal
    title="编辑工序表"
    :width="900"
    :visible="visible"
    :confirmLoading="confirmLoading"
    @ok="handleSubmit"
    destroyOnClose
    @cancel="handleCancel"
  >
    <a-spin :spinning="confirmLoading">
      <a-form :form="form">
        <a-form-item v-show="false"><a-input v-decorator="['id']" /></a-form-item>
        <a-form-item label="工序代码" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback>
          <a-input
            placeholder="请输入工序代码"
            v-decorator="['processCode', { rules: [{ required: true, message: '请输入工序代码！' }] }]"
            :disabled="true"
          />
        </a-form-item>
        <a-form-item label="工序名称" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback>
          <a-input
            placeholder="请输入工序名称"
            v-decorator="['processName', { rules: [{ required: true, message: '请输入工序名称！' }] }]"
          />
        </a-form-item>
        <a-form-item label="标准时长（秒）" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback>
          <a-input
            placeholder="请输入标准时长（秒）"
            type="text"
            v-enter-number
            v-decorator="[
              'processTime',
              { rules: [{ required: true, message: '请输入标注时长！' }, { validator: this.commentRule }] },
            ]"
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
            placeholder="请输入工序描述"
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
  <!-- //编辑工序 -->
</template>
<script>
import { jzProcessEdit } from '@/api/modular/main/jzprocess/jzProcessManage'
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
    filterOption,//
    // 初始化方法
    edit(record) {
      this.visible = true
      setTimeout(() => {
        this.form.setFieldsValue({
          id: record.id,
          processName: record.processName,
          processCode: record.processCode,
          processTime: record.processTime,
          processDesc: record.processDesc,
          comment: record.comment,
          wcsLocation: record.wcsLocation,
        })
      }, 100)
    },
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
          jzProcessEdit(values)
            .then((res) => {
              if (res.success) {
                this.$message.success('编辑成功')
                this.confirmLoading = false
                this.$emit('ok', values)
                this.handleCancel()
              } else {
                this.$message.error('编辑失败') //  + res.message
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
    },
  },
  created() {
    // this.confirmLoading = false
    this.sysDictTypeDropDown()
  },
}
</script>
