<template>
	<view class="inspection">

		<template v-if="dataSource">
			<uni-section title="维修工单" type="line">
				<uni-list>
					<uni-list-item title="维修单号" :rightText="dataSource.repairNo" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修类型"
						:rightText="$snowy.tool.dictTypeData('REPAIR_TYPE', dataSource.repairType)" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修状态"
						:rightText="$snowy.tool.dictTypeData('REPAIR_STATUS', dataSource.repairStatus)" />
				</uni-list>
				<uni-list>
					<uni-list-item title="优先级"
						:rightText="$snowy.tool.dictTypeData('WORK_ORDER_PRIORITY', dataSource.WORK_ORDER_PRIORITY)" />
				</uni-list>
				<uni-list>
					<uni-list-item title="报修人" :rightText="dataSource.repairPersonName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="联系方式" :rightText="dataSource.phoneNumber" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修班组" :rightText="dataSource.repairClassName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="约定时间" :rightText="dataSource.appointeTime" />
				</uni-list>
				<uni-list>
					<uni-list-item title="开始时间" :rightText="dataSource.startTime" />
				</uni-list>
				<uni-list>
					<uni-list-item title="结束时间" :rightText="dataSource.endTime" />
				</uni-list>
				<uni-list>
					<uni-list-item title="问题描述" :rightText="dataSource.breakDownDescription" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修结果" :rightText="dataSource.repairResult" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修人" :rightText="dataSource.repairUserName" />
				</uni-list>
				<uni-list>
					<uni-list-item title="维修图片"  >
					<template v-slot:footer>
					
							<image v-if="equipmentFileList && equipmentFileList.length > 0 && equipmentFileList[0].fileUrl" class="slot-image" :src="swiperInfo[0].fileUrl" mode="aspectFill" @click="imgPreview()"
								></image>
					</template>

					</uni-list-item>
				</uni-list>
			</uni-section>
			<uni-section title="设备信息" type="line"  v-for="(item, index) in dataSource.equipmentInfos" :key="index">
				<uni-list>
					<uni-list-item title="设备编号" :rightText="item.equipmentNumber" ></uni-list-item>
				</uni-list>
				<uni-list>
					<uni-list-item title="设备名称" :rightText="item.equipmentName" ></uni-list-item>
				</uni-list>
				<uni-list>
					<uni-list-item title="设备制造商" :rightText="item.equipmentManufacturer" ></uni-list-item>
				</uni-list>
				<uni-list>
					<uni-list-item title="设备供应商" :rightText="item.equipmentSupplier" ></uni-list-item>
				</uni-list>
				<uni-list>
					<uni-list-item title="设备状态" :rightText="item.status==1?'使用':'停用'" ></uni-list-item>
				</uni-list>

					
					
					
					
				
				

			</uni-section>

		</template>
		<snowy-empty v-else :fixed="true" />
	</view>
</template>

<script setup>
import { cloneDeep } from "lodash-es";
import equipmentRepairApi from "@/api/equipment/equipmentRepairApi.js";
import { reactive, ref, getCurrentInstance } from "vue";
	// import { prefixUrl } from "@/utils/api-adaptive"
const searchFormState = reactive({});
const parameter = reactive({
	current: 1,
	size: 10,
});
// import store from '@/store'
// const swiperInfo = ref([{
// 		image: `${store.getters.allEnv[store.getters.envKey].baseUrl}${prefixUrl('/mobile/')}swiper/swiper1.jpg`
// 	}, {
// 		image: `${store.getters.allEnv[store.getters.envKey].baseUrl}${prefixUrl('/mobile/')}swiper/swiper2.jpg`
// 	}])
const equipmentFileList=ref([])
import { onLoad, onShow, onReady, onPullDownRefresh, onReachBottom, } from "@dcloudio/uni-app";
const dataSource = ref({});
onLoad((option) => {
	setTimeout(() => {
		equipmentRepairApi.equipmentRepairDetail({ id: option.id })
			.then((res) => {
				if (uni.$xeu.isEmpty(res
				)) {
					return;
				}
				equipmentFileList.value=res.equipmentFileList||[]

				dataSource.value = res;
				console.log('dataSource', dataSource.value)
			})
			.finally(() => {
			});
	}, 500)

});

const imgPreview=(url)=> {
	let imgsData=[]
	equipmentFileList.value?.map((item, index)=>{
		imgsData.push(item.fileUrl)
	})
	console.log('imgsData', imgsData)
          
            uni.previewImage({
                current: 0,
                urls: imgsData,
            });

		}
</script>

<style lang="scss" scoped>
.slot-image{
	width: 50rpx;
	height: 50rpx;
}
</style>