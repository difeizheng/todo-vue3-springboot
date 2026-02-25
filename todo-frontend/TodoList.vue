<template>
  <div class="todo-card">
    <h2 class="title">📝 Todo List</h2>

    <!-- 添加待办 -->
    <div class="add-row">
      <input
        v-model="newTodo"
        class="todo-input"
        type="text"
        placeholder="输入待办事项，按回车或点添加"
        @keyup.enter="addTodo"
      />
      <button class="add-btn" @click="addTodo" :disabled="loading">
        {{ loading ? '添加中...' : '添加' }}
      </button>
    </div>

    <!-- 状态栏 -->
    <div class="status-bar">
      <p class="remain">剩余待办：{{ remainingCount }}</p>
      <p class="total">总计：{{ todos.length }}</p>
    </div>

    <!-- 待办列表 -->
    <ul class="todo-list" v-if="todos.length">
      <li
        v-for="todo in todos"
        :key="todo.id"
        class="todo-item"
        :class="{ done: todo.completed, 'is-loading': todo.loading }"
      >
        <input
          type="checkbox"
          :checked="todo.completed"
          @change="toggleTodo(todo)"
          :disabled="todo.loading"
        />

        <!-- 显示文本 -->
        <span
          v-if="editingId !== todo.id"
          class="todo-text"
          @dblclick="startEdit(todo)"
        >
          {{ todo.text }}
        </span>

        <!-- 编辑输入框 -->
        <input
          v-else
          v-model="editingText"
          class="edit-input"
          type="text"
          @keyup.enter="saveEdit(todo)"
          @keyup.esc="cancelEdit"
          @blur="saveEdit(todo)"
          ref="editInput"
        />

        <button 
          class="delete-btn" 
          @click="removeTodo(todo)"
          :disabled="todo.loading"
        >
          {{ todo.loading ? '...' : '删除' }}
        </button>
      </li>
    </ul>

    <!-- 空状态 -->
    <p v-else class="empty">
      <span v-if="loading">加载中...</span>
      <span v-else>暂无待办，开始添加吧～</span>
    </p>

    <!-- 错误提示 -->
    <div v-if="error" class="error-message">
      ⚠️ {{ error }}
      <button @click="loadTodos">重试</button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch, nextTick, onMounted } from 'vue'

// API 基础地址
const API_BASE = 'http://localhost:8080/api/todos'

// 状态
const newTodo = ref('')
const todos = ref([])
const loading = ref(false)
const error = ref('')

// 编辑状态
const editingId = ref(null)
const editingText = ref('')
const editInput = ref(null)

/**
 * 加载所有待办
 */
async function loadTodos() {
  loading.value = true
  error.value = ''
  
  try {
    const response = await fetch(API_BASE)
    if (!response.ok) throw new Error('加载失败')
    const data = await response.json()
    todos.value = data.map(todo => ({ ...todo, loading: false }))
  } catch (err) {
    error.value = '加载待办失败，请检查后端服务是否启动'
    console.error('加载失败:', err)
  } finally {
    loading.value = false
  }
}

/**
 * 添加待办
 */
async function addTodo() {
  const text = newTodo.value.trim()
  if (!text) return

  loading.value = true
  
  try {
    const response = await fetch(API_BASE, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        text: text,
        completed: false
      })
    })
    
    if (!response.ok) throw new Error('添加失败')
    const data = await response.json()
    todos.value.unshift({ ...data, loading: false })
    newTodo.value = ''
  } catch (err) {
    error.value = '添加待办失败'
    console.error('添加失败:', err)
  } finally {
    loading.value = false
  }
}

/**
 * 切换完成状态
 */
async function toggleTodo(todo) {
  if (todo.loading) return
  
  todo.loading = true
  const originalCompleted = todo.completed
  
  try {
    const response = await fetch(`${API_BASE}/${todo.id}`, {
      method: 'PUT',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        text: todo.text,
        completed: !todo.completed
      })
    })
    
    if (!response.ok) throw new Error('更新失败')
    todo.completed = !todo.completed
  } catch (err) {
    todo.completed = originalCompleted // 恢复原状态
    error.value = '更新状态失败'
    console.error('更新失败:', err)
  } finally {
    todo.loading = false
  }
}

/**
 * 删除待办
 */
async function removeTodo(todo) {
  if (todo.loading) return
  
  todo.loading = true
  
  try {
    const response = await fetch(`${API_BASE}/${todo.id}`, {
      method: 'DELETE'
    })
    
    if (!response.ok) throw new Error('删除失败')
    todos.value = todos.value.filter(t => t.id !== todo.id)
  } catch (err) {
    todo.loading = false
    error.value = '删除待办失败'
    console.error('删除失败:', err)
  }
}

/**
 * 开始编辑
 */
function startEdit(todo) {
  editingId.value = todo.id
  editingText.value = todo.text

  nextTick(() => {
    editInput.value?.focus()
    editInput.value?.select()
  })
}

/**
 * 保存编辑
 */
async function saveEdit(todo) {
  const text = editingText.value.trim()
  if (!text) {
    cancelEdit()
    return
  }

  todo.loading = true
  const originalText = todo.text
  
  try {
    const response = await fetch(`${API_BASE}/${todo.id}`, {
      method: 'PUT',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        text: text,
        completed: todo.completed
      })
    })
    
    if (!response.ok) throw new Error('更新失败')
    todo.text = text
    cancelEdit()
  } catch (err) {
    todo.text = originalText // 恢复原文本
    error.value = '更新内容失败'
    console.error('更新失败:', err)
  } finally {
    todo.loading = false
  }
}

/**
 * 取消编辑
 */
function cancelEdit() {
  editingId.value = null
  editingText.value = ''
}

/**
 * 计算剩余待办数量
 */
const remainingCount = computed(() => {
  return todos.value.filter(t => !t.completed).length
})

// 组件挂载时加载数据
onMounted(() => {
  loadTodos()
})
</script>

<style scoped>
.todo-card {
  width: min(720px, 92vw);
  margin: 40px auto;
  padding: 24px;
  border-radius: 14px;
  background: #ffffff;
  box-shadow: 0 8px 24px rgba(31, 41, 55, 0.08);
  color: #1f2937;
  font-family: "Segoe UI", "PingFang SC", "Microsoft YaHei", sans-serif;
}

.title {
  margin: 0 0 16px;
  font-size: 24px;
}

.add-row {
  display: flex;
  gap: 10px;
  margin-bottom: 12px;
}

.todo-input,
.edit-input {
  flex: 1;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  padding: 10px 12px;
  font-size: 14px;
  outline: none;
  transition: border-color 0.2s, box-shadow 0.2s;
}

.todo-input:focus,
.edit-input:focus {
  border-color: #2563eb;
  box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.12);
}

.todo-input:disabled,
.edit-input:disabled {
  background: #f3f4f6;
  cursor: not-allowed;
}

.add-btn,
.delete-btn {
  border: 0;
  border-radius: 10px;
  padding: 8px 16px;
  color: #fff;
  cursor: pointer;
  transition: transform 0.05s ease, opacity 0.2s;
  font-size: 14px;
  white-space: nowrap;
  min-width: 60px;
}

.add-btn {
  background: #2563eb;
}

.delete-btn {
  background: #ef4444;
}

.add-btn:disabled,
.delete-btn:disabled {
  background: #9ca3af;
  cursor: not-allowed;
  transform: none;
}

.add-btn:active:not(:disabled),
.delete-btn:active:not(:disabled) {
  transform: translateY(1px);
}

.add-btn:hover:not(:disabled),
.delete-btn:hover:not(:disabled) {
  opacity: 0.92;
}

.status-bar {
  display: flex;
  justify-content: space-between;
  margin-bottom: 12px;
}

.remain,
.total {
  margin: 0;
  color: #6b7280;
  font-size: 14px;
}

.todo-list {
  list-style: none;
  margin: 0;
  padding: 0;
}

.todo-item {
  display: grid;
  grid-template-columns: auto 1fr auto;
  align-items: center;
  gap: 10px;
  padding: 10px 0;
  border-bottom: 1px solid #e5e7eb;
  transition: opacity 0.2s;
}

.todo-item:last-child {
  border-bottom: none;
}

.todo-item.is-loading {
  opacity: 0.6;
  pointer-events: none;
}

.todo-item input[type="checkbox"] {
  width: 18px;
  height: 18px;
  cursor: pointer;
  accent-color: #2563eb;
}

.todo-item:disabled input[type="checkbox"] {
  cursor: not-allowed;
}

.todo-text {
  padding: 6px 0;
  user-select: none;
  cursor: text;
  word-break: break-word;
}

.done .todo-text {
  color: #6b7280;
  text-decoration: line-through;
}

.empty {
  margin: 8px 0 0;
  color: #6b7280;
  text-align: center;
  padding: 20px 0;
}

.error-message {
  margin-top: 16px;
  padding: 12px;
  background: #fef2f2;
  border: 1px solid #fecaca;
  border-radius: 8px;
  color: #dc2626;
  font-size: 14px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.error-message button {
  background: #dc2626;
  color: white;
  border: none;
  padding: 6px 12px;
  border-radius: 6px;
  cursor: pointer;
  font-size: 13px;
}

.error-message button:hover {
  opacity: 0.9;
}

/* 响应式 */
@media (max-width: 600px) {
  .todo-item {
    grid-template-columns: auto 1fr;
  }
  
  .delete-btn {
    grid-column: 2;
    justify-self: start;
    margin-top: 5px;
  }
}
</style>
