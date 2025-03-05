<template>
	<a-row :gutter="10">
		<a-col :xs="24" :sm="24" :md="24" :lg="4" :xl="4">
			<a-alert message="当前只适用于MySQL数据库" type="warning" />
			<db-source-list @selectDbs="selectDbs" />
		</a-col>
		<a-col :xs="24" :sm="24" :md="24" :lg="8" :xl="8">
			<db-table-list
				ref="dbTableListRef"
				:dbsId="shareData.dbsId"
				:dbsName="shareData.dbsName"
				:dbsType="shareData.dbsType"
				@selectTableName="selectTableName"
			/>
		</a-col>
		<a-col :xs="24" :sm="24" :md="24" :lg="12" :xl="12">
			<db-column-list
				ref="dbColumnListRef"
				:dbsId="shareData.dbsId"
				:tableName="shareData.tableName"
				:dbsType="shareData.dbsType"
				@selectColumnName="selectColumnName"
			/>
		</a-col>
	</a-row>
</template>
<script setup name="dm">
	import DbSourceList from './dbSource/index.vue'
	import DbTableList from './dbTable/index.vue'
	import DbColumnList from './dbColumn/index.vue'

	const dbTableListRef = ref()
	const dbColumnListRef = ref()

	// 共享数据
	const shareData = ref({
		dbsId: '',
		dbsName: '',
		tableName: '',
		columnName: ''
	})

	// 数据库源变化
	const selectDbs = ({ dbsId, dbsName, dbsType }) => {
		shareData.value.dbsId = dbsId
		shareData.value.dbsName = dbsName
		shareData.value.dbsType = dbsType
		nextTick(() => {
			dbTableListRef.value.getDbTableList()
			dbColumnListRef.value.getDbColumnList()
		})
	}

	// 数据库表名变化
	const selectTableName = (val) => {
		shareData.value.tableName = val
		nextTick(() => {
			dbColumnListRef.value.getDbColumnList()
		})
	}

	// 数据库字段变化
	const selectColumnName = (val) => {
		shareData.value.columnName = val
	}
</script>
<style scoped>
	:deep(.ant-card-body) {
		padding: 10px !important;
	}
</style>
