<script setup lang="ts">
import { reactive, ref } from 'vue'
import axios from 'axios'

const loading = ref(false)

const form = reactive({
  username: 'admin',
  password: '123456'
})

const message = ref('')

async function handleLogin() {
  loading.value = true
  message.value = ''

  try {
    const res = await axios.post('/api/auth/login', form)
    localStorage.setItem('token', res.data.data.token)
    message.value = '登录成功，token 已保存：' + res.data.data.token
  } catch (error) {
    message.value = '登录失败'
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="login-page">
    <div class="login-card">
      <h1>InsightForge AI</h1>
      <p>研发知识中台与智能工具链平台</p>

      <input v-model="form.username" placeholder="用户名" />
      <input v-model="form.password" placeholder="密码" type="password" />

      <button :disabled="loading" @click="handleLogin">
        {{ loading ? '登录中...' : '登录' }}
      </button>

      <div class="message">{{ message }}</div>
    </div>
  </div>
</template>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f3f6fb;
}

.login-card {
  width: 360px;
  padding: 32px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 12px 40px rgba(15, 23, 42, 0.12);
}

.login-card h1 {
  margin: 0 0 8px;
}

.login-card p {
  margin: 0 0 24px;
  color: #64748b;
}

.login-card input {
  box-sizing: border-box;
  width: 100%;
  height: 42px;
  margin-bottom: 14px;
  padding: 0 12px;
  border: 1px solid #d8dee9;
  border-radius: 6px;
}

.login-card button {
  width: 100%;
  height: 42px;
  border: none;
  border-radius: 6px;
  color: white;
  background: #2563eb;
  cursor: pointer;
}

.login-card button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.message {
  margin-top: 16px;
  color: #334155;
  font-size: 14px;
}
</style>