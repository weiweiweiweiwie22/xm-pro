package com.weiwei.lowcode.low.repository;

import com.weiwei.lowcode.low.entity.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 数据访问接口，由Spring Data JPA自动实现
 */
@Repository // 声明这是一个仓库组件（虽然对于继承JpaRepository的接口来说不是必需的，但是个好习惯）
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
    // 这个接口里一个方法都不用写！
    // JpaRepository已经为我们提供了 save(), findById(), findAll() 等所有基础的数据库操作。
}
