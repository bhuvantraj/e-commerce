<template>

  <div class="dashboard">

    <div class="dashboard-card">

      <div class="header">
        <h2>My Products</h2>

        <button
          class="logout-btn"
          @click="logout">

          Logout
        </button>
      </div>

      <div class="form-row">

        <input
          v-model="name"
          placeholder="Product Name">

        <input
          v-model="category"
          placeholder="Category">

        <input
          v-model="price"
          placeholder="Price"
          type="number">

      </div>

      <button
        class="btn"
        @click="saveProduct">

        {{ editMode ? 'Update Product' : 'Add Product' }}
      </button>

      <br><br>

      <table class="table">

        <thead>
          <tr>
            <th>Name</th>
            <th>Category</th>
            <th>Price</th>
            <th>Actions</th>
          </tr>
        </thead>

        <tbody>

          <tr
            v-for="product in products"
            :key="product.id">

            <td>{{ product.name }}</td>
            <td>{{ product.category }}</td>
            <td>{{ product.price }}</td>

            <td>

              <button
                class="edit-btn"
                @click="editProduct(product)">

                Edit
              </button>

              <button
                class="delete-btn"
                @click="deleteProduct(product.id)">

                Delete
              </button>

            </td>

          </tr>

        </tbody>

      </table>

    </div>

  </div>

</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../api/axios'
import { useRouter } from 'vue-router'

const router = useRouter()

const products = ref([])

const name = ref('')
const category = ref('')
const price = ref('')

const editMode = ref(false)
const editId = ref(null)

const loadProducts = async () => {

  const response = await api.get('/api/products')

  products.value = response.data
}

const resetForm = () => {

  name.value = ''
  category.value = ''
  price.value = ''

  editMode.value = false
  editId.value = null
}

const saveProduct = async () => {

  const payload = {
    name: name.value,
    category: category.value,
    price: Number(price.value)
  }

  if (editMode.value) {

    await api.put(
      `/api/products/${editId.value}`,
      payload
    )

  } else {

    await api.post(
      '/api/products',
      payload
    )
  }

  resetForm()
  loadProducts()
}

const editProduct = (product) => {

  editMode.value = true

  editId.value = product.id

  name.value = product.name
  category.value = product.category
  price.value = product.price
}

const deleteProduct = async (id) => {

  await api.delete(
    `/api/products/${id}`
  )

  loadProducts()
}

const logout = () => {

  localStorage.removeItem('token')

  router.push('/')
}

onMounted(() => {

  loadProducts()
})
</script>