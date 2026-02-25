package com.example.todo.controller;

import com.example.todo.dto.TodoDTO;
import com.example.todo.service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Todo REST 控制器
 */
@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // 允许跨域（生产环境请限制具体域名）
public class TodoController {

    private final TodoService todoService;

    /**
     * 获取所有待办
     */
    @GetMapping
    public ResponseEntity<List<TodoDTO>> getAllTodos() {
        List<TodoDTO> todos = todoService.findAll()
                .stream()
                .map(TodoDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(todos);
    }

    /**
     * 获取单个待办
     */
    @GetMapping("/{id}")
    public ResponseEntity<TodoDTO> getTodoById(@PathVariable Long id) {
        return todoService.findById(id)
                .map(TodoDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 创建待办
     */
    @PostMapping
    public ResponseEntity<TodoDTO> createTodo(@Valid @RequestBody TodoDTO todoDTO) {
        TodoDTO created = TodoDTO.fromEntity(todoService.create(todoDTO.toEntity()));
        return ResponseEntity.ok(created);
    }

    /**
     * 更新待办
     */
    @PutMapping("/{id}")
    public ResponseEntity<TodoDTO> updateTodo(
            @PathVariable Long id,
            @Valid @RequestBody TodoDTO todoDTO) {
        try {
            TodoDTO updated = TodoDTO.fromEntity(todoService.update(id, todoDTO.toEntity()));
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * 删除待办
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    /**
     * 批量删除待办
     */
    @DeleteMapping
    public ResponseEntity<Void> deleteAllTodos() {
        todoService.deleteAll();
        return ResponseEntity.ok().build();
    }
}
