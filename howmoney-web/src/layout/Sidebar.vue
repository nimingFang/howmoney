<script setup>
import { useRoute } from 'vue-router'
import { Monitor, List, Calendar, Setting, Plus } from '@element-plus/icons-vue'

const route = useRoute()
</script>

<template>
  <el-menu
    :default-active="route.path"
    router
    class="sidebar-menu"
    background-color="#1f2d3d"
    text-color="#bfcbd9"
    active-text-color="#409eff"
  >
    <div class="sidebar-logo">🐑 数字牧羊人</div>

    <el-menu-item index="/dashboard">
      <el-icon><Monitor /></el-icon>
      <span>费用看板</span>
    </el-menu-item>

    <el-menu-item index="/subscriptions">
      <el-icon><List /></el-icon>
      <span>订阅管理</span>
    </el-menu-item>

    <el-menu-item index="/subscription/form">
      <el-icon><Plus /></el-icon>
      <span>添加订阅</span>
    </el-menu-item>

    <el-menu-item index="/calendar">
      <el-icon><Calendar /></el-icon>
      <span>扣费日历</span>
    </el-menu-item>

    <el-menu-item index="/settings">
      <el-icon><Setting /></el-icon>
      <span>分类设置</span>
    </el-menu-item>
  </el-menu>
</template>

<style scoped>
.sidebar-menu { height: 100%; }
.sidebar-logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  color: #fff;
  font-size: 16px;
  font-weight: 600;
  border-bottom: 1px solid rgba(255,255,255,0.1);
}
</style>
