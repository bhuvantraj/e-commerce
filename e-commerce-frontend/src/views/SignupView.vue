<template>
  <div class="page">
    <div class="card">

      <h2 class="title">Create Account</h2>

      <div v-if="message" class="message">
        {{ message }}
      </div>

      <div v-if="error" class="error">
        {{ error }}
      </div>

      <div class="input-group">
        <label>Username</label>
        <input v-model="username" type="text">
      </div>

      <div class="input-group">
        <label>Email</label>
        <input v-model="email" type="email">
      </div>

      <div class="input-group">
        <label>Password</label>
        <input v-model="password" type="password">
      </div>

      <button class="btn" @click="register">
        Register
      </button>

      <div class="link">
        <router-link to="/">
          Back to Login
        </router-link>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../api/axios'

const router = useRouter()

const username = ref('')
const email = ref('')
const password = ref('')

const message = ref('')
const error = ref('')

const register = async () => {

  try {

    await api.post('/api/auth/signup', {
      username: username.value,
      email: email.value,
      password: password.value
    })

    message.value = 'Registration successful'

    setTimeout(() => {
      router.push('/')
    }, 1500)

  } catch {

    error.value = 'Registration failed'
  }
}
</script>