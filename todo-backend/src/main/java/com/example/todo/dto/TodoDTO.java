package com.example.todo.dto;

import com.example.todo.entity.Todo;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Todo 数据传输对象
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TodoDTO {

    private Long id;
    private String text;
    private Boolean completed;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * 从实体转换为 DTO
     */
    public static TodoDTO fromEntity(Todo todo) {
        return TodoDTO.builder()
                .id(todo.getId())
                .text(todo.getText())
                .completed(todo.getCompleted())
                .createdAt(todo.getCreatedAt())
                .updatedAt(todo.getUpdatedAt())
                .build();
    }

    /**
     * 从 DTO 转换为实体
     */
    public Todo toEntity() {
        return Todo.builder()
                .id(this.id)
                .text(this.text)
                .completed(this.completed != null ? this.completed : false)
                .build();
    }
}
