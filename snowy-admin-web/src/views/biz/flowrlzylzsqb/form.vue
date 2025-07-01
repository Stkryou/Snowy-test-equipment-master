<template>
	<xn-form-container
		:title="formData.id ? '编辑离职交接表' : '新增离职交接表'"
		:width="1200"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="horizontal">
			<!-- 基本信息部分 -->
			<div class="form-section">
				<a-row :gutter="24">
					<a-col :span="8">
						<a-form-item label="姓名：" name="xm" :labelCol="{ style: { width: '80px' } }">
							<a-input v-model:value="formData.xm" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="8">
						<a-form-item label="性别：" name="xb" :labelCol="{ style: { width: '80px' } }">
							<a-radio-group v-model:value="formData.xb">
								<a-radio value="1">男</a-radio>
								<a-radio value="2">女</a-radio>
							</a-radio-group>
						</a-form-item>
					</a-col>
					<a-col :span="8">
						<a-form-item label="年龄：" name="nn" :labelCol="{ style: { width: '80px' } }">
							<a-input v-model:value="formData.nn" placeholder="请输入" />
						</a-form-item>
					</a-col>
				</a-row>

				<a-row :gutter="24">
					<a-col :span="12">
						<a-form-item label="进厂时间：" name="jcsj" :labelCol="{ style: { width: '100px' } }">
							<a-date-picker v-model:value="formData.jcsj" value-format="YYYY-MM-DD" style="width: 100%" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="车间：" name="cj" :labelCol="{ style: { width: '80px' } }">
							<a-input v-model:value="formData.cj" placeholder="请输入" />
						</a-form-item>
					</a-col>
				</a-row>

				<a-row :gutter="24">
					<a-col :span="12">
						<a-form-item label="工作：" name="gz" :labelCol="{ style: { width: '80px' } }">
							<a-input v-model:value="formData.gz" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="联系电话：" name="dh" :labelCol="{ style: { width: '100px' } }">
							<a-input v-model:value="formData.dh" placeholder="请输入" />
						</a-form-item>
					</a-col>
				</a-row>

				<a-form-item label="身份证号：" name="idcard" :labelCol="{ style: { width: '100px' } }">
					<a-input v-model:value="formData.idcard" placeholder="请输入" />
				</a-form-item>
			</div>

			<!-- 家庭住址 -->
			<div class="form-section">
				<a-form-item label="家庭住址：" name="dizhi" :labelCol="{ style: { width: '100px' } }">
					<a-input v-model:value="formData.dizhi" placeholder="请输入" />
				</a-form-item>
			</div>

			<!-- 离职原因 -->
			<div class="form-section">
				<a-form-item label="离职原因：" name="yy" :labelCol="{ style: { width: '100px' } }">
					<a-textarea v-model:value="formData.yy" placeholder="请输入" :rows="2" />
				</a-form-item>
			</div>

			<!-- 离职时间 -->
			<div class="form-section">
				<a-row :gutter="24">
					<a-col :span="12">
						<a-form-item label="申请离职时间：" name="sqtime" :labelCol="{ style: { width: '120px' } }">
							<a-date-picker v-model:value="formData.sqtime" value-format="YYYY-MM-DD" style="width: 100%" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="预计离职时间：" name="yjtime" :labelCol="{ style: { width: '120px' } }">
							<a-date-picker v-model:value="formData.yjtime" value-format="YYYY-MM-DD" style="width: 100%" />
						</a-form-item>
					</a-col>
				</a-row>
			</div>

			<!-- 交接情况 -->
			<div class="form-section">
				<a-form-item label="交接情况：" :labelCol="{ style: { width: '100px' } }" :wrapperCol="{ span: 23 }">
					<div class="handover-container">
						<table class="handover-table">
							<tr>
								<td class="table-label">工作相关物品资料、员工手册交接情况</td>
								<td class="table-input">
									<a-input v-model:value="formData.gzjj" placeholder="请输入" />
								</td>
								<td class="table-handler-label">经办人：</td>
								<td class="table-handler-input">
									<a-input v-model:value="formData.gzjbr" placeholder="请输入" />
								</td>
							</tr>
							<tr>
								<td class="table-label">劳保物资工作服鞋帽交接情况</td>
								<td class="table-input">
									<a-input v-model:value="formData.lbjj" placeholder="请输入" />
								</td>
								<td class="table-handler-label">经办人：</td>
								<td class="table-handler-input">
									<a-input v-model:value="formData.lbjbr" placeholder="请输入" />
								</td>
							</tr>
							<tr>
								<td class="table-label">退房交接及相关物品清查</td>
								<td class="table-input">
									<a-input v-model:value="formData.tfjj" placeholder="请输入" />
								</td>
								<td class="table-handler-label">经办人：</td>
								<td class="table-handler-input">
									<a-input v-model:value="formData.tfjbr" placeholder="请输入" />
								</td>
							</tr>
						</table>
					</div>
				</a-form-item>
			</div>

			<!-- 审批意见 -->
			<div class="form-section">
				<a-form-item label="车间主任意见：" name="cjzryj" :labelCol="{ style: { width: '120px' } }">
					<a-textarea v-model:value="formData.cjzryj" placeholder="请输入意见" :rows="2" />
				</a-form-item>

				<a-form-item label="部门负责人意见：" name="bmfzryj" :labelCol="{ style: { width: '120px' } }">
					<a-textarea v-model:value="formData.bmfzryj" placeholder="请输入意见" :rows="2" />
				</a-form-item>

				<a-form-item label="人力资源部意见：" name="rlzybyj" :labelCol="{ style: { width: '120px' } }">
					<a-textarea v-model:value="formData.rlzybyj" placeholder="请输入意见" :rows="2" />
				</a-form-item>
			</div>
		</a-form>

		<template #footer>
			<a-button style="margin-right: 16px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="bizFlowRlzyLzsqbForm">
	import { cloneDeep } from 'lodash-es'
	import { ref } from 'vue'
	import bizFlowRlzyLzsqbApi from '@/api/biz/bizFlowRlzyLzsqbApi'

	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	const formData = ref({})
	const submitLoading = ref(false)

	const onOpen = (record) => {
		open.value = true
		if (record) {
			formData.value = cloneDeep(record)
		}
	}

	const onClose = () => {
		formRef.value?.resetFields()
		formData.value = {}
		open.value = false
	}

	const formRules = {}

	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true
			const formDataParam = cloneDeep(formData.value)
			bizFlowRlzyLzsqbApi
				.bizFlowRlzyLzsqbSubmitForm(formDataParam, formDataParam.id)
				.then(() => {
					onClose()
					emit('successful')
				})
				.finally(() => {
					submitLoading.value = false
				})
		})
	}

	defineExpose({ onOpen })
</script>

<style scoped>
	.handover-container {
		border: 1px solid #d9d9d9;
		border-radius: 4px;
		padding: 16px;
		background-color: #fff;
	}

	.handover-table {
		width: 100%;
		border-collapse: collapse;
	}

	.handover-table tr {
		border-bottom: 1px dashed #f0f0f0;
	}

	.handover-table tr:last-child {
		border-bottom: none;
	}

	.handover-table td {
		padding: 12px 8px;
		vertical-align: middle;
	}

	.table-label {
		width: 35%;
		font-weight: bold;
		text-align: right;
		padding-right: 12px;
		white-space: nowrap;
	}

	.table-input {
		width: 30%;
	}

	.table-input :deep(.ant-input) {
		border: 1px solid #d9d9d9;
	}

	.table-handler-label {
		width: 15%;
		text-align: right;
		padding-right: 12px;
		white-space: nowrap;
	}

	.table-handler-input {
		width: 20%;
	}

	.table-handler-input :deep(.ant-input) {
		border: 1px solid #d9d9d9;
	}
</style>
