<template>
  <div class="forgot-password-container">
    <div class="forgot-password-form">
      <h2>找回密码</h2>
      
      <div v-if="successMessage" class="success-message">
        {{ successMessage }}
      </div>
      
      <div v-if="errorMessage" class="error-message">
        {{ errorMessage }}
      </div>
      
      <form @submit.prevent="handleForgotPassword" v-if="!emailSent">
        <div class="form-group">
          <label for="email">电子邮箱</label>
          <input
            type="email"
            id="email"
            v-model="formData.email"
            placeholder="请输入您注册时使用的邮箱"
            required
          />
        </div>
        
        <button type="submit" class="submit-button" :disabled="isLoading">
          {{ isLoading ? '发送中...' : '发送重置链接' }}
        </button>
      </form>
      
      <div v-else class="success-container">
        <h3>邮件已发送！</h3>
        <p>我们已向您的邮箱发送了重置密码的链接，请查收邮件并按照提示操作。</p>
        <p class="note">如果没有收到邮件，请检查您的垃圾邮件文件夹，或者稍后再试。</p>
        <router-link to="/login" class="login-link">返回登录</router-link>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ForgotPasswordView',
  data() {
    return {
      formData: {
        email: ''
      },
      isLoading: false,
      errorMessage: '',
      successMessage: '',
      emailSent: false
    }
  },
  methods: {
    async handleForgotPassword() {
      this.isLoading = true
      this.errorMessage = ''
      
      try {
        const response = await this.$axios.post('/auth/forgot-password', {
          email: this.formData.email
        })
        
        this.successMessage = response.data.message || '重置链接已发送到您的邮箱'
        this.emailSent = true
      } catch (error) {
        this.errorMessage = error.response?.data?.message || '发送重置链接失败，请重试'
      } finally {
        this.isLoading = false
      }
    }
  }
}
</script>

<style scoped>
.forgot-password-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  padding: 20px;
  background-color: #f5f5f5;
}

.forgot-password-form {
  background: white;
  padding: 40px;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  width: 100%;
  max-width: 400px;
}

h2 {
  margin-bottom: 24px;
  color: #333;
  text-align: center;
}

h3 {
  color: #4CAF50;
  margin-bottom: 16px;
}

.form-group {
  margin-bottom: 20px;
}

label {
  display: block;
  margin-bottom: 8px;
  color: #555;
  font-weight: 500;
}

input {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
  box-sizing: border-box;
}

input:focus {
  outline: none;
  border-color: #007bff;
}

.submit-button {
  width: 100%;
  padding: 12px;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.submit-button:hover:not(:disabled) {
  background-color: #0056b3;
}

.submit-button:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}

.error-message {
  color: #dc3545;
  margin-bottom: 16px;
  padding: 10px;
  border: 1px solid #f8d7da;
  border-radius: 4px;
  background-color: #f8f5f5;
}

.success-message {
  color: #28a745;
  margin-bottom: 16px;
  padding: 10px;
  border: 1px solid #d4edda;
  border-radius: 4px;
  background-color: #f5f9f7;
}

.success-container {
  text-align: center;
  padding: 20px;
}

.note {
  color: #666;
  font-size: 14px;
  margin: 16px 0;
}

.login-link {
  display: inline-block;
  margin-top: 20px;
  color: #007bff;
  text-decoration: none;
  font-weight: 500;
}

.login-link:hover {
  text-decoration: underline;
}
</style>