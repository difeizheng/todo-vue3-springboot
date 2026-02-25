package com.example.todo.service;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Todo 业务逻辑层
 */
@Service
@RequiredArgsConstructor
@Transactional
public class TodoService {

    private final TodoRepository todoRepository;

    /**
     * 查询所有待办
     */
    @Transactional(readOnly = true)
    public List<Todo> findAll() {
        return todoRepository.findAllByOrderByCreatedAtDesc();
    }

    /**
     * 根据 ID 查询待办
     */
    @Transactional(readOnly = true)
    public Optional<Todo> findById(Long id) {
        return todoRepository.findById(id);
    }

    /**
     * 创建待办
     */
    public Todo create(Todo todo) {
        return todoRepository.save(todo);
    }

    /**
     * 更新待办
     */
    public Todo update(Long id, Todo todoDetails) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("待办不存在，ID: " + id));

        // 更新内容
        if (todoDetails.getText() != null) {
            todo.setText(todoDetails.getText());
        }

        // 更新完成状态
        if (todoDetails.getCompleted() != null) {
            todo.setCompleted(todoDetails.getCompleted());
        }

        return todoRepository.save(todo);
    }

    /**
     * 删除待办
     */
    public void deleteById(Long id) {
        todoRepository.deleteById(id);
    }

    /**
     * 删除所有待办
     */
    public void deleteAll() {
        todoRepository.deleteAll();
    }
}
