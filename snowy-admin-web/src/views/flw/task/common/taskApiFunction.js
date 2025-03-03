import userCenterApi from '@/api/sys/userCenterApi'

// 共用的方法，单独抽离
export const commonTaskApiFunction = {
	getUserListByIdList: (param) => {
		return userCenterApi.userCenterGetUserListByIdList(param).then((data) => {
			return Promise.resolve(data)
		})
	},
	getPositionListByIdList: (param) => {
		return userCenterApi.userCenterGetPositionListByIdList(param).then((data) => {
			return Promise.resolve(data)
		})
	},
	getRoleListByIdList: (param) => {
		return userCenterApi.userCenterGetRoleListByIdList(param).then((data) => {
			return Promise.resolve(data)
		})
	},
	getOrgListByIdList: (param) => {
		return userCenterApi.userCenterGetOrgListByIdList(param).then((data) => {
			return Promise.resolve(data)
		})
	}
}
