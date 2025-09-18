package com.weiwei.xmservice.controller;

import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.common.Result;
import com.weiwei.xmservice.entity.Department;
import com.weiwei.xmservice.service.DepartmentService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/department")
public class DepartmentController {
    @Resource
    private DepartmentService departmentService;
    @GetMapping("/selectAll")
    public Result selectAll(Department department){

        List<Department> departments = departmentService.selectAll(department);
        return Result.success(departments);
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id){

        Department departments = departmentService.selectById(id);
        return Result.success(departments);
    }

    @GetMapping("/selectById")
    public Result selectByIdByPath(@RequestParam Integer id){

        Department departments = departmentService.selectById(id);
        return Result.success(departments);
    }

    @GetMapping("/selectList")
    public Result selectList(Department department){

        List<Department> departments = departmentService.selectList(department);
        return Result.success(departments);
    }

    @GetMapping("/selectPage")
    public Result selectPage(Department department, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize){

        PageInfo<Department> pageInfo = departmentService.selectPage(department,pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Department department){

        return departmentService.add(department) ? Result.success() : Result.error();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Department department){

        return departmentService.update(department) ? Result.success() : Result.error();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){

        return departmentService.delete(id) ? Result.success() : Result.error();
    }

    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids){

        return departmentService.deleteBatch(ids) ? Result.success() : Result.error();
    }


}
