import request from './request'

/** 新增或编辑订阅（有 id 则更新，无 id 则新增） */
export function saveSubscription(data) {
  return request.post('/subscriptions', data)
}
