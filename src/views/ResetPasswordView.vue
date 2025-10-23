<template>
  <div class="reset-password-container">
    <div class="reset-password-form">
      <h2>重置密码</h2>
      
      <div v-if="successMessage" class="success-message">
        {{ successMessage }}
      </div>
      
      <div v-if="errorMessage" class="error-message">
        {{ errorMessage }}
      </div>
      
      <form @submit.prevent="handleResetPassword" v-if="!resetSuccess">
        <div class="form-group">
          <label for="newPassword">新密码</label>
          <input
            type="password"
            id="newPassword"
            v-model="formData.newPassword"
            placeholder="请输入新密码"
            required
            minlength="8"
          />
        </div>
        
        <div class="form-group">
          <label for="confirmPassword">确认新密码</label>
          <input
            type="password"
            id="confirmPassword"
            v-model="formData.confirmPassword"
            placeholder="请再次输入新密码"
            required
            minlength="8"
          />
        </div>
        
        <button type="submit" class="reset-button" :disabled="isLoading">
          {{ isLoading ? '重置中...' : '重置密码' }}
        </button>
      </form>
      
      <div v-else class="success-container">
        <h3>密码重置成功！</h3>
        <p>您的密码已成功重置，请使用新密码登录。</p>
        <router-link to="/login" class="login-link">去登录</router-link>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ResetPasswordView',
  data() {
    return {
      formData: {
        newPassword: '',
        confirmPassword: ''
      },
      isLoading: false,
      errorMessage: '',
      successMessage: '',
      resetSuccess: false,
      token: ''
    }
  },
  created() {
    // 从URL获取token参数
    this.token = this.$route.query.token
    if (!this.token) {
      this.errorMessage = '无效的重置链接'
    }
  },
  methods: {
    async handleResetPassword() {
      // 表单验证
      if (this.formData.newPassword !== this.formData.confirmPassword) {
        this.errorMessage = '两次输入的密码不一致'
        return
      }
      
      this.isLoading = true
      this.errorMessage = ''
      
      try {
        const response = await this.$axios.post('/auth/reset-password', {
          token: this.token,
          newPassword: this.formData.newPassword,
          confirmPassword: this.formData.confirmPassword
        })
        
        this.successMessage = response.data.message
        this.resetSuccess = true
      } catch (error) {
        this.errorMessage = error.response?.data?.message || '重置密码失败，请重试'
      } finally {
        this.isLoading = false
      }
    }
  }
}
</script>

<style scoped>
.reset-password-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  padding: 20px;
  background-color: #f5f5f5;
}

.reset-password-form {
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

.reset-button {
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

.reset-button:hover:not(:disabled) {
  background-color: #0056b3;
}

.reset-button:disabled {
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