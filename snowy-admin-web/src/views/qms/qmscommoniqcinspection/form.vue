<template>
    <xn-form-container
        :title="formData.id ? '编辑qms-IQC检验' : '增加qms-IQC检验'"
        :width="1300"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                <a-col :span="12">
                    <a-form-item label="采购单号：" name="purchaseOrderNubmer">
                        <a-input v-model:value="formData.purchaseOrderNubmer" placeholder="请输入采购单号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物料编码：" name="materialCode">
                        <a-input v-model:value="formData.materialCode" placeholder="请输入物料编码" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="物料名称：" name="materialName">
                        <a-input v-model:value="formData.materialName" placeholder="请输入物料名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="规格型号：" name="specifications">
                        <a-input v-model:value="formData.specifications" placeholder="请输入规格型号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="批号：" name="pch">
                        <a-input v-model:value="formData.pch" placeholder="请输入批号" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="供应商：" name="supplier">
                        <a-input v-model:value="formData.supplier" placeholder="请输入供应商" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验结果：" name="checkResult">
                        <a-input v-model:value="formData.checkResult" placeholder="请输入检验结果" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="单位：" name="unit">
                        <a-input v-model:value="formData.unit" placeholder="请输入单位" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="来料数量：" name="materialCount">
                        <a-input v-model:value="formData.materialCount" placeholder="请输入来料数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验数量：" name="checkQuantity">
                        <a-input v-model:value="formData.checkQuantity" placeholder="请输入检验数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合格数量：" name="passQuantity">
                        <a-input v-model:value="formData.passQuantity" placeholder="请输入合格数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="不合格数量：" name="denyQauntity">
                        <a-input v-model:value="formData.denyQauntity" placeholder="请输入不合格数量" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="检验员" name="inspector">
                        <a-input v-model:value="formData.inspector" placeholder="请输入检验员" allow-clear />
                    </a-form-item>
                </a-col>
            </a-row>
        </a-form>
        <a-divider>质检明细</a-divider>
        <a-space style="margin-bottom: 16px">
            <a-button type="primary" @click="addRow">
                <template #icon><plus-outlined /></template>
                添加
            </a-button>
            <a-button type="primary" @click="deleteBatchBizCrmClueRecord">
                <template #icon><delete-outlined /></template>
                批量删除
            </a-button>
        </a-space>
        <a-table :columns="columns" :data-source="tableData" bordered :row-selection="rowSelection" rowKey="uid">
            <template #bodyCell="{ column, record}">
                <template v-if="['productId','visualInspection','fuctionInspection','conclusion','remarks'].includes(column.dataIndex)">
                    <a-input v-model:value="record[column.dataIndex]" placeholder="请输入" allow-clear />
                </template>
                <template v-if="['registration'].includes(column.dataIndex)">
                     <a-date-picker v-model:value="record[column.dataIndex]" value-format="YYYY-MM-DD HH:mm:ss"
                        placeholder="请选择" style="width: 100%" disabled/>
                </template>
                <template v-if="['inspectionMethod'].includes(column.dataIndex)">
                     <a-select
							v-model:value="record[column.dataIndex]"
							placeholder="请选择"
							:options="inspectionMethodOptions"
							allow-clear
                            style="width: 100%"
						/>
                </template>
                <template v-if="['defectCause'].includes(column.dataIndex)">
                     <a-select
							v-model:value="record[column.dataIndex]"
							placeholder="请选择"
							:options="defectCauseOptions"
							allow-clear
                            style="width: 100%"
						/>
                </template>
                <template v-if="column.dataIndex === 'action'">
                    <a-space>
                        <a-popconfirm title="确定要删除吗？" @confirm="deleteBizCrmClueRecord(record.uid)">
                            <a-button type="link" danger size="small">删除</a-button>
                        </a-popconfirm>
                    </a-space>
                </template>
            </template>
        </a-table>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="qmsCommonIqcInspectionForm">
    import { cloneDeep } from 'lodash-es'
    import { message } from 'ant-design-vue'
    import dayjs from 'dayjs'
    import { required } from '@/utils/formRules'
    import qmsCommonIqcInspectionApi from '@/api/qms/qmsCommonIqcInspectionApi'
    import tool from '@/utils/tool'
    const defectCauseOptions = tool.dictTypeList('不合格原因').map((item) => {
		return {
			value: item['dictValue'],
			label: item['name']
		}
    })
    const inspectionMethodOptions = tool.dictTypeList('检验方式').map((item) => {
		return {
			value: item['dictValue'],
			label: item['name']
		}
    })
    const columns = [
        {
            title: '抽检产品Id',
            dataIndex: 'productId'
        },
        {
            title: '检验方式',
            dataIndex: 'inspectionMethod',
            width: 150,
        },
        {
            title: '外观检验',
            dataIndex: 'visualInspection'
        },
        {
            title: '功能检验',
            dataIndex: 'fuctionInspection'
        },
        {
            title: '不合格原因',
            dataIndex: 'defectCause',
            width: 150,
        },
        {
            title: '结论',
            dataIndex: 'conclusion',
            minWidth:'150'
        },
        {
            title: '备注',
            dataIndex: 'remarks',
            minWidth:'150'
        },
        {
            title: '登记时间',
            dataIndex: 'registration',
            width: 180, 
        },
        {
            title: '操作',
            dataIndex: 'action',
            align: 'center',
        }
    ] 
    const tableRef = ref()
    const tableData = ref([])
    const addRow = ()=>{
        tableData.value.push({
            productId: '',
            visualInspection: '',
            fuctionInspection: '',
            conclusion: '',
            registration:dayjs().format('YYYY-MM-DD HH:mm:ss'),
            remarks: '',
            action: '',
            uid:`row_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`
        })
    }
    // 选中的行keys（存储索引值）
        const selectedRowKeys = ref([]);
      const rowSelection = computed(() => {
          return {
            selectedRowKeys: selectedRowKeys.value,
            onChange: (selectedKeys) => {
              selectedRowKeys.value = selectedKeys;
            },
            getCheckboxProps: (record) => ({
              disabled: record.status === 'inactive'
            })
          };
        });
    // 删除
    const deleteBizCrmClueRecord = (uid) => {
          const index = tableData.value.findIndex(item => item.uid === uid);
          // 删除指定UID的数据
          tableData.value = tableData.value.filter(item => item.uid !== uid);
          // 从选中列表中移除
        selectedRowKeys.value = selectedRowKeys.value.filter(key => key !== uid);
        }
       // 批量删除
       const deleteBatchBizCrmClueRecord = () => {
       if (selectedRowKeys.value.length === 0) {
            message.warning('请选择要删除的项');
            return;
        }
        // 过滤掉选中的项目
              tableData.value = tableData.value.filter(
                item => !selectedRowKeys.value.includes(item.uid)
              );
              
              // 清空选中项
              selectedRowKeys.value = [];
    }
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)

    // 打开抽屉
    const onOpen = (record) => {
        open.value = true
        if (record) {
            let recordData = cloneDeep(record)
            formData.value = Object.assign({}, recordData)
            tableData.value = recordData.detailsList
        }
    }
    // 关闭抽屉
    const onClose = () => {
        formRef.value.resetFields()
        formData.value = {}
        tableData.value=[]
        open.value = false
    }
    // 默认要校验的
    const formRules = {
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            formDataParam.detailsList = tableData.value
            qmsCommonIqcInspectionApi
                .qmsCommonIqcInspectionSubmitForm(formDataParam, formDataParam.id)
                .then(() => {
                    onClose()
                    emit('successful')
                })
                .finally(() => {
                    submitLoading.value = false
                })
        })
    }
    // 抛出函数
    defineExpose({
        onOpen
    })
</script>
