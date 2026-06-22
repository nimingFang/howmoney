import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getDashboardSummary, getDashboardTrend, getUpcomingBills } from '@/api/dashboard'

export const useDashboardStore = defineStore('dashboard', () => {
  const summary = ref({})
  const trend = ref([])
  const upcomingBills = ref([])
  const loading = ref(false)

  async function fetchAll() {
    loading.value = true
    try {
      const [s, t, u] = await Promise.all([
        getDashboardSummary(),
        getDashboardTrend(),
        getUpcomingBills()
      ])
      summary.value = s
      trend.value = t
      upcomingBills.value = u
    } finally {
      loading.value = false
    }
  }

  return { summary, trend, upcomingBills, loading, fetchAll }
})
