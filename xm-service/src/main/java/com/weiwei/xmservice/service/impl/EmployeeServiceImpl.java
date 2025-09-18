package com.weiwei.xmservice.service.impl;

import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.entity.Account;
import com.weiwei.xmservice.entity.Admin;
import com.weiwei.xmservice.entity.Employee;
import com.weiwei.xmservice.exception.CustomException;
import com.weiwei.xmservice.mapper.EmployeeMapper;
import com.weiwei.xmservice.service.EmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Resource
    private EmployeeMapper employeeMapper;
    @Override
    public List<Employee> selectAll(Employee employee) {
        return employeeMapper.selectAll(employee);
    }

    @Override
    public Employee selectById(Integer id) {
        return employeeMapper.selectById(id);
    }

    @Override
    public List<Employee> selectList(Employee employee) {
        System.out.println( employee);
        return null;
    }

    @Override
    public PageInfo<Employee> selectPage(Employee employee,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Employee> employees = employeeMapper.selectAll(employee);
        return PageInfo.of(employees);
    }

    @Override
    public boolean add(Employee employee) {
        String username = employee.getUsername();
        String no = employee.getNo();
        Employee dbEmployee = employeeMapper.selectByUsername(username);
        if(dbEmployee != null){
            throw new CustomException("500", "用户名已存在");
        }
        Employee dbEmployee1 = employeeMapper.selectByNo(no);
        if(dbEmployee1 != null){
            throw new CustomException("500", "工号已存在");
        }

        if (StrUtil.isBlank(employee.getPassword())){
            employee.setPassword("123");
        }
        if (StrUtil.isBlank(employee.getName())){
            employee.setName(username);
        }
        employee.setRole("EMP");
        return employeeMapper.add(employee) > 0;
    }

    @Override
    public boolean update(Employee employee) {
        return employeeMapper.update(employee) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return employeeMapper.delete(id) > 0;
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
    public Employee logon(Account account) {
        String username = account.getUsername();
        Employee dbEmployee = employeeMapper.selectByUsername(username);
        if(dbEmployee == null){
            throw new CustomException("500", "用户名不存在");
        }
        String password = account.getPassword();
        if (!dbEmployee.getPassword().equals(password)){
            throw new CustomException("500", "账号或密码错误");
        }
        return dbEmployee;
    }

    @Override
    public boolean register(Employee employee) {
        return this.add(employee);
    }

    @Override
    public boolean updatePassword(Account account) {
        Integer id = account.getId();
        Employee employee = this.selectById(id);
        if (!employee.getPassword().equals(account.getPassword())){
            throw new CustomException("500", "原密码错误");
        }
        employee.setPassword(account.getNewPassword());

        return this.update(employee);
    }
}
