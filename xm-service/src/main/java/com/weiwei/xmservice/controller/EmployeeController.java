package com.weiwei.xmservice.controller;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.common.Result;
import com.weiwei.xmservice.entity.Department;
import com.weiwei.xmservice.entity.Employee;
import com.weiwei.xmservice.service.DepartmentService;
import com.weiwei.xmservice.service.EmployeeService;
import com.weiwei.xmservice.service.impl.EmployeeServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.List;

@RestController
@RequestMapping ("/employee")
public class EmployeeController {
    @Resource
    private EmployeeService employeeService;

    @Resource
    private DepartmentService departmentService;
    @GetMapping("/selectAll")
    public Result selectAll(Employee employee){

        List<Employee> employees = employeeService.selectAll(employee);
        return Result.success(employees);
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id){

        Employee employees = employeeService.selectById(id);
        return Result.success(employees);
    }

    @GetMapping("/selectById")
    public Result selectByIdByPath(@RequestParam Integer id){

        Employee employees = employeeService.selectById(id);
        return Result.success(employees);
    }

    @GetMapping("/selectList")
    public Result selectList(Employee employee){

        List<Employee> employees = employeeService.selectList(employee);
        return Result.success(employees);
    }

    @GetMapping("/selectPage")
    public Result selectPage(Employee employee, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize){

        PageInfo<Employee> pageInfo = employeeService.selectPage(employee,pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Employee employee){

        return employeeService.add(employee) ? Result.success() : Result.error();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Employee employee){

        return employeeService.update(employee) ? Result.success() : Result.error();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){

        return employeeService.delete(id) ? Result.success() : Result.error();
    }

    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids){

        return employeeService.deleteBatch(ids) ? Result.success() : Result.error();
    }

    @GetMapping("/export")
    public void export(HttpServletResponse  response) throws IOException {
        List<Employee> employees = employeeService.selectAll(null);

        ExcelWriter writer = ExcelUtil.getWriter(true);

        writer.addHeaderAlias("username", "账号");
        writer.addHeaderAlias("name", "名称");
        writer.addHeaderAlias("sex", "性别");
        writer.addHeaderAlias("age", "年龄");
        writer.addHeaderAlias("description", "个人介绍");
        writer.addHeaderAlias("departmentName", "部门");

        writer.setOnlyAlias( true);

        writer.write(employees, true);

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("员工信息","UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream os = response.getOutputStream();
        writer.flush(os);
        writer.close();
    }


    /**
     * 导入
     * @param file
     * @return
     * @throws IOException
     */
    @PostMapping("/import")
    public Result importExcel(MultipartFile file) throws IOException {
        InputStream inputStream = file.getInputStream();
        ExcelReader reader = ExcelUtil.getReader(inputStream);

        // 设置别名 (这部分是正确的，保持不变)
        reader.addHeaderAlias("账号","username");
        reader.addHeaderAlias("名称","name");
        reader.addHeaderAlias("性别","sex");
        reader.addHeaderAlias("年龄","age");
        reader.addHeaderAlias("个人介绍","description");
        reader.addHeaderAlias("部门","departmentName");

        // 读取excel中的数据
        List<Employee> employees = reader.readAll(Employee.class);

        // 写入数据到数据库
        for (Employee employee : employees) {
            // ▼▼▼ 开始：这里是新增的核心逻辑 ▼▼▼
            String departmentName = employee.getDepartmentName();
            // 确保部门名称不为空
            if (departmentName != null && !departmentName.trim().isEmpty()) {
                // 根据部门名称查询部门信息
                Department department = departmentService.selectByName(departmentName);
                if (department != null) {
                    // 如果找到了对应的部门，就把ID设置到employee对象上
                    employee.setDepartmentId(department.getId());
                } else {
                    // (可选) 处理在数据库中找不到对应部门的情况
                    // 例如：打印错误日志、或直接返回错误信息给前端，中断导入
                    System.err.println("导入失败：Excel中的部门 '" + departmentName + "' 在数据库中不存在。");
                    // return Result.error("导入失败：部门 '" + departmentName + "' 不存在");
                }
            }
            // ▲▲▲ 结束：核心逻辑 ▲▲▲

            // 调用原来的新增方法，此时employee对象的departmentId已经有值了
            employeeService.add(employee);
        }
        return Result.success();
    }

}
