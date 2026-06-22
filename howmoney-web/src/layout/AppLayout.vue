<script setup>
import Sidebar from './Sidebar.vue'
</script>

<template>
  <el-container class="app-container">
    <el-aside width="220px">
      <Sidebar />
    </el-aside>
    <el-container>
      <el-header class="app-header">
        <span class="app-title">数字牧羊人</span>
        <span class="app-subtitle">个人订阅与API开销记账本</span>
      </el-header>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<style scoped>
.app-container { height: 100vh; }
.app-header {
  display: flex;
  align-items: center;
  gap: 12px;
  border-bottom: 1px solid #ebeef5;
  background: #fff;
}
.app-title { font-size: 18px; font-weight: 700; color: #303133; }
.app-subtitle { font-size: 13px; color: #909399; }
</style>
