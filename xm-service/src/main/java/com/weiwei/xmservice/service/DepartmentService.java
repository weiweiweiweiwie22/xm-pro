package com.weiwei.xmservice.service;

import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.entity.Account;
import com.weiwei.xmservice.entity.Department;

import java.util.List;

public interface DepartmentService {

    List<Department> selectAll(Department department);

    Department selectById(Integer id);

    List<Department> selectList(Department department);

    PageInfo<Department> selectPage(Department department, Integer pageNum, Integer pageSize);

    boolean add(Department department);

    boolean update(Department department);

    boolean delete(Integer id);

    boolean deleteBatch(List<Integer> ids);

    Department selectByName(String name);


}
