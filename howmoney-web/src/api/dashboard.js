import request from './request'

/** 获取看板汇总数据 */
export function getDashboardSummary() {
  return request.get('/dashboard/summary')
}

/** 获取近 6 个月消费趋势 */
export function getDashboardTrend() {
  return request.get('/dashboard/trend')
}

/** 获取即将扣费列表 */
export function getUpcomingBills() {
  return request.get('/dashboard/upcoming')
}
