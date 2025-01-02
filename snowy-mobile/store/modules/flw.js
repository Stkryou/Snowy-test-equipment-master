import storage from '@/utils/storage'
import { STORE_KEY_ENUM } from '@/enum/store-key'
import { MY_APPLY_LIST_SHOW_FIELD, TODO_TASK_LIST_SHOW_FIELD, DONE_TASK_LIST_SHOW_FIELD, COPY_TASK_LIST_SHOW_FIELD, PROCESS_LIST_SHOW_FIELD } from '@/enum/flw'
export default {
	state: {
		myApplyListShowField: storage.get(STORE_KEY_ENUM.myApplyListShowField) || [MY_APPLY_LIST_SHOW_FIELD.title.code, MY_APPLY_LIST_SHOW_FIELD.stateText.code],
		todoTaskListShowField: storage.get(STORE_KEY_ENUM.todoTaskListShowField) || [TODO_TASK_LIST_SHOW_FIELD.title.code, TODO_TASK_LIST_SHOW_FIELD.currentActivityName.code],
		doneTaskListShowField: storage.get(STORE_KEY_ENUM.doneTaskListShowField) || [DONE_TASK_LIST_SHOW_FIELD.title.code, DONE_TASK_LIST_SHOW_FIELD.doneActivityName.code, DONE_TASK_LIST_SHOW_FIELD.doneTime.code],
		copyTaskListShowField: storage.get(STORE_KEY_ENUM.copyTaskListShowField) || [COPY_TASK_LIST_SHOW_FIELD.title.code, COPY_TASK_LIST_SHOW_FIELD.currentActivityNames.code, COPY_TASK_LIST_SHOW_FIELD.stateText.code],
		processListShowField: storage.get(STORE_KEY_ENUM.processListShowField) || [PROCESS_LIST_SHOW_FIELD.title.code, PROCESS_LIST_SHOW_FIELD.currentActivityNames.code, PROCESS_LIST_SHOW_FIELD.stateText.code],
	},
	mutations: {
		SET_myApplyListShowField: (state, myApplyListShowField) => {
			state.myApplyListShowField = myApplyListShowField
			storage.set(STORE_KEY_ENUM.myApplyListShowField, myApplyListShowField)
		},
		SET_todoTaskListShowField: (state, todoTaskListShowField) => {
			state.todoTaskListShowField = todoTaskListShowField
			storage.set(STORE_KEY_ENUM.todoTaskListShowField, todoTaskListShowField)
		},
		SET_doneTaskListShowField: (state, doneTaskListShowField) => {
			state.doneTaskListShowField = doneTaskListShowField
			storage.set(STORE_KEY_ENUM.doneTaskListShowField, doneTaskListShowField)
		},
		SET_copyTaskListShowField: (state, copyTaskListShowField) => {
			state.copyTaskListShowField = copyTaskListShowField
			storage.set(STORE_KEY_ENUM.copyTaskListShowField, copyTaskListShowField)
		},
		SET_processListShowField: (state, processListShowField) => {
			state.processListShowField = processListShowField
			storage.set(STORE_KEY_ENUM.processListShowField, processListShowField)
		},
	},
	actions: {},
	getters: {}
}