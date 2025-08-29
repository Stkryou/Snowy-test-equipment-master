<template>
    <xn-form-container
        :title="formData.id ? '编辑培训计划' : '增加培训计划'"
        :width="700"
        v-model:open="open"
        :destroy-on-close="true"
        @close="onClose"
    >
        <a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
            <a-row :gutter="16">
                 <a-col :span="12">
                    <a-form-item label="计划名称：" name="schemeName">
                        <a-input v-model:value="formData.schemeName" placeholder="请输入计划名称" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="培训时间(h)：" name="trainingDuration">
                        <a-input v-model:value="formData.trainingDuration" placeholder="请输入培训时间(h)" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="培训开始时间：" name="startTime">
                        <a-date-picker v-model:value="formData.startTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择培训开始时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="培训结束时间：" name="endTime">
                        <a-date-picker v-model:value="formData.endTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择培训结束时间" style="width: 100%" />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="组织：" name="orgId">
                      		<a-tree-select
					v-model:value="formData.orgId"
					style="width: 100%"
					:dropdown-style="{ maxHeight: '400px', overflow: 'auto' }"
					placeholder="请选择组织"
					allow-clear
					tree-default-expand-all
					:tree-data="treeData"
					:field-names="{
						children: 'children',
						label: 'name',
						value: 'id'
					}"
					selectable="false"
					tree-line
                    @change="selePositionData(formData.orgId)"
				></a-tree-select>
                    </a-form-item>
                </a-col>
                  <a-col :span="12">
                    <a-form-item label="教师：" name="teacherId">
                        <a-select v-model:value="formData.teacherId" placeholder="请选择教师">
                            <a-select-option v-for="item in userList" :value="item.id">{{ item.name }}</a-select-option>
                        </a-select>
                        <!-- <a-input v-model:value="formData.teacherId" placeholder="请输入教师Id" allow-clear /> -->
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="培训对象：" name="trainingObject">
                        <a-input v-model:value="formData.trainingObject" placeholder="请输入培训对象" allow-clear />
                    </a-form-item>
                </a-col>              
               
                
                <a-col :span="12">
                    <a-form-item label="培训地址：" name="address">
                        <a-input v-model:value="formData.address" placeholder="请输入培训地址" allow-clear />
                    </a-form-item>
                </a-col>
              
                <a-col :span="12">
                    <a-form-item label="培训方式：" name="trainingType">
                        <a-input v-model:value="formData.trainingType" placeholder="请输入培训方式" allow-clear />
                    </a-form-item>
                </a-col>
             
                <a-col :span="12">
                    <a-form-item label="考核方式：" name="assessType">
                        <a-input v-model:value="formData.assessType" placeholder="请输入考核方式" allow-clear />
                    </a-form-item>
                </a-col>
                <a-col :span="12">
                    <a-form-item label="合格分数：" name="passScore">
                        <a-input-number v-model:value="formData.passScore" placeholder="请输入合格分数" allow-clear min="0" :precision="2"  style="width: 100%;"/>
                    </a-form-item>
                </a-col>
                   <a-col :span="12">
                    <a-form-item label="备注：" name="remark">
                        <a-input v-model:value="formData.remark" placeholder="请输入备注" allow-clear />
                    </a-form-item>
                </a-col>
                 <a-col :span="24">
                    <a-form-item label="培训内容：" name="trainingContext">
                        <a-textarea v-model:value="formData.trainingContext" placeholder="请输入培训内容" allow-clear />
                    </a-form-item>
                </a-col>
                <!-- <a-col :span="12">
                    <a-form-item label="扩展信息：" name="extJson">
                        <a-input v-model:value="formData.extJson" placeholder="请输入扩展信息" allow-clear />
                    </a-form-item>
                </a-col> -->
            </a-row>
        </a-form>
        <template #footer>
            <a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
            <a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
        </template>
    </xn-form-container>
</template>

<script setup name="bizTrainingSchemeForm">
    import { cloneDeep } from 'lodash-es'
    import { required } from '@/utils/formRules'
    import bizUserApi from '@/api/biz/bizUserApi'
    import bizPositionApi from '@/api/biz/bizPositionApi'
    import bizTrainingSchemeApi from '@/api/biz/bizTrainingSchemeApi'
import { prefixUrl } from '@/components/XnIm/utils/request'
    // 抽屉状态
    const open = ref(false)
    const emit = defineEmits({ successful: null })
    const userList = ref([])
    const formRef = ref()
    // 表单数据
    const formData = ref({})
    const submitLoading = ref(false)
	const treeData = ref([])

    // 打开抽屉
    const onOpen = (record) => {
        open.value = true
        if (record) {
            let recordData = cloneDeep(record)
            formData.value = Object.assign({}, recordData)
        }
        // 获取机构树
		bizPositionApi.positionOrgTreeSelector().then((res) => {
			treeData.value = res
		})
    }
    // 关闭抽屉
    const onClose = () => {
        formRef.value.resetFields()
        formData.value = {}
        open.value = false
    }
    // 机构选择后查询对应的职位
	const selePositionData = (orgId) => {
		if (orgId) {
		bizUserApi.userList({ orgId: orgId }).then((res) => {    
			userList.value = res   
		})
		}
	}
    // 默认要校验的
    const formRules = {
        schemeName: [required('请输入计划名称')],
        // trainingDuration: [required('请输入培训时间(h)')],
        // startTime: [required('请选择培训开始时间')],
        // endTime: [required('请选择培训结束时间')],
        orgId: [required('请选择组织')],
        teacherId: [required('请选择教师')],
        trainingObject: [required('请输入培训对象')],
        address: [required('请输入培训地址')],
        trainingType: [required('请输入培训方式')],
        assessType: [required('请输入考核方式')],
        passScore: [required('请输入合格分数')],
        trainingContext: [required('请输入培训内容')]
    }
    // 验证并提交数据
    const onSubmit = () => {
        formRef.value.validate().then(() => {
            submitLoading.value = true
            const formDataParam = cloneDeep(formData.value)
            bizTrainingSchemeApi
                .bizTrainingSchemeSubmitForm(formDataParam, formDataParam.id)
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
