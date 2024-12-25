import { axios } from '@/utils/request'
/**
 * 查询工序表
 *
 * @author fang.quan
 * @date 2023-04-18 17:54:31
 */
export function jzProcessPage (parameter) {
  return axios({
    url: '/jzProcess/page',
    method: 'get',
    params: parameter
  })
}
/**
 * 工序表列表
 *
 * @author fang.quan
 * @date 2023-04-18 17:54:31
 */
export function jzProcessList (parameter) {
  return axios({
    url: '/jzProcess/list',
    method: 'get',
    params: parameter
  })
}
/**
 * 添加工序表
 *
 * @author fang.quan
 * @date 2023-04-18 17:54:31
 */
export function jzProcessAdd (parameter) {
  return axios({
    url: '/jzProcess/add',
    method: 'post',
    data: parameter
  })
}
/**
 * 编辑工序表
 *
 * @author fang.quan
 * @date 2023-04-18 17:54:31
 */
export function jzProcessEdit (parameter) {
  return axios({
    url: '/jzProcess/edit',
    method: 'post',
    data: parameter
  })
}
/**
 * 删除工序表
 *
 * @author fang.quan
 * @date 2023-04-18 17:54:31
 */
export function jzProcessDelete (parameter) {
  return axios({
    url: '/jzProcess/delete',
    method: 'post',
    data: parameter
  })
}
/**
 * 导出工序表
 *
 * @author fang.quan
 * @date 2023-04-18 17:54:31
 */
export function jzProcessExport (parameter) {
  return axios({
    url: '/jzProcess/export',
    method: 'get',
    params: parameter,
    responseType: 'blob'
  })
}
