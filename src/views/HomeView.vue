<template>
  <div class="home-view">
    <!-- 轮播图区域 -->
    <section class="hero-section">
      <div class="hero-slider">
        <div class="slide" v-for="(item, index) in sliderItems" :key="index" v-show="currentSlide === index">
          <img :src="item.image" :alt="item.title" class="slide-image">
          <div class="slide-content">
            <h2>{{ item.title }}</h2>
            <p>{{ item.description }}</p>
            <button class="btn-primary" @click="handleSlideButtonClick(item)">{{ item.buttonText }}</button>
          </div>
        </div>
      </div>
      <div class="slider-controls">
        <button class="prev-btn" @click="prevSlide">&lt;</button>
        <button class="next-btn" @click="nextSlide">&gt;</button>
      </div>
    </section>

    <!-- 精选作品区域 -->
    <section class="featured-section">
      <div class="container">
        <h2 class="section-title">精选作品</h2>
        <div class="gallery">
          <div class="gallery-item" v-for="(item, index) in galleryItems" :key="index">
            <div class="gallery-image-container">
              <img :src="item.image" :alt="item.title" class="gallery-image">
            </div>
            <div class="gallery-info">
              <h3>{{ item.title }}</h3>
              <p>{{ item.author }}</p>
              <div class="gallery-stats">
                <span>{{ item.likes }} 赞</span>
                <span>{{ item.views }} 浏览</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 摄影技巧区域 -->
    <section class="tips-section">
      <div class="container">
        <h2 class="section-title">摄影技巧</h2>
        <div class="tips-container">
          <div class="tip-card" v-for="(tip, index) in tips" :key="index">
            <img :src="tip.image" :alt="tip.title" class="tip-image">
            <div class="tip-content">
              <h3>{{ tip.title }}</h3>
              <p>{{ tip.summary }}</p>
              <a href="#" class="read-more">阅读更多</a>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 器材推荐区域 -->
    <section class="equipment-section">
      <div class="container">
        <h2 class="section-title">器材推荐</h2>
        <div class="equipment-container">
          <div class="equipment-card" v-for="(eq, index) in equipment" :key="index">
            <img :src="eq.image" :alt="eq.name" class="eq-image">
            <div class="eq-info">
              <h3>{{ eq.name }}</h3>
              <p class="eq-type">{{ eq.type }}</p>
              <p class="eq-price">{{ eq.price }}</p>
              <button class="btn-secondary" @click="handleEquipmentClick(eq)">查看详情</button>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 社区动态区域 -->
    <section class="community-section">
      <div class="container">
        <h2 class="section-title">社区动态</h2>
        <div class="posts-container">
          <div class="post-card" v-for="(post, index) in posts" :key="index">
            <div class="post-header">
              <img :src="post.avatar" alt="用户头像" class="avatar">
              <div class="user-info">
                <h4>{{ post.username }}</h4>
                <p class="post-time">{{ post.time }}</p>
              </div>
            </div>
            <div class="post-content">
              <p>{{ post.content }}</p>
              <img v-if="post.image" :src="post.image" :alt="post.title" class="post-image">
            </div>
            <div class="post-actions">
              <button class="action-btn" @click="handleLikePost(post)" :class="{ 'liked': post.isLiked }">
                👍 {{ post.likes }}
              </button>
              <button class="action-btn" @click="handleCommentPost(post)">
                💬 {{ post.comments }}
              </button>
              <button class="action-btn" @click="handleSharePost(post)">
                🔄 {{ post.shares }}
              </button>
            </div>
          </div>
        </div>
      </div>
      <button class="btn-load-more" @click="loadMorePosts" :disabled="isLoadingPosts">
        {{ isLoadingPosts ? '加载中...' : '加载更多' }}
      </button>
    </section>
  </div>
</template>

<script>
export default {
  name: 'HomeView',
  data() {
    return {
      currentSlide: 0,
      sliderItems: [
        {
          image: 'https://picsum.photos/id/1015/1200/400',
          title: '自然风光摄影',
          description: '探索大自然的美丽瞬间，捕捉壮丽山川',
          buttonText: '立即查看'
        },
        {
          image: 'https://picsum.photos/id/1016/1200/400',
          title: '人像摄影技巧',
          description: '学习如何拍出专业级人像照片',
          buttonText: '学习技巧'
        },
        {
          image: 'https://picsum.photos/id/1018/1200/400',
          title: '最新器材评测',
          description: '了解市场上最热门的摄影器材',
          buttonText: '查看评测'
        }
      ],
      galleryItems: [
        {
          image: 'https://picsum.photos/id/1024/600/400',
          title: '山脉日出',
          author: '摄影师小明',
          likes: 328,
          views: 1254
        },
        {
          image: 'https://picsum.photos/id/1025/600/400',
          title: '城市夜景',
          author: '摄影师小红',
          likes: 256,
          views: 987
        },
        {
          image: 'https://picsum.photos/id/1028/600/400',
          title: '海边日落',
          author: '摄影师小李',
          likes: 412,
          views: 1567
        },
        {
          image: 'https://picsum.photos/id/1039/600/400',
          title: '森林探险',
          author: '摄影师小张',
          likes: 298,
          views: 1023
        }
      ],
      tips: [
        {
          image: 'https://picsum.photos/id/1059/400/300',
          title: '如何使用构图技巧',
          summary: '学习三分法、引导线等构图技巧，提升照片美感...'
        },
        {
          image: 'https://picsum.photos/id/1060/400/300',
          title: '光线控制要点',
          summary: '掌握顺光、逆光、侧光等不同光线条件下的拍摄技巧...'
        },
        {
          image: 'https://picsum.photos/id/1061/400/300',
          title: '后期修图基础',
          summary: '学习基本的照片调色、曝光调整和细节优化...'
        }
      ],
      equipment: [
        {
          image: 'https://picsum.photos/id/1/300/300',
          name: '佳能EOS R5',
          type: '全画幅无反相机',
          price: '¥25,999'
        },
        {
          image: 'https://picsum.photos/id/2/300/300',
          name: '尼康Z7 II',
          type: '全画幅无反相机',
          price: '¥23,999'
        },
        {
          image: 'https://picsum.photos/id/3/300/300',
          name: '索尼A7M4',
          type: '全画幅无反相机',
          price: '¥18,999'
        }
      ],
      posts: [
        {
          avatar: 'https://picsum.photos/id/1005/50/50',
          username: '摄影爱好者小王',
          time: '2小时前',
          content: '今天用新镜头拍了一些照片，分享给大家！#摄影 #新器材',
          image: 'https://picsum.photos/id/1047/600/400',
          likes: 42,
          comments: 8,
          shares: 2
        },
        {
          avatar: 'https://picsum.photos/id/1006/50/50',
          username: '风景摄影师',
          time: '昨天',
          content: '早起拍日出真的很值得，分享一下这次的作品。#日出 #风景摄影',
          image: 'https://picsum.photos/id/1051/600/400',
          likes: 128,
          comments: 23,
          shares: 15
        },
        {
          avatar: 'https://picsum.photos/id/1012/50/50',
          username: '人像大师',
          time: '3天前',
          content: '分享一个室内人像布光技巧，希望对大家有帮助！#人像摄影 #布光技巧',
          likes: 87,
          comments: 14,
          shares: 7,
          isLiked: false
        }
      ]
    }
  },
  mounted() {
    // 自动轮播
    this.startAutoSlide()
  },
  beforeDestroy() {
    // 清理轮播定时器
    this.stopAutoSlide()
  },
  methods: {
    startAutoSlide() {
      this.slideInterval = setInterval(() => {
        this.nextSlide()
      }, 5000)
    },
    stopAutoSlide() {
      if (this.slideInterval) {
        clearInterval(this.slideInterval)
      }
    },
    prevSlide() {
      this.stopAutoSlide()
      this.currentSlide = (this.currentSlide - 1 + this.sliderItems.length) % this.sliderItems.length
      this.startAutoSlide()
    },
    nextSlide() {
      this.stopAutoSlide()
      this.currentSlide = (this.currentSlide + 1) % this.sliderItems.length
      this.startAutoSlide()
    },
    // 处理轮播图按钮点击
    handleSlideButtonClick(slideItem) {
      console.log('点击了轮播图按钮:', slideItem.buttonText)
      // 根据按钮类型执行不同操作
      if (slideItem.buttonText === '立即加入') {
        this.$router.push('/register')
      } else if (slideItem.buttonText === '查看详情') {
        // 这里可以根据slideItem的id或其他标识进行页面跳转
        this.$router.push('/gallery')
      } else if (slideItem.buttonText === '学习更多') {
        this.$router.push('/tips')
      }
    },
    // 处理器材详情点击
    handleEquipmentClick(equipment) {
      console.log('查看器材详情:', equipment.name)
      // 这里可以实现跳转到器材详情页或显示弹窗
      alert(`查看器材：${equipment.name}\n价格：${equipment.price}`)
    },
    // 处理点赞
    handleLikePost(post) {
      // 切换点赞状态
      post.isLiked = !post.isLiked
      // 更新点赞数
      post.likes += post.isLiked ? 1 : -1
      console.log(`${post.isLiked ? '点赞' : '取消点赞'}了帖子`, post)
    },
    // 处理评论
    handleCommentPost(post) {
      console.log('评论帖子:', post)
      // 这里可以实现评论输入框或跳转到评论页
      alert('评论功能开发中...')
    },
    // 处理分享
    handleSharePost(post) {
      console.log('分享帖子:', post)
      // 简单的分享实现
      if (navigator.share) {
        navigator.share({
          title: `${post.username}的分享`,
          text: post.content,
          url: window.location.href
        }).catch(err => {
          console.error('分享失败:', err)
        })
      } else {
        alert('分享链接已复制到剪贴板')
        // 这里可以实现复制链接功能
      }
    },
    // 加载更多帖子
    async loadMorePosts() {
      this.isLoadingPosts = true
      try {
        // 模拟加载延迟
        await new Promise(resolve => setTimeout(resolve, 1500))
        console.log('加载更多社区动态...')
        // 这里可以实现实际的加载更多逻辑
        alert('加载更多功能开发中...')
      } catch (error) {
        console.error('加载失败:', error)
      } finally {
        this.isLoadingPosts = false
      }
    }
  }
}
</script>

<style scoped>
.home-view {
  width: 100%;
}

/* 轮播图区域 */
.hero-section {
  position: relative;
  width: 100%;
  height: 60vh;
  min-height: 400px;
  overflow: hidden;
}

.hero-slider {
  width: 100%;
  height: 100%;
  position: relative;
}

.slide {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  transition: opacity 0.5s ease;
}

.slide-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.slide-content {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  padding: 40px;
  background: linear-gradient(transparent, rgba(0,0,0,0.8));
  color: white;
}

.slide-content h2 {
  font-size: 2.5rem;
  margin-bottom: 15px;
}

.slide-content p {
  font-size: 1.2rem;
  margin-bottom: 20px;
  max-width: 800px;
}

.btn-primary {
  background-color: #3498db;
  color: white;
  border: none;
  padding: 12px 30px;
  font-size: 1rem;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.btn-primary:hover {
  background-color: #2980b9;
}

.slider-controls {
  position: absolute;
  top: 50%;
  left: 0;
  right: 0;
  transform: translateY(-50%);
  display: flex;
  justify-content: space-between;
  padding: 0 20px;
}

.prev-btn, .next-btn {
  background-color: rgba(255, 255, 255, 0.7);
  border: none;
  width: 40px;
  height: 40px;
  border-radius: 50%;
  font-size: 1.5rem;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s;
}

.prev-btn:hover, .next-btn:hover {
  background-color: white;
  transform: scale(1.1);
}

/* 精选作品区域 */
.featured-section {
  padding: 60px 0;
  background-color: #f9f9f9;
}

.section-title {
  text-align: center;
  font-size: 2.2rem;
  margin-bottom: 40px;
  color: #2c3e50;
}

.gallery {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 30px;
  margin-top: 30px;
}

.gallery-item {
  background-color: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
}

.gallery-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 20px rgba(0, 0, 0, 0.15);
}

.gallery-image-container {
  width: 100%;
  height: 200px;
  overflow: hidden;
}

.gallery-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}

.gallery-item:hover .gallery-image {
  transform: scale(1.05);
}

.gallery-info {
  padding: 20px;
}

.gallery-info h3 {
  font-size: 1.2rem;
  margin-bottom: 8px;
  color: #333;
}

.gallery-info p {
  color: #777;
  font-size: 0.95rem;
  margin-bottom: 15px;
}

.gallery-stats {
  display: flex;
  gap: 20px;
  font-size: 0.9rem;
  color: #666;
}

/* 摄影技巧区域 */
.tips-section {
  padding: 60px 0;
  background-color: white;
}

.tips-container {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 30px;
}

.tip-card {
  display: flex;
  flex-direction: column;
  background-color: #f8f9fa;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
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
  flex: 1;
  display: flex;
  flex-direction: column;
}

.tip-content h3 {
  font-size: 1.3rem;
  margin-bottom: 10px;
  color: #333;
}

.tip-content p {
  color: #666;
  margin-bottom: 20px;
  flex: 1;
}

.read-more {
  color: #3498db;
  text-decoration: none;
  font-weight: 500;
  display: inline-block;
  transition: color 0.3s;
}

.read-more:hover {
  color: #2980b9;
  text-decoration: underline;
}

/* 器材推荐区域 */
.equipment-section {
  padding: 60px 0;
  background-color: #f9f9f9;
}

.equipment-container {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 30px;
}

.equipment-card {
  background-color: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
  text-align: center;
}

.equipment-card:hover {
  transform: translateY(-5px);
}

.eq-image {
  width: 150px;
  height: 150px;
  object-fit: contain;
  margin-bottom: 20px;
}

.eq-info h3 {
  font-size: 1.2rem;
  margin-bottom: 8px;
  color: #333;
}

.eq-type {
  color: #666;
  font-size: 0.9rem;
  margin-bottom: 10px;
}

.eq-price {
  font-size: 1.1rem;
  font-weight: bold;
  color: #e74c3c;
  margin-bottom: 20px;
}

.btn-secondary {
  background-color: #2c3e50;
  color: white;
  border: none;
  padding: 10px 25px;
  font-size: 0.95rem;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.btn-secondary:hover {
  background-color: #34495e;
}

/* 社区动态区域 */
.community-section {
  padding: 60px 0 80px;
  background-color: white;
}

.posts-container {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.post-card {
  background-color: #f8f9fa;
  border-radius: 8px;
  padding: 25px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.post-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.avatar {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  object-fit: cover;
  margin-right: 15px;
}

.user-info h4 {
  font-size: 1.1rem;
  margin-bottom: 5px;
  color: #333;
}

.post-time {
  font-size: 0.85rem;
  color: #888;
}

.post-content p {
  color: #444;
  margin-bottom: 20px;
  line-height: 1.7;
}

.post-image {
  width: 100%;
  border-radius: 8px;
  max-height: 400px;
  object-fit: cover;
  margin-bottom: 20px;
}

.post-actions {
  display: flex;
  gap: 30px;
  border-top: 1px solid #eee;
  padding-top: 15px;
}

.action-btn {
  background: none;
  border: none;
  color: #666;
  font-size: 1rem;
  cursor: pointer;
  transition: color 0.3s;
  display: flex;
  align-items: center;
  gap: 5px;
}

.action-btn:hover {
  color: #3498db;
}

.btn-load-more {
  display: block;
  margin: 40px auto 0;
  background-color: #ecf0f1;
  color: #2c3e50;
  border: none;
  padding: 12px 40px;
  font-size: 1rem;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-load-more:hover:not(:disabled) {
  background-color: #bdc3c7;
  transform: translateY(-2px);
}

.btn-load-more:disabled {
  background-color: #ecf0f1;
  color: #95a5a6;
  cursor: not-allowed;
  transform: none;
}

.action-btn.liked {
  color: #e74c3c;
  font-weight: bold;
}

.sr-only {
  position: absolute;
  width: 1px;
  height: 1px;
  padding: 0;
  margin: -1px;
  overflow: hidden;
  clip: rect(0, 0, 0, 0);
  white-space: nowrap;
  border: 0;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .slide-content {
    padding: 20px;
  }
  
  .slide-content h2 {
    font-size: 1.8rem;
  }
  
  .slide-content p {
    font-size: 1rem;
  }
  
  .gallery,
  .tips-container,
  .equipment-container {
    grid-template-columns: 1fr;
  }
  
  .tip-card {
    flex-direction: column;
  }
  
  .tip-image {
    height: 180px;
  }
  
  .section-title {
    font-size: 1.8rem;
  }
}
</style>