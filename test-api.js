// 测试注册API的脚本
fetch('http://localhost:8080/api/auth/register', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    username: 'testuser2',
    email: 'test2@example.com',
    password: 'Test123456'
  })
})
.then(response => {
  console.log('Response status:', response.status)
  return response.text().then(text => {
    console.log('Response text:', text)
    try {
      const json = JSON.parse(text)
      console.log('Parsed JSON:', json)
    } catch (e) {
      console.error('Not valid JSON:', e)
    }
  })
})
.catch(error => {
  console.error('Error:', error)
})