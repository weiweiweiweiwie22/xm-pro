package com.weiwei.xmservice.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.entity.Account;
import com.weiwei.xmservice.entity.Article;
import com.weiwei.xmservice.exception.CustomException;
import com.weiwei.xmservice.mapper.ArticleMapper;
import com.weiwei.xmservice.service.ArticleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {
    @Resource
    private ArticleMapper articleMapper;
    @Override
    public List<Article> selectAll(Article article) {
        return articleMapper.selectAll(article);
    }

    @Override
    public Article selectById(Integer id) {
        return articleMapper.selectById(id);
    }

    @Override
    public List<Article> selectList(Article article) {
        System.out.println( article);
        return null;
    }

    @Override
    public PageInfo<Article> selectPage(Article article,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Article> articles = articleMapper.selectAll(article);
        return PageInfo.of(articles);
    }

    @Override
    public boolean add(Article article) {
        article.setTime(DateUtil.now());
        return articleMapper.add(article) > 0;
    }

    @Override
    public boolean update(Article article) {
        return articleMapper.update(article) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return articleMapper.delete(id) > 0;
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
    public Integer selectCountByDate(String day) {
        return articleMapper.selectCountByDate(day);
    }


}
