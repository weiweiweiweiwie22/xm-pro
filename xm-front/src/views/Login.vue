<template>
  <div class="login-container">
    <div class="login-box">
      <el-form ref="formRef" :rules="data.rules" :model="data.form">
        <div class="login-title">
          欢迎登录后台管理系统
        </div>
        <el-form-item prop="username">
          <el-input size="large" v-model="data.form.username" placeholder="请输入账号" prefix-icon="User"></el-input>
        </el-form-item>
        <el-form-item prop="password">
          <el-input size="large" v-model="data.form.password" placeholder="请输入密码" type="password" show-password prefix-icon="Lock"></el-input>
        </el-form-item>
        <el-form-item prop="role">
          <el-select v-model="data.form.role" style="width: 100%" placeholder="请选择角色" size="large">
            <el-option value="ADMIN" label="管理员"></el-option>
            <el-option value="EMP" label="用户"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button @click="login" type="primary" style="width: 100%">登 录</el-button>
        </el-form-item>
        <div class="register-link">
          还没有账号？ <a href="/register">请注册</a>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { reactive ,ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";

const data = reactive({
  form: {
    username: '',
    password: '',
    role: 'EMP'
  },
  rules: {
    username: [
      { required: true, message: '请输入用户名', trigger: 'blur' }
    ],
    password: [
      { required: true, message: '请输入密码', trigger: 'blur' }
    ]
  },
})

const formRef = ref()

const login = () => {
  formRef.value.validate(valid => {
    if (valid) {
      request.post('/login',data.form).then(res => {
        if (res.code === "200"){
          localStorage.setItem('token',JSON.stringify(res.data))
          ElMessage.success('登录成功')
          location.href = '/manager/home'

        }else {
          ElMessage.error(res.msg)
        }
      })
    } else {
      console.log('登录失败');
    }
  });
};
</script>

<style scoped>
.login-container {
  width: 100%;
  height: 100vh;
  overflow: hidden;
  background-image: url("@/assets/backgroundImg.jpg");
  background-size: cover;
  background-position: center; /* 背景图居中显示 */
}

/* 登录框的核心样式 */
.login-box {
  position: absolute;
  right: 10%;                 /* 与浏览器右侧边缘的距离 */
  top: 50%;                   /* 从顶部向下移动50% */
  transform: translateY(-50%); /* 再向上移动自身高度的50%，实现真正的垂直居中 */

  width: 450px;                 /* 登录框的固定宽度 */
  padding: 40px;                /* 内部的留白空间 */
  background-color: white;      /* 白色背景 */
  border-radius: 8px;           /* 圆角边框 */
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); /* 添加细微的阴影以增强立体感 */
}

/* 标题样式 */
.login-title {
  margin-bottom: 30px;
  font-size: 24px;
  color: #333;
  font-weight: bold;
  text-align: center;
}

/* 新增的注册链接样式 */
.register-link {
  text-align: center;
  margin-top: 10px;
  font-size: 14px;
  color: #999;
}

.register-link a {
  color: #409EFF; /* Element Plus 的主蓝色 */
  text-decoration: none;
}

.register-link a:hover {
  text-decoration: underline;
}
</style>