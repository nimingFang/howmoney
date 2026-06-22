<script setup>
import { ref, reactive, onMounted, onUnmounted } from 'vue'
import {
  Money, TrendCharts, Warning, Coin
} from '@element-plus/icons-vue'
import * as echarts from 'echarts'

// ---------- 模拟数据 ----------

const monthlyTotal = ref(156.98)
const activeCount = ref(6)
const upcomingCount = ref(4)
const totalSaved = ref(467.50)

// 分类支出占比（饼图数据）
const categorySpending = reactive([
  { name: '流媒体',   value: 42.98, icon: 'icon-video' },
  { name: '音乐',     value: 15.99, icon: 'icon-music' },
  { name: 'AI大模型API', value: 40.00, icon: 'icon-ai' },
  { name: '云服务器',  value: 68.00, icon: 'icon-cloud' },
  { name: '生产力工具', value: 10.00, icon: 'icon-tool' }
])

// 近 6 个月支出趋势（折线图数据）
const trendMonths = ['2026-01', '2026-02', '2026-03', '2026-04', '2026-05', '2026-06']
const trendValues = [96.98, 96.98, 136.98, 156.98, 156.98, 156.98]

// 未来 7 天内扣费列表
const upcomingBills = ref([
  { id: 1,  name: 'Netflix 高级版',    amount: 22.99, billDate: '2026-06-18', status: '即将扣费' },
  { id: 5,  name: 'GitHub Copilot',    amount: 10.00, billDate: '2026-06-20', status: '即将扣费' },
  { id: 2,  name: 'Spotify Premium',   amount: 15.99, billDate: '2026-06-22', status: '即将扣费' },
  { id: 6,  name: 'YouTube Premium',   amount: 19.99, billDate: '2026-06-25', status: '已暂停' }
])

// 计算距今天数
function daysUntil(dateStr) {
  const diff = new Date(dateStr) - new Date('2026-06-18')
  return Math.ceil(diff / (1000 * 60 * 60 * 24))
}

// ---------- ECharts 图表 ----------

const pieRef = ref(null)
const lineRef = ref(null)
let pieChart = null
let lineChart = null

function initPieChart() {
  if (!pieRef.value) return
  pieChart = echarts.init(pieRef.value)
  pieChart.setOption({
    tooltip: {
      trigger: 'item',
      formatter: '{b}: ¥{c} ({d}%)'
    },
    legend: {
      bottom: 0,
      textStyle: { fontSize: 12 }
    },
    color: ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de'],
    series: [{
      name: '支出占比',
      type: 'pie',
      radius: ['50%', '75%'],
      center: ['50%', '48%'],
      avoidLabelOverlap: false,
      itemStyle: {
        borderRadius: 4,
        borderColor: '#fff',
        borderWidth: 2
      },
      label: {
        show: true,
        formatter: '{b}\n¥{c}',
        fontSize: 11
      },
      emphasis: {
        label: { fontSize: 16, fontWeight: 'bold' },
        scaleSize: 8
      },
      data: categorySpending
    }]
  })
}

function initLineChart() {
  if (!lineRef.value) return
  lineChart = echarts.init(lineRef.value)
  lineChart.setOption({
    tooltip: {
      trigger: 'axis',
      valueFormatter: (value) => '¥' + value
    },
    grid: {
      left: '3%', right: '8%', bottom: '3%', top: '8%', containLabel: true
    },
    xAxis: {
      type: 'category',
      data: trendMonths,
      axisLabel: {
        formatter: (v) => v.substring(5) + '月'
      },
      axisTick: { show: false }
    },
    yAxis: {
      type: 'value',
      min: 0,
      axisLabel: {
        formatter: '¥{value}'
      },
      splitLine: {
        lineStyle: { color: '#f0f0f0', type: 'dashed' }
      }
    },
    series: [{
      name: '月度总支出',
      type: 'line',
      data: trendValues,
      smooth: true,
      symbol: 'circle',
      symbolSize: 8,
      lineStyle: { width: 3, color: '#5470c6' },
      itemStyle: {
        color: '#5470c6',
        borderColor: '#fff',
        borderWidth: 2
      },
      areaStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: 'rgba(84,112,198,0.25)' },
          { offset: 1, color: 'rgba(84,112,198,0.02)' }
        ])
      }
    }]
  })
}

onMounted(() => {
  initPieChart()
  initLineChart()
  // 窗口大小变化时自适应
  const handleResize = () => {
    pieChart?.resize()
    lineChart?.resize()
  }
  window.addEventListener('resize', handleResize)
  onUnmounted(() => {
    window.removeEventListener('resize', handleResize)
    pieChart?.dispose()
    lineChart?.dispose()
  })
})
</script>

<template>
  <div class="dashboard">

    <!-- ========== 顶部：统计卡片 ========== -->
    <el-row :gutter="20" class="card-row">
      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="never" class="metric-card">
          <div class="metric-inner">
            <div class="metric-icon" style="background: linear-gradient(135deg, #5470c6, #8b9ed9)">
              <el-icon :size="22" color="#fff"><Money /></el-icon>
            </div>
            <div class="metric-body">
              <span class="metric-label">本月总支出</span>
              <span class="metric-value">¥{{ monthlyTotal }}</span>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="never" class="metric-card">
          <div class="metric-inner">
            <div class="metric-icon" style="background: linear-gradient(135deg, #91cc75, #b6e3a0)">
              <el-icon :size="22" color="#fff"><TrendCharts /></el-icon>
            </div>
            <div class="metric-body">
              <span class="metric-label">活跃订阅数</span>
              <span class="metric-value">{{ activeCount }}<small> 个</small></span>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="never" class="metric-card">
          <div class="metric-inner">
            <div class="metric-icon" style="background: linear-gradient(135deg, #fac858, #fcd97a)">
              <el-icon :size="22" color="#fff"><Warning /></el-icon>
            </div>
            <div class="metric-body">
              <span class="metric-label">7 天内到期</span>
              <span class="metric-value upcoming">{{ upcomingCount }}<small> 笔</small></span>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="never" class="metric-card">
          <div class="metric-inner">
            <div class="metric-icon" style="background: linear-gradient(135deg, #ee6666, #f29898)">
              <el-icon :size="22" color="#fff"><Coin /></el-icon>
            </div>
            <div class="metric-body">
              <span class="metric-label">累计节省（模拟）</span>
              <span class="metric-value">¥{{ totalSaved }}</span>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- ========== 中部：ECharts 图表 ========== -->
    <el-row :gutter="20" class="chart-row">
      <el-col :xs="24" :lg="10">
        <el-card shadow="never" class="chart-card">
          <template #header>
            <span class="chart-title">分类支出占比</span>
          </template>
          <div ref="pieRef" class="chart-box"></div>
        </el-card>
      </el-col>

      <el-col :xs="24" :lg="14">
        <el-card shadow="never" class="chart-card">
          <template #header>
            <span class="chart-title">近 6 个月支出趋势</span>
          </template>
          <div ref="lineRef" class="chart-box"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- ========== 底部：即将扣费列表 ========== -->
    <el-card shadow="never" class="table-card">
      <template #header>
        <span class="chart-title">即将扣费提醒（未来 7 天）</span>
      </template>
      <el-table :data="upcomingBills" stripe style="width: 100%">
        <el-table-column prop="name" label="服务名称" min-width="160" />
        <el-table-column prop="amount" label="金额" width="100">
          <template #default="{ row }">
            <span class="amount-cell">¥{{ row.amount.toFixed(2) }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="billDate" label="扣费日期" width="130">
          <template #default="{ row }">
            <span>{{ row.billDate }}</span>
            <el-tag
              :type="row.status === '已暂停' ? 'info' : 'danger'"
              size="small"
              effect="plain"
              style="margin-left: 8px"
            >
              {{ row.status === '已暂停' ? '已暂停' : daysUntil(row.billDate) + '天后' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="130" align="center">
          <template #default="{ row }">
            <el-button
              v-if="row.status !== '已暂停'"
              type="danger"
              size="small"
              plain
            >
              退订指引
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

  </div>
</template>

<style scoped>
.dashboard {
  animation: fadeIn 0.4s ease;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(8px); }
  to   { opacity: 1; transform: translateY(0); }
}

/* ---------- 统计卡片 ---------- */
.card-row {
  margin-bottom: 20px;
}

.metric-card {
  border: none;
  border-radius: 10px;
  transition: box-shadow 0.25s, transform 0.25s;
}
.metric-card:hover {
  box-shadow: 0 6px 24px rgba(0,0,0,0.08);
  transform: translateY(-2px);
}
.metric-card :deep(.el-card__body) {
  padding: 20px 22px;
}

.metric-inner {
  display: flex;
  align-items: center;
  gap: 16px;
}

.metric-icon {
  width: 46px;
  height: 46px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.metric-body {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.metric-label {
  font-size: 13px;
  color: #909399;
}

.metric-value {
  font-size: 26px;
  font-weight: 700;
  color: #303133;
  letter-spacing: -0.5px;
}
.metric-value small {
  font-size: 14px;
  font-weight: 500;
  color: #909399;
}
.metric-value.upcoming {
  color: #e6a23c;
}

/* ---------- 图表卡片 ---------- */
.chart-row {
  margin-bottom: 20px;
}

.chart-card {
  border: none;
  border-radius: 10px;
  margin-bottom: 20px;
}
.chart-card :deep(.el-card__header) {
  border-bottom: 1px solid #f0f0f0;
  padding: 16px 22px;
}
.chart-card :deep(.el-card__body) {
  padding: 8px;
}

.chart-title {
  font-size: 15px;
  font-weight: 600;
  color: #303133;
}

.chart-box {
  width: 100%;
  height: 340px;
}

/* ---------- 底部表格 ---------- */
.table-card {
  border: none;
  border-radius: 10px;
}
.table-card :deep(.el-card__header) {
  border-bottom: 1px solid #f0f0f0;
  padding: 16px 22px;
}
.table-card :deep(.el-card__body) {
  padding: 0 4px 4px;
}

.amount-cell {
  font-weight: 600;
  font-variant-numeric: tabular-nums;
}
</style>
