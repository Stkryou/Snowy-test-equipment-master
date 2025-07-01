<template>
	<xn-form-container
		:title="formData.id ? '编辑入职申请单' : '新建入职申请单'"
		:width="1200"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules">
			<!-- 基础信息 -->
			<a-card title="基础信息" :bordered="false" class="form-section">
				<a-row :gutter="24">
					<a-col :span="12">
						<a-form-item label="姓名：" name="xm">
							<a-input v-model:value="formData.xm" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="性别：" name="xb">
							<a-radio-group v-model:value="formData.xb">
								<a-radio-button value="男">男</a-radio-button>
								<a-radio-button value="女">女</a-radio-button>
							</a-radio-group>
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="出生日期：" name="csrq">
							<a-date-picker
								v-model:value="formData.csrq"
								style="width: 100%"
								value-format="YYYY-MM-DD"
								placeholder="请选择"
							/>
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="婚姻状态：" name="hyzt">
							<a-radio-group v-model:value="formData.hyzt">
								<a-radio-button value="已婚">已婚</a-radio-button>
								<a-radio-button value="未婚">未婚</a-radio-button>
							</a-radio-group>
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="年龄：" name="nl">
							<a-input-number v-model:value="formData.nl" :min="0" style="width: 100%" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="民族：" name="mz">
							<a-select v-model:value="formData.mz" placeholder="请选择">
								<a-select-option value="汉族">汉族</a-select-option>
								<a-select-option value="回族">回族</a-select-option>
								<a-select-option value="其他">其他</a-select-option>
							</a-select>
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="政治面貌：" name="zzmm">
							<a-input v-model:value="formData.zzmm" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="学历：" name="xn">
							<a-select v-model:value="formData.xn" placeholder="请选择">
								<a-select-option value="小学">小学</a-select-option>
								<a-select-option value="初中">初中</a-select-option>
								<a-select-option value="高中">高中</a-select-option>
								<a-select-option value="专科">专科</a-select-option>
								<a-select-option value="本科">本科</a-select-option>
								<a-select-option value="研究生">研究生</a-select-option>
							</a-select>
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="身份证号：" name="idcard">
							<a-input v-model:value="formData.idcard" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="户籍地址：" name="hjdizhi">
							<a-input v-model:value="formData.hjdizhi" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="联系电话：" name="lxdh">
							<a-input v-model:value="formData.lxdh" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="现居住地：" name="nowdz">
							<a-input v-model:value="formData.nowdz" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="身体状态：" name="stzt">
							<a-select v-model:value="formData.stzt" placeholder="请选择">
								<a-select-option value="健康">健康</a-select-option>
								<a-select-option value="疑似职业病">疑似职业病</a-select-option>
							</a-select>
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="身高(cm)：" name="sg">
							<a-input-number v-model:value="formData.sg" :min="0" style="width: 100%" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="部门：" name="bm">
							<!-- <a-select v-model:value="formData.bm" placeholder="请选择机构">
								部门选项需要根据实际数据填充 -->
							<!-- </a-select> -->
							<a-input v-model:value="formData.departMent" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="工种：" name="gz">
							<a-input v-model:value="formData.gz" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="体重(kg)：" name="tz">
							<a-input-number v-model:value="formData.tz" :min="0" style="width: 100%" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="毕业院校：" name="school">
							<a-input v-model:value="formData.school" placeholder="请输入" />
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="入职时间：" name="rztime">
							<a-date-picker
								v-model:value="formData.rztime"
								style="width: 100%"
								value-format="YYYY-MM-DD"
								placeholder="请选择"
							/>
						</a-form-item>
					</a-col>
					<a-col :span="12">
						<a-form-item label="特种作业操作证：" name="czz">
							<a-input v-model:value="formData.czz" placeholder="请输入" />
						</a-form-item>
					</a-col>
				</a-row>
			</a-card>

			<!-- 工作经历 -->
			<a-card title="工作经历" :bordered="false" class="form-section">
				<a-table :columns="workColumns" :data-source="workData" :pagination="false" bordered>
					<template #bodyCell="{ column, record }">
						<template v-if="column.dataIndex === 'date'">
							<a-date-picker
								v-model:value="record.date"
								style="width: 100%"
								value-format="YYYY-MM-DD"
								placeholder="请选择"
							/>
						</template>
						<template v-else-if="['position', 'company', 'reason'].includes(column.dataIndex)">
							<a-input v-model:value="record[column.dataIndex]" :placeholder="`请输入${column.title}`" />
						</template>
					</template>
				</a-table>
			</a-card>

			<!-- 家庭成员 -->
			<a-card title="家庭成员" :bordered="false" class="form-section">
				<a-table :columns="familyColumns" :data-source="familyData" :pagination="false" bordered>
					<template #bodyCell="{ column, record }">
						<a-input :placeholder="`请输入${column.title}`" v-model:value="record[column.dataIndex]" />
					</template>
				</a-table>
			</a-card>

			<!-- 其他信息 -->
			<a-card title="其他信息" :bordered="false" class="form-section">
				<a-row :gutter="24">
					<!-- 身份证正面 -->
					<a-col :span="24" v-if="parsedSfzz.length">
						<a-form-item label="身份证正面：">
							<div style="display: flex; gap: 16px">
								<a-button v-for="(id, index) in parsedSfzz" :key="`sfzz-${index}`" @click="showImage(id, '身份证正面')">
									查看图片 {{ index + 1 }}
								</a-button>
							</div>
						</a-form-item>
					</a-col>

					<!-- 身份证反面 -->
					<a-col :span="24" v-if="parsedSfzf.length">
						<a-form-item label="身份证反面：">
							<div style="display: flex; gap: 16px">
								<a-button v-for="(id, index) in parsedSfzf" :key="`sfzz-${index}`" @click="showImage(id, '身份证反面')">
									查看图片 {{ index + 1 }}
								</a-button>
							</div>
						</a-form-item>
					</a-col>

					<!-- 体检报告 -->
					<a-col :span="24" v-if="parsedTjbg.length">
						<a-form-item label="体检报告：">
							<div style="display: flex; gap: 16px">
								<a-button v-for="(id, index) in parsedTjbg" :key="`sfzz-${index}`" @click="showImage(id, '体检报告')">
									查看图片 {{ index + 1 }}
								</a-button>
							</div>
						</a-form-item>
					</a-col>
				</a-row>
			</a-card>

			<!-- 操作按钮 -->
			<div class="form-actions">
				<a-button @click="onClose" style="margin-right: 16px">关闭</a-button>
				<a-button type="primary" @click="onSubmit">提交</a-button>
			</div>
		</a-form>
	</xn-form-container>
	<a-modal
		v-model:open="previewVisible"
		:title="previewTitle"
		width="80%"
		:footer="null"
		@cancel="handlePreviewCancel"
		:zIndex="10000"
		:maskStyle="{ zIndex: 9999 }"
		:bodyStyle="{ padding: '0', textAlign: 'center' }"
		@afterOpen="forceTopLayer"
	>
		<div v-if="loadingImage" style="padding: 50px">
			<a-spin size="large" />
			<p>图片加载中...</p>
		</div>
		<img v-else :src="currentImageUrl" style="max-width: 100%; max-height: 80vh; object-fit: contain" />
	</a-modal>
</template>

<script setup name="bizFlowRlzyRzsqbForm">
	import { ref, computed } from 'vue'
	import { cloneDeep } from 'lodash-es'
	import bizFlowRlzyRzsqbApi from '@/api/biz/bizFlowRlzyRzsqbApi'
	import fileApi from '@/api/dev/fileApi'

	// 预览相关状态（移除了文件名相关代码）
	const previewVisible = ref(false)
	const previewTitle = ref('')
	const currentImageUrl = ref('')
	const loadingImage = ref(false)
	const currentImageId = ref('')

	// 图片缓存
	const imageCache = ref({})

	// 简化后的显示图片方法
	const showImage = async (id, title) => {
		previewTitle.value = title
		currentImageId.value = id
		previewVisible.value = true
		loadingImage.value = true

		// 检查缓存
		if (imageCache.value[id]) {
			currentImageUrl.value = imageCache.value[id]
			loadingImage.value = false
			return
		}

		try {
			const url = await getFileUrl(id)
			currentImageUrl.value = url
			imageCache.value[id] = url // 缓存图片
		} catch (error) {
			console.error('图片加载失败:', error)
		} finally {
			loadingImage.value = false
		}
	}

	// 工作经历表格列配置
	const workColumns = [
		{ title: '日期', dataIndex: 'date', align: 'center' },
		{ title: '职务', dataIndex: 'position', align: 'center' },
		{ title: '单位名称', dataIndex: 'company', align: 'center' },
		{ title: '离职原因', dataIndex: 'reason', align: 'center' }
	]

	// 家庭成员表格列配置
	const familyColumns = [
		{ title: '姓名', dataIndex: 'name', align: 'center' },
		{ title: '电话', dataIndex: 'phone', align: 'center' },
		{ title: '关系', dataIndex: 'relation', align: 'center' },
		{ title: '工作单位', dataIndex: 'workUnit', align: 'center' }
	]

	// 计算工作经历数据
	const workData = computed(() => [
		{
			key: '1',
			date: formData.value.sj1,
			position: formData.value.zw1,
			company: formData.value.dw1,
			reason: formData.value.yy1
		},
		{
			key: '2',
			date: formData.value.sj2,
			position: formData.value.zw2,
			company: formData.value.dw2,
			reason: formData.value.yy2
		},
		{
			key: '3',
			date: formData.value.sj3,
			position: formData.value.zw3,
			company: formData.value.dw3,
			reason: formData.value.yy3
		}
	])

	// 计算家庭成员数据
	const familyData = computed(() => [
		{
			key: '1',
			name: formData.value.lxr1,
			phone: formData.value.dh1,
			relation: formData.value.gx1,
			workUnit: formData.value.jtcydw1
		},
		{
			key: '2',
			name: formData.value.lxr2,
			phone: formData.value.dh2,
			relation: formData.value.gx2,
			workUnit: formData.value.jtcydw2
		},
		{
			key: '3',
			name: formData.value.lxr3,
			phone: formData.value.dh3,
			relation: formData.value.gx3,
			workUnit: formData.value.jtcydw3
		}
	])

	// 其余原有逻辑保持不变...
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
		formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}

	const formRules = {}

	const onSubmit = () => {
		formRef.value.validate().then(() => {
			submitLoading.value = true

			// 将表格数据映射回原始字段
			const formDataParam = cloneDeep(formData.value)

			// 映射工作经历
			if (workData.value.length >= 1) {
				formDataParam.sj1 = workData.value[0].date
				formDataParam.zw1 = workData.value[0].position
				formDataParam.dw1 = workData.value[0].company
				formDataParam.yy1 = workData.value[0].reason
			}
			if (workData.value.length >= 2) {
				formDataParam.sj2 = workData.value[1].date
				formDataParam.zw2 = workData.value[1].position
				formDataParam.dw2 = workData.value[1].company
				formDataParam.yy2 = workData.value[1].reason
			}
			if (workData.value.length >= 3) {
				formDataParam.sj3 = workData.value[2].date
				formDataParam.zw3 = workData.value[2].position
				formDataParam.dw3 = workData.value[2].company
				formDataParam.yy3 = workData.value[2].reason
			}

			// 映射家庭成员
			if (familyData.value.length >= 1) {
				formDataParam.lxr1 = familyData.value[0].name
				formDataParam.dh1 = familyData.value[0].phone
				formDataParam.gx1 = familyData.value[0].relation
				formDataParam.jtcydw1 = familyData.value[0].workUnit
			}
			if (familyData.value.length >= 2) {
				formDataParam.lxr2 = familyData.value[1].name
				formDataParam.dh2 = familyData.value[1].phone
				formDataParam.gx2 = familyData.value[1].relation
				formDataParam.jtcydw2 = familyData.value[1].workUnit
			}
			if (familyData.value.length >= 3) {
				formDataParam.lxr3 = familyData.value[2].name
				formDataParam.dh3 = familyData.value[2].phone
				formDataParam.gx3 = familyData.value[2].relation
				formDataParam.jtcydw3 = familyData.value[2].workUnit
			}

			bizFlowRlzyRzsqbApi
				.bizFlowRlzyRzsqbSubmitForm(formDataParam, formDataParam.id)
				.then(() => {
					onClose()
					emit('successful')
				})
				.finally(() => {
					submitLoading.value = false
				})
		})
	}

	// 获取文件URL
	const getFileUrl = async (fileId) => {
		if (!fileId) return ''
		const res = await fileApi.filePreview({ id: fileId })
		return `data:image/jpeg;base64,${res.base64}`
	}

	const extractIdsFromJsonArray = (jsonString) => {
		if (!jsonString) return []

		try {
			// 解析 JSON 字符串（如 "[\"url1\", \"url2\"]" → ["url1", "url2"]）
			const urls = JSON.parse(jsonString)

			// 从每个 URL 提取 id
			return urls
				.map((url) => {
					try {
						const urlObj = new URL(url)
						return new URLSearchParams(urlObj.search).get('id')
					} catch (e) {
						console.error('URL 解析失败:', e)
						return null
					}
				})
				.filter((id) => id) // 过滤掉无效的 id
		} catch (e) {
			console.error('JSON 解析失败:', e)
			return []
		}
	}
	const forceTopLayer = () => {
		nextTick(() => {
			const modal = document.querySelector('.ant-modal')
			const mask = document.querySelector('.ant-modal-mask')
			if (modal) modal.style.zIndex = 10000
			if (mask) mask.style.zIndex = 9999
		})
	}
	// 计算属性：解析后的 ID 列表
	const parsedSfzz = computed(() => extractIdsFromJsonArray(formData.value.sfzz))
	const parsedSfzf = computed(() => extractIdsFromJsonArray(formData.value.sfzf))
	const parsedTjbg = computed(() => extractIdsFromJsonArray(formData.value.tjbg))

	defineExpose({ onOpen })
</script>

<style scoped>
	.form-section {
		margin-bottom: 24px;
		background: #fff;
	}

	.form-actions {
		text-align: center;
		margin-top: 24px;
	}

	.ant-table {
		margin-bottom: 0;
	}

	.ant-form-item {
		margin-bottom: 16px;
	}

	.ant-card-head {
		border-bottom: 1px solid #f0f0f0;
	}
</style>
