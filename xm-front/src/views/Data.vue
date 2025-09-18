<template>
  <div>
    <div class="page-container">
      <div class="card" id="bar"></div>
      <div class="card" id="line"></div>
      <div class="card" id="pie"></div>
    </div>
  </div>
</template>

<script setup>
import { onMounted } from "vue";
import * as echarts from 'echarts';
import request from "@/utils/request.js";

// ECharts 的配置项
const barOptions = {
  title: {
    text: '各部门员工数量'
  },
  tooltip: {},
  legend: {
    trigger: 'item'
  },
  xAxis: {
    data: []
  },
  yAxis: {},
  series: [{
    name: '人数',
    type: 'bar',
    data: [],
    smooth: true,
    itemStyle: {
      normal: {
        color: function (){
          return '#' + Math.floor(Math.random() * (256 * 256 * 256 - 1)).toString(16);
        }
      }
    }
  }]
};

const lineOptions = {
  title: {
    text: '近7天发布文章数量'
  },
  tooltip: {},
  legend: {
    trigger: 'item'
  },
  xAxis: {
    data: []
  },
  yAxis: {},
  series: [{
    name: '数量',
    type: 'line',
    data: [],
    itemStyle: {
      normal: {
        color: function (){
          return '#' + Math.floor(Math.random() * (256 * 256 * 256 - 1)).toString(16);
        }
      }
    }
  }]
};

const pieOptions = {
  title: {
    text: '各部门员工数量比例'
  },
  tooltip: {},
  legend: {
    trigger: 'item'
  },
  series: [{
    name: '员工数量',
    type: 'pie',
    radius:'50%',
    data: [],
    label: {
      formatter: '{b}: {@2021} ({d}%)'
    },
    emphasis:{
      itemStyle: {
        shadowBlur: 10,
        shadowOffsetX: 0,
        shadowColor: 'rgba(0, 0, 0, 0.5)'
      }
    }
  }]
};

onMounted(() => {
  // 初始化柱状图
  // 确保图表在 DOM 元素渲染后，并且在容器有具体宽高时初始化
  const barChart = echarts.init(document.getElementById('bar'));

  request.get('/barData').then(res => {
    if (res.code === '200') {
      console.log( res.data)
      barOptions.xAxis.data = res.data.departmentName;
      barOptions.series[0].data = res.data.count;
      barChart.setOption(barOptions);
    }
  });


  const lineChart = echarts.init(document.getElementById('line'));
  request.get('/lineData').then(res => {
    if (res.code === '200') {
      console.log( res.data)

      lineOptions.xAxis.data = res.data.date;
      lineOptions.series[0].data = res.data.count;
      lineChart.setOption(lineOptions);
    }
  });

  const pieChart = echarts.init(document.getElementById('pie'));
  request.get('/pieData').then(res => {
    if (res.code === '200') {
      console.log( res.data)

      pieOptions.series[0].data = res.data;
      pieChart.setOption(pieOptions);
    }
  });

});
</script>

<style scoped>
/* 页面外层容器样式 */
.page-container {
  display: flex;         /* 使用 Flex 布局，让内部的 card 水平排列 */
  gap: 20px;             /* 设置卡片之间的间距 */
  padding: 20px;         /* 页面内边距，让卡片不会紧贴着浏览器边缘 */
}

/* 定义卡片样式 */
.card {
  flex: 1;                      /* 让每张卡片占据相等的空间 */
  height: 400px;                /* 设置卡片高度 */
  background-color: #fff;       /* 设置白色背景 */
  border-radius: 8px;           /* 添加圆角，使其更美观 */
  border: 1px solid #dcdfe6;    /* 添加一个浅灰色边框 (Element Plus 风格) */
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1); /* 添加阴影效果，使其有立体感和悬浮感 */
  padding: 20px;                /* 内边距，让图表与卡片边框有一定间距 */
  box-sizing: border-box;       /* 确保 padding 不会影响元素的总宽高 */
}
</style>