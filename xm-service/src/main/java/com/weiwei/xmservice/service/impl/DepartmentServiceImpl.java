package com.weiwei.xmservice.service.impl;

import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.entity.Account;
import com.weiwei.xmservice.entity.Department;
import com.weiwei.xmservice.exception.CustomException;
import com.weiwei.xmservice.mapper.DepartmentMapper;
import com.weiwei.xmservice.service.DepartmentService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Resource
    private DepartmentMapper departmentMapper;
    @Override
    public List<Department> selectAll(Department department) {
        return departmentMapper.selectAll(department);
    }

    @Override
    public Department selectById(Integer id) {
        return departmentMapper.selectById(id);
    }

    @Override
    public List<Department> selectList(Department department) {
        System.out.println( department);
        return null;
    }

    @Override
    public PageInfo<Department> selectPage(Department department,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Department> departments = departmentMapper.selectAll(department);
        return PageInfo.of(departments);
    }

    @Override
    public boolean add(Department department) {
        return departmentMapper.add(department) > 0;
    }

    @Override
    public boolean update(Department department) {
        return departmentMapper.update(department) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return departmentMapper.delete(id) > 0;
    }

    @Override
    public boolean deleteBatch(List<Integer> ids) {
        Integer count = 0;
        for (Integer id: ids){
            this.delete(id);
            count++;
        }
        return count > 0;
    }

    @Override
    public Department selectByName(String name) {
        return departmentMapper.selectByName(name);
    }

}
