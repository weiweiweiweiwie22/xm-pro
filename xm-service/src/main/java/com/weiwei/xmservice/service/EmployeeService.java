package com.weiwei.xmservice.service;

import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.entity.Account;
import com.weiwei.xmservice.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

public interface EmployeeService {

    List<Employee> selectAll(Employee employee);

    Employee selectById(Integer id);

    List<Employee> selectList(Employee employee);

    PageInfo<Employee> selectPage(Employee employee, Integer pageNum, Integer pageSize);

    boolean add(Employee employee);

    boolean update(Employee employee);

    boolean delete(Integer id);


    boolean deleteBatch(List<Integer> ids);

    Employee logon(Account account);

    boolean register(Employee employee);

    boolean updatePassword(Account account);
}
