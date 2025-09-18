package com.weiwei.xmservice.mapper;

import com.weiwei.xmservice.entity.Article;

import java.util.List;

public interface ArticleMapper {
    List<Article> selectAll(Article article);

    Article selectById(Integer id);

    Integer add(Article article);

    Integer update(Article article);

    Integer delete(Integer id);


    Integer selectCountByDate(String day);
}
