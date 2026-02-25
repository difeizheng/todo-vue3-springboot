package com.example.todo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Todo 后端应用主入口
 */
@SpringBootApplication
public class TodoBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(TodoBackendApplication.class, args);
        System.out.println("✅ Todo Backend 启动成功！");
        System.out.println("📍 API 地址：http://localhost:8080/api/todos");
        System.out.println("📍 H2 控制台：http://localhost:8080/h2-console");
    }
}
