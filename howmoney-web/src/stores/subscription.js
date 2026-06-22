import { defineStore } from 'pinia'
import { ref } from 'vue'
import { saveSubscription } from '@/api/subscription'

export const useSubscriptionStore = defineStore('subscription', () => {
  const list = ref([])
  const loading = ref(false)

  async function save(data) {
    loading.value = true
    try {
      const result = await saveSubscription(data)
      return result
    } finally {
      loading.value = false
    }
  }

  return { list, loading, save }
})
