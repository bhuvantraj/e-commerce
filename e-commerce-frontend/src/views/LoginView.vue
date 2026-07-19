<template>
  <div class="page">
    <div class="card">

      <h2 class="title">E-Commerce Login</h2>

      <div v-if="error" class="error">
        {{ error }}
      </div>

      <div class="input-group">
        <label>Email</label>
        <input v-model="email" type="email">
      </div>

      <div class="input-group">
        <label>Password</label>
        <input v-model="password" type="password">
      </div>

      <button class="btn" @click="login">
        Login
      </button>

      <div class="link">
        Create a new account below <br><br>

        <router-link to="/signup">
          Sign Up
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

const email = ref('')
const password = ref('')
const error = ref('')

const login = async () => {

  try {

    const response = await api.post(
      '/api/auth/login',
      {
        email: email.value,
        password: password.value
      }
    )

    localStorage.setItem(
      'token',
      response.data.token
    )

    router.push('/products')

  } catch {

    error.value = 'Invalid credentials'
  }
}
</script>