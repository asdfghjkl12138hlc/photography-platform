<template>
  <div class="register-container">
    <div class="register-form">
      <h2>用户注册</h2>
      
      <div v-if="successMessage" class="success-message">
        {{ successMessage }}
      </div>
      
      <div v-if="errorMessage" class="error-message">
        {{ errorMessage }}
      </div>
      
      <form @submit.prevent="handleRegister" v-if="!registrationComplete">
        <div class="form-group">
          <label for="username">用户名</label>
          <input
            type="text"
            id="username"
            v-model="formData.username"
            placeholder="请设置用户名"
            required
            maxlength="30"
            @keypress="handleKeyPress"
          />
        </div>
        
        <div class="form-group">
          <label for="email">邮箱</label>
          <input
            type="email"
            id="email"
            v-model="formData.email"
            placeholder="请输入邮箱"
            required
            @keypress="handleKeyPress"
          />
        </div>
        
        <div class="form-group">
          <label for="password">密码</label>
          <div class="password-input-container">
            <input
              :type="showPassword ? 'text' : 'password'"
              id="password"
              v-model="formData.password"
              placeholder="请设置密码（至少8位）"
              required
              minlength="8"
              @keypress="handleKeyPress"
            />
            <button 
              type="button" 
              class="toggle-password-btn"
              @click="togglePasswordVisibility"
              :title="showPassword ? '隐藏密码' : '显示密码'"
            >
              {{ showPassword ? '👁️‍🗨️' : '👁️' }}
            </button>
          </div>
        </div>
        
        <div class="form-group">
          <label for="bio">个人简介（可选）</label>
          <textarea
            id="bio"
            v-model="formData.bio"
            placeholder="介绍一下自己吧"
            rows="3"
            maxlength="200"
          ></textarea>
        </div>
        
        <div class="form-group">
          <label for="location">所在地（可选）</label>
          <input
            type="text"
            id="location"
            v-model="formData.location"
            placeholder="如：北京"
            maxlength="50"
          />
        </div>
        
        <div class="form-group">
          <label for="website">个人网站（可选）</label>
          <input
            type="url"
            id="website"
            v-model="formData.website"
            placeholder="如：https://example.com"
          />
        </div>
        
        <button type="submit" class="register-button" :disabled="isLoading">
          {{ isLoading ? '注册中...' : '注册' }}
        </button>
      </form>
      
      <div v-else class="success-container">
        <h3>注册成功！</h3>
        <p>请检查您的邮箱，点击验证链接以激活账号。</p>
        <router-link to="/login" class="login-link">去登录</router-link>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'RegisterView',
  data() {
    return {
      formData: {
        username: '',
        email: '',
        password: '',
        bio: '',
        location: '',
        website: ''
      },
      isLoading: false,
      errorMessage: '',
      successMessage: '',
      registrationComplete: false,
      showPassword: false
    }
  },
  methods: {
    // 处理键盘事件
    handleKeyPress(event) {
      // 回车键提交表单
      if (event.key === 'Enter') {
        this.handleRegister()
      }
    },
    
    // 切换密码可见性
    togglePasswordVisibility() {
      this.showPassword = !this.showPassword
    },
    
    async handleRegister() {
      this.isLoading = true
      this.errorMessage = ''
      
      try {
        const response = await fetch('/api/auth/register', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify(this.formData)
        })
        
        const data = await response.json()
        
        if (!response.ok || !data.success) {
          throw new Error(data.error || '注册失败')
        }
        
        this.successMessage = data.data?.message || data.message || '注册成功，请检查邮箱进行验证'
        this.registrationComplete = true
      } catch (error) {
        this.errorMessage = error.message
      } finally {
        this.isLoading = false
      }
    }
  }
}
</script>

<style scoped>
.register-container {
  display: flex;
  justify-content: center;
  align-items: flex-start;
  min-height: calc(100vh - 200px);
  padding: 40px 20px;
  background-color: #f5f5f5;
  width: 100%;
}

.register-form {
  background: white;
  padding: 40px;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  width: 100%;
  max-width: 500px;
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

input[type="text"],
input[type="email"],
input[type="password"],
input[type="url"],
textarea {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
  box-sizing: border-box;
  font-family: inherit;
}

input[type="text"]:focus,
input[type="email"]:focus,
input[type="password"]:focus,
input[type="url"]:focus,
textarea:focus {
  outline: none;
  border-color: #007bff;
}

.password-input-container {
  position: relative;
  display: flex;
  align-items: center;
}

.toggle-password-btn {
  position: absolute;
  right: 10px;
  background: none;
  border: none;
  cursor: pointer;
  font-size: 18px;
  color: #666;
  padding: 5px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.toggle-password-btn:hover {
  color: #333;
}

textarea {
  resize: vertical;
  min-height: 80px;
}

.register-button {
  width: 100%;
  padding: 12px;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s;
  margin-top: 10px;
}

.register-button:hover:not(:disabled) {
  background-color: #0056b3;
}

.register-button:disabled {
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