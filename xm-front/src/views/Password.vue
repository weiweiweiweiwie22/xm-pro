  <template>
    <div class="layout-container">
      <div class="form-card">
        <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="100px">
          <el-form-item label="原密码" prop="password">
            <el-input show-password v-model="data.form.password" autocomplete="off" placeholder="请输入原密码" />
          </el-form-item>
          <el-form-item label="新密码" prop="newPassword">
            <el-input show-password v-model="data.form.newPassword" autocomplete="off" placeholder="请输入新密码" />
          </el-form-item>
          <el-form-item label="确认新密码" prop="confirmPassword">
            <el-input show-password v-model="data.form.confirmPassword" autocomplete="off" placeholder="请再次确认密码" />
          </el-form-item>

          <div style="text-align: center; margin-top: 20px;">
            <el-button type="primary" style="width: 100%; padding: 20px 30px; font-size: 16px;" @click="updatePassword">立即修改</el-button>
          </div>
        </el-form>
      </div>
    </div>
  </template>

  <script setup>
  import {ref,reactive} from "vue";
  import request from "@/utils/request.js";
  import {ElMessage} from "element-plus";


  const validatePass = (rule, value, callback) => {
    if (!value) {
      callback(new Error('请再次确认密码'))
    } else if(value !== data.form.newPassword) {
      callback(new Error('两次输入的密码不一致'))
    }else {
      callback()
    }
  }

  const formRef = ref();

  const data = reactive({
    user: JSON.parse(localStorage.getItem('token') || '{}'),
    form:{},
    rules: {
      password: [
        { required: true, message: '请输入密码', trigger: 'blur' }
      ],
      confirmPassword: [
        { validator: validatePass, trigger: 'blur' }
      ]
    },
  })

  const updatePassword = () => {
    formRef.value.validate(valid => {
      if (valid){
        data.form.id = data.user.id;
        data.form.role = data.user.role;
        request.put('/updatePassword', data.form).then(res => {
          if (res.code === '200') {
            ElMessage.success('修改成功');
            localStorage.removeItem('token');
            window.location.href = '/login';
          } else {
            ElMessage.error(res.msg);
          }
        })
      }
    })
  }
  </script>

  <style scoped>
  .layout-container {
    /* 设置浅灰色背景 */
    background-color: #edeff3;
    /* 使用flex布局让卡片水平和垂直居中 */
    display: flex;
    justify-content: center;
    align-items: center;
    /* 确保容器至少占满整个屏幕的高度 */
    min-height: 100vh;
    padding: 20px;
  }

  .form-card {
    /* 设置卡片背景为白色 */
    background-color: #ffffff;
    /* 设置内边距，让内容和边框有间距 */
    padding: 40px;
    /* 设置圆角 */
    border-radius: 8px;
    /* 添加阴影效果 */
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
    /* 设置一个最大宽度，防止在大屏幕上过宽 */
    max-width: 500px;
    /* 确保在小屏幕上宽度为100% */
    width: 100%;
  }
  </style>