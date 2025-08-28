<template>
	<xn-form-container title="入库" :width="700" v-model:open="open" :destroy-on-close="true" @close="onClose">
		<div class="inbound-container">
			<div class="section">
				<a-descriptions bordered :column="1" size="middle">
					<a-descriptions-item label="工装编号">{{ formData.number || 'BP001' }}</a-descriptions-item>
					<a-descriptions-item label="工装名称">{{ formData.name || '压铸模具' }}</a-descriptions-item>
				</a-descriptions>
				<div style="margin-top:16px;">
					<a-form-item label="入库人：" name="receivingClerkId">
						<xn-user-selector :org-tree-api="selectorApiFunction.orgTreeApi"
							:user-page-api="selectorApiFunction.userPageApi" :radio-model="true"
							v-model:value="formData.receivingClerkId"/>

					</a-form-item>
				</div>
				<div class="form-item">
					<h3 class="form-item-title required">入库数量</h3>
					<a-input-number v-model:value="formData.inCount" placeholder="请输入入库数量" :min="1" style="width: calc(100% - 60px)" />
					<span class="unit">{{ formData.unit }}</span>
				</div>

				<div class="form-item">
					<h3 class="form-item-title">备注</h3>
					<a-textarea v-model:value="formData.remark" placeholder="请输入备注" :rows="3" style="width: 100%" />
				</div>
			</div>
		</div>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="handleSubmit">确认</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="backpartinbound">
import { ref, watch } from 'vue'
import { cloneDeep } from 'lodash-es'
import { message } from 'ant-design-vue'
import workwearLedgerApi from '@/api/biz/workwearLedgerApi'
import bizUserApi from '@/api/biz/bizUserApi'
import orgApi from '@/api/sys/orgApi'

const open = ref(false)
const formData = ref({
	number: 'BP001',
	name: '压铸模具',
	receivingClerkId: undefined,
	receivingClerkName: '',
	inCount: undefined,
	remark: ''
})

// 打开抽屉
const onOpen = (record) => {
	open.value = true
	if (record) {
		formData.value = {
			...cloneDeep(record),
			workwearId: record.id,
			inCount: undefined,
			remark: ''
		}
	}
}

// 提交表单
const handleSubmit = () => {
	if (!formData.value.inCount) {
		message.error('请输入入库数量')
		return
	}

	// 这里调用入库API
	workwearLedgerApi.workwearLedgerPush(formData.value).then((res) => {
		message.success('入库成功')
		onClose()
	}).catch(error => {
		message.error('入库失败: ' + (error.message || '未知错误'))
	})

	message.success('入库操作已提交')
	onClose()
}

// 关闭抽屉
const onClose = () => {
	formData.value = {
		number: 'BP001',
		name: '压铸模具',
		receivingClerkId: undefined,
		inCount: undefined,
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
//获取入库人姓名
watch(
    () => formData.value.receivingClerkId,
    async (newId) => {
        if (newId) {
            try {
                const response = await bizUserApi.userDetail({ id: newId });
                if (response?.name) {
                    formData.value.receivingClerkName = response.name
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
.inbound-container {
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

:deep(.ant-descriptions-item-label) {
	width: 110px;
	font-weight: 500;
}
</style>
