
<template>
    <xn-form-container title="巡检" :width="800" v-model:open="open" :destroy-on-close="true" @close="onClose">
        <div class="text-right form-title">
            <a-button type="primary" @click="save">保存</a-button>
        </div>
        <a-table :columns="columns" :dataSource="formData.bizEquipmentResultDetailList">
            <template #bodyCell="{ column, record, index }">
                <template v-if="column.dataIndex === 'code'">{{ index + 1 }}</template>
                <template v-if="column.dataIndex === 'pointDetailResult'">
                    <a-select style="width: 100%" v-model:value="record[column.dataIndex]"
                        :options="[{ label: '异常', value: 0 }, { label: '正常', value: 1 }]"></a-select>
                </template>
                <template v-if="column.dataIndex === 'pointDetailValue'">
                    <a-textarea v-model:value="record[column.dataIndex]" :autosize="{ minRows: 1, maxRows: 5 }" />
                </template>
                <template v-if="column.dataIndex === 'resultPhotoList'">
                    <div v-if="record.resultPhotoList && record.resultPhotoList.length > 0">
                        <a-image 
                            :width="70" 
                            :src="record.resultPhotoList[0]" 
                        />
                        <br />
                        <a @click="uploadImg(record.id)">重新上传</a>
                    </div>
                    <div v-else>
                        <a-upload 
                            list-type="picture-card"
                            :custom-request="e => customRequest(e, record.id)" 
                            :show-upload-list="false">
                            上传附件
                        </a-upload>
                    </div>
                </template>
            </template>
        </a-table>
    </xn-form-container>
</template>


<script setup name="bizEquipmentInspectionTaskForm">import { cloneDeep } from 'lodash-es'
import { required } from '@/utils/formRules'
import bizEquipmentInspectionTaskApi from '@/api/biz/bizEquipmentInspectionTaskApi'
import bizEquipmentResultDetailApi from '@/api/biz/bizEquipmentResultDetailApi'
import fileApi from '@/api/dev/fileApi'

// 抽屉状态
const open = ref(false)
const emit = defineEmits({ successful: null })
const formRef = ref()

// 表单数据
const formData = ref({})
const submitLoading = ref(false)
// 上传loading
const uploadLoading = ref(false)

// 上传图片
const customRequest = (options, id) => {
    const fileData = new FormData()
    console.log(options, 'filess', id)
    fileData.append('file', options.file)

    fileApi
        .fileUploadLocalReturnUrl(fileData)
        .then((res) => {
            formData.value.bizEquipmentResultDetailList.forEach(item => {
                if (item.id === id) {
                    if (!item.resultPhotoList) {
                        item.resultPhotoList = []
                    } else if (!Array.isArray(item.resultPhotoList)) {
                        item.resultPhotoList = []
                    }
                    // 添加新上传的图片URL到数组中
                    item.resultPhotoList = [res] 
                }
            })
        })
        .finally(() => {
            uploadLoading.value = false
        })
}

const uploadImg = (id) => {
    formData.value.bizEquipmentResultDetailList.forEach(item => {
        if (item.id === id) {
            item.resultPhotoList = [] 
        }
    })
};

const columns = [
    {
        title: '序号',
        dataIndex: 'code',
        align: 'center',
    },
    {
        title: '巡检名称',
        dataIndex: 'pointDetailName',
        align: 'center',
    },
    {
        title: '巡检结果',
        dataIndex: 'pointDetailResult',
        align: 'center',
    },
    {
        title: '巡检记录',
        dataIndex: 'pointDetailValue',
        align: 'center',
    },
    {
        title: '巡检附件',
        dataIndex: 'resultPhotoList',
        align: 'center',
    }
]

// 打开抽屉
const onOpen = (record) => {
    open.value = true
    if (record) {
        let recordData = cloneDeep(record)
        // 确保每个项目的 resultPhotoList 都是数组格式
        if (recordData.bizEquipmentResultDetailList) {
            recordData.bizEquipmentResultDetailList.forEach(item => {
                if (item.resultPhotoList && typeof item.resultPhotoList === 'string') {
                    // 如果是字符串，转换为数组
                    item.resultPhotoList = [item.resultPhotoList]
                } else if (!item.resultPhotoList) {
                    // 如果不存在，初始化为空数组
                    item.resultPhotoList = []
                }
            })
        }
        formData.value = Object.assign({}, recordData)
    }
}

// 关闭抽屉
const onClose = () => {
    formData.value = {}
    open.value = false
}

// 默认要校验的
const formRules = {
}

// 验证并提交数据
const save = () => {
    submitLoading.value = true
    bizEquipmentResultDetailApi.bizEquipmentResultDetailSubmit(formData.value.bizEquipmentResultDetailList).then(res => {
        onClose()
        emit('successful')
    }).finally(() => {
        submitLoading.value = false
    })
}

// 抛出函数
defineExpose({
    onOpen
})
</script>

<style lang="less" scoped>
.form-title {
    margin-bottom: 20px;
}

.text-right {
    text-align: right;

}

:deep(.ant-upload) {
    width: 80px !important;
    height: 80px !important;
}
</style>
