<template>
  <a-modal
    title="编辑工艺表"
    :width="900"
    :visible="visible"
    :confirmLoading="confirmLoading"
    @ok="handleSubmit"
    @cancel="handleCancel"
  >
    <a-spin :spinning="confirmLoading">
      <a-form-model :model="form" :rules="rules" ref="formref">
        <a-form-model-item
          label="产品代码"
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          has-feedback
          prop="productCode"
          :autoLink="false"
          ref="productCode"
        >
          <a-select
            placeholder="请选择产品代码"
            @change="handleChangeCode"
            v-model="form.productCode"
            option-filter-prop="children"
            :filter-option="filterOption"
            show-search
          >
            <a-select-option v-for="(item, index) in productInfo" :key="index" :value="item.code">
              {{ item.code }} | {{ item.name }}
            </a-select-option>
          </a-select>
        </a-form-model-item>
        <a-form-model-item label="产品名称" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback prop="name">
          <a-input placeholder="请输入产品名称" v-model="form.name" :disabled="ifHasCode" />
        </a-form-model-item>
        <a-form-model-item
          label="产品描述"
          :labelCol="labelCol"
          :wrapperCol="wrapperCol"
          has-feedback
          prop="description"
        >
          <a-input placeholder="请输入产品描述" v-model="form.description" :disabled="ifHasCode" />
        </a-form-model-item>
        <a-form-model-item label="工艺流程" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback prop="flowId">
          <a-select
            placeholder="请选择工艺流程"
            v-model="form.flowId"
            option-filter-prop="children"
            :filter-option="filterOption"
            show-search
          >
            <a-select-option v-for="item in processFlowList" :key="item.id" :value="item.flowId">
              {{ item.flowId }} | {{ item.flowName }}
            </a-select-option>
          </a-select>
        </a-form-model-item>
        <a-form-model-item label="备注" :labelCol="labelCol" :wrapperCol="wrapperCol" has-feedback prop="comment">
          <a-textarea placeholder="请输入备注" v-model="form.comment" />
        </a-form-model-item>
      </a-form-model>
    </a-spin>
  </a-modal>
</template>
<script>
import { jzProductProcessEdit } from '@/api/modular/main/jzproductprocess/jzProductProcessManage'
import { jzProcessFlowList } from '@/api/modular/main/jzprocessflow/jzProcessFlowManage'
import { jzProductList } from '@/api/modular/main/jzproduct/jzProductManage'
import { filterOption } from '@/utils/jz-utils/utils'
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
      // form: this.$form.createForm(this),
      productInfo: [], //产品信息
      processFlowList: [], //工艺流程信息
      ifHasCode: true, //是否输入产品代码
      // 产品工艺表
      form: {
        productCode: '',
        name: '',
        description: '',
        comment: '',
        flowId: undefined,
      },
      rules: {
        productCode: [{ required: true, message: '请输入产品代码', trigger: 'blur' }],
        name: [{ required: false, message: '请输入产品名称', trigger: 'blur' }],
        description: [{ required: false, message: '请输入产品描述', trigger: 'blur' }],
        comment: [{ required: false, message: '请输入备注信息', trigger: 'blur' }],
        flowId: [{ required: true, message: '请选择产品工艺流程', trigger: 'blur' }],
      },
    }
  },
  methods: {
    filterOption,
    handleChangeCode(value) {
      this.$refs.productCode.onFieldChange()
      let code = value
      let productDate = this.productInfo
      if (productDate) {
        productDate.map((item) => {
          if (item.code == code) {
            this.form.productCode = code
            this.form.name = item.name ? item.name : ''
            this.form.description = item.description ? item.description : ''
          }
        })
        return
      }
    },
    // 初始化方法
    // 初始化方法
    edit(record) {
      this.visible = true
      setTimeout(() => {
        this.form.id = record.id
        this.form.flowId = record.flowId || undefined
        this.form.productCode = record.productCode || undefined
        this.form.name = record.name
        this.form.description = record.description || ''
        this.form.num = record.num || ''
        this.form.comment = record.comment || ''
        this.getProductInfo()
        this.getPrdouctProcessInfo()
      }, 100)
    },

    /**
     * 提交表单
     */
    handleSubmit() {
      let that = this
      let data = JSON.parse(JSON.stringify(this.form))
      that.$refs.formref.validate((valid) => {
        if (valid) {
          jzProductProcessEdit(data)
            .then((res) => {
              if (res.success) {
                this.$message.success('编辑成功')
                that.confirmLoading = false
                this.$emit('ok', data)
                this.handleCancel()
              } else {
                this.$message.error(res.message)
              }
            })
            .finally((res) => {
              this.confirmLoading = false
            })
        } else {
          return false
        }
      })
    },
    /**
     * 产品列表
     */
    getProductInfo() {
      jzProductList()
        .then((res) => {
          if (res.success && res.data && res.data != []) {
            this.productInfo = res.data
          } else {
            this.productInfo = []
          }
        })
        .finally((res) => {})
    },
    /**
     * 工艺流程列表
     */
    getPrdouctProcessInfo() {
      jzProcessFlowList()
        .then((res) => {
          if (res.success && res.data && res.data != []) {
            this.processFlowList = res.data
          } else {
            this.processFlowList = []
          }
        })
        .finally((res) => {})
    },
    handleCancel() {
      this.$refs.formref.resetFields()
      this.visible = false
    },
    //   handleChangeCode(value) {
    //
    //   },
  },
  mounted() {
    // ;
    this.getProductInfo()
    this.getPrdouctProcessInfo()
  },
  created() {},
}
</script>
<style lang="less">
.ant-input[disabled] {
  background-color: #fff;
}
</style>
