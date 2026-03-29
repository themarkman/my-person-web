<template>
  <el-container class="app-container">
    <el-header class="header">
      <div class="header-content">
        <h1 class="title">📝 个人文档中心</h1>
        <el-button type="primary" @click="$router.push('/edit')">
          <el-icon><Edit /></el-icon> 新建文档
        </el-button>
      </div>
    </el-header>
    <el-main class="main">
      <router-view />
    </el-main>
    <el-footer class="footer">
      © 2024 个人文档网站 | 基于 Spring Boot + Vue 3 构建
    </el-footer>
  </el-container>
</template>

<script setup>
import { Edit } from '@element-plus/icons-vue'
</script>

<style scoped>
.app-container {
  min-height: 100vh;
}
.header {
  background-color: #409eff;
  color: white;
  padding: 0 20px;
}
.header-content {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
}
.title {
  margin: 0;
  font-size: 24px;
}
.main {
  max-width: 1200px;
  width: 100%;
  margin: 20px auto;
  padding: 0 20px;
}
.footer {
  text-align: center;
  color: #909399;
  padding: 20px 0;
  border-top: 1px solid #ebeef5;
}
</style>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
}
</style>
