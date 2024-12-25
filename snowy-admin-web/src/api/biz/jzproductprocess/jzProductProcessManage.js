import { axios } from '@/utils/request'
/**
 * 查询产品工艺表
 *
 * @author y.j
 * @date 2023-04-18 14:50:02
 */
export function jzProductProcessPage (parameter) {
  return axios({
    url: '/jzProductProcess/page',
    method: 'get',
    params: parameter
  })
}
/**
 * 产品工艺表列表
 *
 * @author y.j
 * @date 2023-04-18 14:50:02
 */
export function jzProductProcessList (parameter) {
  return axios({
    url: '/jzProductProcess/list',
    method: 'get',
    params: parameter
  })
}
/**
 * 添加产品工艺表
 *
 * @author y.j
 * @date 2023-04-18 14:50:02
 */
export function jzProductProcessAdd (parameter) {
  return axios({
    url: '/jzProductProcess/add',
    method: 'post',
    data: parameter
  })
}
/**
 * 编辑产品工艺表
 *
 * @author y.j
 * @date 2023-04-18 14:50:02
 */
export function jzProductProcessEdit (parameter) {
  return axios({
    url: '/jzProductProcess/edit',
    method: 'post',
    data: parameter
  })
}
/**
 * 删除产品工艺表
 *
 * @author y.j
 * @date 2023-04-18 14:50:02
 */
export function jzProductProcessDelete (parameter) {
  return axios({
    url: '/jzProductProcess/delete',
    method: 'post',
    data: parameter
  })
}
/**
 * 导出产品工艺表
 *
 * @author y.j
 * @date 2023-04-18 14:50:02
 */
export function jzProductProcessExport (parameter) {
  return axios({
    url: '/jzProductProcess/export',
    method: 'get',
    params: parameter,
    responseType: 'blob'
  })
}
