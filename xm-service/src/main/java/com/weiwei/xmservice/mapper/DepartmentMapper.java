package com.weiwei.xmservice.mapper;

import com.weiwei.xmservice.entity.Department;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface DepartmentMapper {
    List<Department> selectAll(Department department);

    Department selectById(Integer id);

    Integer add(Department department);

    Integer update(Department department);

    Integer delete(Integer id);

    /**
     * 根据部门名称查询部门信息
     * @param name 部门名称
     * @return 部门实体
     */
    @Select("select * from department where name = #{name} limit 1")
    Department selectByName(String name);

}
