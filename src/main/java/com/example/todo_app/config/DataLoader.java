// src/main/java/com/example/todoapp/config/DataLoader.java
package com.example.todo_app.config;

import com.example.todo_app.entity.Todo;
import com.example.todo_app.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private TodoRepository todoRepository;

    @Override
    public void run(String... args) throws Exception {
        // 添加一些示例数据
        todoRepository.save(new Todo("学习Spring Boot", "完成第一个Spring Boot项目"));
        todoRepository.save(new Todo("学习Vue.js", "创建第一个Vue组件"));
        todoRepository.save(new Todo("完成项目部署", "将项目部署到服务器"));

        System.out.println("示例数据已加载");
    }
}