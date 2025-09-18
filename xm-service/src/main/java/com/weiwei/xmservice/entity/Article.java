package com.weiwei.xmservice.entity;

public class Article {
    private Integer id;
    private String title;
    private String img;
    private String description;
    private String content;
    private String time;

    public Article() {
    }

    public Article(Integer id, String title, String img, String description, String content, String time) {
        this.id = id;
        this.title = title;
        this.img = img;
        this.description = description;
        this.content = content;
        this.time = time;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
