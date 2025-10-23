<template>
  <div class="app">
    <header class="header">
      <div class="container">
        <nav class="navbar">
          <div class="logo">
            <router-link to="/" class="logo-link"><h1>摄影视界</h1></router-link>
          </div>
          <ul class="nav-links">
            <li><router-link to="/">首页</router-link></li>
            <li><router-link to="/">作品展示</router-link></li>
            <li><router-link to="/">摄影技巧</router-link></li>
            <li><router-link to="/">器材推荐</router-link></li>
            <li><router-link to="/">社区论坛</router-link></li>
          </ul>
          <!-- 用户操作区域 - 使用相同的容器确保位置一致 -->
          <div class="user-controls">
            <!-- 未登录状态 -->
            <div class="user-actions" v-if="!isLoggedIn">
              <router-link to="/login" class="login-btn">登录</router-link>
              <router-link to="/register" class="register-btn">注册</router-link>
            </div>
            <!-- 已登录状态 -->
            <div class="user-profile" v-else>
              <div class="user-info">
                <span class="username">{{ user.username || (user.email ? user.email.split('@')[0] : '用户') }}</span>
                <div class="user-dropdown">
                  <button class="dropdown-toggle" @click.stop="showDropdown = !showDropdown">
                    ▼
                  </button>
                  <div class="dropdown-menu" v-if="showDropdown">
                    <button class="dropdown-item" @click="logout">退出登录</button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </nav>
      </div>
    </header>

    <main class="main-content">
      <router-view v-slot="{ Component }">
        <transition name="fade" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </main>

    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <div class="footer-logo">
            <h2>摄影视界</h2>
            <p>摄影爱好者的一站式平台</p>
          </div>
          <div class="footer-links">
            <h3>快速链接</h3>
            <ul>
              <li><router-link to="/">首页</router-link></li>
              <li><router-link to="/">作品展示</router-link></li>
              <li><router-link to="/">摄影技巧</router-link></li>
              <li><router-link to="/">器材推荐</router-link></li>
              <li><router-link to="/">社区论坛</router-link></li>
            </ul>
          </div>
          <div class="footer-contact">
            <h3>联系我们</h3>
            <p>邮箱: <a href="mailto:contact@example.com">contact@example.com</a></p>
            <p>微信: photography_platform</p>
            <div class="social-links">
              <a href="#" class="social-link" @click.prevent>📷</a>
              <a href="#" class="social-link" @click.prevent>📱</a>
              <a href="#" class="social-link" @click.prevent>💻</a>
            </div>
          </div>
        </div>
        <div class="footer-bottom">
          <p>&copy; 2024 摄影视界 版权所有</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
export default {
  name: 'App',
  data() {
    return {
      isLoggedIn: false,
      user: null,
      showDropdown: false
    }
  },
  created() {
    // 检查用户是否已登录
    this.checkLoginStatus()
    // 监听路由变化，检查登录状态
    this.$router.beforeEach((to, from, next) => {
      this.checkLoginStatus()
      next()
    })
    // 点击外部关闭下拉菜单
    document.addEventListener('click', this.handleClickOutside)
  },
  beforeUnmount() {
    document.removeEventListener('click', this.handleClickOutside)
  },
  methods: {
    checkLoginStatus() {
      const token = localStorage.getItem('token')
      const userData = localStorage.getItem('user')
      
      if (token && userData) {
        this.isLoggedIn = true
        this.user = JSON.parse(userData)
      } else {
        this.isLoggedIn = false
        this.user = null
      }
    },
    logout() {
      // 清除本地存储的用户信息
      localStorage.removeItem('token')
      localStorage.removeItem('user')
      // 更新状态
      this.isLoggedIn = false
      this.user = null
      this.showDropdown = false
      // 跳转到首页
      this.$router.push('/')
    },
    handleClickOutside(event) {
      const userProfile = this.$el.querySelector('.user-profile')
      if (userProfile && !userProfile.contains(event.target)) {
        this.showDropdown = false
      }
    }
  }
}
</script>

<style>
/* 全局样式重置 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;
  color: #333;
  line-height: 1.6;
}

/* 容器样式 */
.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

/* 头部样式 */
.header {
  background-color: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 0;
}

.logo-link {
  text-decoration: none;
  color: inherit;
}

.logo h1 {
  font-size: 2rem;
  color: #2c3e50;
}

.nav-links {
  display: flex;
  list-style: none;
  gap: 30px;
}

.nav-links a,
.nav-links router-link {
  text-decoration: none;
  color: #333;
  font-size: 1rem;
  transition: color 0.3s;
}

.nav-links a:hover,
.nav-links router-link:hover {
  color: #3498db;
}

.user-controls {
  /* 确保未登录和已登录状态使用相同的布局空间 */
  display: flex;
  align-items: center;
}

.user-actions {
  display: flex;
  gap: 15px;
}

.login-btn,
.register-btn {
  padding: 10px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
  transition: all 0.3s;
  text-decoration: none;
}

.login-btn {
  background-color: transparent;
  color: #3498db;
  border: 1px solid #3498db;
}

.login-btn:hover {
  background-color: #3498db;
  color: #fff;
}

.register-btn {
  background-color: #3498db;
  color: #fff;
}

.register-btn:hover {
  background-color: #2980b9;
}

/* 主内容区域 */
.main-content {
  min-height: calc(100vh - 200px);
}

/* 过渡动画 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

/* 底部样式 */
.footer {
  background-color: #2c3e50;
  color: #fff;
  padding: 40px 0;
  margin-top: 40px;
}

.footer-content {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 40px;
}

.footer-logo h2 {
  font-size: 1.8rem;
  margin-bottom: 10px;
}

.footer-links h3,
.footer-contact h3 {
  font-size: 1.2rem;
  margin-bottom: 20px;
  color: #ecf0f1;
}

.footer-links ul {
  list-style: none;
}

.footer-links li {
  margin-bottom: 10px;
}

.footer-links a,
.footer-links router-link {
  color: #bdc3c7;
  text-decoration: none;
  transition: color 0.3s;
}

.footer-links a:hover,
.footer-links router-link:hover {
  color: #fff;
}

.social-links {
  display: flex;
  gap: 15px;
  margin-top: 20px;
}

.social-link {
  color: #ecf0f1;
  font-size: 1.5rem;
  text-decoration: none;
  transition: color 0.3s;
}

.social-link:hover {
  color: #3498db;
}

.footer-bottom {
  text-align: center;
  margin-top: 40px;
  padding-top: 20px;
  border-top: 1px solid #34495e;
  color: #95a5a6;
}

/* 用户资料样式 - 优化布局和样式 */
.user-profile {
  position: relative;
  display: flex;
  align-items: center;
  padding: 8px 15px;
  background-color: #f8f9fa;
  border-radius: 4px;
  transition: all 0.3s ease;
}

.user-profile:hover {
  background-color: #e9ecef;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
}

.username {
  font-size: 1rem;
  font-weight: 500;
  color: #2c3e50;
  white-space: nowrap;
  max-width: 150px;
  overflow: hidden;
  text-overflow: ellipsis;
}

.user-dropdown {
  position: relative;
}

.dropdown-toggle {
  background: none;
  border: none;
  cursor: pointer;
  font-size: 0.8rem;
  color: #666;
  padding: 4px;
  transition: color 0.3s;
  display: flex;
  align-items: center;
  justify-content: center;
  width: 24px;
  height: 24px;
  border-radius: 50%;
}

.dropdown-toggle:hover {
  color: #333;
  background-color: rgba(0, 0, 0, 0.05);
}

.dropdown-menu {
  position: absolute;
  top: 100%;
  right: 0;
  background: white;
  border-radius: 4px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  padding: 8px 0;
  margin-top: 6px;
  min-width: 120px;
  z-index: 1000;
  animation: dropdownFadeIn 0.2s ease-out;
}

@keyframes dropdownFadeIn {
  from {
    opacity: 0;
    transform: translateY(-5px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.dropdown-item {
  display: block;
  width: 100%;
  padding: 10px 16px;
  background: none;
  border: none;
  text-align: left;
  cursor: pointer;
  font-size: 0.9rem;
  color: #333;
  transition: all 0.2s ease;
}

.dropdown-item:hover {
  background-color: #f5f5f5;
  color: #3498db;
  padding-left: 20px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .navbar {
    flex-direction: column;
    gap: 20px;
  }
  
  .nav-links {
    flex-wrap: wrap;
    justify-content: center;
    gap: 15px;
  }
  
  .footer-content {
    grid-template-columns: 1fr;
    text-align: center;
  }
  
  .social-links {
    justify-content: center;
  }
  
  .user-controls {
    margin-top: 10px;
  }
}

.gallery-info h3 {
  font-size: 1.2rem;
  margin-bottom: 5px;
}

.gallery-info p {
  color: #666;
  font-size: 0.9rem;
  margin-bottom: 10px;
}

.gallery-stats {
  display: flex;
  gap: 15px;
  font-size: 0.8rem;
  color: #999;
}

/* 摄影技巧样式 */
.tips-section {
  padding: 80px 0;
}

.tips-container {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
}

.tip-card {
  background-color: #fff;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s;
}

.tip-card:hover {
  transform: translateY(-5px);
}

.tip-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.tip-content {
  padding: 20px;
}

.tip-content h3 {
  font-size: 1.3rem;
  margin-bottom: 10px;
  color: #2c3e50;
}

.tip-content p {
  color: #666;
  margin-bottom: 15px;
}

.read-more {
  color: #3498db;
  text-decoration: none;
  font-weight: 500;
  transition: color 0.3s;
}

.read-more:hover {
  color: #2980b9;
}

/* 器材推荐样式 */
.equipment-section {
  padding: 80px 0;
  background-color: #f9f9f9;
}

.equipment-container {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
}

.equipment-card {
  background-color: #fff;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  padding: 30px;
  text-align: center;
  transition: transform 0.3s;
}

.equipment-card:hover {
  transform: translateY(-5px);
}

.eq-image {
  width: 200px;
  height: 200px;
  object-fit: cover;
  margin-bottom: 20px;
}

.eq-info h3 {
  font-size: 1.3rem;
  margin-bottom: 5px;
  color: #2c3e50;
}

.eq-type {
  color: #666;
  margin-bottom: 10px;
}

.eq-price {
  font-size: 1.5rem;
  color: #e74c3c;
  font-weight: bold;
  margin-bottom: 20px;
}

.btn-primary,
.btn-secondary {
  padding: 12px 30px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
  transition: all 0.3s;
}

.btn-primary {
  background-color: #3498db;
  color: #fff;
}

.btn-primary:hover {
  background-color: #2980b9;
}

.btn-secondary {
  background-color: #2ecc71;
  color: #fff;
}

.btn-secondary:hover {
  background-color: #27ae60;
}

/* 社区动态样式 */
.community-section {
  padding: 80px 0;
}

.posts-container {
  display: flex;
  flex-direction: column;
  gap: 20px;
  margin-bottom: 30px;
}

.post-card {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.post-header {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 15px;
}

.avatar {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  object-fit: cover;
}

.user-info h4 {
  font-size: 1rem;
  color: #2c3e50;
}

.post-time {
  font-size: 0.8rem;
  color: #999;
}

.post-content p {
  margin-bottom: 15px;
  line-height: 1.6;
}

.post-image {
  width: 100%;
  max-height: 400px;
  object-fit: cover;
  border-radius: 4px;
}

.post-actions {
  display: flex;
  gap: 30px;
  margin-top: 15px;
}

.action-btn {
  background: none;
  border: none;
  cursor: pointer;
  font-size: 0.9rem;
  color: #666;
  transition: color 0.3s;
}

.action-btn:hover {
  color: #3498db;
}

.btn-load-more {
  display: block;
  margin: 0 auto;
  padding: 12px 40px;
  background-color: #ecf0f1;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
  color: #2c3e50;
  transition: all 0.3s;
}

.btn-load-more:hover {
  background-color: #bdc3c7;
}

/* 页脚样式 */
.footer {
  background-color: #2c3e50;
  color: #fff;
  padding: 60px 0 30px;
}

.footer-content {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 40px;
  margin-bottom: 40px;
}

.footer-logo h2 {
  font-size: 1.8rem;
  margin-bottom: 10px;
}

.footer-logo p {
  color: #bdc3c7;
}

.footer-links h3,
.footer-contact h3 {
  font-size: 1.2rem;
  margin-bottom: 20px;
  color: #ecf0f1;
}

.footer-links ul {
  list-style: none;
}

.footer-links li {
  margin-bottom: 10px;
}

.footer-links a {
  color: #bdc3c7;
  text-decoration: none;
  transition: color 0.3s;
}

.footer-links a:hover {
  color: #3498db;
}

.footer-contact p {
  margin-bottom: 10px;
  color: #bdc3c7;
}

.social-links {
  display: flex;
  gap: 15px;
  margin-top: 20px;
}

.social-link {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 40px;
  height: 40px;
  background-color: #34495e;
  border-radius: 50%;
  color: #fff;
  font-size: 1.2rem;
  text-decoration: none;
  transition: background-color 0.3s;
}

.social-link:hover {
  background-color: #3498db;
}

.footer-bottom {
  text-align: center;
  padding-top: 20px;
  border-top: 1px solid #34495e;
  color: #bdc3c7;
  font-size: 0.9rem;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .navbar {
    flex-direction: column;
    gap: 20px;
    padding: 15px 0;
  }
  
  .nav-links {
    flex-wrap: wrap;
    justify-content: center;
    gap: 15px;
  }
  
  .gallery {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .tips-container,
  .equipment-container {
    grid-template-columns: 1fr;
  }
  
  .footer-content {
    grid-template-columns: 1fr;
    text-align: center;
  }
  
  .hero-section {
    height: 300px;
  }
  
  .slide-content h2 {
    font-size: 1.8rem;
  }
  
  .slide-content p {
    font-size: 1rem;
  }
}
</style>