package com.weiwei.lowcode.low.controller;

import com.weiwei.lowcode.low.dto.LogRequest;
import com.weiwei.lowcode.low.entity.ActivityLog;
import com.weiwei.lowcode.low.repository.ActivityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController // 声明这是一个RESTful风格的控制器
public class AuditController {

    @Autowired // Spring自动注入我们之前定义的Repository
    private ActivityLogRepository repository;

    @PostMapping("/api/log-activity") // 定义API的访问路径和HTTP方法(POST)
    public ResponseEntity<String> logActivity(@RequestBody LogRequest request) {
        // 1. 创建一个数据库实体对象
        ActivityLog log = new ActivityLog();

        // 2. 从请求数据(DTO)中获取值，并设置到实体对象中
        log.setActivityName(request.getActivityName());
        log.setPersonName(request.getPersonName());
        log.setBudget(request.getBudget());
        log.setApprovedAt(LocalDateTime.now()); // 设置审批时间为当前时间

        // 3. 使用Repository的save方法，将实体对象保存到数据库
        repository.save(log);

        // 4. 返回一个成功的HTTP响应
        return ResponseEntity.ok("Log saved successfully");
    }



// ... 在 AuditController 类的内部 ...

    @GetMapping("/api/test") // 使用GET方法，路径是 /api/test
    public ResponseEntity<String> testConnection() {
        System.out.println("======> /api/test endpoint was reached successfully! <======");
        return ResponseEntity.ok("Hello from your Java application!");
    }
}
