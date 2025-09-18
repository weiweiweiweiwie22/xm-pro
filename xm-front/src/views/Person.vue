<template>
  <div class="page-container">
    <div class="card">
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px">
        <el-form-item label="头像">
          <el-upload
              class="avatar-uploader"
              action="http://localhost:8082/files/upload"
              :show-file-list="false"
              :on-success="handleAvatarSuccess"
          >
            <img v-if="data.form.avatar" :src="data.form.avatar" class="avatar"  alt=""/>
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>
        <el-form-item label="账号" prop="username">
          <el-input v-model="data.form.username" autocomplete="off" placeholder="请输入账号" disabled/>
        </el-form-item>
        <el-form-item label="名称" prop="name">
          <el-input v-model="data.form.name" autocomplete="off" placeholder="请输入名称"/>
        </el-form-item>

        <div v-if="data.user && data.user.role === 'EMP'">
          <el-form-item label="性别">
            <el-radio-group v-model="data.form.sex">
              <el-radio value="男" label="男"></el-radio>
              <el-radio value="女" label="女"></el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="工号" prop="no">
            <el-input v-model="data.form.no" autocomplete="off" placeholder="请输入工号" disabled/>
          </el-form-item>
          <el-form-item label="年龄" prop="age">
            <el-input-number style="width: 100%" :min="18" v-model="data.form.age" autocomplete="off" placeholder="请输入年龄"/>
          </el-form-item>
          <el-form-item label="个人介绍" prop="description">
            <el-input :rows="3" type="textarea" v-model="data.form.description" autocomplete="off" placeholder="请输入个人介绍"/>
          </el-form-item>
        </div>

        <div style="text-align: center; margin-top: 20px;">
          <el-button type="primary" style="width: 100%; padding: 20px 30px; font-size: 16px;" @click="updateUser">更新个人信息</el-button>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import { ElMessage } from 'element-plus';
import {Plus} from "@element-plus/icons-vue";

const formRef = ref();
const data = reactive({
  form: {},
  rules: {
    username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
    name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
    no: [{ required: true, message: '请输入工号', trigger: 'blur' }],
  },
  // 增加健壮性，防止 localStorage 中没有 token 时报错
  user: JSON.parse(localStorage.getItem('token') || '{}')
});

const handleAvatarSuccess = (res) => {
  console.log(res.data)
  data.form.avatar = res.data;
};

const emit =defineEmits(['updateUser'])

// 数据加载逻辑
if (data.user && data.user.role) {
  if (data.user.role === 'EMP') {
    request.get('employee/selectById/' + data.user.id).then(res => {
      console.log( res.data)
      Object.assign(data.form, res.data);

    });
  } else {
    // 管理员或其他角色
    Object.assign(data.form, data.user);
  }
}

// 提交按钮的逻辑（示例）
const updateUser = () => {
  if (data.user.role === 'EMP') {
    request.put('employee/update', data.form).then(res => {
      if (res.code === '200') {
        ElMessage.success('修改成功')
        localStorage.setItem('token', JSON.stringify(data.form))
        emit('updateUser')
      }else{
        ElMessage.error(res.msg)
      }
    })
   }else if (data.user.role === 'ADMIN') {
    request.put('admin/update', data.form).then(res => {
      if (res.code === '200') {
        ElMessage.success('修改成功')
        localStorage.setItem('token', JSON.stringify(data.form))
        emit('updateUser')
      }else{
        ElMessage.error(res.msg)
      }
    })
  }
}

</script>

<style scoped>
/* 2. 添加样式 */

/* 页面容器样式 */
.page-container {
  display: flex;
  justify-content: center; /* 水平居中 */
  align-items: flex-start;  /* 垂直方向顶部对齐 */
  padding-top: 50px;       /* 距离顶部一些间距 */
  min-height: 100vh;       /* 容器最小高度为整个视口 */
  background-color: #f5f7fa; /* 设置一个淡灰色的背景，突出卡片 */
  box-sizing: border-box;  /* 确保 padding 不会增加容器的总高度 */
}

/* 卡片样式 */
.card {
  width: 50%;              /* 卡片宽度占容器的50% */
  max-width: 700px;        /* 最大宽度不超过700px，防止在大屏幕上过宽 */
  padding: 40px;           /* 内部留白，让表单元素和边框有距离 */
  background-color: #ffffff; /* 卡片背景为白色 */
  border-radius: 12px;     /* 圆角边框 */
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1); /* 核心：添加阴影效果 */
  transition: all 0.3s ease; /* 添加一个平滑的过渡效果 */
}

/* 当鼠标悬浮在卡片上时，阴影稍微变深，增加交互感 */
.card:hover {
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.12);
}

/* 优化 Element Plus 表单项的下边距 */
.el-form-item {
  margin-bottom: 22px;
}
.avatar-uploader .avatar {
  width: 178px;
  height: 178px;
  display: block;
}
</style>

<style>
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
}
</style>