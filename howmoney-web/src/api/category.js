import request from './request'

/** 获取全部分类列表 */
export function getCategories() {
  return request.get('/categories')
}
