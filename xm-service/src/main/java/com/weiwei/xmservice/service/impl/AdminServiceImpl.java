package com.weiwei.xmservice.service.impl;

import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.entity.Account;
import com.weiwei.xmservice.entity.Admin;
import com.weiwei.xmservice.exception.CustomException;
import com.weiwei.xmservice.mapper.AdminMapper;
import com.weiwei.xmservice.service.AdminService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {
    @Resource
    private AdminMapper adminMapper;
    @Override
    public List<Admin> selectAll(Admin admin) {
        return adminMapper.selectAll(admin);
    }

    @Override
    public Admin selectById(Integer id) {
        return adminMapper.selectById(id);
    }

    @Override
    public List<Admin> selectList(Admin admin) {
        System.out.println( admin);
        return null;
    }

    @Override
    public PageInfo<Admin> selectPage(Admin admin,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Admin> admins = adminMapper.selectAll(admin);
        return PageInfo.of(admins);
    }

    @Override
    public boolean add(Admin admin) {
        String username = admin.getUsername();
        Admin dbAdmin = adminMapper.selectByUsername(username);
        if(dbAdmin != null){
            throw new CustomException("500", "用户名已存在");
        }
        if (StrUtil.isBlank(admin.getPassword())){
            admin.setPassword("admin");
        }
        if (StrUtil.isBlank(admin.getName())){
            admin.setName(username);
        }
        admin.setRole("ADMIN");
        return adminMapper.add(admin) > 0;
    }

    @Override
    public boolean update(Admin admin) {
        return adminMapper.update(admin) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return adminMapper.delete(id) > 0;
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
    public Admin logon(Account account) {
        String username = account.getUsername();
        Admin dbAdmin = adminMapper.selectByUsername(username);
        if(dbAdmin == null){
            throw new CustomException("500", "用户名不存在");
        }
        String password = account.getPassword();
        if (!dbAdmin.getPassword().equals(password)){
            throw new CustomException("500", "账号或密码错误");
        }
        return dbAdmin;
    }

    @Override
    public boolean updatePassword(Account account) {
        Integer id = account.getId();
        Admin admin = this .selectById(id);
        if (!admin.getPassword().equals(account.getPassword())){
            throw new CustomException("500", "原密码错误");
        }
        admin.setPassword(account.getNewPassword());

        return this.update(admin);
    }

}
