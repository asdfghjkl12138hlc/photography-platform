// 测试登录API的脚本
console.log('Attempting to login with username: testuser2');
fetch('http://localhost:8080/api/auth/login', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    usernameOrEmail: 'testuser2',
    password: 'Test123456'
  })
})
.then(response => {
  console.log('Login API request completed');
  console.log('Response status:', response.status);
  
  // 检查状态码范围
  if (!response.ok) {
    console.log('Warning: Non-success status code received');
  }
  
  return response.text().then(text => {
    console.log('Response text:', text)
    try {
      const json = JSON.parse(text);
      console.log('Parsed JSON:', json);
      
      // 检查响应中是否有错误信息
      if (json.error || json.message) {
        console.log('Error details:', json.error || json.message);
      }
    } catch (e) {
      console.error('Not valid JSON:', e);
    }
  })
})
.catch(error => {
  console.error('Error testing login API:', error.message);
  
  // 更详细的错误分类
  if (error.name === 'TypeError' && error.message.includes('Failed to fetch')) {
    console.error('Network error occurred - could not connect to server');
  } else if (error.name === 'AbortError') {
    console.error('Request was aborted');
  } else {
    console.error('Unexpected error type:', error.name);
  }
})