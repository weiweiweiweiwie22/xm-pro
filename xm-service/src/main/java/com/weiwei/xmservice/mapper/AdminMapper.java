package com.weiwei.xmservice.mapper;

import com.weiwei.xmservice.entity.Admin;

import java.util.List;

public interface AdminMapper {
    List<Admin> selectAll(Admin admin);

    Admin selectById(Integer id);

    Integer add(Admin admin);

    Integer update(Admin admin);

    Integer delete(Integer id);

    Admin selectByUsername(String username);

//    List<Admin> selectList(Admin admin);
}
