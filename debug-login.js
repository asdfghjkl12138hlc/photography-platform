import axios from 'axios';

async function testDebugLogin() {
    try {
        console.log('开始测试调试登录端点...');
        
        const response = await axios.post('http://localhost:8080/api/auth/debug-login', {
            usernameOrEmail: 'testuser2',
            password: 'password123'
        });
        
        console.log('\n调试结果:');
        console.log(JSON.stringify(response.data, null, 2));
        
        if (response.data.code === 200 && response.data.data) {
            const data = response.data.data;
            console.log('\n===== 关键发现 =====');
            console.log(`用户是否存在: ${data.userExists ? '✓ 存在' : '✗ 不存在'}`);
            
            if (data.userExists) {
                console.log(`用户名: ${data.username}`);
                console.log(`邮箱: ${data.email}`);
                console.log(`用户状态: ${data.status}`);
                console.log(`密码长度: ${data.passwordLength} 字符`);
                console.log(`密码是否匹配: ${data.passwordMatches ? '✓ 匹配' : '✗ 不匹配'}`);
                
                // 显示密码前缀，不要显示完整密码
                if (data.passwordEncoded) {
                    console.log(`密码前缀: ${data.passwordEncoded.substring(0, 20)}...`);
                }
                
                if (data.status !== 'ACTIVE') {
                    console.log('\n⚠️ 警告: 用户状态不是ACTIVE，这可能导致登录失败！');
                }
                
                if (!data.passwordMatches) {
                    console.log('\n⚠️ 警告: 密码不匹配，这会导致登录失败！');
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

testDebugLogin();