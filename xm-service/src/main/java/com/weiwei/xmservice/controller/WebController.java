package com.weiwei.xmservice.controller;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.weiwei.xmservice.common.Result;
import com.weiwei.xmservice.entity.Account;
import com.weiwei.xmservice.entity.Admin;
import com.weiwei.xmservice.entity.Employee;
import com.weiwei.xmservice.exception.CustomException;
import com.weiwei.xmservice.service.AdminService;
import com.weiwei.xmservice.service.ArticleService;
import com.weiwei.xmservice.service.EmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
public class WebController {
    @Resource
    private EmployeeService employeeService;
    @Resource
    private AdminService adminService;
    @Resource
    private ArticleService articleService;

    @GetMapping("/hello")
    public Result index() {
        throw new CustomException("1001", "自定义异常");
//        return Result.success("hello world");
    }

    @PostMapping("/login" )
    public Result login(@RequestBody Account account) {
        if ("ADMIN".equals(account.getRole())) {
            Admin admin = adminService.logon(account);
            return Result.success(admin);
        }else {
            Employee employee = employeeService.logon(account);
            return Result.success(employee);
        }
    }

    @PostMapping("/register" )
    public Result register(@RequestBody  Employee employee) {
        return employeeService.register(employee) ? Result.success() : Result.error();
    }

    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Account account) {
        if ("ADMIN".equals(account.getRole())) {
            return adminService.updatePassword(account) ? Result.success() : Result.error();
        }else {
            return employeeService.updatePassword(account) ? Result.success() : Result.error();
        }
    }

    @GetMapping("/barData")
    public Result barData() {
        Map<String, Object> map = new HashMap<>();
        List<Employee> employees = employeeService.selectAll(null);
        Set<String> departmentNameSet = employees.stream().map(Employee::getDepartmentName).collect(Collectors.toSet());

        map.put("departmentName", departmentNameSet);//x轴
        List<Long> countList = new ArrayList<>();
        for (String departmentName : departmentNameSet){
            // 统计某个部门人数
            long count = employees.stream().filter(employee -> employee.getDepartmentName().equals(departmentName)).count();
            countList.add(count);
        }
        map.put("count", countList);//y轴
        return Result.success(map);
    }
    @GetMapping("/lineData")
    public Result lineData() {
        Map<String, Object> map = new HashMap<>();

        Date date = new Date();//当前时间
        DateTime startTime = DateUtil.offsetDay(date, -7);//起始日期：7天前
        List<DateTime> dateTimeList = DateUtil.rangeToList(startTime, date, DateField.DAY_OF_YEAR);
        // 格式化日期
        List<String> dateStrList = dateTimeList.stream().map(dateTime -> DateUtil.format(dateTime, "MM月dd日"))
                .sorted(Comparator.naturalOrder()).collect(Collectors.toList());

        map.put("date", dateStrList);  //x轴 7天日期

        List<Integer> countList = new ArrayList<>();
        for (DateTime day : dateTimeList){
            //10月1日
            String formatDate = DateUtil.formatDate(day);//2024-10-01
            // 统计某日发布文章的数量
            Integer count = articleService.selectCountByDate(formatDate);
            countList.add(count);
        }
        map.put("count", countList);//y轴 发布文章的数量
        return Result.success(map);
    }

    @GetMapping("/pieData")
    public Result pieData() {
        List<Map<String,Object>> list = new ArrayList<>();
        List<Employee> employees = employeeService.selectAll(null);
        Set<String> departmentNameSet = employees.stream().map(Employee::getDepartmentName).collect(Collectors.toSet());
        List<Long> countList = new ArrayList<>();
        for (String departmentName : departmentNameSet){
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("name", departmentName);

            // 统计某个部门人数
            long count = employees.stream().filter(employee -> employee.getDepartmentName().equals(departmentName)).count();
            hashMap.put("value", count);
            list.add(hashMap);
        }
        return Result.success(list);
    }
}
