package com.weiwei.lowcode.low.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 对应数据库中的 activity_log 表
 */
@Data // Lombok注解，自动生成Getters, Setters, toString等方法
@Entity // 告诉JPA这是一个实体类
@Table(name = "activity_log") // 指定它映射到数据库中的哪张表
public class ActivityLog {

    @Id // 声明这是主键
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 设置主键自增策略
    private Long id;

    @Column(name = "activity_name") // 将Java属性映射到数据库的列名
    private String activityName;

    @Column(name = "person_name")
    private String personName;

    private Double budget;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;
}
