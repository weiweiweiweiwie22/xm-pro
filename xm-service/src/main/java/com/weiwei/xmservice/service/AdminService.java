package com.weiwei.xmservice.service;

import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.entity.Account;
import com.weiwei.xmservice.entity.Admin;

import java.util.List;

public interface AdminService {

    List<Admin> selectAll(Admin admin);

    Admin selectById(Integer id);

    List<Admin> selectList(Admin admin);

    PageInfo<Admin> selectPage(Admin admin, Integer pageNum, Integer pageSize);

    boolean add(Admin admin);

    boolean update(Admin admin);

    boolean delete(Integer id);


    boolean deleteBatch(List<Integer> ids);

    Admin logon(Account account);

    boolean updatePassword(Account account);
}
