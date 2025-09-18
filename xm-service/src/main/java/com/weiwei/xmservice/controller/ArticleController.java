package com.weiwei.xmservice.controller;

import com.github.pagehelper.PageInfo;
import com.weiwei.xmservice.common.Result;
import com.weiwei.xmservice.entity.Article;
import com.weiwei.xmservice.service.ArticleService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/article")
public class ArticleController {
    @Resource
    private ArticleService articleService;
    @GetMapping("/selectAll")
    public Result selectAll(Article article){

        List<Article> articles = articleService.selectAll(article);
        return Result.success(articles);
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id){

        Article articles = articleService.selectById(id);
        return Result.success(articles);
    }

    @GetMapping("/selectById")
    public Result selectByIdByPath(@RequestParam Integer id){

        Article articles = articleService.selectById(id);
        return Result.success(articles);
    }

    @GetMapping("/selectList")
    public Result selectList(Article article){

        List<Article> articles = articleService.selectList(article);
        return Result.success(articles);
    }

    @GetMapping("/selectPage")
    public Result selectPage(Article article, @RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize){

        PageInfo<Article> pageInfo = articleService.selectPage(article,pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Article article){

        return articleService.add(article) ? Result.success() : Result.error();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Article article){

        return articleService.update(article) ? Result.success() : Result.error();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){

        return articleService.delete(id) ? Result.success() : Result.error();
    }

    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids){

        return articleService.deleteBatch(ids) ? Result.success() : Result.error();
    }


}
