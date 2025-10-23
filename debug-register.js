import axios from 'axios';

async function testRegisterFlow() {
    try {
        const testUsername = 'testuser_new';
        const testEmail = 'test_new@example.com';
        const testPassword = 'password123';
        
        console.log('开始测试注册流程...');
        console.log(`用户名: ${testUsername}`);
        console.log(`邮箱: ${testEmail}`);
        console.log(`密码: ${testPassword}`);
        
        // 1. 注册新用户
        console.log('\n1. 发送注册请求...');
        const registerResponse = await axios.post('http://localhost:8080/api/auth/register', {
            username: testUsername,
            email: testEmail,
            password: testPassword,
            confirmPassword: testPassword
        });
        
        console.log('注册响应:');
        console.log(JSON.stringify(registerResponse.data, null, 2));
        
        // 2. 立即使用debug-login检查新注册的用户
        console.log('\n2. 立即检查新注册用户的密码匹配情况...');
        const debugResponse = await axios.post('http://localhost:8080/api/auth/debug-login', {
            usernameOrEmail: testUsername,
            password: testPassword
        });
        
        console.log('调试结果:');
        console.log(JSON.stringify(debugResponse.data, null, 2));
        
        if (debugResponse.data.code === 200 && debugResponse.data.data) {
            const data = debugResponse.data.data;
            console.log('\n===== 关键发现 =====');
            console.log(`用户是否存在: ${data.userExists ? '✓ 存在' : '✗ 不存在'}`);
            if (data.userExists) {
                console.log(`用户状态: ${data.status}`);
                console.log(`密码是否匹配: ${data.passwordMatches ? '✓ 匹配' : '✗ 不匹配'}`);
                console.log(`密码前缀: ${data.passwordEncoded.substring(0, 20)}...`);
                
                if (!data.passwordMatches) {
                    console.log('\n⚠️ 确认问题：注册后的密码立即不匹配，说明注册过程中密码存储有问题！');
                }
            }
        }
        
    } catch (error) {
        console.error('\n测试失败:');
        if (error.response) {
            console.error(`状态码: ${error.response.status}`);
            console.error('响应数据:');
            console.error(error.response.data);
        } else if (error.request) {
            console.error('没有收到响应:', error.request);
        } else {
            console.error('请求配置错误:', error.message);
        }
    }
}

testRegisterFlow();