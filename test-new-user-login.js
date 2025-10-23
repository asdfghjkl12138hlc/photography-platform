import axios from 'axios';

async function testNewUserLogin() {
    try {
        // 使用刚刚成功注册的新用户进行登录测试
        const testUsername = 'testuser_new';
        const testPassword = 'password123';
        
        console.log('开始测试新注册用户的登录功能...');
        console.log(`用户名: ${testUsername}`);
        console.log(`密码: ${testPassword}`);
        
        // 调用实际的登录API
        console.log('\n发送登录请求...');
        const loginResponse = await axios.post('http://localhost:8080/api/auth/login', {
            usernameOrEmail: testUsername,
            password: testPassword
        });
        
        console.log('登录响应:');
        console.log(JSON.stringify(loginResponse.data, null, 2));
        
        // 检查是否登录成功
        if (loginResponse.data.success) {
            console.log('\n✅ 登录成功！新注册的用户可以正常登录。');
            console.log('这表明问题可能出在之前创建的testuser2用户上。');
        } else {
            console.log('\n❌ 登录失败！');
        }
        
    } catch (error) {
        console.error('\n测试失败:');
        if (error.response) {
            console.error(`状态码: ${error.response.status}`);
            console.error('响应数据:');
            console.error(error.response.data);
            
            if (error.response.data.success === false) {
                console.log('\n❌ 登录失败！');
                console.log('这表明即使密码匹配，可能还有其他登录验证逻辑在阻止登录。');
            }
        } else if (error.request) {
            console.error('没有收到响应:', error.request);
        } else {
            console.error('请求配置错误:', error.message);
        }
    }
}

testNewUserLogin();