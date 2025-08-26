<template>
	<xn-form-container title="出库" :width="700" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<div class="outbound-container">
			<div class="section">
				<a-descriptions bordered :column="1" size="middle">
					<a-descriptions-item label="工装编号">{{ formData.number || 'BP001' }}</a-descriptions-item>
					<a-descriptions-item label="工装名称">{{ formData.name || '压块模具' }}</a-descriptions-item>
				</a-descriptions>
				<div style="margin-top:16px;">
					<a-form-item label="出库人：" name="outClerkId">
						<xn-user-selector :org-tree-api="selectorApiFunction.orgTreeApi"
							:user-page-api="selectorApiFunction.userPageApi" :radio-model="true"
							v-model:value="formData.outClerkId" />

					</a-form-item>
				</div>

				<div class="form-item">
					<h3 class="form-item-title required">出库目的</h3>
					<a-radio-group v-model:value="formData.outTarget" button-style="solid">
						<a-radio-button value="hidden_trouble">隐患排除</a-radio-button>
						<a-radio-button value="inspection_repair">检维修</a-radio-button>
						<a-radio-button value="maintenance">保养</a-radio-button>
						<a-radio-button value="normal_use">正常使用</a-radio-button>
						<a-radio-button value="other">其他用途(备注填写)</a-radio-button>
					</a-radio-group>
				</div>

				<!-- <div class="form-item">
					<h3 class="form-item-title required">设备分类</h3>
					<a-select v-model:value="formData.equipmentType" placeholder="请选择设备分类" style="width: 100%"
						:options="equipmentTypeOptions" />
				</div> -->

				<div class="form-item">
					<h3 class="form-item-title required">出库数量</h3>
					<div class="quantity-input">
						<a-input-number v-model:value="formData.outCount" placeholder="请输入出库数量" :min="1"
							style="width: calc(100% - 60px)" />
						<span class="unit">{{ formData.unit }}</span>
					</div>
				</div>

				<div class="form-item">
					<h3 class="form-item-title">备注</h3>
					<a-textarea v-model:value="formData.remark" placeholder="请输入备注" :rows="3" style="width: 100%" />
				</div>
			</div>
		</div>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="handleSubmit">出库</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="backpartoutbound">
import { ref, watch } from 'vue'
import { cloneDeep } from 'lodash-es'
import { message } from 'ant-design-vue'
import workwearLedgerApi from '@/api/biz/workwearLedgerApi'
import bizUserApi from '@/api/biz/bizUserApi'
import orgApi from '@/api/sys/orgApi'
const open = ref(false)
const formData = ref({
	number: 'BP001',
	name: '压块模具',
	outClerkId: undefined,
	outClerkName: '',
	outTarget: undefined,
	equipmentType: undefined,
	outCount: undefined,
	remark: ''
})

const equipmentTypeOptions = ref([
	{ value: 'type1', label: '设备分类1' },
	{ value: 'type2', label: '设备分类2' },
	{ value: 'type3', label: '设备分类3' }
])

// 打开抽屉
const onOpen = (record) => {
	open.value = true
	if (record) {
		formData.value = {
			...cloneDeep(record),
			workwearId: record.id,
			outTarget: undefined,
			equipmentType: undefined,
			outCount: undefined,
			remark: ''
		}
	}
}

// 提交表单
const handleSubmit = () => {
	if (!formData.value.outTarget) {
		message.error('请选择出库目的')
		return
	}
	// if (!formData.value.equipmentType) {
	// 	message.error('请选择设备分类')
	// 	return
	// }
	if (!formData.value.outCount) {
		message.error('请输入出库数量')
		return
	}

	workwearLedgerApi.workwearLedgerPop(formData.value).then(res => {
		message.success('出库成功')
		onClose()
	}).catch(error => {
		message.error('出库失败: ' + (error.message || '未知错误'))
	})

	message.success('出库操作已提交')
	onClose()
}

// 关闭抽屉
const onClose = () => {
	formData.value = {
		number: 'BP001',
		name: '压块模具',
		outClerkId: undefined,
		outClerkName: '',
		outTarget: undefined,
		equipmentType: undefined,
		outCount: undefined,
		remark: ''
	}
	open.value = false
}
//选择入库人
const selectorApiFunction = {
	orgTreeApi: (param) => {
		return orgApi.orgOrgTreeSelector(param).then((data) => {
			return Promise.resolve(data)
		})
	},
	userPageApi: (param) => {
		return orgApi.orgUserSelector(param).then((data) => {
			return Promise.resolve(data)
		})
	}
}
//获取出库人姓名
watch(
	() => formData.value.outClerkId,
	async (newId) => {
		if (newId) {
			try {
				const response = await bizUserApi.userDetail({ id: newId });
				if (response?.name) {
					formData.value.outClerkName = response.name
				}
			} catch (error) {
				console.error("获取用户名失败", error);
			}
		}
	},
	{ immediate: true }  // 初始化时也执行一次
);
// 抛出函数
defineExpose({
	onOpen
})
</script>

<style scoped>
.outbound-container {
	padding: 16px;
}

.section {
	margin-bottom: 24px;
}

.form-item {
	margin-top: 24px;
}

.form-item-title {
	font-size: 16px;
	font-weight: 500;
	color: rgba(0, 0, 0, 0.85);
	margin-bottom: 8px;
}

.required::before {
	display: inline-block;
	margin-right: 4px;
	color: #ff4d4f;
	font-size: 14px;
	font-family: SimSun, sans-serif;
	line-height: 1;
	content: '*';
}

.quantity-input {
	display: flex;
	align-items: center;
}

.unit {
	margin-left: 8px;
	width: 40px;
	color: rgba(0, 0, 0, 0.65);
}

:deep(.ant-descriptions-item-label) {
	width: 110px;
	font-weight: 500;
}

:deep(.ant-radio-button-wrapper) {
	text-align: center;
}
</style>
