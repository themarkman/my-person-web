<template>
  <div class="editor-container">
    <el-row :gutter="20">
      <el-col span="12">
        <el-input
          v-model="content"
          type="textarea"
          :rows="30"
          placeholder="开始编写 Markdown 内容..."
          @input="handleChange"
        />
      </el-col>
      <el-col span="12">
        <div class="preview-area markdown-body" v-html="renderMarkdown(content)"></div>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
import { marked } from 'marked'

const props = defineProps({
  modelValue: {
    type: String,
    default: ''
  }
})

const emit = defineEmits(['update:modelValue'])

const content = ref(props.modelValue)

watch(() => props.modelValue, (val) => {
  content.value = val
})

const handleChange = () => {
  emit('update:modelValue', content.value)
}

const renderMarkdown = (text) => {
  return marked.parse(text || '')
}
</script>

<style scoped>
.editor-container {
  width: 100%;
}
.preview-area {
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  padding: 20px;
  min-height: 600px;
  background-color: #fafafa;
  line-height: 1.8;
}
.preview-area :deep(h1) {
  font-size: 24px;
  margin: 24px 0 16px;
  padding-bottom: 8px;
  border-bottom: 1px solid #e5e7eb;
}
.preview-area :deep(h2) {
  font-size: 20px;
  margin: 20px 0 12px;
}
.preview-area :deep(h3) {
  font-size: 18px;
  margin: 16px 0 10px;
}
.preview-area :deep(p) {
  margin: 12px 0;
}
.preview-area :deep(ul), .preview-area :deep(ol) {
  padding-left: 24px;
  margin: 12px 0;
}
.preview-area :deep(li) {
  margin: 6px 0;
}
.preview-area :deep(code) {
  background-color: #f3f4f6;
  padding: 2px 6px;
  border-radius: 4px;
  font-family: 'Consolas', 'Monaco', monospace;
}
.preview-area :deep(pre) {
  background-color: #f3f4f6;
  padding: 16px;
  border-radius: 8px;
  overflow-x: auto;
  margin: 16px 0;
}
.preview-area :deep(pre code) {
  padding: 0;
  background: none;
}
.preview-area :deep(a) {
  color: #409eff;
  text-decoration: none;
}
.preview-area :deep(a:hover) {
  text-decoration: underline;
}
.preview-area :deep(blockquote) {
  border-left: 4px solid #409eff;
  padding-left: 16px;
  margin: 16px 0;
  color: #606266;
  background-color: #ecf5ff;
  padding: 12px 16px;
  border-radius: 4px;
}
</style>
