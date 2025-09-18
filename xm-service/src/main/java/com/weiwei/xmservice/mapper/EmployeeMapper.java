package com.weiwei.xmservice.mapper;

import com.weiwei.xmservice.entity.Employee;

import java.util.List;

public interface EmployeeMapper {
    List<Employee> selectAll(Employee employee);

    Employee selectById(Integer id);

    Integer add(Employee employee);

    Integer update(Employee employee);

    Integer delete(Integer id);

    Employee selectByUsername(String username);

    Employee selectByNo(String no);

//    List<Employee> selectList(Employee employee);
}
