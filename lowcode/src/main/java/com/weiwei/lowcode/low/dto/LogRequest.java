package com.weiwei.lowcode.low.dto;

import lombok.Data;

/**
 * DTO (Data Transfer Object)，用于接收API请求的JSON数据
 */
@Data
public class LogRequest {
    private String activityName;
    private String personName;
    private Double budget;
}
