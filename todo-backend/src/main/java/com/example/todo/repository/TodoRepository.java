package com.example.todo.repository;

import com.example.todo.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Todo 数据访问层
 */
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    /**
     * 按创建时间倒序查询所有待办
     */
    List<Todo> findAllByOrderByCreatedAtDesc();

    /**
     * 查询未完成的待办
     */
    List<Todo> findByCompletedFalseOrderByCreatedAtDesc();

    /**
     * 查询已完成的待办
     */
    List<Todo> findByCompletedTrueOrderByCreatedAtDesc();
}
