<template>
  <div style="font-size: 20px; font-weight: bold; color:red; text-decoration: underline; font-style: italic; margin-bottom: 20px ">
    进行项目学习
  </div>

  <div style="font-size: 20px">
    {{a}} {{b}}
  </div>

  <div style="margin-bottom: 20px">
    {{data.a}}  {{data.b}}

  </div>

  <div style="margin-bottom: 20px">
    <input v-model="data.a"/>
  </div>

  <div style="margin-bottom: 20px">
    <span style="color: red" v-if="data.name==='佩奇'">
      佩奇
    </span>
    <span style="color: blue" v-if="data.name==='乔治'">
      乔治
    </span>
    <span style="color: hotpink" v-else>
      朵朵
    </span>
  </div>

  <div style="margin-bottom: 20px;display: flex">
    <div @click="show(item)" style="width: 300px; height: 300px;background-color: green; text-align: center;line-height: 300px;font-size: 30px; margin-right: 10px;" v-for="item in data.arr">{{ item }}</div>
    <div>
      <select style="width: 200px">
        <option v-for="item in data.fruits">
          {{item}}
        </option>
      </select>
    </div>
    <div>
      <select style="width: 200px">
        <option v-for="item in data.role">
          {{item}}
        </option>
      </select>
    </div>
  </div>

  <div style="margin-bottom: 20px">
    <button @click="click1">
      提交
    </button>
  </div>

  <div style="margin-bottom: 30px">
    <div :style="data.box"></div>
    <div>
      <img :src="data.img" alt="">
    </div>
  </div>

  <div style="margin: 30px">
    <el-button @click="clickData" :style="{color:'red'}" plain>De</el-button>
    <el-button type="primary" plain loading>Primary</el-button>
    <el-button type="success" text :bg="true">Success</el-button>
    <el-button type="info">Info</el-button>
    <el-button type="warning">Warning</el-button>
    <el-button type="danger">Danger</el-button>
  </div>

  <div style="margin: 30px">
    <el-icon :size="20">
      <Edit />
    </el-icon>

    <span style="margin-left: 30px ;color:#666" >
      <el-icon :size="20" color="#666" style="top: 4px"> <View /></el-icon>100
    </span>

    <el-button type="danger" :icon="Delete" circle />

    <el-input
        v-model="data.b"
        style="width: 240px"
        placeholder="Type something"
        :prefix-icon="Search"
    />
  </div>

</template>

<script setup>
import {onMounted, reactive, ref} from "vue";
import {Delete, Edit, Search, View} from "@element-plus/icons-vue";
import router from "@/router/index.js";

const a =ref(1)

const b =ref("六百六十六")

const data = reactive( {
  id:router.currentRoute.value.query.id,
  name:router.currentRoute.value.query.name,
  a: 123,
  b: "六百六十六",
  // name:'',
  arr:[1,2,3],
  fruits:['苹果','香蕉','橘子'],
  role:['管理员','普通用户'],
  box:{
    width:'100px',
    height:'100px',
    backgroundColor:'yellow'
  },
  img:'https://www.runoob.com/wp-content/uploads/2017/01/vue.png'
})

const click1 = () => {
  alert('点击了')
}

const show = (value) => {
  alert(value)
}

const clickData = () => {
  alert('elementplus的点击事件')
}
console.log("获取id" + data.id + data.name)

onMounted(()=>{
  alert('页面加载完成')
})
</script>