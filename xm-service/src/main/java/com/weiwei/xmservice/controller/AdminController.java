package com.weiwei.xmservice.controller;

import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.common.Result;
import com.weiwei.xmservice.entity.Admin;
import com.weiwei.xmservice.service.AdminService;
import com.weiwei.xmservice.service.impl.AdminServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/admin")
public class AdminController {
    @Resource
    private AdminService adminService;
    @GetMapping("/selectAll")
    public Result selectAll(Admin admin){

        List<Admin> admins = adminService.selectAll(admin);
        return Result.success(admins);
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id){

        Admin admins = adminService.selectById(id);
        return Result.success(admins);
    }

    @GetMapping("/selectById")
    public Result selectByIdByPath(@RequestParam Integer id){

        Admin admins = adminService.selectById(id);
        return Result.success(admins);
    }

    @GetMapping("/selectList")
    public Result selectList(Admin admin){

        List<Admin> admins = adminService.selectList(admin);
        return Result.success(admins);
    }

    @GetMapping("/selectPage")
    public Result selectPage(Admin admin, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize){

        PageInfo<Admin> pageInfo = adminService.selectPage(admin,pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Admin admin){

        return adminService.add(admin) ? Result.success() : Result.error();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Admin admin){

        return adminService.update(admin) ? Result.success() : Result.error();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){

        return adminService.delete(id) ? Result.success() : Result.error();
    }

    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids){

        return adminService.deleteBatch(ids) ? Result.success() : Result.error();
    }


}
