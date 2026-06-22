import request from './request'

/** 获取指定月份的扣费记录 */
export function getBillsByMonth(year, month) {
  return request.get('/bills', { params: { year, month } })
}
