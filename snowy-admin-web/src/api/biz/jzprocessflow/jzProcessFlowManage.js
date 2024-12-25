import { axios } from '@/utils/request'
/**
 * 查询工艺流程表
 *
 * @author y.j
 * @date 2023-04-18 14:44:55
 */
export function jzProcessFlowPage (parameter) {
  return axios({
    url: '/jzProcessFlow/page',
    method: 'get',
    params: parameter
  })
}
/**
 * 工艺流程表列表
 *
 * @author y.j
 * @date 2023-04-18 14:44:55
 */
export function jzProcessFlowList (parameter) {
  return axios({
    url: '/jzProcessFlow/list',
    method: 'get',
    params: parameter
  })
}
/**
 * 添加工艺流程表
 *
 * @author y.j
 * @date 2023-04-18 14:44:55
 */
export function jzProcessFlowAdd (parameter) {
  return axios({
    url: '/jzProcessFlow/add',
    method: 'post',
    data: parameter
  })
}
/**
 * 编辑工艺流程表
 *
 * @author y.j
 * @date 2023-04-18 14:44:55
 */
export function jzProcessFlowEdit (parameter) {
  return axios({
    url: '/jzProcessFlow/edit',
    method: 'post',
    data: parameter
  })
}
/**
 * 删除工艺流程表
 *
 * @author y.j
 * @date 2023-04-18 14:44:55
 */
export function jzProcessFlowDelete (parameter) {
  return axios({
    url: '/jzProcessFlow/delete',
    method: 'post',
    data: parameter
  })
}
/**
 * 导出工艺流程表
 *
 * @author y.j
 * @date 2023-04-18 14:44:55
 */
export function jzProcessFlowExport (parameter) {
  return axios({
    url: '/jzProcessFlow/export',
    method: 'get',
    params: parameter,
    responseType: 'blob'
  })
}
