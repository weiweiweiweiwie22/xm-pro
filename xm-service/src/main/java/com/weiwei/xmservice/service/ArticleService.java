package com.weiwei.xmservice.service;

import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.entity.Account;
import com.weiwei.xmservice.entity.Article;

import java.util.List;

public interface ArticleService {

    List<Article> selectAll(Article article);

    Article selectById(Integer id);

    List<Article> selectList(Article article);

    PageInfo<Article> selectPage(Article article, Integer pageNum, Integer pageSize);

    boolean add(Article article);

    boolean update(Article article);

    boolean delete(Integer id);


    boolean deleteBatch(List<Integer> ids);


    Integer selectCountByDate(String day);
}
